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
import com.kingcmaioa.util.StringUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;
import java.util.Map;

/**
 * 达梦 SQL语句模板
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.3
 * @copyright 高玥贸易有限公司
 * @date 2024/3/17
 */
// @formatter:off
@Getter
@AllArgsConstructor
public enum SqlDMEnum implements SqlFrameBase {
    
    /* =============================== 系统语句 ==================================== */
    FIELDS(
            "SELECT \n"
                    + "\tA.COLUMN_NAME AS " + DbAliasEnum.FIELD.getAlias() + ",\n"
                    + "\tA.DATA_TYPE AS " + DbAliasEnum.DATA_TYPE.getAlias() + ",\n"
                    + "\tA.DATA_LENGTH AS " + DbAliasEnum.CHAR_LENGTH.getAlias() + ",\n"
                    + "\tA.DATA_PRECISION AS " + DbAliasEnum.NUM_PRECISION.getAlias() + ",\n"
                    + "\tA.DATA_SCALE AS " + DbAliasEnum.NUM_SCALE.getAlias() + ",\n"
                    + "\tCASE WHEN E.CONSTRAINT_TYPE IS NOT NULL THEN '1' ELSE '0' END AS " + DbAliasEnum.PRIMARY_KEY.getAlias() + ",\n"
                    + "\tCASE A.NULLABLE WHEN 'N' THEN '0' ELSE '1' END AS " + DbAliasEnum.ALLOW_NULL.getAlias() + ",\n"
                    + "\tB.COMMENTS AS " + DbAliasEnum.FIELD_COMMENT.getAlias() + ",\n"
                    + "\tH.IS_AUTO AS " + DbAliasEnum.AUTO_INCREMENT.getAlias() + "\n"
                    + "FROM \n"
                    + "\tALL_TAB_COLUMNS A -- 表&字段 OWNER、TABLE_NAME、COLUMN_NAME_\t\n"
                    + "LEFT JOIN \n"
                    + "\tALL_COL_COMMENTS B -- 字段注释 TABLE_NAME、COLUMN_NAME\n"
                    + "ON \n"
                    + "\tA.OWNER = B.SCHEMA_NAME AND A.TABLE_NAME = B.TABLE_NAME AND A.COLUMN_NAME = B.COLUMN_NAME \n"
                    + "LEFT JOIN \n"
                    + "\t(\n"
                    + "\t\tSELECT \n"
                    + "\t\t\tC.OWNER, C.TABLE_NAME, C.COLUMN_NAME, D.CONSTRAINT_TYPE  \n"
                    + "\t\tFROM \n"
                    + "\t\t\tALL_CONS_COLUMNS C\n"
                    + "\t\tLEFT JOIN \n"
                    + "\t\t\tALL_CONSTRAINTS D \n"
                    + "\t\tON \n"
                    + "\t\t\tC.CONSTRAINT_NAME = D.CONSTRAINT_NAME AND D.CONSTRAINT_TYPE = 'P'\n"
                    + "\t\tWHERE\n"
                    + "\t\t\tC.OWNER = " + SqlFrameBase.PARAM_SIGN + "\n"
                    + "\t\t\tAND C.TABLE_NAME = " + SqlFrameBase.PARAM_SIGN + "\n"
                    + "\t) E\n"
                    + "ON\n"
                    + "\tA.OWNER = E.OWNER AND A.TABLE_NAME = E.TABLE_NAME AND A.COLUMN_NAME = E.COLUMN_NAME \n"
                    + "LEFT JOIN \n"
                    + "\t(\n"
                    + "\t\tSELECT F.NAME, DECODE(F.INFO2,1,'1','0') AS IS_AUTO FROM SYS.SYSCOLUMNS F WHERE ID ="
                    + "\t( SELECT OBJECT_ID FROM DBA_OBJECTS G WHERE \n"
                    + "\t\t\tG.OWNER = " + SqlFrameBase.PARAM_SIGN + "\n"
                    + "\t\t\tAND G.OBJECT_NAME = " + SqlFrameBase.PARAM_SIGN + "\n"
                    + "\t\t\tAND G.OBJECT_TYPE = 'TABLE') \n"
                    + "\t) H\n"
                    + "ON \n"
                    + "\tA.COLUMN_NAME = H.NAME \n"
                    + "WHERE\n"
                    + "  A.OWNER = " + SqlFrameBase.PARAM_SIGN + "\n"
                    + "\tAND A.TABLE_NAME = " + SqlFrameBase.PARAM_SIGN + "\n"
                    + "\tORDER BY A.COLUMN_ID"
    ) {
        @Override
        public void setStructParams(String table, DbStruct dbStruct, List<String> list) {
            list.add(dbStruct.getDmDbSchema());
            list.add(table);
            list.add(dbStruct.getDmDbSchema());
            list.add(table);
            list.add(dbStruct.getDmDbSchema());
            list.add(table);
        }
    },
    TABLES(
                    // 作用:DBMS_STATS.GATHER_TABLE_STATS统计表,列,索引的统计信息（默认参数下是对表进行直方图信息收集，
                    // 包含该表的自身-表的行数、数据块数、行长等信息；列的分析--列值的重复数、列上的空值、数据在列上的分布情况；
                    // 索引的分析-索引页块的数量、索引的深度、索引聚合因子）.
                    // "dbms_stats.GATHER_SCHEMA_stats (" + SqlFrameBase.PARAM_SIGN +");\n" +
                    "SELECT\n"
                    + "ut.TABLE_NAME " + DbAliasEnum.TABLE_NAME.getAlias() + ",utc.COMMENTS " + DbAliasEnum.TABLE_COMMENT.getAlias() + "\n"
                    + ",ut.num_rows " + DbAliasEnum.TABLE_SUM.getAlias() + "\n"
                    + "FROM ALL_TABLES AS ut\n"
                    + "LEFT JOIN\n"
                    + "all_tab_comments AS utc\n"
                    + "ON\n"
                    + "ut.TABLE_NAME = utc.TABLE_NAME AND ut.OWNER = utc.OWNER\n"
                    + "WHERE ut.OWNER = " + SqlFrameBase.PARAM_SIGN + "\n"
                    + "ORDER BY F_TABLE_NAME;"
    ) {
        @Override
        public void setStructParams(String table, DbStruct dbStruct, List<String> list) {
            list.add(dbStruct.getDmDbSchema());
        }
    },
    TABLESANDVIEW(
            // 作用:DBMS_STATS.GATHER_TABLE_STATS统计表,列,索引的统计信息（默认参数下是对表进行直方图信息收集，
            // 包含该表的自身-表的行数、数据块数、行长等信息；列的分析--列值的重复数、列上的空值、数据在列上的分布情况；
            // 索引的分析-索引页块的数量、索引的深度、索引聚合因子）.
            // "dbms_stats.GATHER_SCHEMA_stats (" + SqlFrameBase.PARAM_SIGN +");\n" +
            " select\t" 
                    + "TABLE_NAME as " + DbAliasEnum.TABLE_NAME.getAlias()
                    + ",'TABLE' as " + DbAliasEnum.TABLE_TYPE.getAlias() + " from all_tab_comments WHERE owner = " + SqlFrameBase.PARAM_SIGN + "\n"
                    + " UNION\n"
                    + " select\t view_name as " + DbAliasEnum.TABLE_NAME.getAlias()
                    + ",'VIEW' as " + DbAliasEnum.TABLE_TYPE.getAlias() + " from all_views WHERE owner = " + SqlFrameBase.PARAM_SIGN
    ) {
        @Override
        public void setStructParams(String table, DbStruct dbStruct, List<String> list) {
            list.add(dbStruct.getDmDbSchema());
            list.add(dbStruct.getPostGreDbSchema());
        }
    },
    TABLE(TABLES.sqlFrame.replace("ORDER BY", "AND ut.TABLE_NAME = " + SqlFrameBase.PARAM_SIGN + " ORDER BY")) {
        @Override
        public void setStructParams(String table, DbStruct dbStruct, List<String> list) {
            list.add(dbStruct.getDmDbSchema());
            list.add(table);
        }
    },
    EXISTS_TABLE(
            "SELECT COUNT (*) AS TOTAL FROM ("
                    + "SELECT\n"
                    + "ut.TABLE_NAME " + DbAliasEnum.TABLE_NAME.getAlias() + " FROM ALL_TABLES AS ut\n"
                    + "WHERE ut.OWNER = " + SqlFrameBase.PARAM_SIGN
                    + " and ut.TABLE_NAME = " + SqlFrameBase.PARAM_SIGN
                    + ") AS TOTAL"
    ) {
        @Override
        public void setStructParams(String table, DbStruct dbStruct, List<String> list) {
            list.add(dbStruct.getDmDbSchema());
            list.add(table);
        }
    },
    
    /* =============================== 定义语句 ==================================== */
    // （Data Definition Language）简称 DDL：用来建立数据库、数据库对象和定义列的命令。包括：create、alter、drop
    /*=============================== ALTER ====================================*/
    CREATE_TABLE("<CREATE> <TABLE> {table}<(>\n" + "【{column} {dataType} [[NOT] [NULL]] [<DEFAULT> {defaultValue}] 】"
            + "\n{primarykeys}" + "\n<)>") {
        @Override
        public String createIncrement(String sqlFrame, Map<String, String> paramsMap) {
            // 自增标识：IDENTITY(1, 1)
            if (StringUtil.isNotEmpty(paramsMap.get("[AUTO_INCREMENT]"))) {
                sqlFrame = super.createIncrement(sqlFrame, paramsMap)
                        .replace("{dataType}", "{dataType} IDENTITY(1, 1)");
                String openIdentity = OPEN_IDENTITY.sqlFrame.replace("{table}", paramsMap.get("{table}"))
                        .replace("<ON|OFF>", "ON");
                return sqlFrame + ";\n" + openIdentity;
            }
            return sqlFrame;
        }
        
    },
    OPEN_IDENTITY("SET IDENTITY_INSERT {table} <ON|OFF>"),
    ALTER_DROP("ALTER TABLE 《schema》.{table} DROP COLUMN {column}"),
    /**
     * 添加字段
     */
    ALTER_ADD("ALTER TABLE 《schema》.{table} ADD {column} {dataType}"),
    /**
     * 修改字段
     */
    ALTER_TYPE("ALTER TABLE 《schema》.{table} <MODIFY> {column} {dataType}"),
    /**
     * 修改表名
     */
    ALTER_TABLE_NAME("ALTER TABLE 《schema》.{table} ALTER column {oldColumn} RENAME TO {newColumn};"),
    
    
    /* =============================== DML操作语句 ==================================== */
    // （Data Manipulation Language）简称 DML：用来操纵数据库中数据的命令。包括：select、insert、update、delete。
    
    DB_TIME_SQL("select to_char(sysdate,'yyyy-mm-dd hh24:mi:ss') as TIME "),
    INSERT("INSERT INTO 《schema》.{table} (【{column},】) VALUES (【{value},】)"),
    /**
     *
     */
    CREATE_SCHEMA("CREATE SCHEMA \"{schema}\";"),
    DROP_SCHEMA("DROP SCHEMA \"{schema}\" RESTRICT"),
    DROP_TABLE(SqlPostgreSQLEnum.DROP_TABLE),
    COMMENT_COLUMN(SqlPostgreSQLEnum.COMMENT_COLUMN),
    COMMENT_TABLE(SqlPostgreSQLEnum.COMMENT_TABLE),
    CREATE(SqlPostgreSQLEnum.CREATE),
    
    
    
    /*=============================== 其他 ====================================*/;
    
    private final String dbEncode = DbBase.DM;
    
    private final String sqlFrame;
    
    SqlDMEnum(SqlFrameBase sqlEnum) {
        this.sqlFrame = sqlEnum.getSqlFrame();
    }
    
}
// @formatter:on
