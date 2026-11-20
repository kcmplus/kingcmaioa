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

import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.database.datatype.db.DtMySQLEnum;
import com.kingcmaioa.database.model.dbfield.DbFieldModel;
import com.kingcmaioa.database.model.dbfield.JdbcColumnModel;
import com.kingcmaioa.exception.DataTypeException;

/**
 * 类功能
 *
 * @author KINGCMAIOA开发平台组
 * @version v3.4.5
 * @copyrignt 高玥贸易有限公司
 * @date 2024-12-06
 */
public class FormatSqlMySQL {
    
    private FormatSqlMySQL() {
    }
    
    /**
     * 处理单引号 ''
     */
    public static String singleQuotes(String value) {
        return value.replace("'", "\\'");
    }
    
    /**
     * Mysql一些类型的特殊处理
     */
    public static Object getMysqlValue(JdbcColumnModel dbColumnModel) {
        return dbColumnModel.getValue();
    }
    
    public static void checkMysqlFieldPrimary(DbFieldModel field, String table) throws DataTypeException {
        // Mysql对主键的一些限制
        if (Boolean.TRUE.equals(field.getIsPrimaryKey())) {
            // Mysql 字段为主键的时候，不能为BLOB/TEXT/tinytext的类型
            switch ((DtMySQLEnum) field.getDtModelDTO().getConvertTargetDtEnum()) {
                case BLOB:
                case TINY_TEXT:
                case MEDIUM_TEXT:
                case TEXT:
                case LONG_TEXT:
                    throw new DataTypeException(MsgCode.DB014.get(table, field.getField(),
                            field.getDtModelDTO().getDtEnum().getDataType()));
                case VARCHAR:
                    // varchar作为主键的时候，长度不允许超过768
                    if (field.getDtModelDTO().getCharLength() > 768L) {
                        field.getDtModelDTO().setCharLength(768L);
                    }
                    break;
                default:
            }
        }
    }
    
}
