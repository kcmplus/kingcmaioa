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
package org.dromara.x.file.storage.core.get;

import java.util.List;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * 文件信息列举结果
 */
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class ListFilesResult {
    /**
     * 目录列表
     */
    private List<RemoteDirInfo> dirList;
    /**
     * 文件列表
     */
    private List<RemoteFileInfo> fileList;
    /**
     * 存储平台名称
     */
    private String platform;
    /**
     * 基础存储路径
     */
    private String basePath;
    /**
     * 路径，需要与上传时传入的路径保持一致
     */
    private String path = "";
    /**
     * 文件名前缀
     */
    private String filenamePrefix = "";
    /**
     * 本次列举的最大文件数量
     */
    private Integer maxFiles;
    /**
     * 列表是否被截断，就是当前目录下还有其它文件超出最大文件数量未被列举
     */
    private Boolean isTruncated;
    /**
     * 本次列举的起始位置
     */
    private String marker;
    /**
     * 下次列举的起始位置
     */
    private String nextMarker;
}
