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
package com.kingcmaioa.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * @Description:
 * @date 2024/6/10 20:39
 */
@Data
public class MergeChunkDto implements Serializable {
    
    @Schema(description = "名称")
    private String fileName;
    
    @Schema(description = "分片")
    private String identifier;
    
    @Schema(description = "文件大小")
    private Long filesize;
    
    @Schema(description = "扩展")
    private String extension;
    
    @Schema(description = "文件类型")
    private String fileType;
    
    @Schema(description = "类型")
    private String type;
    
    @Schema(description = "父级id")
    private String parentId;
    
    /**
     * 文件上传路径类型
     */
    @Schema(description = "文件上传路径类型")
    private String pathType;
    
    @Schema(description = "文件上传路径规则")
    private String sortRule;
    
    @Schema(description = "时间存储格式")
    private String timeFormat;
    
    /**
     * 文件路径，子级文件用“/”隔开，如：文件1/文件1-1
     */
    @Schema(description = "文件路径")
    private String folder;
}
