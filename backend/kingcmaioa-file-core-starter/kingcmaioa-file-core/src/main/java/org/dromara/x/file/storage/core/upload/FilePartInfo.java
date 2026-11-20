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

import java.util.Date;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.dromara.x.file.storage.core.FileInfo;
import org.dromara.x.file.storage.core.hash.HashInfo;

/**
 * 文件分片信息
 */
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class FilePartInfo {
    /**
     * 分片id，仅在数据库相关操作时使用
     */
    private String id;
    /**
     * 存储平台
     */
    private String platform;
    /**
     * 上传ID
     */
    private String uploadId;
    /**
     * 分片 ETag（分片数据的MD5值）
     */
    private String eTag;
    /**
     * 分片号。每一个上传的分片都有一个分片号，一般情况下取值范围是1~10000
     */
    private Integer partNumber;
    /**
     * 分片大小，单位字节
     */
    private Long partSize;
    /**
     * 哈希信息类，用来存储各种哈希值
     */
    private HashInfo hashInfo;
    /**
     * 创建时间，仅在保存到数据库时使用
     */
    private Date createTime;
    /**
     * 分片最后修改时间，仅在获取分片信息时使用
     */
    private Date lastModified;

    public FilePartInfo(FileInfo fileInfo) {
        platform = fileInfo.getPlatform();
        uploadId = fileInfo.getUploadId();
    }
}
