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
package com.kingcmaioa.base.model.form;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 流程表单对象
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司
 * @date 2024/6/30 18:06
 */
@Data
@Schema(description = "流程下拉对象")
public class FlowSelectVo {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "表单编码")
    private String enCode;
    
    @Schema(description = "表单名称")
    private String fullName;
    
    @Schema(description = "流程类型")
    private Integer flowType;
    
    @Schema(description = "表单类型")
    private Integer formType;
    
    @Schema(description = "表单分类")
    private String category;
    
    @Schema(description = "描述")
    private String description;
    
    @Schema(description = "排序码")
    private Long sortCode;
    
    @Schema(description = "是否引用")
    private Boolean isQuote;
}
