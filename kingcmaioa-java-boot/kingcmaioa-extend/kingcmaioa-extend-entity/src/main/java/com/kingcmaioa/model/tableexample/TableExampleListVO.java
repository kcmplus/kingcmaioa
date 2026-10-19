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
package com.kingcmaioa.model.tableexample;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class TableExampleListVO {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "项目名称")
    private String projectName;
    
    @Schema(description = "项目编码")
    private String projectCode;
    
    @Schema(description = "项目类型")
    private String projectType;
    
    @Schema(description = "项目阶段")
    private String projectPhase;
    
    @Schema(description = "客户名称")
    private String customerName;
    
    @Schema(description = "负责人")
    private String principal;
    
    @Schema(description = "立顶人")
    private String jackStands;
    
    @Schema(description = "交付日期")
    private long interactionDate;
    
    @Schema(description = "费用金额", example = "1")
    private Long costAmount;
    
    @Schema(description = "已用金额", example = "1")
    private Long tunesAmount;
    
    @Schema(description = "预计收入", example = "1")
    private Long projectedIncome;
    
    @Schema(description = "登记人")
    private String registrant;
    
    @Schema(description = "登记人")
    private long registerDate;
    
    @Schema(description = "备注")
    private String description;
    
    @Schema(description = "批注")
    private String postilJson;
    
    @Schema(description = "标记")
    private String sign;
    
    private String postilCount;
}
