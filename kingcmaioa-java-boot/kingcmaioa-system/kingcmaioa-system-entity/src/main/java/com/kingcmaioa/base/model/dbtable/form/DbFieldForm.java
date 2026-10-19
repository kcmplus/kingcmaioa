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
package com.kingcmaioa.base.model.dbtable.form;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 表字段表单信息
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/12 15:31
 */
@Data
public class DbFieldForm {
    
    @NotBlank(message = "必填")
    @Schema(description = "字段名")
    private String field;
    
    @NotBlank(message = "必填")
    @Schema(description = "字段说明")
    private String fieldName;
    
    @NotBlank(message = "必填")
    @Schema(description = "数据类型")
    private String dataType;
    
    @Schema(description = "原数据类型")
    private String dataTypeReal;
    
    @NotBlank(message = "必填")
    @Schema(description = "数据长度")
    private String dataLength;
    
    @NotNull(message = "必填")
    @Schema(description = "允许空")
    private Integer allowNull;
    
    @NotBlank(message = "必填")
    @Schema(description = "插入位置")
    private String index;
    
    @Schema(description = "主键")
    private Integer primaryKey;
    
    @Schema(description = "是否自增 内部使用")
    private Integer autoIncrement;
    
    @Schema(description = "是否自增")
    private Integer identity;
    
    public Integer getAutoIncrement() {
        return this.identity;
    }
}
