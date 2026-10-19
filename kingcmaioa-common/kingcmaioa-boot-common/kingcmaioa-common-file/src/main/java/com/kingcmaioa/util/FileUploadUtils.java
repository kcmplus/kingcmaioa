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
import org.dromara.x.file.storage.core.get.GetFilePretreatment;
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
    
    private static final String PLATFORM_LOCAL = "local-plus-1";
    
    private static final FileStorageService FILE_STORAGE_SERVICE;
    
    private static final SpringFileStorageProperties FILE_STORAGE_PROPERTIES;
    
    private static final List<String> IMAGES_READER_SUFFIX;
    
    private static final List<String> IMAGES_WRITER_SUFFIX;
    
    static {
        FILE_STORAGE_SERVICE = SpringContext.getBean(FileStorageService.class);
        FILE_STORAGE_PROPERTIES = SpringContext.getBean(SpringFileStorageProperties.class);
        //获取支持读取的图片后缀
        IMAGES_READER_SUFFIX = Arrays.asList(ImageIO.getReaderFormatNames());
        //获取支持写入的图片后缀
        IMAGES_WRITER_SUFFIX = Arrays.asList(ImageIO.getWriterFormatNames());
        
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
        FileStorage fileStorage = FILE_STORAGE_SERVICE.getFileStorage();
        if (parameter.isOrgin()) {
            basePath = getLocalBasePath();
            platform = PLATFORM_LOCAL;
        } else {
            basePath = getBasePath(fileStorage);
            platform = getDefaultPlatform();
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
        GetFilePretreatment getFilePretreatment = FILE_STORAGE_SERVICE.getFile();
        getFilePretreatment.setPath(parameter.getRemotePath());
        getFilePretreatment.setFilename(parameter.getRemoteFileName());
        RemoteFileInfo remoteFileInfo = getFilePretreatment.getFile();
        return remoteFileInfo.toFileInfo();
    }
    
    /**
     * 上传文件，通过字节数组 减少使用， 无法上传大于2G的文件
     *
     * @param parameter 文件参数
     * @param bytes     内容
     */
    public static FileInfo uploadFile(FileParameter parameter, byte[] bytes) {
        process(parameter);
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
        process(parameter);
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
        process(parameter);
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
        process(parameter);
        UploadPretreatment uploadPretreatment = FILE_STORAGE_SERVICE.of(file);
        FileInfo fileInfo = uploadInner(parameter, uploadPretreatment);
        Assert.notNull(fileInfo, MsgCode.FA033.get());
        return fileInfo;
    }
    
    private static FileInfo uploadInner(FileParameter parameter, UploadPretreatment uploadPretreatment) {
        process(parameter);
        uploadPretreatment.setPath(parameter.getRemotePath())
                //设置上传文件名
                //.setSaveFilename(StringUtil.isNotEmpty(parameter.getRemoteFileName()), parameter.getRemoteFileName())
                .setOriginalFilename(StringUtil.isNotEmpty(parameter.getRemoteFileName()),
                        parameter.getRemoteFileName());
        if (parameter.isThumbnail()) {
            String ext = FileNameUtil.getSuffix(
                    StringUtil.isNotEmpty(parameter.getLocalFileName()) ? parameter.getLocalFileName()
                            : parameter.getRemoteFileName());
            if (IMAGES_READER_SUFFIX.contains(ext.toLowerCase())) {
                if (!IMAGES_WRITER_SUFFIX.contains(ext.toLowerCase())) {
                    if (log.isDebugEnabled()) {
                        log.debug("不支持当前配置的缩略图格式：{}", FILE_STORAGE_PROPERTIES.getThumbnailSuffix());
                    }
                } else {
                    try {
                        uploadPretreatment.thumbnail(120, 120);
                    } catch (Exception e) {
                        if (log.isDebugEnabled()) {
                            log.debug("生成缩略图失败: {}", e.getMessage());
                        }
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
        process(parameter);
        FileDetail fileDetail = getFileDetail(parameter);
        return FILE_STORAGE_SERVICE.delete(fileDetail.getUrl());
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
        if (!FILE_STORAGE_PROPERTIES.getDefaultPlatform().startsWith(GenerateConstant.LOCAL) || !Objects.equals(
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
