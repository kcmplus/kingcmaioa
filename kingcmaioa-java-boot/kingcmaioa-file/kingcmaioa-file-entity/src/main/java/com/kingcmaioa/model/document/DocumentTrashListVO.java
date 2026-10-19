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
package com.kingcmaioa.model.document;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class DocumentTrashListVO {
    
    @Schema(description = "主键id")
    private String id;
    
    @Schema(description = "文件名称")
    private String fullName;
    
    @Schema(description = "文件id")
    private String documentId;
    
    @Schema(description = "删除日期")
    private String deleteTime;
    
    @Schema(description = "大小")
    private String fileSize;
    
    @Schema(description = "类型：0-文件夹，1-文件")
    private Integer type;
    
    @Schema(description = "后缀名")
    private String fileExtension;
    
    @Schema(description = "文件路径")
    private String uploaderUrl;
    
    @Schema(description = "排序码")
    private Long sortCode;
}
