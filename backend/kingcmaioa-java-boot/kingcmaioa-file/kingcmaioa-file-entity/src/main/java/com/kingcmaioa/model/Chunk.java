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

@Data
public class Chunk implements Serializable {
    
    /**
     * 当前文件块，从1开始
     */
    @Schema(description = "当前文件块")
    private Integer chunkNumber;
    
    /**
     * 分块大小
     */
    @Schema(description = "分块大小")
    private Long chunkSize;
    
    /**
     * 当前分块大小
     */
    @Schema(description = "当前分块大小")
    private Long currentChunkSize;
    
    /**
     * 总大小
     */
    @Schema(description = "总大小")
    private Long totalSize;
    
    /**
     * 文件标识
     */
    @Schema(description = "文件标识")
    private String identifier;
    
    /**
     * 文件名
     */
    @Schema(description = "文件名")
    private String fileName;
    
    /**
     * 相对路径
     */
    @Schema(description = "相对路径")
    private String relativePath;
    
    /**
     * 总块数
     */
    @Schema(description = "总块数")
    private Integer totalChunks;
    
    /**
     * 文件类型
     */
    @Schema(description = "文件类型")
    private String type;
    
    private String extension;
    
    private String fileType;
}
