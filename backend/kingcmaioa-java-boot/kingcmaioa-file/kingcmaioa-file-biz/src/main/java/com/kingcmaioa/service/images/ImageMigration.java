package com.kingcmaioa.service.images;

import com.kingcmaioa.exception.DataException;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.io.input.CountingInputStream;
import org.dromara.x.file.storage.core.FileInfo;
import org.dromara.x.file.storage.core.FileStorageService;
import org.dromara.x.file.storage.spring.SpringFileStorageProperties;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class ImageMigration implements InitializingBean, DisposableBean {
    private final JdbcTemplate db;
    private final TransactionTemplate transaction;
    private final ImageStorageService images;
    private final FileStorageService storage;
    private final SpringFileStorageProperties properties;
    private final ScheduledExecutorService worker = Executors.newSingleThreadScheduledExecutor(r -> {
        Thread thread = new Thread(r, "cos-image-migration");
        thread.setDaemon(true);
        return thread;
    });

    public ImageMigration(JdbcTemplate db, ImageStorageService images, FileStorageService storage, SpringFileStorageProperties properties) {
        this.db = db;
        this.images = images;
        this.storage = storage;
        this.properties = properties;
        this.transaction = new TransactionTemplate(new DataSourceTransactionManager(db.getDataSource()));
    }

    @Override
    public void afterPropertiesSet() {
        worker.scheduleWithFixedDelay(() -> {
            try {
                if (images.cos() != null && images.installed()) {
                    for (int i = 0; i < 10 && !Thread.currentThread().isInterrupted() && step(); i++) { /* bounded batch */ }
                }
            } catch (Exception e) {
                log.warn("图片迁移任务稍后重试", e);
            }
        }, 3, 3, TimeUnit.SECONDS);
    }

    @Override
    public void destroy() { worker.shutdownNow(); }

    public Map<String, Object> progress() {
        Map<String, Object> result = new LinkedHashMap<>();
        if (!images.installed()) return result;
        String store = images.storeId();
        result.put("phase", db.queryForObject("select case when job_store=? then job_state else 'IDLE' end from kcg_image_settings where id=1",
                String.class, store));
        result.put("counts", db.queryForList("select state, count(*) as total, sum(byte_size) as bytes from kcg_image_copy where store_id=? group by state", store));
        result.put("errors", db.queryForList("select relative_path as path, error_message as error from kcg_image_copy "
                + "where store_id=? and state in ('FAILED','MISSING','INVALID') order by path_hash limit 20", store));
        return result;
    }

    public void command(String action) {
        images.requireInstalled();
        images.requireCos();
        String store = images.storeId();
        transaction.execute(tx -> {
            Map<String, Object> job = db.queryForMap("select job_state,job_store from kcg_image_settings where id=1 for update");
            String phase = store.equals(job.get("job_store")) ? (String) job.get("job_state") : "IDLE";
            String next;
            switch (action) {
                case "scan":
                    if ("RUNNING".equals(phase) || "SCANNING".equals(phase)) throw new DataException("请等待当前操作完成");
                    db.update("update kcg_image_settings set job_store=?,scan_cursor='',job_state='SCANNING' where id=1", store);
                    return null;
                case "start":
                    if (!Arrays.asList("SCANNED", "PAUSED", "DONE").contains(phase)) throw new DataException("请先扫描历史图片");
                    next = "RUNNING";
                    break;
                case "pause":
                    if (!"RUNNING".equals(phase)) throw new DataException("当前没有正在迁移的任务");
                    next = "PAUSED";
                    break;
                case "retry":
                    if (!Arrays.asList("SCANNED", "PAUSED", "DONE").contains(phase)) throw new DataException("请先暂停或完成当前任务");
                    db.update("update kcg_image_copy set state='PENDING',error_message=null where store_id=? and state in ('MISSING','FAILED')", store);
                    next = "RUNNING";
                    break;
                default: throw new DataException("未知的迁移操作");
            }
            db.update("update kcg_image_settings set job_state=? where id=1", next);
            return null;
        });
    }

    boolean step() {
        String store = images.storeId();
        String phase = db.queryForObject("select case when job_store=? then job_state else 'IDLE' end from kcg_image_settings where id=1",
                String.class, store);
        if ("SCANNING".equals(phase)) return Boolean.TRUE.equals(transaction.execute(tx -> scanPage(store)));
        if (!"RUNNING".equals(phase)) return false;
        return Boolean.TRUE.equals(transaction.execute(tx -> copyNext(store)));
    }

    private boolean scanPage(String store) {
        List<String> cursor = db.queryForList("select scan_cursor from kcg_image_settings where id=1 and job_state='SCANNING' and job_store=? for update", String.class, store);
        if (cursor.isEmpty()) return false;
        List<Map<String, Object>> rows = db.queryForList("select f_id, f_file_path, f_upload_url from ext_document where f_id>? "
                + "and f_tenant_id='0' and (f_delete_mark is null or f_delete_mark=0) and f_upload_url like ? order by f_id limit 100",
                cursor.get(0), ImageStorageService.IMAGE_URL + "%");
        for (Map<String, Object> row : rows) {
            String encoded = (String) row.get("f_file_path");
            if (encoded == null) continue;
            if (!(ImageStorageService.IMAGE_URL + encoded).equals(row.get("f_upload_url"))) {
                record(store, encoded, "INVALID", 0, "图片地址与档案不匹配");
                continue;
            }
            String path;
            try {
                path = ImageStorageService.relative(encoded);
            } catch (DataException invalid) {
                record(store, encoded, "INVALID", 0, "历史记录的路径无效");
                continue;
            }
            String name = path.substring(path.lastIndexOf('/') + 1);
            if (name.startsWith("cos-img-")) continue;
            Path local = images.localRoot().resolve(path);
            try {
                if (!safeFile(local)) {
                    record(store, path, "MISSING", 0, "找不到本地原图");
                } else {
                    record(store, path, "PENDING", Files.size(local), null);
                }
                for (String suffix : new LinkedHashSet<>(Arrays.asList(properties.getThumbnailSuffix(), ".thumb.jpg", ".min.jpg"))) {
                    if (suffix == null || !suffix.matches("\\.[a-zA-Z0-9.]+")) continue;
                    Path thumb = images.localRoot().resolve(path + suffix);
                    if (safeFile(thumb)) record(store, path + suffix, "PENDING", Files.size(thumb), null);
                }
            } catch (IOException e) {
                record(store, path, "FAILED", 0, "无法访问本地文件");
            }
        }
        if (rows.isEmpty()) {
            db.update("update kcg_image_settings set job_state='SCANNED' where id=1");
            return false;
        }
        db.update("update kcg_image_settings set scan_cursor=? where id=1", rows.get(rows.size()-1).get("f_id"));
        return true;
    }

    private boolean safeFile(Path file) throws IOException {
        return Files.isRegularFile(file) && file.toRealPath().startsWith(images.localRoot().toRealPath());
    }

    private void record(String store, String path, String state, long size, String error) {
        db.update("insert into kcg_image_copy(store_id,path_hash,relative_path,state,byte_size,error_message) values(?,?,?,?,?,?) "
                + "on duplicate key update path_hash=values(path_hash)", store, DigestUtils.sha256Hex(path), path, state, size, error);
    }

    // A row lock covers one immutable object. A crash rolls it back to PENDING; retry verifies an existing object.
    private boolean copyNext(String store) {
        List<String> paths = db.queryForList("select relative_path from kcg_image_copy where store_id=? and state='PENDING' order by path_hash limit 1 for update",
                String.class, store);
        if (paths.isEmpty()) {
            db.update("update kcg_image_settings set job_state='DONE' where id=1 and job_state='RUNNING' and job_store=?", store);
            return false;
        }
        String path = paths.get(0);
        String state = "FAILED", error = null, digest = null;
        long size = 0;
        try {
            String checked = ImageStorageService.relative(path.replace('/', ','));
            Path local = images.localRoot().resolve(checked);
            if (!safeFile(local)) {
                state = "MISSING";
                error = "找不到本地文件";
            } else {
                size = Files.size(local);
                try (InputStream input = Files.newInputStream(local)) { digest = DigestUtils.sha256Hex(input); }
                FileInfo target = images.cosFile(checked);
                if (!storage.exists(target)) {
                    storage.of(local.toFile()).setPlatform(ImageStorageService.PLATFORM).setPath(target.getPath())
                            .setSaveFilename(target.getFilename()).upload();
                }
                String[] remoteDigest = new String[1];
                long[] remoteSize = new long[1];
                storage.download(target).inputStream(input -> {
                    try {
                        CountingInputStream counted = new CountingInputStream(input);
                        remoteDigest[0] = DigestUtils.sha256Hex(counted);
                        remoteSize[0] = counted.getByteCount();
                    }
                    catch (IOException e) { throw new UncheckedIOException(e); }
                });
                if (size == remoteSize[0] && digest.equals(remoteDigest[0])) state = "READY";
                else error = "COS 内容校验失败，已保留本地读取";
            }
        } catch (Exception e) {
            error = "复制或校验失败 (" + e.getClass().getSimpleName() + ")";
            log.warn("历史图片迁移失败，文件索引 {}", DigestUtils.sha256Hex(path), e);
        }
        db.update("update kcg_image_copy set state=?,error_message=?,sha256=?,byte_size=? where store_id=? and path_hash=?",
                state, error, digest, size, store, DigestUtils.sha256Hex(path));
        return true;
    }
}
