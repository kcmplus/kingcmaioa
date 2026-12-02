package com.kingcmaioa.service.images;

import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.exception.DataException;
import org.apache.commons.codec.digest.DigestUtils;
import org.dromara.x.file.storage.core.FileStorageService;
import org.dromara.x.file.storage.core.FileStorageServiceBuilder;
import org.dromara.x.file.storage.spring.SpringFileStorageProperties;
import org.h2.jdbcx.JdbcDataSource;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import com.kingcmaioa.config.SupplyDatabaseMigrations;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.env.MapPropertySource;
import org.springframework.jdbc.core.JdbcTemplate;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ImageMigrationTest {
    private static final String PREFIX = ImageStorageService.IMAGE_URL;

    @Test
    void mixedReadsAcrossPauseRetryAndDomainChanges(@TempDir Path directory) throws Exception {
        JdbcDataSource ds = new JdbcDataSource();
        ds.setURL("jdbc:h2:mem:" + UUID.randomUUID() + ";MODE=MySQL;DB_CLOSE_DELAY=-1;DATABASE_TO_LOWER=TRUE");
        JdbcTemplate db = new JdbcTemplate(ds);
        SpringFileStorageProperties props = new SpringFileStorageProperties();
        SpringFileStorageProperties.SpringLocalPlusConfig local = new SpringFileStorageProperties.SpringLocalPlusConfig();
        local.setBasePath("");
        local.setStoragePath(directory + "/");
        local.setPlatform("local-plus-1");
        local.setEnableStorage(true);
        SpringFileStorageProperties.SpringLocalPlusConfig remote = new SpringFileStorageProperties.SpringLocalPlusConfig();
        remote.setBasePath("kcg/images/");
        remote.setStoragePath(directory + "/objects/");
        remote.setPlatform(ImageStorageService.PLATFORM);
        remote.setEnableStorage(true);
        props.setLocalPlus(Arrays.asList(local, remote));
        FileStorageService storage = FileStorageServiceBuilder.create(props.toFileStorageProperties())
                .setDefaultFileRecorder().setDefaultTikaFactory().setTikaContentTypeDetect().addByteFileWrapperAdapter().addLocalFileWrapperAdapter().build();
        SpringFileStorageProperties.SpringTencentCosConfig cos = new SpringFileStorageProperties.SpringTencentCosConfig();
        cos.setPlatform(remote.getPlatform());
        cos.setEnableStorage(true);
        cos.setBasePath(remote.getBasePath());
        cos.setBucketName("test-bucket");
        cos.setRegion("test-region");
        props.setTencentCos(Collections.singletonList(cos));

        ImageStorageService images = new ImageStorageService(db, props, storage, new ConfigValueUtil());
        ImageMigration job = new ImageMigration(db, images, storage, props);
        try {
            assertFalse(images.installed());
            startSupplyContext(ds);
            images = new ImageStorageService(db, props, storage, new ConfigValueUtil());
            java.lang.reflect.Field secret = ImageStorageService.class.getDeclaredField("signingKey");
            secret.setAccessible(true);
            secret.set(images, "test-key");
            job.destroy();
            job = new ImageMigration(db, images, storage, props);
            assertTrue(images.installed());
            db.execute("create table ext_document (f_id varchar(50), f_file_path varchar(2000), f_upload_url varchar(2000), f_tenant_id varchar(50), f_delete_mark int)");
            Path originals = images.localRoot().resolve("photos");
            Files.createDirectories(originals);
            byte[] content = {11, 23, 37};
            for (String name : Arrays.asList("old.jpg", "old.jpg.thumb.jpg", "conflict.jpg", "ordinary.jpg")) {
                Files.write(originals.resolve(name), content);
            }
            for (String name : Arrays.asList("photos,old.jpg", "photos,missing.jpg", "photos,conflict.jpg", "..,escape.jpg", "photos,ordinary.jpg")) {
                String prefix = name.endsWith("ordinary.jpg") ? "/api/file/Image/annex/" : PREFIX;
                db.update("insert into ext_document values(?,?,?,'0',null)", name, name, prefix + name);
            }
            Path cloud = directory.resolve("objects/kcg/images/WebAnnexFile/photos");
            Files.createDirectories(cloud);
            Files.write(cloud.resolve("conflict.jpg"), new byte[]{4, 5, 6});

            ImageStorageService.Settings policy = new ImageStorageService.Settings();
            policy.setWriteMode("COS");
            policy.setReadMode("COS");
            policy.setDelivery("CDN");
            policy.setCdnOrigin("https://cdn.example.com/");
            images.save(policy);
            assertTrue(images.writeImagesToCos());
            images.testCos();
            job.command("scan");
            while (job.step()) { }
            assertEquals("SCANNED", job.progress().get("phase"));
            job.command("start");
            assertNull(images.directUrl("photos,old.jpg"));
            job.command("pause");
            assertFalse(job.step());
            job.destroy();
            job = new ImageMigration(db, images, storage, props);
            job.command("start");
            while (job.step()) { }
            startSupplyContext(ds);
            assertEquals("COS", db.queryForObject("select write_mode from kcg_image_settings where id=1", String.class));
            assertEquals("DONE", job.progress().get("phase"));
            assertEquals(2, count(db, "READY"));
            assertEquals(1, count(db, "FAILED"));
            assertEquals(1, count(db, "MISSING"));
            assertEquals(1, count(db, "INVALID"));
            assertArrayEquals(content, Files.readAllBytes(cloud.resolve("old.jpg")));
            assertArrayEquals(content, Files.readAllBytes(originals.resolve("old.jpg")));
            assertFalse(Files.exists(cloud.resolve("ordinary.jpg")));
            assertNull(images.directUrl("photos,conflict.jpg"));

            Map<String, String> urls = images.resolve(Arrays.asList(PREFIX + "photos,old.jpg", PREFIX + "photos,missing.jpg", PREFIX + "..,escape.jpg"));
            assertEquals(1, urls.size());
            String signed = urls.get(PREFIX + "photos,old.jpg");
            String uri = "/kcg/images/WebAnnexFile/photos/old.jpg";
            String fields = signed.substring(signed.indexOf("?sign=") + 6, signed.lastIndexOf('-'));
            assertEquals("https://cdn.example.com" + uri + "?sign=" + fields + "-" + DigestUtils.md5Hex(uri + "-" + fields + "-test-key"), signed);
            assertNotNull(images.directUrl("photos,old.jpg.thumb.jpg"));
            Files.write(originals.resolve("missing.jpg"), content);
            job.command("retry");
            while (job.step()) { }
            assertEquals(3, count(db, "READY"));
            assertEquals(1, count(db, "INVALID"));
            job.command("scan");
            while (job.step()) { }
            assertEquals(3, count(db, "READY"));

            policy.setCdnOrigin("https://other.example.com");
            images.save(policy);
            assertTrue(images.directUrl("photos,old.jpg").startsWith(policy.getCdnOrigin()));
            assertEquals("https://cdn.example.com", images.describe().get("previousOrigin"));
            policy.setReadMode("LOCAL");
            policy.setWriteMode("LOCAL");
            images.save(policy);
            assertFalse(images.writeImagesToCos());
            assertNull(images.directUrl("photos,old.jpg"));
            Files.delete(originals.resolve("old.jpg"));
            assertNotNull(images.directUrl("photos,old.jpg"));
            assertThrows(DataException.class, () -> ImageStorageService.normalizeOrigin("http://invalid.example"));
        } finally {
            job.destroy();
            storage.destroy();
        }
    }

    private void startSupplyContext(JdbcDataSource ds) {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext()) {
            context.getEnvironment().getPropertySources().addFirst(new MapPropertySource("supply",
                    Collections.singletonMap("supply.database.migrate-on-startup", true)));
            context.getBeanFactory().registerSingleton("dataSource", ds);
            context.register(SupplyDatabaseMigrations.class);
            context.refresh();
        }
    }

    private int count(JdbcTemplate db, String state) {
        return db.queryForObject("select count(*) from kcg_image_copy where state=?", Integer.class, state);
    }
}
