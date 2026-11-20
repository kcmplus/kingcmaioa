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

import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.database.datatype.db.DtDMEnum;
import com.kingcmaioa.database.datatype.db.DtDorisEnum;
import com.kingcmaioa.database.datatype.db.DtKingbaseESEnum;
import com.kingcmaioa.database.datatype.db.DtMySQLEnum;
import com.kingcmaioa.database.datatype.db.DtOracleEnum;
import com.kingcmaioa.database.datatype.db.DtPostgreSQLEnum;
import com.kingcmaioa.database.datatype.db.DtSQLServerEnum;
import com.kingcmaioa.database.datatype.db.interfaces.DtInterface;
import com.kingcmaioa.database.datatype.sync.model.DtConvertModel;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.exception.DataException;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 数据库相对应一些方法 固定转换关系
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.3
 * @copyright 高玥贸易有限公司
 * @date 2024-05-31
 */
@Getter
@AllArgsConstructor
public enum DtConvertEnum {
    
    /**
     * 根据数据选择的方法枚举
     */
    MYSQL(DbBase.MYSQL) {
        /**
         * DtMutualConvertEnum(默认原始搭配)，在这个地方重复的枚举会重写覆盖原来的搭配
         */
        @Override
        public <T extends DtInterface> DtConvertModel<T> getModel(T dtEnum) {
            DtConvertModel<T> model = new DtConvertModel<>();
            switch ((DtMySQLEnum) dtEnum) {
                /* =============================== 整数类型 =============================== */
                case TINY_INT:
                    convert(model, DtOracleEnum.INTEGER, DtSQLServerEnum.TINY_INT, DtDMEnum.TINY_INT,
                            DtKingbaseESEnum.TINY_INT, DtPostgreSQLEnum.INT2, DtDorisEnum.TINY_INT);
                    break;
                case SMALL_INT:
                    convert(model, DtOracleEnum.INTEGER, DtSQLServerEnum.SMALL_INT, DtDMEnum.SMALL_INT,
                            DtKingbaseESEnum.SMALL_INT, DtPostgreSQLEnum.INT2, DtDorisEnum.SMALL_INT);
                    break;
                case MEDIUM_INT:
                case INT:
                    convert(model, DtOracleEnum.INTEGER, DtSQLServerEnum.INT, DtDMEnum.INT, DtKingbaseESEnum.INTEGER,
                            DtPostgreSQLEnum.INT4, DtDorisEnum.INT);
                    break;
                case BIGINT:
                    convert(model, DtOracleEnum.BIGINT, DtSQLServerEnum.BIGINT, DtDMEnum.BIGINT,
                            DtKingbaseESEnum.BIGINT, DtPostgreSQLEnum.INT8, DtDorisEnum.BIGINT);
                    break;
                // ====================== 文本字符串类型:  ==========================;==== */
                case CHAR:
                    convert(model, DtOracleEnum.CHAR, DtSQLServerEnum.CHAR, DtDMEnum.CHAR, DtKingbaseESEnum.CHAR,
                            DtPostgreSQLEnum.CHAR, DtDorisEnum.CHAR);
                    break;
                case BLOB:
                    convert(model, DtOracleEnum.BLOB, DtSQLServerEnum.VARBINARY, DtDMEnum.BLOB, DtKingbaseESEnum.TEXT,
                            DtPostgreSQLEnum.BYTEA, DtDorisEnum.STRING);
                    break;
                case BIT:
                case VARCHAR:
                    convert(model, DtOracleEnum.NVARCHAR2, DtSQLServerEnum.NVARCHAR, DtDMEnum.VARCHAR,
                            DtKingbaseESEnum.VARCHAR, DtPostgreSQLEnum.VARCHAR, DtDorisEnum.VARCHAR);
                    break;
                case TINY_TEXT:
                case TEXT:
                case MEDIUM_TEXT:
                case LONG_TEXT:
                    convert(model, DtOracleEnum.CLOB, DtSQLServerEnum.VARCHAR_MAX, DtDMEnum.CLOB, DtKingbaseESEnum.TEXT,
                            DtPostgreSQLEnum.TEXT);
                    break;
                case LONG_BLOB:
                    convert(model, DtOracleEnum.BLOB, DtSQLServerEnum.VARBINARY, DtDMEnum.BLOB, DtKingbaseESEnum.BYTEA,
                            DtPostgreSQLEnum.BYTEA);
                    break;
                // ====================== 浮点类型:  =============================;= */
                case FLOAT:
                    convert(model, DtDMEnum.FLOAT, DtOracleEnum.FLOAT, DtSQLServerEnum.FLOAT, DtKingbaseESEnum.FLOAT4,
                            DtPostgreSQLEnum.FLOAT4, DtDorisEnum.FLOAT);
                    break;
                case DOUBLE:
                    convert(model, DtOracleEnum.FLOAT, DtSQLServerEnum.FLOAT, DtDMEnum.DOUBLE, DtKingbaseESEnum.FLOAT8,
                            DtPostgreSQLEnum.FLOAT8, DtDorisEnum.DOUBLE);
                    break;
                // ====================== 定点数类型:  ============================;== */
                case DECIMAL:
                    convert(model, DtOracleEnum.NUMBER, DtSQLServerEnum.DECIMAL, DtDMEnum.DECIMAL,
                            DtKingbaseESEnum.NUMERIC, DtPostgreSQLEnum.NUMERIC, DtDorisEnum.DECIMAL);
                    break;
                // ====================== 日期时间类型:  ===========================;=== */
                case YEAR:
                case DATE:
                    convert(model, DtOracleEnum.TIMESTAMP, DtSQLServerEnum.DATE_TIME, DtDMEnum.DATE_TIME,
                            DtKingbaseESEnum.DATE, DtPostgreSQLEnum.TIMESTAMP, DtDorisEnum.DATE);
                    break;
                case TIME:
                    convert(model, DtOracleEnum.TIMESTAMP, DtSQLServerEnum.TIME, DtDMEnum.TIME, DtKingbaseESEnum.TIME,
                            DtPostgreSQLEnum.TIME, DtDorisEnum.DATE_TIME);
                    break;
                case DATE_TIME:
                    convert(model, DtOracleEnum.TIMESTAMP, DtSQLServerEnum.DATE_TIME, DtDMEnum.TIME_STAMP,
                            DtKingbaseESEnum.TIMESTAMP, DtPostgreSQLEnum.TIMESTAMP, DtDorisEnum.DATE_TIME);
                    break;
                case TIMESTAMP:
                    convert(model, DtOracleEnum.TIMESTAMP, DtSQLServerEnum.TIMESTAMP, DtDMEnum.TIME_STAMP,
                            DtKingbaseESEnum.TIMESTAMP, DtPostgreSQLEnum.TIMESTAMP, DtDorisEnum.DATE_TIME);
                    break;
                default:
            }
            model.setDtMySQLEnum((DtMySQLEnum) dtEnum);
            return model;
        }
    },
    ORACLE(DbBase.ORACLE) {
        @Override
        public <T extends DtInterface> DtConvertModel<T> getModel(T dtEnum) {
            DtConvertModel<T> model = new DtConvertModel<>();
            switch ((DtOracleEnum) dtEnum) {
                /* =============================== 整数类型 =============================== */
                case NUMBER:
                    convert(model, DtMySQLEnum.BIGINT, DtSQLServerEnum.BIGINT, DtDMEnum.BIGINT, DtKingbaseESEnum.BIGINT,
                            DtPostgreSQLEnum.INT8);
                    break;
                // ===================== 文本字符串类型 ===========================;= */
                case CHAR:
                case NCHAR:
                    convert(model, DtMySQLEnum.CHAR, DtSQLServerEnum.CHAR, DtDMEnum.CHAR, DtKingbaseESEnum.CHAR,
                            DtPostgreSQLEnum.CHAR);
                    break;
                case VARCHAR2:
                    convert(model, DtMySQLEnum.VARCHAR, DtSQLServerEnum.NVARCHAR, DtDMEnum.VARCHAR,
                            DtKingbaseESEnum.VARCHAR, DtPostgreSQLEnum.VARCHAR);
                    break;
                case NVARCHAR2:
                    convert(model, DtMySQLEnum.VARCHAR, DtSQLServerEnum.NVARCHAR, DtDMEnum.VARCHAR2,
                            DtKingbaseESEnum.VARCHAR, DtPostgreSQLEnum.VARCHAR);
                    break;
                case CLOB:
                    convert(model, DtMySQLEnum.TEXT, DtSQLServerEnum.TEXT, DtDMEnum.TEXT, DtKingbaseESEnum.TEXT,
                            DtPostgreSQLEnum.TEXT);
                    break;
                case NCLOB:
                    convert(model, DtMySQLEnum.LONG_TEXT, DtSQLServerEnum.N_TEXT, DtDMEnum.CLOB, DtKingbaseESEnum.TEXT,
                            DtPostgreSQLEnum.TEXT);
                    break;
                case FLOAT:
                    convert(model, DtMySQLEnum.FLOAT, DtDMEnum.FLOAT, DtSQLServerEnum.FLOAT, DtKingbaseESEnum.FLOAT4,
                            DtPostgreSQLEnum.FLOAT4);
                    break;
                case DATE:
                    convert(model, DtMySQLEnum.DATE, DtSQLServerEnum.DATE, DtDMEnum.DATE, DtKingbaseESEnum.DATE,
                            DtPostgreSQLEnum.DATE);
                    break;
                case TIMESTAMP:
                    convert(model, DtMySQLEnum.TIMESTAMP, DtSQLServerEnum.TIMESTAMP, DtDMEnum.TIME_STAMP,
                            DtKingbaseESEnum.TIMESTAMP, DtPostgreSQLEnum.TIMESTAMP);
                    break;
                default:
            }
            model.setDtOracleEnum((DtOracleEnum) dtEnum);
            return model;
        }
    },
    SQL_SERVER(DbBase.SQL_SERVER) {
        @Override
        public <T extends DtInterface> DtConvertModel<T> getModel(T dtEnum) {
            DtConvertModel<T> model = new DtConvertModel<>();
            switch ((DtSQLServerEnum) dtEnum) {
                /* =============================== 整数类型 =============================== */
                case TINY_INT:
                    convert(model, DtMySQLEnum.TINY_INT, DtOracleEnum.INTEGER, DtDMEnum.TINY_INT,
                            DtKingbaseESEnum.TINY_INT, DtPostgreSQLEnum.INT2);
                    break;
                case SMALL_INT:
                    convert(model, DtMySQLEnum.SMALL_INT, DtOracleEnum.INTEGER, DtDMEnum.SMALL_INT,
                            DtKingbaseESEnum.SMALL_INT, DtPostgreSQLEnum.INT2);
                    break;
                case INT:
                    convert(model, DtMySQLEnum.INT, DtOracleEnum.INTEGER, DtDMEnum.INT, DtKingbaseESEnum.INTEGER,
                            DtPostgreSQLEnum.INT4);
                    break;
                case BIGINT:
                    convert(model, DtMySQLEnum.BIGINT, DtOracleEnum.BIGINT, DtDMEnum.BIGINT, DtKingbaseESEnum.BIGINT,
                            DtPostgreSQLEnum.INT8);
                    break;
                case CHAR:
                    convert(model, DtMySQLEnum.CHAR, DtOracleEnum.CHAR, DtDMEnum.CHAR, DtKingbaseESEnum.CHAR,
                            DtPostgreSQLEnum.CHAR);
                    break;
                case NVARCHAR:
                    convert(model, DtMySQLEnum.VARCHAR, DtOracleEnum.NVARCHAR2, DtDMEnum.VARCHAR2,
                            DtKingbaseESEnum.VARCHAR, DtPostgreSQLEnum.VARCHAR);
                    break;
                case VARCHAR:
                    convert(model, DtMySQLEnum.VARCHAR, DtOracleEnum.NVARCHAR2, DtDMEnum.VARCHAR,
                            DtKingbaseESEnum.VARCHAR, DtPostgreSQLEnum.VARCHAR);
                    break;
                case VARCHAR_MAX:
                case IMAGE:
                case TEXT:
                    convert(model, DtMySQLEnum.TEXT, DtOracleEnum.CLOB, DtDMEnum.CLOB, DtKingbaseESEnum.TEXT,
                            DtPostgreSQLEnum.TEXT);
                    break;
                case N_TEXT:
                    convert(model, DtMySQLEnum.LONG_TEXT, DtOracleEnum.NCLOB, DtDMEnum.CLOB, DtKingbaseESEnum.TEXT,
                            DtPostgreSQLEnum.TEXT);
                    break;
                case DATE:
                    convert(model, DtMySQLEnum.DATE, DtOracleEnum.DATE, DtDMEnum.DATE, DtKingbaseESEnum.DATE,
                            DtPostgreSQLEnum.DATE);
                    break;
                case TIME:
                    convert(model, DtMySQLEnum.TIME, DtOracleEnum.TIMESTAMP, DtDMEnum.TIME, DtKingbaseESEnum.TIME,
                            DtPostgreSQLEnum.TIME);
                    break;
                case DATE_TIME:
                    convert(model, DtMySQLEnum.DATE_TIME, DtOracleEnum.TIMESTAMP, DtDMEnum.DATE_TIME,
                            DtKingbaseESEnum.DATE_TIME, DtPostgreSQLEnum.TIMESTAMP);
                    break;
                case TIMESTAMP:
                    convert(model, DtMySQLEnum.TIMESTAMP, DtOracleEnum.TIMESTAMP, DtDMEnum.TIME_STAMP,
                            DtKingbaseESEnum.TIMESTAMP, DtPostgreSQLEnum.TIMESTAMP);
                    break;
                case FLOAT:
                    convert(model, DtMySQLEnum.FLOAT, DtDMEnum.FLOAT, DtOracleEnum.FLOAT, DtKingbaseESEnum.FLOAT4,
                            DtPostgreSQLEnum.FLOAT4);
                    break;
                case DECIMAL:
                    convert(model, DtMySQLEnum.DECIMAL, DtOracleEnum.NUMBER, DtDMEnum.DECIMAL, DtKingbaseESEnum.NUMERIC,
                            DtPostgreSQLEnum.NUMERIC);
                    break;
                default:
            }
            model.setDtSQLServerEnum((DtSQLServerEnum) dtEnum);
            return model;
        }
    },
    DM(DbBase.DM) {
        @Override
        public <T extends DtInterface> DtConvertModel<T> getModel(T dtEnum) {
            DtConvertModel<T> model = new DtConvertModel<>();
            switch ((DtDMEnum) dtEnum) {
                case TINY_INT:
                    convert(model, DtMySQLEnum.TINY_INT, DtOracleEnum.INTEGER, DtSQLServerEnum.TINY_INT,
                            DtKingbaseESEnum.TINY_INT, DtPostgreSQLEnum.INT2);
                    break;
                case SMALL_INT:
                    convert(model, DtMySQLEnum.SMALL_INT, DtOracleEnum.INTEGER, DtSQLServerEnum.SMALL_INT,
                            DtKingbaseESEnum.SMALL_INT, DtPostgreSQLEnum.INT2);
                    break;
                case INT:
                    convert(model, DtMySQLEnum.INT, DtOracleEnum.INTEGER, DtSQLServerEnum.INT, DtKingbaseESEnum.INTEGER,
                            DtPostgreSQLEnum.INT4);
                    break;
                case BIGINT:
                    convert(model, DtMySQLEnum.BIGINT, DtOracleEnum.BIGINT, DtSQLServerEnum.BIGINT,
                            DtKingbaseESEnum.BIGINT, DtPostgreSQLEnum.INT8);
                    break;
                case CHAR:
                    convert(model, DtMySQLEnum.CHAR, DtOracleEnum.CHAR, DtSQLServerEnum.CHAR, DtKingbaseESEnum.CHAR,
                            DtPostgreSQLEnum.CHAR);
                    break;
                case VARCHAR:
                case VARCHAR2:
                    convert(model, DtMySQLEnum.VARCHAR, DtOracleEnum.NVARCHAR2, DtSQLServerEnum.NVARCHAR,
                            DtKingbaseESEnum.VARCHAR, DtPostgreSQLEnum.VARCHAR);
                    break;
                case TEXT:
                case CLOB:
                    convert(model, DtMySQLEnum.TEXT, DtOracleEnum.CLOB, DtSQLServerEnum.TEXT, DtKingbaseESEnum.TEXT,
                            DtPostgreSQLEnum.TEXT);
                    break;
                case DATE:
                    convert(model, DtMySQLEnum.DATE, DtSQLServerEnum.DATE, DtOracleEnum.DATE, DtKingbaseESEnum.DATE,
                            DtPostgreSQLEnum.DATE);
                    break;
                case DATE_TIME:
                    convert(model, DtMySQLEnum.DATE_TIME, DtOracleEnum.TIMESTAMP, DtSQLServerEnum.DATE_TIME,
                            DtKingbaseESEnum.DATE_TIME, DtPostgreSQLEnum.TIMESTAMP);
                    break;
                case TIME_STAMP:
                    convert(model, DtMySQLEnum.TIMESTAMP, DtOracleEnum.TIMESTAMP, DtSQLServerEnum.TIMESTAMP,
                            DtKingbaseESEnum.TIMESTAMP, DtPostgreSQLEnum.TIMESTAMP);
                    break;
                case TIME:
                    convert(model, DtMySQLEnum.TIME, DtOracleEnum.TIMESTAMP, DtSQLServerEnum.TIME,
                            DtKingbaseESEnum.TIME, DtPostgreSQLEnum.TIME);
                    break;
                case FLOAT:
                    convert(model, DtMySQLEnum.FLOAT, DtOracleEnum.FLOAT, DtSQLServerEnum.FLOAT,
                            DtKingbaseESEnum.FLOAT4, DtPostgreSQLEnum.FLOAT4);
                    break;
                case DOUBLE:
                    convert(model, DtMySQLEnum.DOUBLE, DtOracleEnum.FLOAT, DtSQLServerEnum.FLOAT,
                            DtKingbaseESEnum.FLOAT8, DtPostgreSQLEnum.FLOAT8);
                    break;
                case DECIMAL:
                case DEC:
                    convert(model, DtMySQLEnum.DECIMAL, DtOracleEnum.NUMBER, DtSQLServerEnum.DECIMAL,
                            DtKingbaseESEnum.NUMERIC, DtPostgreSQLEnum.NUMERIC);
                    break;
                default:
            }
            model.setDtDMEnum((DtDMEnum) dtEnum);
            return model;
        }
    },
    KINGBASE(DbBase.KINGBASE_ES) {
        @Override
        public <T extends DtInterface> DtConvertModel<T> getModel(T dtEnum) {
            DtConvertModel<T> model = new DtConvertModel<>();
            switch ((DtKingbaseESEnum) dtEnum) {
                case TINY_INT:
                    convert(model, DtMySQLEnum.TINY_INT, DtOracleEnum.INTEGER, DtSQLServerEnum.TINY_INT,
                            DtDMEnum.TINY_INT, DtPostgreSQLEnum.INT2);
                    break;
                case SMALL_INT:
                    convert(model, DtMySQLEnum.SMALL_INT, DtOracleEnum.INTEGER, DtSQLServerEnum.SMALL_INT,
                            DtDMEnum.SMALL_INT, DtPostgreSQLEnum.INT2);
                    break;
                case INTEGER:
                    convert(model, DtMySQLEnum.INT, DtOracleEnum.INTEGER, DtSQLServerEnum.INT, DtDMEnum.INT,
                            DtPostgreSQLEnum.INT4);
                    break;
                case BIGINT:
                    convert(model, DtMySQLEnum.BIGINT, DtOracleEnum.BIGINT, DtSQLServerEnum.BIGINT, DtDMEnum.BIGINT,
                            DtPostgreSQLEnum.INT8);
                    break;
                case CHAR:
                    convert(model, DtMySQLEnum.CHAR, DtOracleEnum.CHAR, DtSQLServerEnum.CHAR, DtDMEnum.CHAR,
                            DtPostgreSQLEnum.CHAR);
                    break;
                case VARCHAR:
                    convert(model, DtMySQLEnum.VARCHAR, DtOracleEnum.NVARCHAR2, DtSQLServerEnum.NVARCHAR,
                            DtDMEnum.VARCHAR, DtPostgreSQLEnum.VARCHAR);
                    break;
                case TEXT:
                    convert(model, DtMySQLEnum.TEXT, DtOracleEnum.CLOB, DtSQLServerEnum.TEXT, DtDMEnum.TEXT,
                            DtPostgreSQLEnum.TEXT);
                    break;
                case FLOAT4:
                    convert(model, DtMySQLEnum.FLOAT, DtDMEnum.FLOAT, DtOracleEnum.FLOAT, DtSQLServerEnum.FLOAT,
                            DtPostgreSQLEnum.FLOAT4);
                    break;
                case FLOAT8:
                    convert(model, DtMySQLEnum.DOUBLE, DtOracleEnum.FLOAT, DtSQLServerEnum.FLOAT, DtDMEnum.DOUBLE,
                            DtPostgreSQLEnum.FLOAT8);
                    break;
                case NUMERIC:
                    convert(model, DtMySQLEnum.DECIMAL, DtOracleEnum.NUMBER, DtSQLServerEnum.DECIMAL, DtDMEnum.DECIMAL,
                            DtPostgreSQLEnum.NUMERIC);
                    break;
                case TIME:
                    convert(model, DtMySQLEnum.TIME, DtOracleEnum.TIMESTAMP, DtSQLServerEnum.TIME, DtDMEnum.TIME,
                            DtPostgreSQLEnum.TIME);
                    break;
                case DATE:
                    convert(model, DtMySQLEnum.DATE, DtSQLServerEnum.DATE, DtOracleEnum.DATE, DtDMEnum.DATE,
                            DtPostgreSQLEnum.DATE);
                    break;
                case DATE_TIME:
                    convert(model, DtMySQLEnum.DATE_TIME, DtOracleEnum.TIMESTAMP, DtSQLServerEnum.DATE_TIME,
                            DtDMEnum.DATE_TIME, DtPostgreSQLEnum.TIMESTAMP);
                    break;
                case TIMESTAMP:
                    convert(model, DtMySQLEnum.TIMESTAMP, DtOracleEnum.TIMESTAMP, DtSQLServerEnum.TIMESTAMP,
                            DtDMEnum.TIME_STAMP, DtPostgreSQLEnum.TIMESTAMP);
                    break;
                default:
            }
            model.setDtKingbaseESEnum((DtKingbaseESEnum) dtEnum);
            return model;
        }
    },
    POSTGRE(DbBase.POSTGRE_SQL) {
        @Override
        public <T extends DtInterface> DtConvertModel<T> getModel(T dtEnum) {
            DtConvertModel<T> model = new DtConvertModel<>();
            switch ((DtPostgreSQLEnum) dtEnum) {
                case INT2:
                    convert(model, DtMySQLEnum.SMALL_INT, DtOracleEnum.INTEGER, DtSQLServerEnum.SMALL_INT,
                            DtDMEnum.SMALL_INT, DtKingbaseESEnum.SMALL_INT);
                    break;
                case INT4:
                    convert(model, DtMySQLEnum.INT, DtOracleEnum.INTEGER, DtSQLServerEnum.INT, DtDMEnum.INT,
                            DtKingbaseESEnum.INTEGER);
                    break;
                case INT8:
                    convert(model, DtMySQLEnum.BIGINT, DtOracleEnum.BIGINT, DtSQLServerEnum.BIGINT, DtDMEnum.BIGINT,
                            DtKingbaseESEnum.BIGINT);
                    break;
                case CHAR:
                    convert(model, DtMySQLEnum.CHAR, DtOracleEnum.CHAR, DtSQLServerEnum.CHAR, DtDMEnum.CHAR,
                            DtKingbaseESEnum.CHAR);
                    break;
                case VARCHAR:
                    convert(model, DtMySQLEnum.VARCHAR, DtOracleEnum.NVARCHAR2, DtSQLServerEnum.NVARCHAR,
                            DtDMEnum.VARCHAR, DtKingbaseESEnum.VARCHAR);
                    break;
                case TEXT:
                    convert(model, DtMySQLEnum.TEXT, DtOracleEnum.CLOB, DtSQLServerEnum.TEXT, DtDMEnum.TEXT,
                            DtKingbaseESEnum.TEXT);
                    break;
                // ====================浮点===========================*/
                case FLOAT4:
                    convert(model, DtMySQLEnum.FLOAT, DtDMEnum.FLOAT, DtOracleEnum.FLOAT, DtSQLServerEnum.FLOAT,
                            DtKingbaseESEnum.FLOAT4);
                    break;
                case FLOAT8:
                    convert(model, DtMySQLEnum.DOUBLE, DtOracleEnum.FLOAT, DtSQLServerEnum.FLOAT, DtDMEnum.DOUBLE,
                            DtKingbaseESEnum.FLOAT8);
                    break;
                // =================== 定点型 =======================================*/
                case NUMERIC:
                    convert(model, DtMySQLEnum.DECIMAL, DtOracleEnum.NUMBER, DtSQLServerEnum.DECIMAL, DtDMEnum.DECIMAL,
                            DtKingbaseESEnum.NUMERIC);
                    break;
                // =================== 时间日期 =======================================*/
                case TIME:
                    convert(model, DtMySQLEnum.TIME, DtOracleEnum.TIMESTAMP, DtSQLServerEnum.TIME, DtDMEnum.TIME,
                            DtKingbaseESEnum.TIME);
                    break;
                case DATE:
                    convert(model, DtMySQLEnum.DATE, DtSQLServerEnum.DATE, DtOracleEnum.DATE, DtDMEnum.DATE,
                            DtKingbaseESEnum.DATE);
                    break;
                case TIMESTAMP:
                    convert(model, DtMySQLEnum.TIMESTAMP, DtOracleEnum.TIMESTAMP, DtSQLServerEnum.TIMESTAMP,
                            DtDMEnum.TIME_STAMP, DtKingbaseESEnum.TIMESTAMP);
                    break;
                default:
            }
            model.setDtPostgreSQLEnum((DtPostgreSQLEnum) dtEnum);
            return model;
        }
    };
    
    private final String dbType;
    
    /**
     * 获取转换模型
     *
     * @param fromDtEnum 数据类型枚举
     * @return 转换模型
     * @throws DataException ignore
     */
    public static <T extends DtInterface> DtConvertModel<T> getConvertModel(T fromDtEnum) {
        return choose(fromDtEnum.getDbType()).getModel(fromDtEnum);
    }
    
    /* ================================ 内部方法 ================================== */
    
    /**
     * 根据数据获取其转换规则枚举
     *
     * @param dbType 数据库类型
     * @return 转换规则枚举
     * @throws DataException ignore
     */
    private static DtConvertEnum choose(String dbType) {
        for (DtConvertEnum dbMethod : DtConvertEnum.values()) {
            if (dbMethod.getDbType().equals(dbType)) {
                return dbMethod;
            }
        }
        throw new DataException(MsgCode.DB005.get());
    }
    
    /**
     * 根据数据类型枚举获取对应转换模型
     *
     * @param dtEnum 数据类型枚举
     * @return ignore
     */
    protected <T extends DtInterface> DtConvertModel<T> getModel(T dtEnum) {
        return null;
    }
    
    /**
     * 内部特殊转换
     *
     * @param model          转换模型
     * @param convertDtEnums 特殊转换集合
     */
    protected <T extends DtInterface> void convert(DtConvertModel<T> model, DtInterface... convertDtEnums) {
        try {
            // 特殊的转换关系
            for (DtInterface convertDtEnum : convertDtEnums) {
                model.setDtEnum(convertDtEnum);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
