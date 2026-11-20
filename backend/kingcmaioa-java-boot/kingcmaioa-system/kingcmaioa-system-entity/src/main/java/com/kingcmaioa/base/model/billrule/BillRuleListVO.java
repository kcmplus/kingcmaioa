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
package com.kingcmaioa.base.model.billrule;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class BillRuleListVO {
    
    @Schema(description = "id")
    private String id;
    
    @Schema(description = "业务名称")
    private String fullName;
    
    @Schema(description = "业务编码")
    private Integer digit;
    
    @Schema(description = "流水位数")
    private String enCode;
    
    @Schema(description = "流水起始")
    private String startNumber;
    
    @Schema(description = "当前流水号")
    private String outputNumber;
    
    @Schema(description = "状态(0-禁用，1-启用)")
    private Integer enabledMark;
    
    @Schema(description = "排序码")
    private long sortCode;
    
    @Schema(description = "创建时间")
    private Long creatorTime;
    
    @Schema(description = "创建用户")
    private String creatorUser;
    
    @Schema(description = "修改时间")
    private Long lastModifyTime;
    
    @Schema(description = "业务分类")
    private String category;
}
