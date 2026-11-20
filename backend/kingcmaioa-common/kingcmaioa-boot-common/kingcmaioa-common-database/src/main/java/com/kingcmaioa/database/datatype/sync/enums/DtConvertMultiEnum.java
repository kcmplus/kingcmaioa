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
package com.kingcmaioa.database.datatype.sync.enums;

import com.kingcmaioa.database.datatype.db.DtDMEnum;
import com.kingcmaioa.database.datatype.db.DtDorisEnum;
import com.kingcmaioa.database.datatype.db.DtKingbaseESEnum;
import com.kingcmaioa.database.datatype.db.DtMySQLEnum;
import com.kingcmaioa.database.datatype.db.DtOracleEnum;
import com.kingcmaioa.database.datatype.db.DtPostgreSQLEnum;
import com.kingcmaioa.database.datatype.db.DtSQLServerEnum;
import com.kingcmaioa.database.datatype.db.interfaces.DtInterface;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 多个转换对应关系
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.3
 * @copyright 高玥贸易有限公司
 * @date 2024-05-31
 */
@Getter
@AllArgsConstructor
public enum DtConvertMultiEnum {
    
    /**
     * 整数型
     */
    INTEGER(new DtMySQLEnum[] {DtMySQLEnum.TINY_INT, DtMySQLEnum.SMALL_INT, DtMySQLEnum.INT, DtMySQLEnum.BIGINT,
            DtMySQLEnum.MEDIUM_INT}, new DtOracleEnum[] {DtOracleEnum.NUMBER},
            new DtSQLServerEnum[] {DtSQLServerEnum.TINY_INT, DtSQLServerEnum.SMALL_INT, DtSQLServerEnum.INT,
                    DtSQLServerEnum.BIGINT},
            new DtDMEnum[] {DtDMEnum.TINY_INT, DtDMEnum.SMALL_INT, DtDMEnum.INT, DtDMEnum.BIGINT},
            new DtKingbaseESEnum[] {DtKingbaseESEnum.TINY_INT, DtKingbaseESEnum.SMALL_INT, DtKingbaseESEnum.INTEGER,
                    DtKingbaseESEnum.BIGINT},
            new DtPostgreSQLEnum[] {DtPostgreSQLEnum.INT2, DtPostgreSQLEnum.INT4, DtPostgreSQLEnum.INT8},
            new DtDorisEnum[] {DtDorisEnum.TINY_INT, DtDorisEnum.SMALL_INT, DtDorisEnum.INT, DtDorisEnum.BIGINT}),
    /**
     * 字符串、文本
     */
    STRING(new DtMySQLEnum[] {DtMySQLEnum.CHAR, DtMySQLEnum.VARCHAR, DtMySQLEnum.TINY_TEXT, DtMySQLEnum.TEXT,
            DtMySQLEnum.MEDIUM_TEXT, DtMySQLEnum.LONG_TEXT},
            new DtOracleEnum[] {DtOracleEnum.CHAR, DtOracleEnum.NCHAR, DtOracleEnum.VARCHAR2, DtOracleEnum.NVARCHAR2,
                    DtOracleEnum.CLOB, DtOracleEnum.NCLOB},
            new DtSQLServerEnum[] {DtSQLServerEnum.CHAR, DtSQLServerEnum.VARCHAR, DtSQLServerEnum.NVARCHAR,
                    DtSQLServerEnum.VARCHAR_MAX, DtSQLServerEnum.TEXT, DtSQLServerEnum.N_TEXT, DtSQLServerEnum.IMAGE},
            new DtDMEnum[] {DtDMEnum.CHAR, DtDMEnum.VARCHAR, DtDMEnum.VARCHAR2, DtDMEnum.TEXT, DtDMEnum.CLOB},
            new DtKingbaseESEnum[] {DtKingbaseESEnum.CHAR, DtKingbaseESEnum.VARCHAR, DtKingbaseESEnum.TEXT},
            new DtPostgreSQLEnum[] {DtPostgreSQLEnum.CHAR, DtPostgreSQLEnum.VARCHAR, DtPostgreSQLEnum.TEXT},
            new DtDorisEnum[] {DtDorisEnum.CHAR, DtDorisEnum.VARCHAR}),
    /**
     * 浮点型
     */
    FLOAT(new DtMySQLEnum[] {DtMySQLEnum.FLOAT, DtMySQLEnum.DOUBLE}, new DtOracleEnum[] {DtOracleEnum.FLOAT},
            new DtSQLServerEnum[] {DtSQLServerEnum.FLOAT}, new DtDMEnum[] {DtDMEnum.FLOAT, DtDMEnum.DOUBLE},
            new DtKingbaseESEnum[] {DtKingbaseESEnum.FLOAT4, DtKingbaseESEnum.FLOAT8},
            new DtPostgreSQLEnum[] {DtPostgreSQLEnum.FLOAT4, DtPostgreSQLEnum.FLOAT8},
            new DtDorisEnum[] {DtDorisEnum.FLOAT, DtDorisEnum.DOUBLE}),
    /**
     * 定点型
     */
    DECIMAL(new DtMySQLEnum[] {DtMySQLEnum.DECIMAL}, new DtOracleEnum[] {DtOracleEnum.NUMBER},
            new DtSQLServerEnum[] {DtSQLServerEnum.DECIMAL}, new DtDMEnum[] {DtDMEnum.DECIMAL, DtDMEnum.DEC},
            new DtKingbaseESEnum[] {DtKingbaseESEnum.NUMERIC}, new DtPostgreSQLEnum[] {DtPostgreSQLEnum.NUMERIC},
            new DtDorisEnum[] {DtDorisEnum.DECIMAL}),
    /**
     * 时间日期型
     */
    DATE_TIME(new DtMySQLEnum[] {DtMySQLEnum.YEAR, DtMySQLEnum.TIME, DtMySQLEnum.DATE, DtMySQLEnum.DATE_TIME,
            DtMySQLEnum.TIMESTAMP}, new DtOracleEnum[] {DtOracleEnum.DATE, DtOracleEnum.TIMESTAMP},
            new DtSQLServerEnum[] {DtSQLServerEnum.DATE, DtSQLServerEnum.TIME, DtSQLServerEnum.DATE_TIME,
                    DtSQLServerEnum.TIMESTAMP},
            new DtDMEnum[] {DtDMEnum.DATE, DtDMEnum.DATE_TIME, DtDMEnum.TIME_STAMP, DtDMEnum.TIME},
            new DtKingbaseESEnum[] {DtKingbaseESEnum.TIME, DtKingbaseESEnum.DATE, DtKingbaseESEnum.DATE_TIME,
                    DtKingbaseESEnum.TIMESTAMP},
            new DtPostgreSQLEnum[] {DtPostgreSQLEnum.TIME, DtPostgreSQLEnum.DATE, DtPostgreSQLEnum.TIMESTAMP},
            new DtDorisEnum[] {DtDorisEnum.DATE, DtDorisEnum.DATE_TIME});
    
    private final DtMySQLEnum[] dtMySQLEnums;
    
    private final DtOracleEnum[] dtOracleEnums;
    
    private final DtSQLServerEnum[] dtSQLServerEnums;
    
    private final DtDMEnum[] dtDMEnums;
    
    private final DtKingbaseESEnum[] dtKingbaseESEnums;
    
    private final DtPostgreSQLEnum[] dtPostgreSQLEnums;
    
    private final DtDorisEnum[] dtDorisEnums;
    
    public static DtInterface[] getConverts(String dbType, DtConvertMultiEnum cEnum)
            throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Method method = DtConvertMultiEnum.class.getMethod("getDt" + dbType + "Enums");
        return (DtInterface[]) method.invoke(cEnum);
    }
    
    public List<DtInterface> getAllConverts() {
        List<DtInterface> list = new ArrayList<>();
        list.addAll(Arrays.asList(this.getDtMySQLEnums()));
        list.addAll(Arrays.asList(this.getDtOracleEnums()));
        list.addAll(Arrays.asList(this.getDtSQLServerEnums()));
        list.addAll(Arrays.asList(this.getDtDMEnums()));
        list.addAll(Arrays.asList(this.getDtKingbaseESEnums()));
        list.addAll(Arrays.asList(this.getDtPostgreSQLEnums()));
        return list;
    }
    
}
