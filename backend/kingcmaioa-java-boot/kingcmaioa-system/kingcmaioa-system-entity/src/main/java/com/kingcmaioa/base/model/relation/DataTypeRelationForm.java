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
package com.kingcmaioa.base.model.relation;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serializable;

/**
 * 数据库字段类型映射Form
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.1.0
 * @copyright 高玥贸易有限公司
 * @date 2026-03-18
 */
@Data
@Schema(description = "数据库字段类型映射表单")
public class DataTypeRelationForm implements Serializable {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "数据库类型id")
    private String baseId;
    
    @NotBlank(message = "数据库数据类型不能为空")
    @Schema(description = "数据库数据类型")
    private String enCode;
    
    @NotBlank(message = "基准数据类型不能为空")
    @Schema(description = "基准数据类型id")
    private String typeId;
    
    @Schema(description = "长度默认值")
    private Long lengthDefault;
    
    @Schema(description = "长度最大值")
    private Long lengthMax;
    
    @Schema(description = "长度最小值")
    private Long lengthMin;
    
    @Schema(description = "精度默认值")
    private Long precisionDefault;
    
    @Schema(description = "精度最大值")
    private Long precisionMax;
    
    @Schema(description = "精度最小值")
    private Long precisionMin;
}
