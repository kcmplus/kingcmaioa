package com.kingcmaioa;

import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.entity.FileParameter;
import com.kingcmaioa.util.FileUploadUtils;
import com.kingcmaioa.util.context.SpringContext;
import com.qcloud.cos.COSClient;
import com.qcloud.cos.model.COSObject;
import com.qcloud.cos.model.COSObjectInputStream;
import com.qcloud.cos.model.PutObjectRequest;
import org.apache.http.client.methods.HttpGet;
import org.dromara.x.file.storage.core.FileInfo;
import org.dromara.x.file.storage.core.FileStorageService;
import org.dromara.x.file.storage.core.FileStorageServiceBuilder;
import org.dromara.x.file.storage.core.platform.TencentCosFileStorageClientFactory;
import org.dromara.x.file.storage.spring.SpringFileStorageProperties;
import org.dromara.x.file.storage.spring.file.MultipartFileWrapperAdapter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.context.support.GenericApplicationContext;
import org.springframework.util.StreamUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.file.Path;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class CosImageStorageTest {
    @Test
    void readsOldAndNewImagesAcrossWriteSwitches(@TempDir Path directory) throws Exception {
        SpringFileStorageProperties properties = new SpringFileStorageProperties();
        SpringFileStorageProperties.SpringLocalPlusConfig local = new SpringFileStorageProperties.SpringLocalPlusConfig();
        local.setPlatform("local-plus-1");
        local.setBasePath(directory + "/");
        local.setEnableStorage(true);
        properties.setDefaultPlatform(local.getPlatform());
        properties.setLocalPlus(Collections.singletonList(local));

        SpringFileStorageProperties.SpringTencentCosConfig cos = new SpringFileStorageProperties.SpringTencentCosConfig();
        cos.setEnableStorage(true);
        cos.setPlatform("tencent-cos-1");
        cos.setBucketName("test-1250000000");
        cos.setBasePath("kcg/images/");
        properties.setTencentCos(Collections.singletonList(cos));
        COSClient client = mock(COSClient.class);
        Map<String, byte[]> objects = new HashMap<>();
        when(client.putObject(any(PutObjectRequest.class))).thenAnswer(call -> {
            PutObjectRequest req = call.getArgument(0);
            assertEquals(cos.getBucketName(), req.getBucketName());
            objects.put(req.getKey(), StreamUtils.copyToByteArray(req.getInputStream()));
            return null;
        });
        when(client.doesObjectExist(eq(cos.getBucketName()), anyString()))
                .thenAnswer(call -> objects.containsKey(call.getArgument(1)));
        when(client.getObject(eq(cos.getBucketName()), anyString())).thenAnswer(call -> {
            COSObject object = new COSObject();
            byte[] body = objects.get(call.getArgument(1));
            object.setObjectContent(new COSObjectInputStream(new ByteArrayInputStream(body), new HttpGet()));
            return object;
        });
        TencentCosFileStorageClientFactory factory = new TencentCosFileStorageClientFactory(cos);
        factory.setClient(client);
        FileStorageService storage = FileStorageServiceBuilder.create(properties.toFileStorageProperties())
                .setDefaultFileRecorder().setDefaultTikaFactory().setTikaContentTypeDetect().addByteFileWrapperAdapter()
                .addFileWrapperAdapter(new MultipartFileWrapperAdapter())
                .setClientFactoryList(Collections.singletonList(Collections.singletonList(factory))).build();
        try (GenericApplicationContext context = new GenericApplicationContext()) {
            context.getBeanFactory().registerSingleton("fileStorageService", storage);
            context.getBeanFactory().registerSingleton("storageProperties", properties);
            context.getBeanFactory().registerSingleton("config", new ConfigValueUtil());
            context.refresh();
            SpringContext.setApplicationContext(context);
            ByteArrayOutputStream png = new ByteArrayOutputStream();
            ImageIO.write(new BufferedImage(480, 240, BufferedImage.TYPE_INT_RGB), "png", png);
            byte[] bytes = png.toByteArray();
            FileInfo old = FileUploadUtils.uploadFile(new FileParameter("annexpic", "old.png"), bytes);
            properties.setCosImageUploads(true);
            assertArrayEquals(bytes, FileUploadUtils.downloadFile(new FileParameter("annexpic", old.getFilename())));
            assertEquals(local.getPlatform(), FileUploadUtils.uploadFile(new FileParameter("annex", "file.png"), bytes).getPlatform());
            MultipartFile formFile = mock(MultipartFile.class);
            when(formFile.getOriginalFilename()).thenReturn("photo.png");
            when(formFile.getContentType()).thenReturn("image/png");
            when(formFile.getSize()).thenReturn((long) bytes.length);
            when(formFile.getInputStream()).thenAnswer(call -> new ByteArrayInputStream(bytes));
            FileInfo image = FileUploadUtils.uploadFile(
                    new FileParameter("annexpic", "store,photo.png").setThumbnail(true), formFile);
            String keyPrefix = "kcg/images/WebAnnexFile/store/";
            assertArrayEquals(bytes, objects.get(keyPrefix + image.getFilename()));
            assertNotNull(image.getThFilename());
            assertEquals(2, objects.size());

            properties.setCosImageUploads(false);
            assertEquals(local.getPlatform(), FileUploadUtils.uploadFile(new FileParameter("annexpic", "next.png"), bytes).getPlatform());
            assertArrayEquals(bytes, FileUploadUtils.downloadFile(new FileParameter("annexpic", "store," + image.getFilename())));
            assertTrue(FileUploadUtils.exists(new FileParameter("annexpic", "store," + image.getFilename())));
            byte[] thumbnail = FileUploadUtils.downloadFile(new FileParameter("annex", "store," + image.getThFilename()));
            BufferedImage preview = ImageIO.read(new ByteArrayInputStream(thumbnail));
            assertEquals(240, preview.getWidth());
            assertEquals(120, preview.getHeight());
        } finally {
            SpringContext.setApplicationContext(null);
            storage.destroy();
        }
    }
}
