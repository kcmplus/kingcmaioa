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
package com.kingcmaioa.database.sql.enums;

import com.kingcmaioa.database.enums.DbAliasEnum;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.sql.enums.base.SqlFrameBase;
import com.kingcmaioa.database.sql.model.DbStruct;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;
import java.util.Map;

/**
 * 金仓 SQL语句模板
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.3
 * @copyright 高玥贸易有限公司
 * @date 2024/3/17
 */
// @formatter:off
@Getter
@AllArgsConstructor
public enum SqlKingbaseESEnum implements SqlFrameBase {
    /* =============================== 系统语句 ==================================== */
    FIELDS(SqlPostgreSQLEnum.FIELDS.getSqlFrame()) {
        @Override
        public void setStructParams(String table, DbStruct dbStruct, List<String> list) {
            SqlPostgreSQLEnum.FIELDS.setStructParams(table, dbStruct, list);
        }
    },
    TABLES("SELECT DISTINCT t.TABLE_NAME AS " + DbAliasEnum.TABLE_NAME.getAlias() + SqlFrameBase.SQL_KINGBASE
            + DbAliasEnum.TABLE_COMMENT.getAlias() + ", 0 AS " + DbAliasEnum.TABLE_SUM.getAlias() + " FROM\n"
            + "information_schema.TABLES AS t\n" + "LEFT JOIN\n"
            + "(SELECT * FROM PG_DESCRIPTION WHERE OBJSUBID = 0)AS c\n" + "ON\n"
            + "TABLE_NAME::REGCLASS::OID = C.OBJOID\n" + "WHERE\n" + " TABLE_SCHEMA = " + SqlFrameBase.PARAM_SIGN) {
        @Override
        public void setStructParams(String table, DbStruct dbStruct, List<String> list) {
            list.add(dbStruct.getKingBaseDbSchema());
        }
    },
    TABLESANDVIEW("SELECT t.table_name AS " + DbAliasEnum.TABLE_NAME.getAlias() + SqlFrameBase.SQL_KINGBASE
            + DbAliasEnum.TABLE_COMMENT.getAlias() + ",t.table_type AS " + DbAliasEnum.TABLE_TYPE.getAlias()
            + "\n FROM information_schema.TABLES\n" + "\tAS T LEFT JOIN "
            + "(SELECT * FROM PG_DESCRIPTION WHERE OBJSUBID = 0)AS c\n" + "ON\n"
            + "TABLE_NAME::REGCLASS::OID = C.OBJOID\n" + "WHERE\n" + "\tTABLE_SCHEMA = " + SqlFrameBase.PARAM_SIGN) {
        @Override
        public void setStructParams(String table, DbStruct dbStruct, List<String> list) {
            list.add(dbStruct.getKingBaseDbSchema());
        }
    },
    SQL_KINGBASE_ES_ENUM("SELECT t.TABLE_NAME AS " + DbAliasEnum.TABLE_NAME.getAlias() + SqlFrameBase.SQL_KINGBASE
            + DbAliasEnum.TABLE_COMMENT.getAlias() + ", 0 AS " + DbAliasEnum.TABLE_SUM.getAlias() + " FROM\n"
            + "information_schema.TABLES AS t\n" + "LEFT JOIN\n"
            + "(SELECT * FROM PG_DESCRIPTION WHERE OBJSUBID = 0)AS c\n" + "ON\n"
            + "TABLE_NAME::REGCLASS::OID = C.OBJOID\n" + "WHERE\n" + " TABLE_SCHEMA = " + SqlFrameBase.PARAM_SIGN) {
        @Override
        public void setStructParams(String table, DbStruct dbStruct, List<String> list) {
            list.add(dbStruct.getKingBaseDbSchema());
        }
    },
    TABLE(TABLES.sqlFrame + " AND t.TABLE_NAME = " + SqlFrameBase.PARAM_SIGN) {
        @Override
        public void setStructParams(String table, DbStruct dbStruct, List<String> list) {
            list.add(dbStruct.getKingBaseDbSchema());
            list.add(table);
        }
    },
    EXISTS_TABLE("SELECT COUNT (*) AS TOTAL FROM (" + "SELECT t.TABLE_NAME AS " + DbAliasEnum.TABLE_NAME.getAlias()
            + " FROM\n" + "information_schema.TABLES AS t WHERE TABLE_SCHEMA = " + SqlFrameBase.PARAM_SIGN
            + " and t.TABLE_NAME = " + SqlFrameBase.PARAM_SIGN + ") AS COUNT_TAB") {
        @Override
        public void setStructParams(String table, DbStruct dbStruct, List<String> list) {
            list.add(dbStruct.getKingBaseDbSchema());
            list.add(table);
        }
    },
    
    /**
     * 建库
     */
    CREATE_DATABASE("CREATE DATABASE WITH owner=\"{database}\" "),
    DROP_DATABASE("DROP DATABASE \"{database}\""),
    CREATE_SCHEMA("CREATE SCHEMA AUTHORIZATION \"{schema}\""),
    DROP_SCHEMA("DROP SCHEMA \"{schema}\" CASCADE;"),
    
    /*==================== 操作表 ======================*/
    DROP("DROP TABLE {table}"),
    DROP_TABLE(SqlPostgreSQLEnum.DROP_TABLE),
    COMMENT_COLUMN(SqlPostgreSQLEnum.COMMENT_COLUMN),
    COMMENT_TABLE(SqlPostgreSQLEnum.COMMENT_TABLE),
    CREATE(SqlPostgreSQLEnum.CREATE),
    
    /*=============================== ALTER ====================================*/
    CREATE_TABLE(SqlPostgreSQLEnum.CREATE_TABLE.getSqlFrame()) {
        @Override
        public String createIncrement(String sqlFrame, Map<String, String> paramsMap) {
            return SqlPostgreSQLEnum.CREATE_TABLE.createIncrement(sqlFrame, paramsMap);
        }
    },
    ALTER_DROP("ALTER TABLE 《schema》.{table} DROP COLUMN {column}"),
    /**
     * 添加字段
     */
    ALTER_ADD("ALTER TABLE 《schema》.{table} ADD COLUMN {column} {dataType}"),
    /**
     * 修改字段
     */
    ALTER_TYPE("ALTER TABLE 《schema》.{table} ALTER COLUMN {column} TYPE {dataType}"),
    /**
     * 修改: 表名
     */
    RE_TABLE_NAME(SqlPostgreSQLEnum.RE_TABLE_NAME),
    /*=============================== ALTER ====================================*/
    
    INSERT("INSERT INTO 《schema》.{table} (【{column},】) VALUES (【{value},】)");
    // ALTER TABLE flow_taskoperator DROP COLUMN F_DraftData
    
    private final String dbEncode = DbBase.KINGBASE_ES;
    
    private final String sqlFrame;
    
    SqlKingbaseESEnum(SqlFrameBase sqlEnum) {
        this.sqlFrame = sqlEnum.getSqlFrame();
    }
    
}
// @formatter:on
