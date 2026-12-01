package com.kingcmaioa.service.images;

import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.ImageStoragePolicy;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.apache.commons.codec.digest.DigestUtils;
import org.dromara.x.file.storage.core.FileInfo;
import org.dromara.x.file.storage.core.FileStorageService;
import org.dromara.x.file.storage.spring.SpringFileStorageProperties;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.BadSqlGrammarException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriUtils;

import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class ImageStorageService implements ImageStoragePolicy {
    public static final String PLATFORM = "tencent-cos-1";
    public static final String IMAGE_URL = "/api/file/Image/annexpic/";
    private static final Pattern LEGACY_COS = Pattern.compile("(?:.*/)?cos-img-[0-9a-f]{24}\\.[a-zA-Z0-9.]+");
    private final JdbcTemplate db;
    private final SpringFileStorageProperties properties;
    private final FileStorageService storage;
    private final ConfigValueUtil config;
    @Value("${APP_CDN_SIGNING_KEY:}")
    private String signingKey;

    @Data
    public static class Settings {
        private String writeMode;
        private String readMode;
        private String delivery;
        private String cdnOrigin = "";
    }

    private volatile Settings current;
    private volatile long refreshAfter;
    private volatile boolean installed;

    // The supply deployment uses one database and one shared file volume. Other services retain their own defaults.
    synchronized Settings settings() {
        if (current != null && System.currentTimeMillis() < refreshAfter) return current;
        Settings result = new Settings();
        result.setWriteMode(properties.isCosImageUploads() ? "COS" : "LOCAL");
        result.setDelivery("APP");
        result.setReadMode("LOCAL");
        installed = false;
        if (!config.isMultiTenancy()) {
            try {
                db.query("select write_mode, read_mode, delivery, cdn_origin from kcg_image_settings where id=1", rs -> {
                    if (!"DEFAULT".equals(rs.getString(1))) result.setWriteMode(rs.getString(1));
                    result.setReadMode(rs.getString(2));
                    result.setDelivery(rs.getString(3));
                    result.setCdnOrigin(rs.getString(4));
                    installed = true;
                });
            } catch (BadSqlGrammarException missingSchema) {
                // Existing installations can deploy the application before applying image-storage.sql.
                String state = missingSchema.getSQLException().getSQLState();
                int code = missingSchema.getSQLException().getErrorCode();
                if (!Arrays.asList("42S02", "42S04", "42P01").contains(state) && code != 942 && code != 208) throw missingSchema;
            }
        }
        refreshAfter = System.currentTimeMillis() + 3000;
        current = result;
        return result;
    }

    boolean installed() {
        settings();
        return installed;
    }

    void requireInstalled() {
        if (!installed()) throw new DataException("请在供应链单租户主库执行 image-storage.sql 后再启用图片管理");
    }

    SpringFileStorageProperties.SpringTencentCosConfig cos() {
        return properties.getTencentCos().stream().filter(c -> c.getEnableStorage() && PLATFORM.equals(c.getPlatform()))
                .findFirst().orElse(null);
    }

    void requireCos() {
        if (cos() == null) throw new DataException("请先在后端部署配置中启用腾讯云 COS");
    }

    String storeId() {
        SpringFileStorageProperties.SpringTencentCosConfig c = cos();
        return c == null ? "" : DigestUtils.sha256Hex(c.getRegion() + "/" + c.getBucketName() + "/" + c.getBasePath() + config.getWebAnnexFilePath());
    }

    public Map<String, Object> describe() {
        Map<String, Object> info = new LinkedHashMap<>();
        info.put("settings", settings());
        info.put("installed", installed);
        info.put("cosEnabled", cos() != null);
        info.put("bucket", cos() == null ? "" : cos().getBucketName());
        info.put("region", cos() == null ? "" : cos().getRegion());
        info.put("cdnKeyConfigured", signingKey != null && !signingKey.isEmpty());
        if (installed) info.put("previousOrigin", db.queryForObject("select previous_origin from kcg_image_settings where id=1", String.class));
        return info;
    }

    public void save(Settings next) {
        requireInstalled();
        if (!Arrays.asList("LOCAL", "COS").contains(next.writeMode) || !Arrays.asList("LOCAL", "COS").contains(next.readMode)
                || !Arrays.asList("APP", "COS", "CDN").contains(next.delivery)) throw new DataException("图片存储选项无效");
        if ("COS".equals(next.writeMode) || "COS".equals(next.readMode) || !"APP".equals(next.delivery)) requireCos();
        String origin = normalizeOrigin(next.cdnOrigin);
        if ("CDN".equals(next.delivery)) requireCdn(origin);
        db.update("update kcg_image_settings set previous_origin=case when cdn_origin<>? then cdn_origin else previous_origin end, "
                + "write_mode=?, read_mode=?, delivery=?, cdn_origin=? where id=1", origin, next.writeMode, next.readMode, next.delivery, origin);
        refreshAfter = 0;
    }

    static String normalizeOrigin(String value) {
        if (value == null || value.trim().isEmpty()) return "";
        try {
            URI uri = URI.create(value.trim());
            if ("https".equalsIgnoreCase(uri.getScheme()) && uri.getHost() != null && uri.getHost().length() <= 247 && uri.getRawUserInfo() == null
                    && uri.getPort() == -1 && uri.getRawQuery() == null && uri.getRawFragment() == null
                    && (uri.getPath().isEmpty() || "/".equals(uri.getRawPath()))) return "https://" + uri.getHost();
        } catch (IllegalArgumentException ignored) { }
        throw new DataException("请输入 HTTPS CDN 域名，不包含路径、端口或查询参数");
    }

    private void requireCdn(String origin) {
        if (origin.isEmpty() || signingKey == null || signingKey.isEmpty()) throw new DataException("请配置 CDN 域名和服务端 Type A 签名密钥");
    }

    static String relative(String encoded) {
        if (encoded == null || encoded.length() > 1900 || encoded.matches(".*[/\\\\%?#:\\p{Cntrl}].*")) throw new DataException("图片路径无效");
        String[] parts = encoded.split(",", -1);
        for (String part : parts) {
            if (part.isEmpty() || ".".equals(part) || "..".equals(part) || part.codePoints().anyMatch(Character::isISOControl))
                throw new DataException("图片路径无效");
        }
        return String.join("/", parts);
    }

    Path localRoot() {
        SpringFileStorageProperties.SpringLocalPlusConfig local = properties.getLocalPlus().get(0);
        String root = (local.getStoragePath() == null ? "" : local.getStoragePath()) + (local.getBasePath() == null ? "" : local.getBasePath());
        return Paths.get(root, config.getWebAnnexFilePath()).toAbsolutePath().normalize();
    }

    FileInfo cosFile(String relative) {
        int slash = relative.lastIndexOf('/') + 1;
        String path = config.getWebAnnexFilePath() + relative.substring(0, slash);
        FileInfo info = new FileInfo(cos().getBasePath(), path, relative.substring(slash));
        info.setPlatform(PLATFORM);
        return info;
    }

    @Override
    public boolean writeImagesToCos() {
        return "COS".equals(settings().writeMode);
    }

    @Override
    public boolean readImageFromCos(String path) {
        Settings policy = settings();
        if (!installed || cos() == null) return false;
        if ("LOCAL".equals(policy.readMode) && Files.isRegularFile(localRoot().resolve(path))) return false;
        Integer ready = db.queryForObject("select count(*) from kcg_image_copy where store_id=? and path_hash=? and state='READY'",
                Integer.class, storeId(), DigestUtils.sha256Hex(path));
        return ready != null && ready > 0;
    }

    public String directUrl(String fileName) {
        String request = IMAGE_URL + fileName;
        return resolve(Collections.singletonList(request)).get(request);
    }

    public Map<String, String> resolve(List<String> requests) {
        if (requests.size() > 100) throw new DataException("每次最多解析 100 张图片");
        Map<String, String> urls = new LinkedHashMap<>();
        Settings policy = settings();
        if ("APP".equals(policy.delivery) || cos() == null) return urls;

        Map<String, String> pending = new LinkedHashMap<>();
        for (String request : requests) {
            if (request == null || !request.startsWith(IMAGE_URL)) continue;
            String path;
            try { path = relative(request.substring(IMAGE_URL.length())); }
            catch (DataException unsupported) { continue; }
            if (LEGACY_COS.matcher(path).matches()) {
                urls.put(request, signed(path, policy.delivery, policy.cdnOrigin));
            } else if (!"LOCAL".equals(policy.readMode) || !Files.isRegularFile(localRoot().resolve(path))) {
                pending.put(DigestUtils.sha256Hex(path), path);
            }
        }
        if (!pending.isEmpty()) {
            List<String> args = new ArrayList<>();
            args.add(storeId());
            args.addAll(pending.keySet());
            String slots = String.join(",", Collections.nCopies(pending.size(), "?"));
            List<String> ready = db.queryForList("select path_hash from kcg_image_copy where store_id=? and state='READY' and path_hash in (" + slots + ")",
                    String.class, args.toArray());
            for (String hash : ready) {
                String path = pending.get(hash);
                urls.put(IMAGE_URL + path.replace('/', ','), signed(path, policy.delivery, policy.cdnOrigin));
            }
        }
        return urls;
    }

    public void testCos() {
        requireCos();
        String name = UUID.randomUUID().toString();
        byte[] expected = name.getBytes(StandardCharsets.US_ASCII);
        FileInfo test = storage.of(expected).setPlatform(PLATFORM).setPath("connection-test/").setSaveFilename(name).upload();
        try {
            if (!Arrays.equals(expected, storage.download(test).bytes())) throw new DataException("COS 读写校验失败");
        } finally {
            storage.delete(test);
        }
    }

    public String previewCdn(String fileName, String origin) {
        requireCos();
        String path = relative(fileName);
        if (!storage.exists(cosFile(path))) throw new DataException("COS 中还没有这张图片");
        return signed(path, "CDN", normalizeOrigin(origin));
    }

    private String signed(String path, String delivery, String origin) {
        FileInfo info = cosFile(path);
        if ("COS".equals(delivery)) {
            return storage.generatePresignedUrl().setPlatform(PLATFORM).setPath(info.getPath()).setFilename(info.getFilename())
                    .setMethod("GET").setExpiration(new Date(System.currentTimeMillis() + 300000)).generatePresignedUrl().getUrl();
        }
        requireCdn(origin);
        String uri = "/" + UriUtils.encodePath(info.getBasePath() + info.getPath() + info.getFilename(), StandardCharsets.UTF_8);
        String fields = System.currentTimeMillis() / 1000 + "-0-0";
        return origin + uri + "?sign=" + fields + "-" + DigestUtils.md5Hex(uri + "-" + fields + "-" + signingKey);
    }
}
