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
package com.kingcmaioa.database.sql.param.base;

import com.kingcmaioa.database.model.dbfield.DbFieldModel;
import com.kingcmaioa.database.model.dbfield.JdbcColumnModel;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.sql.model.SqlPrintHandler;
import com.kingcmaioa.database.sql.param.FormatSqlMySQL;
import com.kingcmaioa.database.sql.param.FormatSqlOracle;
import com.kingcmaioa.util.context.SpringContext;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

/**
 * 数据一些特殊处理
 *
 * @author KINGCMAIOA开发平台组
 * @version v3.4.5
 * @copyrignt 高玥贸易有限公司
 * @date 2024-12-05
 */
@Data
@AllArgsConstructor
public class FormatSql {
    
    /* =========================== 字段值处理 ============================ */
    
    private static SqlPrintHandler sqlPrintHandler = SpringContext.getBean(SqlPrintHandler.class);
    
    /**
     * 数据库类型编码
     */
    private String dbEncode;
    
    public static Object convertValue(JdbcColumnModel dbColumnModel, DbBase toDb) {
        switch (toDb.getKingcmaioaDbEncode()) {
            case DbBase.ORACLE:
            case DbBase.POSTGRE_SQL:
                return getPostgreValue(dbColumnModel);
            case DbBase.MYSQL:
                return FormatSqlMySQL.getMysqlValue(dbColumnModel);
            default:
        }
        return dbColumnModel.getValue();
    }
    
    /**
     * Postgre一些类型的特殊处理
     */
    public static Object getPostgreValue(JdbcColumnModel dbColumnModel) {
        return dbColumnModel.getValue();
    }
    
    public static String getFieldName(String fieldName, String dbEncode) {
        switch (dbEncode) {
            case DbBase.MYSQL:
                return "`" + fieldName + "`";
            case DbBase.SQL_SERVER:
                return fieldName;
            case DbBase.ORACLE:
            case DbBase.DM:
                return "\"" + fieldName.toUpperCase() + "\"";
            case DbBase.POSTGRE_SQL:
                return "\"" + fieldName.toLowerCase() + "\"";
            default:
                return fieldName;
        }
    }
    
    public static String formatValue(Object value, String dbEncode) {
        // NULL空值 =======================================
        if (value == null) {
            return "Null";
            // 时间值 =======================================
        } else if (value instanceof LocalDateTime || value instanceof Date) {
            Date date;
            if (value instanceof LocalDateTime) {
                date = Date.from(((LocalDateTime) value).atZone(ZoneId.systemDefault()).toInstant());
            } else {
                date = (Date) value;
            }
            String dateInfo = "'" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(date) + "'";
            // Oracle时间处理
            dateInfo = FormatSqlOracle.dateTime(dbEncode, dateInfo);
            return dateInfo;
            // 字符串值 =======================================
        } else if (value instanceof String) {
            // 对单引号转义 ：两个单引号
            String context = value.toString().replace("'", "''");
            return "'" + context + "'";
            // 数值 =======================================
        } else if (value instanceof Integer) {
            return value.toString();
        }
        return value.toString();
    }
    
    public static String defaultCheck(DbFieldModel fieldModel, String dbEncode) {
        if (fieldModel.getDefaultValue() != null) {
            String defaultValue = "'" + fieldModel.getDefaultValue() + "'";
            if (DbBase.ORACLE.equals(dbEncode)) {
                fieldModel.setNullSign("");
                if ("DATETIME".equalsIgnoreCase(fieldModel.getDataType())) {
                    defaultValue = "to_date(" + defaultValue + ", 'yyyy-mm-dd hh24:mi:ss')";
                }
            }
            return "DEFAULT " + defaultValue;
        } else {
            return "";
        }
    }
    
}
