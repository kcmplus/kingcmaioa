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
package com.kingcmaioa.database.datatype.viewshow;

import com.kingcmaioa.database.datatype.db.DtDMEnum;
import com.kingcmaioa.database.datatype.db.DtKingbaseESEnum;
import com.kingcmaioa.database.datatype.db.DtMySQLEnum;
import com.kingcmaioa.database.datatype.db.DtOracleEnum;
import com.kingcmaioa.database.datatype.db.DtPostgreSQLEnum;
import com.kingcmaioa.database.datatype.db.DtSQLServerEnum;
import com.kingcmaioa.database.datatype.viewshow.constant.DtViewConst;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 字段类型枚举
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024/6/29
 */
@Getter
@AllArgsConstructor
public enum ViewDataTypeEnum {
    
    /* 如{主类型},{次类型}:({默认字符长度},{限制长度}(*:不允许设置))*/
    
    /**
     * 字符
     */
    VARCHAR(DtViewConst.VARCHAR, DtMySQLEnum.VARCHAR, DtOracleEnum.VARCHAR2, DtSQLServerEnum.VARCHAR, DtDMEnum.VARCHAR,
            DtKingbaseESEnum.VARCHAR, DtPostgreSQLEnum.VARCHAR),
    /**
     * 日期时间 日期统一不指定长度
     */
    DATE_TIME(DtViewConst.DATE_TIME, DtMySQLEnum.DATE_TIME, DtOracleEnum.TIMESTAMP, DtSQLServerEnum.DATE_TIME,
            DtDMEnum.DATE_TIME, DtKingbaseESEnum.TIMESTAMP, DtPostgreSQLEnum.TIMESTAMP),
    /**
     * 浮点
     */
    DECIMAL(DtViewConst.DECIMAL, DtMySQLEnum.DECIMAL, DtOracleEnum.NUMBER, DtSQLServerEnum.DECIMAL, DtDMEnum.DECIMAL,
            DtKingbaseESEnum.NUMERIC, DtPostgreSQLEnum.NUMERIC),
    /**
     * 文本
     */
    TEXT(DtViewConst.TEXT, DtMySQLEnum.TEXT, DtOracleEnum.CLOB, DtSQLServerEnum.TEXT, DtDMEnum.TEXT,
            DtKingbaseESEnum.TEXT, DtPostgreSQLEnum.TEXT),
    /**
     * 整型 SqlServer、PostGre:int不能指定长度
     */
    INT(DtViewConst.INT, DtMySQLEnum.INT, DtOracleEnum.INTEGER, DtSQLServerEnum.INT, DtDMEnum.INT,
            DtKingbaseESEnum.INTEGER, DtPostgreSQLEnum.INT4),
    /**
     * 长整型
     */
    BIGINT(DtViewConst.BIGINT, DtMySQLEnum.BIGINT, DtOracleEnum.BIGINT, DtSQLServerEnum.BIGINT, DtDMEnum.BIGINT,
            DtKingbaseESEnum.BIGINT, DtPostgreSQLEnum.INT8),
    /**
     * oracle数字类型
     */
    ORACLE_NUMBER(DtViewConst.ORACLE_NUMBER, null, DtOracleEnum.NUMBER, null, null, null, null);
    
    private final String viewFieldType;
    
    private final DtMySQLEnum dtMySQLEnum;
    
    private final DtOracleEnum dtOracleEnum;
    
    private final DtSQLServerEnum dtSQLServerEnum;
    
    private final DtDMEnum dtDMEnum;
    
    private final DtKingbaseESEnum dtKingbaseESEnum;
    
    private final DtPostgreSQLEnum dtPostgreSQLEnum;
    
}
