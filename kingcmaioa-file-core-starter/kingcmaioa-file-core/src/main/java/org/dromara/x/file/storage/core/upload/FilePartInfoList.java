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
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.dromara.x.file.storage.core.FileInfo;

/**
 * 文件分片信息列出结果
 */
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class FilePartInfoList {
    /**
     * 文件信息
     */
    private FileInfo fileInfo;
    /**
     * 分片列表
     */
    private List<FilePartInfo> list;
    /**
     * 本次列出的最大分片数量
     */
    private Integer maxParts;
    /**
     * 列表是否被截断，就是当前 uploadId下还有其它分片超出最大分片数量未被列出
     */
    private Boolean isTruncated;
    /**
     * 本次列举的起始位置
     */
    private Integer partNumberMarker;
    /**
     * 下次列举的起始位置
     */
    private Integer nextPartNumberMarker;
}
