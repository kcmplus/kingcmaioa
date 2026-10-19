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
package com.kingcmaioa.base.model.comfields;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ComFieldsListVO {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "字段名")
    private String fieldName;
    
    @Schema(description = "类型")
    private String dataType;
    
    @Schema(description = "类型名称")
    private String dataTypeName;
    
    @Schema(description = "长度")
    private String dataLength;
    
    @Schema(description = "是否必填")
    private Integer allowNull;
    
    @Schema(description = "字段")
    @NotBlank(message = "必填")
    private String field;
    
    @Schema(description = "创建时间")
    private long creatorTime;
    
    @Schema(description = "分类（1-缺省字段,2-常用字段）")
    private String category;
    
    @Schema(description = "是否系统（1-系统, 2-自定义）")
    private Integer type;
    
    @Schema(description = "允许删除（1允许，0不允许）")
    private Integer allowDelete;
}
