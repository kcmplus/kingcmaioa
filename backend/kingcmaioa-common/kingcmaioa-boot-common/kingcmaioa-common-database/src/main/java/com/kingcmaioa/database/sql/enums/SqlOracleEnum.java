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

import java.util.Arrays;
import java.util.List;

/**
 * Oracle SQL语句模板
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.3
 * @copyright 高玥贸易有限公司
 * @date 2024/3/30
 */
// @formatter:off
@Getter
@AllArgsConstructor
public enum SqlOracleEnum implements SqlFrameBase {
    
    /* =============================== 系统语句 ==================================== */
    FIELDS(
            "SELECT \n"
                    + "\tA.COLUMN_NAME AS " + DbAliasEnum.FIELD.getAlias() + ",\n"
                    + "\tA.DATA_TYPE AS " + DbAliasEnum.DATA_TYPE.getAlias() + ",\n"
                    + "\tA.DATA_LENGTH AS " + DbAliasEnum.CHAR_LENGTH.getAlias() + ",\n"
                    + "\tA.DATA_PRECISION AS " + DbAliasEnum.NUM_PRECISION.getAlias() + ",\n"
                    + "\tA.DATA_SCALE AS " + DbAliasEnum.NUM_SCALE.getAlias() + ",\n"
                    + "\tCASE WHEN (\n"
                    + "\tSELECT D.CONSTRAINT_TYPE AS CONSTRAINT_TYPE FROM ALL_CONS_COLUMNS C,ALL_CONSTRAINTS D \n"
                    + "\tWHERE C.CONSTRAINT_NAME = D.CONSTRAINT_NAME AND D.CONSTRAINT_TYPE = 'P' AND C.OWNER = A.OWNER AND C.TABLE_NAME = A.TABLE_NAME AND C.COLUMN_NAME = A.COLUMN_NAME\n"
                    + "\t) IS NOT NULL THEN '1' ELSE '0' END AS " + DbAliasEnum.PRIMARY_KEY.getAlias() + ",\n"
                    + "\tCASE A.NULLABLE WHEN 'N' THEN '0' ELSE '1' END AS " + DbAliasEnum.ALLOW_NULL.getAlias() + ",\n"
                    + "\t(SELECT COUNT(*) FROM ALL_TRIGGERS WHERE TABLE_NAME = A.TABLE_NAME AND TABLE_OWNER = A.OWNER AND INSTR(TRIGGER_NAME, 'AUTO_') >0) AS " + DbAliasEnum.AUTO_TRIGGER.getAlias() + ",\n"
                    + "\tB.COMMENTS AS " + DbAliasEnum.FIELD_COMMENT.getAlias() + "\n"
                    + "FROM \n"
                    + "\tALL_TAB_COLUMNS A -- 表&字段 OWNER、TABLE_NAME、COLUMN_NAME_\t\n"
                    + "LEFT JOIN \n"
                    + "\tALL_COL_COMMENTS B -- 字段注释 TABLE_NAME、COLUMN_NAME\n"
                    + "ON \n"
                    + "\tA.OWNER = B.OWNER AND A.TABLE_NAME = B.TABLE_NAME AND A.COLUMN_NAME = B.COLUMN_NAME \n"
                    + "WHERE\n"
                    + "  A.OWNER = " + SqlFrameBase.PARAM_SIGN + "\n"
                    + "\tAND A.TABLE_NAME = " + SqlFrameBase.PARAM_SIGN
                    + "\t ORDER BY A.COLUMN_ID"
    ) {
        @Override
        public void setStructParams(String table, DbStruct dbStruct, List<String> list) {
            list.add(dbStruct.getOracleDbSchema());
            list.add(table);
        }
    },
    TABLES("SELECT atcs.table_name " + DbAliasEnum.TABLE_NAME.getAlias() + ", atcs.comments " + DbAliasEnum.TABLE_COMMENT.getAlias() + ", ats.num_rows " + DbAliasEnum.TABLE_SUM.getAlias() + "\n"
            + "FROM all_tab_comments atcs,all_tables ats WHERE atcs.table_name = ats.table_name AND ats.owner = atcs.owner AND ats.owner = " + SqlFrameBase.PARAM_SIGN
    ) {
        @Override
        public void setStructParams(String table, DbStruct dbStruct, List<String> list) {
            list.add(dbStruct.getOracleDbSchema());
        }
    },
    TABLESANDVIEW(
            "SELECT\n"
                    + "\tatcs.table_name " + DbAliasEnum.TABLE_NAME.getAlias() + ",\n"
                    + "\tatcs.comments " + DbAliasEnum.TABLE_COMMENT.getAlias() + ",\n"
                    + "\tatcs.table_type " + DbAliasEnum.TABLE_TYPE.getAlias() + " \n"
                    + "FROM\n"
                    + "\tall_tab_comments atcs\n"
                    + "\tLEFT JOIN all_views alv ON alv.owner = atcs.owner \n"
                    + "WHERE\n"
                    + "\tatcs.owner = " + SqlFrameBase.PARAM_SIGN
    
    ) {
        @Override
        public void setStructParams(String table, DbStruct dbStruct, List<String> list) {
            list.add(dbStruct.getOracleDbSchema());
        }
    },
    TABLE(
            TABLES.sqlFrame + " AND ats.TABLE_NAME = " + SqlFrameBase.PARAM_SIGN
    ) {
        @Override
        public void setStructParams(String table, DbStruct dbStruct, List<String> list) {
            list.add(dbStruct.getOracleDbSchema());
            list.add(table);
        }
    },
    EXISTS_TABLE(
            "SELECT COUNT(*) AS TOTAL FROM ALL_TABLES WHERE OWNER =  UPPER(" + SqlFrameBase.PARAM_SIGN + ") AND  TABLE_NAME = UPPER(" + SqlFrameBase.PARAM_SIGN + ")"
    ) {
        @Override
        public void setStructParams(String table, DbStruct dbStruct, List<String> list) {
            list.add(dbStruct.getOracleDbSchema());
            list.add(table);
        }
    },
    
    
    /* =============================== 定义语句 ==================================== */
    // （Data Definition Language）简称 DDL：用来建立数据库、数据库对象和定义列的命令。包括：create、alter、drop
    
    CREATE_TABLE(
            "<CREATE> <TABLE> {table} <(>\n"
                    + "【{column} {dataType} [[NOT] [NULL]] [<DEFAULT> {defaultValue}] 】"
                    + "\n{primarykeys}"
                    + "\n<)>"
    ) {
    
    
    },
    // 添加自增
    CREATE_AUTO_INCREMENT(
            "CREATE SEQUENCE {table}_seq\n"
                    + "INCREMENT by 1\n"
                    + "START WITH 1\n"
                    + "NOMAXVALUE\n"
                    + "NOCYCLE\n"
                    + "NOCACHE"
    ),
    // 添加自增触发器（1、结尾需要用斜杠/，;代表行结束，/代表块结束。2、触发器与序列名字长度有限制）
    // select 1 from dual：用来做过渡;封号
    CREATE_AUTO_INCREMENT_TRIGGER(
            "CREATE OR REPLACE TRIGGER AUTO_{table}_tg\n"
                    + "BEFORE INSERT ON {table}\n"
                    + "FOR EACH ROW\n"
                    + "BEGIN\n"
                    + "\tSELECT {table}_seq.NEXTVAL INTO :new.{autoInc_field} FROM dual;\n"
                    + "END;"
    ),
    DROP_SEQ(
            "DROP sequence {seqName}"
    ),
    DROP_TRIGGER(
            "DROP trigger {triggerName}"
    ),
    CREATE(
            "CREATE TABLE 《schema》.{table}(\n"
                    + "【  "
                    + "1:(PRIMARY KEY ({primaryColumn}))|"
                    + "2:({column} {dataType} [[NOT] [NULL]] [DEFAULT {defaultValue}])"
                    + ",\n】)"
    ),
    DROP_TABLE("DROP TABLE {table}"),
    /**
     * 注意：Oracle DDL:COMMENT 无法在Mybatis Mapper.xml里面使用?占位符
     * 会出现：ORA-01780: 要求文字字符串
     */
    COMMENT_TABLE("COMMENT ON TABLE 《schema》.{table} IS '{comment}'"),
    COMMENT_COLUMN("COMMENT ON COLUMN 《schema》.{table}.{column} IS '{comment}'"),
    DROP_COLUMN("ALTER TABLE 《schema》.{table} DROP COLUMN {column}"),
    ADD_COLUMN("ALTER TABLE 《schema》.{table} ADD {column} {dataType}"),
    MODIFY_TYPE("ALTER TABLE 《schema》.{table} ALTER COLUMN {column} TYPE {dataType}"),
    ALTER_TABLE("ALTER TABLE 《schema》.{oldTable} RENAME TO {newTable}"),
    
    /* =============================== DML操作语句 ==================================== */
    /* （Data Manipulation Language）简称 DML：用来操纵数据库中数据的命令。包括：select、insert、update、delete。
        注意：有一些Oracle版本中的语法子查询不支持别名关键词 AS */
    /*=============================== ALTER ====================================*/
    ORDER_PAGE(
            "SELECT * FROM "
                    + "(SELECT KINGCMAIOA_TEMP.*, ROWNUM KINGCMAIOA_RowNo "
                    + "FROM "
                    + "({selectSql}) KINGCMAIOA_TEMP "
                    + "ORDER BY {orderColumn} [DESC]) KINGCMAIOA_TAB "
                    + "WHERE KINGCMAIOA_TAB.KINGCMAIOA_RowNo BETWEEN {beginIndex} AND {endIndex}"
    ),
    DB_TIME_SQL("select to_char(sysdate,'yyyy-mm-dd hh24:mi:ss') as TIME from dual"),
    INSERT("INSERT INTO 《schema》.{table} (【{column},】) VALUES (【{value},】)"),
    /**
     * 【注意：Oracle所有插入字符，也就是''之间的内容都会隐式转成varchar2类型，都不得超过4000】
     * 尾部用;结尾，不然会报错
     */
    CLOB_INSERT(
            "DECLARE\n"
                    + "\tclobVal {table}.{column}%TYPE;\n"
                    + "BEGIN\t\n"
                    + "\tclobVal := '{value}';\n"
                    + "INSERT INTO {table} (【{clobColumn},{column},】) VALUES (【{clobVal},{value},】);\n"
                    + "END"
    ),
    CLOB_UPDATE(
            "DECLARE \n"
                    + "-- 此表为：{table}\n"
                    + "\tv_context NCLOB;\n"
                    + "BEGIN\n"
                    + "\tDBMS_LOB.CREATETEMPORARY(v_context,TRUE);\n"
                    + "\t【DBMS_LOB.APPEND(v_context, '{context}');】\n"
                    + "\tUPDATE {table} SET {column} = v_context WHERE {key} = '{value}';\n"
                    + "END"
    ) {
        public String getFastSql(List<String> values) {
            String sql = this.getSqlFrame();
            List<String> keys = Arrays.asList(
                    "{table}",
                    "{column}",
                    "\t【DBMS_LOB.APPEND(v_context, '{context}');】\n",
                    "{key}",
                    "{value}"
            );
            for (int i = 0; i < values.size(); i++) {
                if (values.get(i) != null) {
                    sql = sql.replace(keys.get(i), values.get(i));
                }
            }
            return sql;
        }
        
    },
    CLOB_APPEND("DBMS_LOB.APPEND(v_context, '{context}')"),
    BLOB_UPDATE(
            "DECLARE \n"
                    + "-- 此表为：{table}\n"
                    + "\tv_context BLOB;\n"
                    + "BEGIN\n"
                    + "\tDBMS_LOB.CREATETEMPORARY(v_context,TRUE);\n"
                    + "\t【DBMS_LOB.APPEND(v_context, HEXTORAW('{context}'))】\n"
                    + "\tUPDATE {table} SET {column} = v_context WHERE {key} = '{value}';\n"
                    + "END"
    ) {
        public String getFastSql(List<String> values) {
            String sql = this.getSqlFrame();
            List<String> keys = Arrays.asList(
                    "{table}",
                    "{column}",
                    "\t【DBMS_LOB.APPEND(v_context, HEXTORAW('{context}'))】\n",
                    "{key}",
                    "{value}"
            );
            for (int i = 0; i < values.size(); i++) {
                if (values.get(i) != null) {
                    sql = sql.replace(keys.get(i), values.get(i));
                }
            }
            return sql;
        }
        
    },
    BLOB_APPEND("DBMS_LOB.APPEND(v_context, HEXTORAW('{context}'))"),
    /* =============================== 其他 ==================================== */
    /**
     * oracle 时间格式转换
     */
    TO_TIME("TO_DATE('{datetime}','YYYY-MM-DD HH24:MI:SS')"),
    /**
     * 查看现有表空间信息
     */
    SELECT_TABLESPACE("SELECT TABLESPACE_NAME,FILE_ID,FILE_NAME,round(bytes/(1024*1024),0) total_space FROM DBA_DATA_FILES ORDER BY TABLESPACE_NAME"),
    /**
     * 创建临时表空间
     */
    CREATE_TEMP_TABLESPACE("CREATE TEMPORARY TABLESPACE UQSM_TEMP TEMPFILE '/{path}/{tempTablespaceName}.dbf' "
            + "size 8000m autoextend on next 50m maxsize unlimited extent management local;"),
    /**
     * 创建表空间
     */
    CREATE_TABLESPACE("\n" + "CREATE TABLESPACE UQSM_DATA LOGGING DATAFILE '/{path}/{tempTablespaceName}.dbf' "
            + "SIZE 8000m autoextendon next 50M maxsize unlimited extent management local;\n"),
    /**
     * 创建用户
     */
    CREATE_USER(
            "CREATE USER {user} IDENTIFIED BY {password} DEFAULT TABLESPACE {tablespace} TEMPORARY TABLESPACE {tempTablespace}"),
    /**
     * 删除用户
     */
    DROP_USER("DROP USER {user}"),
    /**
     * 给用户授予权限
     */
    GRANT_ROLE("GRANT connect,RESOURCE,dba to {user};"),
    /**
     * 修改用户的密码
     */
    ALTER_USER_PASSWORD("ALTER USER {user} IDENTIFIED BY {password}");
    
    private final String sqlFrame;
    
    private final String dbEncode = DbBase.ORACLE;
    
    public String getFastSql() {
        return this.getSqlFrame();
    }
    
}
// @formatter:on
