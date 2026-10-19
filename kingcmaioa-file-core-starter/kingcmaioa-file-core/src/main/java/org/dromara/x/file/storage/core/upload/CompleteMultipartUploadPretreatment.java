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
package org.dromara.x.file.storage.core.upload;

import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.dromara.x.file.storage.core.FileInfo;
import org.dromara.x.file.storage.core.FileStorageService;
import org.dromara.x.file.storage.core.ProgressListener;
import org.dromara.x.file.storage.core.ProgressListenerSetter;

/**
 * 手动分片上传-完成预处理器
 */
@Getter
@Setter
@Accessors(chain = true)
public class CompleteMultipartUploadPretreatment
        implements ProgressListenerSetter<CompleteMultipartUploadPretreatment> {
    /**
     * 文件存储服务类
     */
    private FileStorageService fileStorageService;
    /**
     * 文件信息
     */
    private FileInfo fileInfo;
    /**
     * 文件分片信息，不传则自动使用全部已上传的分片
     */
    private List<FilePartInfo> partInfoList;
    /**
     * 完成进度监听
     */
    private ProgressListener progressListener;

    /**
     * 如果条件为 true 则：设置文件存储服务类
     * @param flag 条件
     * @param fileStorageService 文件存储服务类
     * @return 手动分片上传-完成预处理器
     */
    public CompleteMultipartUploadPretreatment setFileStorageService(
            boolean flag, FileStorageService fileStorageService) {
        if (flag) setFileStorageService(fileStorageService);
        return this;
    }

    /**
     * 如果条件为 true 则：设置文件信息
     * @param flag 条件
     * @param fileInfo 文件信息
     * @return 手动分片上传-完成预处理器
     */
    public CompleteMultipartUploadPretreatment setFileInfo(boolean flag, FileInfo fileInfo) {
        if (flag) setFileInfo(fileInfo);
        return this;
    }

    /**
     * 如果条件为 true 则：设置文件分片信息，不传则自动使用全部已上传的分片
     * @param flag 条件
     * @param partInfoList 文件分片信息，不传则自动使用全部已上传的分片
     * @return 手动分片上传-完成预处理器
     */
    public CompleteMultipartUploadPretreatment setFileInfo(boolean flag, List<FilePartInfo> partInfoList) {
        if (flag) setPartInfoList(partInfoList);
        return this;
    }

    /**
     * 执行完成
     */
    public FileInfo complete() {
        return new CompleteMultipartUploadActuator(this).execute();
    }
}
