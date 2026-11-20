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
package com.kingcmaioa.database.sql.param;

import com.kingcmaioa.constant.TableFieldsNameConst;
import com.kingcmaioa.database.constant.DbFieldConst;
import com.kingcmaioa.database.model.dbfield.DbFieldModel;
import com.kingcmaioa.database.model.dbfield.JdbcColumnModel;
import com.kingcmaioa.database.model.dbtable.DbTableFieldModel;
import com.kingcmaioa.database.model.dto.PrepSqlDTO;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.sql.enums.SqlOracleEnum;
import com.kingcmaioa.database.sql.model.SqlPrintHandler;
import com.kingcmaioa.database.util.DbTypeUtil;
import com.kingcmaioa.database.util.JdbcUtil;
import com.kingcmaioa.database.util.NotTenantPluginHolder;
import com.kingcmaioa.util.context.SpringContext;
import lombok.Data;
import oracle.sql.TIMESTAMP;

import java.sql.SQLException;
import java.util.Map;
import java.util.function.Function;

/**
 * Oracle一些语句的特殊处理
 *
 * @author KINGCMAIOA开发平台组
 * @version v3.4.5
 * @copyrignt 高玥贸易有限公司
 * @date 2024-12-06
 */
@Data
public class FormatSqlOracle {
    
    /**
     * 获取主键值
     */
    public static final Function<Map<String, Object>, Map.Entry<String, Object>> GET_PRIMARY_VAL = fieldMap -> {
        for (Map.Entry<String, Object> field : fieldMap.entrySet()) {
            String primaryKey = field.getKey();
            if (primaryKey.equalsIgnoreCase(TableFieldsNameConst.F_ID) || primaryKey.equalsIgnoreCase(
                    TableFieldsNameConst.ID) || "ID_".equalsIgnoreCase(primaryKey)) {
                return field;
            }
        }
        return null;
    };
    
    private static SqlPrintHandler sqlPrintHandler = SpringContext.getBean(SqlPrintHandler.class);
    
    private FormatSqlOracle() {
    }
    
    /**
     * 时间格式化 "TO_DATE('2022-12-12 00:00:00','YYYY-MM-DD HH24:MI:SS')" to_date('2022-12-12 00:00:00', 'yyyy-mm-dd
     * hh24:mi:ss')
     */
    public static String dateTime(String dbEncode, String dateTime) {
        if (DbBase.ORACLE.equals(dbEncode)) {
            return "to_date(" + dateTime + ", 'yyyy-mm-dd hh24:mi:ss')";
        } else {
            return dateTime;
        }
    }
    
    /**
     * 格式Oracle时间戳类型
     */
    public static Object timestamp(Object value) {
        if (value instanceof TIMESTAMP) {
            try {
                return ((TIMESTAMP) value).dateValue();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return value;
    }
    
    /**
     * 非空时空串报错，因Oracle空串存储为NULL，用一个空格代替空串
     */
    public static void nullValue(String dbEncode, JdbcColumnModel model, Map<String, Object> map) {
        if ((DbBase.ORACLE.equals(dbEncode) || DbBase.DM.equals(dbEncode)) && model.getValue() instanceof String
                && model.getNullSign().equals(DbFieldConst.NOT_NULL) && model.getValue().toString().isEmpty()) {
            map.put(model.getField(), " ");
        }
        
    }
    
    public static Object clobExecute(String dbEncode, Object context, Map<String, Object> dataMap,
            StringBuilder sqlBuilder) {
        if (DbBase.ORACLE.equals(dbEncode) && context instanceof String) {
            Map.Entry<String, Object> field = FormatSqlOracle.GET_PRIMARY_VAL.apply(dataMap);
            if (field != null) {
                String clobUpdateSql = FormatSqlOracle.clobUpdate(context.toString());
                if (clobUpdateSql != null) {
                    sqlPrintHandler.updateClob(clobUpdateSql);
                    // 连续的匿名存储过程块，结尾都必须跟上 ; / 隔离
                    sqlBuilder.append(clobUpdateSql).append(";\n/\n");
                    return "context";
                }
            }
        }
        return context;
    }
    
    public static Object blobExecute(String dbEncode, Object context, Map<String, Object> dataMap,
            StringBuilder sqlBuilder) {
        if (DbBase.ORACLE.equals(dbEncode) && (context instanceof byte[])) {
            Map.Entry<String, Object> field = FormatSqlOracle.GET_PRIMARY_VAL.apply(dataMap);
            if (field != null) {
                String clobUpdateSql = FormatSqlOracle.blobUpdate();
                if (clobUpdateSql != null) {
                    sqlPrintHandler.updateClob(clobUpdateSql);
                    // 连续的匿名存储过程块，结尾都必须跟上 ; / 隔离
                    sqlBuilder.append(clobUpdateSql).append(";\n/\n");
                    // 字符串0 HEX 30
                    return "30";
                }
            }
        }
        return context;
    }
    
    /**
     * Oracle处理超2000字符
     */
    public static String clobUpdate(String context) {
        if (context.length() > 1500) {
            return SqlOracleEnum.CLOB_UPDATE.getFastSql();
        } else {
            return null;
        }
    }
    
    /**
     * Oracle处理Blob
     */
    public static String blobUpdate() {
        return SqlOracleEnum.BLOB_UPDATE.getFastSql();
    }
    
    public static void autoIncrement(DbLinkEntity dbLinkEntity, DbTableFieldModel dbTableFieldModel)
            throws SQLException {
        if (DbTypeUtil.checkOracle(dbLinkEntity)) {
            String table = dbTableFieldModel.getTable();
            boolean autoInc = false;
            String autoIncField = "";
            for (DbFieldModel dbFieldModel : dbTableFieldModel.getDbFieldModelList()) {
                if (dbFieldModel.getIsAutoIncrement() != null && dbFieldModel.getIsAutoIncrement()) {
                    autoInc = true;
                    autoIncField = dbFieldModel.getField();
                }
            }
            if (autoInc) {
                NotTenantPluginHolder.setNotSwitchFlag();
                String autoIncrement = SqlOracleEnum.CREATE_AUTO_INCREMENT.getSqlFrame().replace("{table}", table);
                String autoIncrementTrigger = SqlOracleEnum.CREATE_AUTO_INCREMENT_TRIGGER.getSqlFrame()
                        .replace("{table}", table)
                        .replace("{autoInc_field}", autoIncField);
                if (Boolean.FALSE.equals(sqlPrintHandler.oracleAutoIncrement(autoIncrement))) {
                    JdbcUtil.creUpDe(new PrepSqlDTO(autoIncrement).withConn(dbLinkEntity));
                    NotTenantPluginHolder.setNotSwitchFlag();
                    JdbcUtil.update(new PrepSqlDTO(autoIncrementTrigger).withConn(dbLinkEntity));
                }
            }
        }
    }
    
}
