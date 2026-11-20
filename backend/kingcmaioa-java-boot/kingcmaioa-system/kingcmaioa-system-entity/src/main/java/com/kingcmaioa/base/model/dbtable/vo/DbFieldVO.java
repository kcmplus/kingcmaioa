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
package com.kingcmaioa.base.model.dbtable.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.database.constant.DbAliasConst;
import com.kingcmaioa.database.datatype.viewshow.constant.DtViewConst;
import com.kingcmaioa.database.model.dbfield.DbFieldModel;
import com.kingcmaioa.util.StringUtil;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/12 15:31
 */
@Data
@NoArgsConstructor
public class DbFieldVO {
    
    @Schema(description = "数据库字段名")
    private String columnName;
    
    @Schema(description = "字段名")
    private String field;
    
    @Schema(description = "字段说明")
    private String fieldName;
    
    @Schema(description = "数据类型")
    private String dataType;
    
    @Schema(description = "数据类型名称")
    private String dataTypeName;
    
    @Schema(description = "原数据类型")
    private String dataTypeReal;
    
    @Schema(description = "数据长度")
    private String dataLength;
    
    @Schema(description = "主键")
    private Integer primaryKey;
    
    @Schema(description = "允空")
    private Integer allowNull;
    
    @Schema(description = "自增标识 1:是 0:否")
    private Integer autoIncrement;
    
    @Schema(description = "自增标识")
    private Integer identity;
    
    public DbFieldVO(DbFieldModel dbFieldModel) {
        this.field = dbFieldModel.getField();
        this.fieldName = dbFieldModel.getComment();
        this.dataType = dbFieldModel.getDataType();
        this.dataTypeReal = dbFieldModel.getDataTypeReal();
        this.dataLength =
                StringUtil.isNotEmpty(dbFieldModel.getLength()) ? dbFieldModel.getLength() : DtViewConst.DEFAULT;
        this.primaryKey = DbAliasConst.PRIMARY_KEY.getNum(dbFieldModel.getIsPrimaryKey());
        this.allowNull = DbAliasConst.ALLOW_NULL.getNum(dbFieldModel.getNullSign());
        this.autoIncrement = DbAliasConst.AUTO_INCREMENT.getNum(dbFieldModel.getIsAutoIncrement());
        this.identity = DbAliasConst.AUTO_INCREMENT.getNum(dbFieldModel.getIsAutoIncrement());
    }
    
}
