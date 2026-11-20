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
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Schema(description = "流程表单草稿模型")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DraftJsonModel {
    
    @Builder.Default
    @Schema(description = "是否必填")
    private Boolean required = false;
    
    @Schema(description = "字段id")
    private String fieldId;
    
    @Schema(description = "字段名称")
    private String fieldName;
    
    @Schema(description = "kingcmaioakey")
    private String kingcmaioaKey;
    
    @Builder.Default
    @Schema(description = "是否多选")
    private boolean multiple = false;
    
    @Schema(description = "表名")
    private String tableName;
}
