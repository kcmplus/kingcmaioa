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
package com.kingcmaioa.database.model.dbfield;

import com.kingcmaioa.database.constant.DbAliasConst;
import com.kingcmaioa.database.datatype.db.DtSQLServerEnum;
import com.kingcmaioa.database.datatype.model.DtModel;
import com.kingcmaioa.database.datatype.model.DtModelDTO;
import com.kingcmaioa.database.enums.DbAliasEnum;
import com.kingcmaioa.database.model.dbfield.base.DbFieldModelBase;
import com.kingcmaioa.database.model.dto.ModelDTO;
import com.kingcmaioa.database.model.interfaces.JdbcGetMod;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.util.DbTypeUtil;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.metadata.model.CustomerDtInterface;
import com.kingcmaioa.metadata.util.DynamicMappingUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Objects;

/**
 * 表字段模型
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/12 15:31
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class DbFieldModel extends DbFieldModelBase implements JdbcGetMod {
    
    /**
     * 数据类型传递对象
     */
    private DtModelDTO dtModelDTO;
    
    /**
     * 早期注释叫法
     */
    public String getFieldName() {
        return super.getComment();
    }
    
    /**
     * 数据类型格式化 -- 创表
     */
    public String formatDataTypeByView(String dbEncode) {
        DtModel dataTypeModel;
        try {
            DbBase dbBase = DynamicMappingUtil.getDbBase(dbEncode);
            // 有没有数据库原数据类型，有-可能是修改，没有肯定新增。
            if (StringUtil.isNotEmpty(dataTypeReal) && dbBase != null) {
                // 转成基准类型
                CustomerDtInterface kingcmaioaDataType = dbBase.getKingcmaioaDataType(dataTypeReal);
                //不相等 走新的KINGCMAIOA原数据类型
                if (kingcmaioaDataType != null && !Objects.equals(kingcmaioaDataType.getDataType(), dataType)) {
                    dtModelDTO = new DtModelDTO(dataType, getLength(), dbEncode, true);
                }
            }
            
            // 1、前端指定数据类型转换
            if (dtModelDTO == null) {
                dtModelDTO = new DtModelDTO(StringUtil.isNotEmpty(dataTypeReal) ? dataTypeReal : dataType, getLength(),
                        dbEncode, true);
            }
            
            // 2、标准数据类型对象转换
            dataTypeModel = dtModelDTO.convert();
        } catch (DataException e) {
            e.printStackTrace();
            return getDataType();
        } catch (Exception e) {
            e.printStackTrace();
            // 准备异常时，使用默认可执行数据类型
            dtModelDTO.setConvertType(DtModelDTO.FIX_VAL);
            dataTypeModel = dtModelDTO.convert();
        }
        return dataTypeModel.formatDataType();
    }
    
    @Override
    public void setMod(ModelDTO modelDTO) throws SQLException {
        ResultSet result = modelDTO.getResultSet();
        String dbEncode = modelDTO.getDbEncode();
        // 根据不同的库进行字段处理
        // ============== 字段数据类型 ===============
        this.dataTypeReal = convDataType(result, dbEncode);
        DbBase dbBaseMap = DynamicMappingUtil.getDbBase(dbEncode);
        if (dbBaseMap != null && dbBaseMap.getKingcmaioaDataType(this.dataTypeReal) != null) {
            this.dataType = dbBaseMap.getKingcmaioaDataType(this.dataTypeReal).getDataType();
        } else {
            this.dataType = this.dataTypeReal;
        }
        // ============== 字段类型、长度 ===============
        try {
            DbTypeUtil.getEncodeDb(dbEncode).setPartFieldModel(this, result);
            this.dtModelDTO.setConvertType(DtModelDTO.DB_VAL).setConvertTargetDtEnum(this.dtModelDTO.getDtEnum());
            this.setLength(this.dtModelDTO.convert().getFormatLengthStr());
        } catch (Exception e) {
            e.printStackTrace();
        }
        // ============== 字段名 ===============
        if (this.field == null) {
            this.field = result.getString(DbAliasEnum.FIELD.getAlias(dbEncode));
        }
        // ============== 字段注释 ===============
        if (this.comment == null) {
            this.comment = result.getString(DbAliasEnum.FIELD_COMMENT.getAlias(dbEncode));
        }
        // ============== 字段主键（0:非主键、1：主键） ==============
        if (this.isPrimaryKey == null) {
            this.isPrimaryKey = DbAliasConst.PRIMARY_KEY.getSign(
                    result.getInt(DbAliasEnum.PRIMARY_KEY.getAlias(dbEncode)));
        }
        // ============== 字段允空（0:空值 NULL、1:非空值 NOT NULL） ==============
        if (this.nullSign == null) {
            this.nullSign = DbAliasConst.ALLOW_NULL.getSign(result.getInt(DbAliasEnum.ALLOW_NULL.getAlias(dbEncode)));
        }
        // ============== 自增(0:非自增 1:自增) ==============
        
        try {
            if (this.isAutoIncrement == null && DbBase.MYSQL.equals(dbEncode)) {
                this.isAutoIncrement = DbAliasConst.AUTO_INCREMENT.getSign(
                        result.getInt(DbAliasEnum.AUTO_INCREMENT.getAlias(dbEncode)));
            }
        } catch (Exception ignore) {
            // 忽略异常 不同来源的查询结果没有这个字段
        }
        
        if (this.isAutoIncrement == null && DbBase.DM.equals(dbEncode)) {
            this.isAutoIncrement = result.getInt(DbAliasEnum.AUTO_INCREMENT.getAlias(dbEncode)) == 1;
        }
        
        if (DbBase.POSTGRE_SQL.equals(dbEncode) || DbBase.KINGBASE_ES.equals(dbEncode)) {
            String columnDefault = result.getString(DbAliasEnum.COLUMN_DEFAULT.getAlias(dbEncode));
            String tableName = result.getString(DbAliasEnum.TABLE_NAME.getAlias(dbEncode));
            if (StringUtil.isNotEmpty(columnDefault) && StringUtil.isNotEmpty(tableName) && this.field != null) {
                this.isAutoIncrement = ("nextval('" + tableName + '_' + this.field + "_seq" + "'::regclass)").equals(
                        columnDefault);
            }
        }
        
        if (DbBase.ORACLE.equals(dbEncode) && Boolean.TRUE.equals(this.getIsPrimaryKey())) {
            this.isAutoIncrement = result.getInt(DbAliasEnum.AUTO_TRIGGER.getAlias(dbEncode)) > 0;
        }
        
        if (this.isAutoIncrement == null && DbBase.SQL_SERVER.equals(dbEncode)) {
            this.isAutoIncrement = result.getInt(DbAliasEnum.IS_IDENTITY.getAlias(dbEncode)) == 1;
        }
    }
    
    // 查询结果字段类型兼容
    private String convDataType(ResultSet result, String dbEncode) throws SQLException {
        String dataType = result.getString(DbAliasEnum.DATA_TYPE.getAlias(dbEncode));
        if (DbBase.SQL_SERVER.equals(dbEncode)) {
            long aLong = result.getLong(DbAliasEnum.CHAR_LENGTH.getAlias(dbEncode));
            if (-1 == aLong && DtSQLServerEnum.NVARCHAR.getDataType().equals(dataType)) {
                dataType = DtSQLServerEnum.VARCHAR_MAX.getDataType();
            }
        }
        return dataType;
    }
    
}
