/**
 *  Kingcmaioa License Agreement
 * Copyright (c) 2018-2099, http://www.kcm123.com. All rights reserved.
 * <p>
 * Use of this software is governed by the Kingcmaioa License Agreement
 * obtained after purchasing a license from Kingcmaioa.
 * <p>
 * 1. This software is for development use only under a valid license
 * from Kingcmaioa.
 * <p>
 * 2. Redistribution of this software's source code to any third party
 * without a commercial license is strictly prohibited.
 * <p>
 * 3. Licensees may copyright their own code but cannot use segments
 * from this software for such purposes. Copyright of this software
 * remains with Kingcmaioa.
 * <p>
 * Using this software signifies agreement to this License, and the software
 * must not be used for illegal purposes.
 * <p>
 * THIS KingcmaioaSofttware IS PROVIDED "AS IS", WITHOUT WARRANTY. The author is
 * not liable for any claims arising from Kingcmaioa or illegal development.
 * <p>
 * Author: 高玥贸易有限公司
 */
package com.kingcmaioa.util;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.io.file.FileNameUtil;
import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.IdUtil;
import com.kingcmaioa.constant.FileTypeConstant;
import com.kingcmaioa.constant.GenerateConstant;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.FileDetail;
import com.kingcmaioa.entity.FileParameter;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.FileListVO;
import com.kingcmaioa.util.context.SpringContext;
import lombok.extern.slf4j.Slf4j;
import org.dromara.x.file.storage.core.FileInfo;
import org.dromara.x.file.storage.core.FileStorageProperties;
import org.dromara.x.file.storage.core.FileStorageService;
import org.dromara.x.file.storage.core.get.ListFilesPretreatment;
import org.dromara.x.file.storage.core.get.ListFilesResult;
import org.dromara.x.file.storage.core.get.RemoteDirInfo;
import org.dromara.x.file.storage.core.get.RemoteFileInfo;
import org.dromara.x.file.storage.core.platform.FileStorage;
import org.dromara.x.file.storage.core.upload.UploadPretreatment;
import org.dromara.x.file.storage.core.util.Tools;
import org.dromara.x.file.storage.spring.SpringFileStorageProperties;
import org.springframework.util.Assert;
import org.springframework.util.ReflectionUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

@Slf4j
public class FileUploadUtils {
    
    private static final String COS_PLATFORM = "tencent-cos-1";
    // 业务记录只保存文件名。原图和缩略图共用此前缀，停写 COS 后仍可定位。
    private static final String COS_IMAGE_PREFIX = "cos-img-";

    private static final String PLATFORM_LOCAL = "local-plus-1";
    
    private static final FileStorageService FILE_STORAGE_SERVICE;
    
    private static final SpringFileStorageProperties FILE_STORAGE_PROPERTIES;
    
    private static final ImageStoragePolicy IMAGE_POLICY;

    private static final List<String> IMAGES_READER_SUFFIX;
    
    static {
        FILE_STORAGE_SERVICE = SpringContext.getBean(FileStorageService.class);
        FILE_STORAGE_PROPERTIES = SpringContext.getBean(SpringFileStorageProperties.class);
        IMAGE_POLICY = SpringContext.getBean(ImageStoragePolicy.class, false);
        //获取支持读取的图片后缀
        IMAGES_READER_SUFFIX = Arrays.asList(ImageIO.getReaderFormatNames());
    }
    
    private FileUploadUtils() {
    }
    
    public static FileStorageProperties.LocalPlusConfig getLocalStorageConfig() {
        List<? extends FileStorageProperties.LocalPlusConfig> localPlus = FILE_STORAGE_PROPERTIES.getLocalPlus();
        Assert.noNullElements(localPlus, "未配置本地存储");
        return localPlus.get(0);
    }
    
    /**
     * 获取文件信息
     *
     * @return
     */
    public static FileDetail getFileDetail(FileParameter parameter) {
        FileDetail fileDetail = new FileDetail();
        fileDetail.setPath(parameter.getRemotePath());
        fileDetail.setFilename(parameter.getRemoteFileName());
        String basePath;
        String platform;
        if (parameter.isOrgin()) {
            basePath = getLocalBasePath();
            platform = PLATFORM_LOCAL;
        } else {
            String annexPath = FilePathUtil.getFilePath(FileTypeConstant.ANNEXPIC);
            boolean cosImage = false;
            if (fileDetail.getFilename() != null && fileDetail.getPath() != null && fileDetail.getPath().startsWith(annexPath)) {
                String relative = fileDetail.getPath().substring(annexPath.length()) + fileDetail.getFilename();
                cosImage = fileDetail.getFilename().startsWith(COS_IMAGE_PREFIX)
                        || (IMAGE_POLICY != null && IMAGE_POLICY.readImageFromCos(relative));
            }
            platform = cosImage ? COS_PLATFORM : getDefaultPlatform();
            basePath = getBasePath(FILE_STORAGE_SERVICE.getFileStorageVerify(platform));
        }
        fileDetail.setBasePath(basePath);
        fileDetail.setPlatform(platform);
        return fileDetail;
    }
    
    /**
     * 返回本地地址且固定为local-plus-1
     *
     * @return
     */
    public static String getLocalBasePath() {
        FileStorageProperties.LocalPlusConfig localStorageConfig = getLocalStorageConfig();
        return Tools.getNotNull(localStorageConfig.getStoragePath(), CharSequenceUtil.EMPTY) + Tools.getNotNull(
                localStorageConfig.getBasePath(), CharSequenceUtil.EMPTY);
    }
    
    /**
     * 获取指定存储平台基础路径
     *
     * @return
     */
    public static String getBasePath(FileStorage fileStorage) {
        try {
            if (fileStorage != null) {
                Field field = ReflectionUtils.findField(fileStorage.getClass(), "basePath");
                if (field != null) {
                    ReflectionUtils.makeAccessible(field);
                    String basePath = (String) ReflectionUtils.getField(field, fileStorage);
                    if (StringUtil.isNotEmpty(basePath)) {
                        return basePath;
                    }
                }
            }
        } catch (Exception e) {
            e.getStackTrace();
        }
        return "";
    }
    
    /**
     * 获取当前存储平台基础路径
     *
     * @return
     */
    public static String getBasePath() {
        return getBasePath(FILE_STORAGE_SERVICE.getFileStorage());
    }
    
    /**
     * 获取文件信息
     *
     * @return
     */
    public static FileInfo getFileInfo(FileParameter parameter) {
        FileDetail fileDetail = getFileDetail(parameter);
        return BeanUtil.copyProperties(fileDetail, FileInfo.class, "attr");
    }
    
    public static FileInfo getRemoteFileInfo(FileParameter parameter) {
        process(parameter);
        RemoteFileInfo remoteFileInfo = FILE_STORAGE_SERVICE.getFile(getFileInfo(parameter));
        return remoteFileInfo.toFileInfo();
    }
    
    /**
     * 上传文件，通过字节数组 减少使用， 无法上传大于2G的文件
     *
     * @param parameter 文件参数
     * @param bytes     内容
     */
    public static FileInfo uploadFile(FileParameter parameter, byte[] bytes) {
        UploadPretreatment uploadPretreatment = FILE_STORAGE_SERVICE.of(bytes);
        FileInfo fileInfo = uploadInner(parameter, uploadPretreatment);
        Assert.notNull(fileInfo, MsgCode.FA033.get());
        return fileInfo;
    }
    
    /**
     * 上传文件，MultipartFile
     *
     * @param parameter     文件参数
     * @param multipartFile 文件
     */
    public static FileInfo uploadFile(FileParameter parameter, MultipartFile multipartFile) {
        UploadPretreatment uploadPretreatment = FILE_STORAGE_SERVICE.of(multipartFile);
        FileInfo fileInfo = uploadInner(parameter, uploadPretreatment);
        Assert.notNull(fileInfo, MsgCode.FA033.get());
        return fileInfo;
    }
    
    /**
     * 上传文件，MultipartFile
     *
     * @param parameter   文件参数
     * @param inputStream 文件
     */
    public static FileInfo uploadFile(FileParameter parameter, InputStream inputStream) {
        UploadPretreatment uploadPretreatment = FILE_STORAGE_SERVICE.of(inputStream);
        FileInfo fileInfo = uploadInner(parameter, uploadPretreatment);
        Assert.notNull(fileInfo, MsgCode.FA033.get());
        return fileInfo;
    }
    
    /**
     * 上传文件，MultipartFile
     *
     * @param parameter 文件参数
     * @param file      文件
     */
    public static FileInfo uploadFile(FileParameter parameter, File file) {
        UploadPretreatment uploadPretreatment = FILE_STORAGE_SERVICE.of(file);
        FileInfo fileInfo = uploadInner(parameter, uploadPretreatment);
        Assert.notNull(fileInfo, MsgCode.FA033.get());
        return fileInfo;
    }
    
    private static FileInfo uploadInner(FileParameter parameter, UploadPretreatment uploadPretreatment) {
        boolean cosImage = FileTypeConstant.ANNEXPIC.equalsIgnoreCase(parameter.getRemotePath()) && !parameter.isOrgin()
                && (IMAGE_POLICY == null ? FILE_STORAGE_PROPERTIES.isCosImageUploads() : IMAGE_POLICY.writeImagesToCos());
        process(parameter);
        uploadPretreatment.setPath(parameter.getRemotePath())
                .setOriginalFilename(StringUtil.isNotEmpty(parameter.getRemoteFileName()),
                        parameter.getRemoteFileName());
        if (cosImage) {
            String ext = FileNameUtil.getSuffix(uploadPretreatment.getFileWrapper().getName());
            String filename = COS_IMAGE_PREFIX + IdUtil.objectId() + (StringUtil.isNotEmpty(ext) ? "." + ext : "");
            uploadPretreatment.setPlatform(COS_PLATFORM).setSaveFilename(filename);
        }
        if (parameter.isThumbnail()) {
            String ext = FileNameUtil.getSuffix(
                    StringUtil.isNotEmpty(parameter.getLocalFileName()) ? parameter.getLocalFileName()
                            : parameter.getRemoteFileName());
            // 缩略图统一输出为 thumbnail-suffix（如 .thumb.jpg），只要原图可读就尝试生成，
            // 避免因原图格式不可写而直接回退原图（列表会拉到数 MB 原图导致出口带宽打满）
            if (CharSequenceUtil.isNotBlank(ext) && IMAGES_READER_SUFFIX.contains(ext.toLowerCase())) {
                try {
                    uploadPretreatment.thumbnail(240, 240);
                } catch (Exception e) {
                    if (log.isDebugEnabled()) {
                        log.debug("生成缩略图失败: {}", e.getMessage());
                    }
                }
            }
        }
        return uploadPretreatment.upload();
    }
    
    /**
     * 获取文件列表
     */
    public static List<FileListVO> getFileList(FileParameter parameter) {
        FileStorage fileStorage = FILE_STORAGE_SERVICE.getFileStorage();
        if (Boolean.FALSE.equals(fileStorage.isSupportListFiles().getIsSupport())) {
            throw new DataException(MsgCode.FA056.get());
        }
        process(parameter);
        List<FileListVO> listVOS = new ArrayList<>();
        getFileListInner(parameter, fileStorage, listVOS);
        return listVOS;
    }
    
    private static void getFileListInner(FileParameter parameter, FileStorage fileStorage,
            List<FileListVO> resultFiles) {
        process(parameter);
        ListFilesPretreatment listFilesPretreatment = new ListFilesPretreatment();
        listFilesPretreatment.setPath(parameter.getRemotePath());
        listFilesPretreatment.setMaxFiles(fileStorage.isSupportListFiles().getSupportMaxFiles());
        ListFilesResult listFilesResult = fileStorage.listFiles(listFilesPretreatment);
        List<RemoteFileInfo> fileList = listFilesResult.getFileList();
        for (int i = 0; i < fileList.size(); i++) {
            RemoteFileInfo remoteFileInfo = fileList.get(i);
            FileListVO fileListVO = new FileListVO();
            fileListVO.setFileId(i + "");
            fileListVO.setFileName(remoteFileInfo.getFilename());
            fileListVO.setFilePath(remoteFileInfo.getPath());
            fileListVO.setFileType(remoteFileInfo.getExt());
            fileListVO.setFileSize(String.valueOf(remoteFileInfo.getSize()));
            fileListVO.setFileTime(DateUtil.dateFormat(remoteFileInfo.getLastModified()));
            resultFiles.add(fileListVO);
        }
        if (parameter.isRecursive()) {
            List<RemoteDirInfo> dirList = listFilesResult.getDirList();
            for (RemoteDirInfo remoteDirInfo : dirList) {
                parameter.setRemotePath(remoteDirInfo.getPath() + remoteDirInfo.getName() + "/");
                getFileListInner(parameter, fileStorage, resultFiles);
            }
        }
    }
    
    /**
     * 删除文件
     */
    public static boolean removeFile(FileParameter parameter) {
        return deleteFileByPathAndFileName(parameter);
    }
    
    /**
     * 下载文件
     */
    public static File downloadFileToLocal(FileParameter parameter) {
        process(parameter);
        if (StringUtil.isEmpty(parameter.getLocalFileName())) {
            parameter.setLocalFileName(parameter.getRemoteFileName());
        }
        if (StringUtil.isEmpty(parameter.getLocaFilelPath())) {
            parameter.setLocaFilelPath(parameter.getRemotePath());
        }
        FileStorageProperties.LocalPlusConfig localStorageConfig = getLocalStorageConfig();
        String localPath =
                Tools.getNotNull(localStorageConfig.getStoragePath(), CharSequenceUtil.EMPTY) + Tools.getNotNull(
                        localStorageConfig.getBasePath(), CharSequenceUtil.EMPTY) + Tools.getNotNull(
                        parameter.getLocaFilelPath(), CharSequenceUtil.EMPTY);
        FileInfo fileInfo = getFileInfo(parameter);
        File localFile = new File(localPath, parameter.getLocalFileName());
        if (!fileInfo.getPlatform().startsWith(GenerateConstant.LOCAL) || !Objects.equals(
                parameter.getRemotePath(), parameter.getLocaFilelPath()) || !Objects.equals(
                parameter.getRemoteFileName(), parameter.getLocalFileName())) {
            FILE_STORAGE_SERVICE.download(fileInfo).file(localFile);
        }
        return localFile;
    }
    
    /**
     * 下载文件得到字节数组
     */
    public static byte[] downloadFile(FileParameter parameter) {
        process(parameter);
        FileInfo fileInfo = getFileInfo(parameter);
        return FILE_STORAGE_SERVICE.download(fileInfo).bytes();
    }
    
    /**
     * 下载文件到文件
     */
    public static void downloadFile(FileParameter parameter, File targetFile) {
        process(parameter);
        FileInfo fileInfo = getFileInfo(parameter);
        FILE_STORAGE_SERVICE.download(fileInfo).file(targetFile);
    }
    
    /**
     * 下载文件到输出流
     */
    public static void downloadFile(FileParameter parameter, OutputStream outputStream) {
        process(parameter);
        FileInfo fileInfo = getFileInfo(parameter);
        FILE_STORAGE_SERVICE.download(fileInfo).outputStream(outputStream);
    }
    
    /**
     * 下载文件到输入流, 自定义处理
     */
    public static void downloadFile(FileParameter parameter, Consumer<InputStream> fileConsumer) {
        process(parameter);
        FileInfo fileInfo = getFileInfo(parameter);
        FILE_STORAGE_SERVICE.download(fileInfo).inputStream(fileConsumer);
    }
    
    /**
     * 默认存储平台
     *
     */
    public static String getDefaultPlatform() {
        return FILE_STORAGE_PROPERTIES.getDefaultPlatform();
    }
    
    /**
     * 判断文件是否存在
     *
     * @return
     */
    public static boolean exists(FileParameter parameter) {
        process(parameter);
        FileInfo fileInfo = getFileInfo(parameter);
        return FILE_STORAGE_SERVICE.exists(fileInfo);
    }
    
    public static void process(FileParameter parameter) {
        String typePath = FilePathUtil.getFilePath(parameter.getRemotePath());
        String fileName = parameter.getRemoteFileName();
        if (StringUtil.isNotEmpty(fileName)) {
            if (fileName.contains(",")) {
                typePath += fileName.substring(0, fileName.lastIndexOf(",") + 1).replace(",", "/");
                fileName = fileName.substring(fileName.lastIndexOf(",") + 1);
            }
            if (fileName.startsWith("/")) {
                fileName = fileName.substring(1);
            }
        }
        typePath = XSSEscape.escapePath(typePath);
        fileName = XSSEscape.escapePath(fileName);
        if (!typePath.endsWith("/")) {
            typePath += "/";
        }
        parameter.setRemotePath(typePath);
        parameter.setRemoteFileName(fileName);
    }
    
    /**
     * 根据路径和文件名删除文件
     *
     * @return
     */
    public static boolean deleteFileByPathAndFileName(FileParameter parameter) {
        process(parameter);
        FileInfo fileInfo = getFileInfo(parameter);
        return FILE_STORAGE_SERVICE.delete(fileInfo);
    }
    
}
