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
package com.kingcmaioa.util;

import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.source.impl.DbSQLServer;
import com.kingcmaioa.database.util.ConnUtil;
import com.kingcmaioa.database.util.DataSourceUtil;
import com.kingcmaioa.database.util.DbTypeUtil;
import com.kingcmaioa.util.context.SpringContext;
import com.kingcmaioa.util.model.RuleModel;
import lombok.Cleanup;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import javax.sql.DataSource;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.sql.*;
import java.util.Date;
import java.util.*;
import java.util.function.Consumer;

@Slf4j
public class CreateDataUtil {

    /**
     * 创建数据库
     *
     * @param dbValue  配置内容
     * @param initDbName 初始库
     * @param newDbName   创建库名
     * @return
     */
    public static boolean createData(DataSourceUtil dbValue, String initDbName, String newDbName, String filePath, SsoUtil ssoUtil, String tenantId, Consumer<String> dbNameCallback) {
        boolean flag = false;
        Connection conn = null;
        try {
            String initDbSchema = "";
            conn = ConnUtil.getConn(dbValue.getUserName(), dbValue.getPassword(), ConnUtil.getUrl(dbValue, initDbName));
            if (dbValue.getDbType().equals(DbBase.ORACLE)) {
                //Oracle 12C开始创建用户需要在用户名前面加C##
                int version = conn.getMetaData().getDatabaseMajorVersion();
                if (version > 11) {
                    newDbName = "C##" + newDbName;
                    dbNameCallback.accept(newDbName);;
                }
            }
            // 得到创库SQL
            String sql = createDataSql(dbValue.getDbType(), newDbName, dbValue.getPassword());
            String[] split0 = sql.split(";");
            for (String sqlPart : split0) {
                JdbcUtil.custom(conn, sqlPart);
            }
            
            if (dbValue.getDbType().equals(DbBase.MYSQL)) {
                conn.setCatalog(newDbName);
                String fileSql = readFile(dbValue, initDbName, filePath, null);
                JdbcUtil.custom(conn, fileSql);
            }else if (dbValue.getDbType().equals(DbBase.SQL_SERVER)) {
                conn.setCatalog(newDbName);
                String dbSchema =
                        StringUtil.isEmpty(dbValue.getDbSchema()) ? DbSQLServer.DEF_SCHEMA : dbValue.getDbSchema();
                String fileSql = readFile(dbValue, initDbName + "." + dbSchema, filePath, null);
                JdbcUtil.custom(conn, fileSql);
            }else if (dbValue.getDbType().equals(DbBase.POSTGRE_SQL) || dbValue.getDbType().equals(DbBase.KINGBASE_ES)) {
                conn.setSchema(newDbName);
                initDbSchema = StringUtil.isNotEmpty(dbValue.getDbSchema()) ? dbValue.getDbSchema() : "public";
                String fileSql = readFile(dbValue, initDbSchema, filePath, null);
                JdbcUtil.custom(conn, fileSql);
            } else if (dbValue.getDbType().equals(DbBase.DM)) {
                conn.setSchema(newDbName);
                String fileSql = readFile(dbValue, initDbName, filePath, null);
                String[] split1 = fileSql.split(";\n");
                for (String sqlPart : split1) {
                    if(StringUtil.isEmpty(sqlPart)) {
                        continue;
                    }
                    if(sqlPart.contains("CREATE OR REPLACE TRIGGER")){
                        sqlPart += ";";
                    }
                    if(sqlPart.startsWith("/\n")){
                        sqlPart = sqlPart.substring(2);
                    }
                    JdbcUtil.custom(conn, sqlPart);
                }
            } else if (dbValue.getDbType().equals(DbBase.ORACLE)) {
                conn.setSchema(newDbName);
                String fileSql = readFile(dbValue, initDbName, filePath, null);
                String[] split1 = fileSql.split(";\n");
                for (String sqlPart : split1) {
                    if(StringUtil.isEmpty(sqlPart)) {
                        continue;
                    }
                    if(sqlPart.contains("CREATE OR REPLACE TRIGGER")){
                        sqlPart += ";";
                    }
                    if(sqlPart.startsWith("/\n")){
                        sqlPart = sqlPart.substring(2);
                    }
                    JdbcUtil.custom(conn, sqlPart);
                }
            } else{
                throw new RuntimeException("未知数据库");
            }
            if(ssoUtil.isEnabled() && StringUtil.isNotEmpty(tenantId)){
                boolean maxKeyFlag = ssoUtil.createdMaxkey(tenantId);
                if(!maxKeyFlag){
                    throw new RuntimeException("同步maxkey租户信息错误");
                }
            }
            flag = true;
        } catch (Exception e) {
            try {
                // 得到删库语句
                JdbcUtil.custom(conn, dropDataSQL(dbValue.getDbType(), newDbName));
            } catch (Exception e1) {
            }
            log.error("初始化数据库异常：" + e.getMessage());
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (Exception e) {
                }
            }
        }
        return flag;
    }

    /**
     * 得到删库语句
     *
     * @param dbType
     * @param dbName
     * @return
     */
    private static String dropDataSQL(String dbType, String dbName) {
        String sql = "";
        if (dbType.equalsIgnoreCase(DbBase.MYSQL)) {
            sql = "DROP DATABASE " + dbName;
        } else if (dbType.equalsIgnoreCase(DbBase.SQL_SERVER)) {
            sql = "DROP DATABASE " + dbName;
        } else if (dbType.equalsIgnoreCase(DbBase.ORACLE)) {
            sql = "DROP USER " + dbName + " CASCADE";
        } else if (dbType.equalsIgnoreCase(DbBase.DM)) {
            sql = "DROP USER " + dbName + " CASCADE";
        } else if (dbType.equalsIgnoreCase(DbBase.KINGBASE_ES)) {
            sql = "DROP SCHEMA " + dbName;
        } else if (dbType.equalsIgnoreCase(DbBase.POSTGRE_SQL)) {
            sql = "DROP SCHEMA " + dbName;
        }
        return sql;
    }

    /**
     * 得到创库语句
     * @param dbType
     * @param dbName
     * @return
     */
    private static String createDataSql(String dbType, String dbName, String password) {
        String sql = "";
        if (dbType.equalsIgnoreCase(DbBase.MYSQL)) {
            sql = "CREATE DATABASE " + dbName + " CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci";
        } else if (dbType.equalsIgnoreCase(DbBase.SQL_SERVER)) {
            sql = "CREATE DATABASE " + dbName + " COLLATE Chinese_PRC_CI_AS";
        } else if (dbType.equalsIgnoreCase(DbBase.ORACLE)) {
            sql = "CREATE USER " + dbName + " IDENTIFIED BY " + dbName + "pwd" + " ;grant connect,resource to " + dbName + ";" + "grant unlimited tablespace to " + dbName;
        } else if (dbType.equalsIgnoreCase(DbBase.DM)) {
            sql = "CREATE USER " + dbName + " IDENTIFIED BY " + dbName + "pwd" + " ;grant Resource to " + dbName + ";" + "grant unlimited tablespace to " + dbName;
        } else if (dbType.equalsIgnoreCase(DbBase.KINGBASE_ES)) {
            sql = "CREATE SCHEMA " + dbName;
        } else if (dbType.equalsIgnoreCase(DbBase.POSTGRE_SQL)) {
            sql = "CREATE SCHEMA " + dbName;
        }
        return sql;
    }




    /**
     * @param dbValue 配置内容
     * @param dbName  创建库名
     * @return
     */
    private static String readFile(DataSourceUtil dbValue, String dbName, String filePath, String initData) {
        String fileName = "";
        if (DbBase.MYSQL.equalsIgnoreCase(dbValue.getDbType())) {
            fileName = "KINGCMAIOA-MySQL.sql";
        } else if (DbBase.SQL_SERVER.equalsIgnoreCase(dbValue.getDbType())) {
            fileName = "KINGCMAIOA-SQLServer.sql";
        } else if (DbBase.ORACLE.equalsIgnoreCase(dbValue.getDbType())) {
            fileName = "KINGCMAIOA-Oracle.sql";
        } else if (DbBase.KINGBASE_ES.equalsIgnoreCase(dbValue.getDbType())) {
            fileName = "KINGCMAIOA-KingbaseES.sql";
        } else if (DbBase.DM.equalsIgnoreCase(dbValue.getDbType())) {
            fileName = "KINGCMAIOA-DM.sql";
        } else if (DbBase.POSTGRE_SQL.equalsIgnoreCase(dbValue.getDbType())) {
            fileName = "KINGCMAIOA-PostgreSQL.sql";
        }
        File file = new File(filePath + fileName);
        if(!file.exists() || !file.isFile()){
            throw new RuntimeException("脚本文件不存在");
        }
        String result = "";
        if (file.isFile()) {
            result = getFile(file);
        }
        result = result.replace("${dbName}", dbName);
        //        // 如果是postgre的情况下需要判断是否需要处理初始模式参数，如需处理则将"public"替换成{schema}
//        if (dbValue.getDriverClassName().contains("postgresql")) {
//            String dbSchema = StringUtils.isNotEmpty(dbValue.getSchema()) ? dbValue.getSchema() : "\"public\"";
//            result = result.replaceAll("\\{schema}", dbSchema);
//        }
        // 参数替换
        if (dbValue.getDbType().equals("Oracle")) {
            result = result.replaceAll("\\{schema}", dbName);
            result = result.replaceAll("\\{suffix}", UUID.randomUUID().toString().substring(0, 5));
            result = result.replaceAll("\\{initSchema}", initData);
        }
        return result;
    }

    /**
     * 读取文件的内容
     *
     * @param file 想要读取的文件对象
     * @return 返回文件内容
     */
    private static String getFile(File file) {
        StringBuilder result = new StringBuilder();
        try {
            BufferedReader br = new BufferedReader( new FileReader(file));
            String line;
            while ((line = br.readLine()) != null ) {
                result.append(line + "\n");
            }
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result.toString();
    }

    /**
     * 随机生成包含大小写字母及数字的字符串
     *
     * @param length 长度
     * @return 字母数字随机数
     */
    public static String getStringRandom(int length) {
        String val = "";
        Random random = new Random();
        //参数length，表示生成几位随机数
        for (int i = 0; i < length; i++) {
            String charOrNum = random.nextInt(2) % 2 == 0 ? "char" : "num";
            //输出字母还是数字
            if ("char".equalsIgnoreCase(charOrNum)) {
                //默认小写
                int temp = 97;//random.nextInt(2) % 2 == 0 ? 65 : 97;
                val += (char) (random.nextInt(26) + temp);
            } else if ("num".equalsIgnoreCase(charOrNum)) {
                val += String.valueOf(random.nextInt(10));
            }
        }
        return val;
    }

    /**
     * 删除库
     *
     * @param dbValue 数据源配置
     * @param dbName  数据库名称
     */
    public static void deleteDatabase(DataSourceUtil dbValue, String dbName) {
        try {
            @Cleanup Connection conn = ConnUtil.getConn(dbValue, dbName);
            JdbcUtil.custom(conn, dropDataSQL(dbValue.getDbType(), dbName));
        } catch (Exception e) {
            log.error("删除数据库异常：" + e.getMessage());
        }
    }

    /**
     * 创建数据库
     *
     * @param dbValue  配置内容
     * @param initDbName 初始库
     * @param columnDbName 字段隔离库名
     * @param newDbName   创建库名
     * @return
     */
    public static boolean createColumnData(DataSourceUtil dbValue, String columnDbName, String initDbName, String newDbName, SsoUtil ssoUtil, String tenantId) {
        DataSourceUtil dbValues = JsonUtil.getJsonToBean(dbValue, DataSourceUtil.class);
        boolean flag = false;
        Connection conn = null;
        // 用来存放所有的参数
        Map<String, String> map = new HashMap<>(16);
        // 所有的表明
        List<Map<String, Object>> tableNames = new ArrayList<>(16);
        Map<String, PreparedStatement> statements = new HashMap<>();

        String sourceSchemaStr = initDbName;
        String sourceDbNameStr = initDbName + ".";
        String targetDbNameStr = columnDbName + ".";
        try {
            conn = ConnUtil.getConn(dbValue.getUserName(), dbValue.getPassword(), ConnUtil.getUrl(dbValue, initDbName));

            String sourceSchema;
            String targetSchema = null;
            // 库名处理
            if (DbBase.SQL_SERVER.equals(dbValues.getDbType())) {
                conn.setCatalog(columnDbName);
                sourceSchema = StringUtil.isNotEmpty(dbValues.getDbSchema()) ? dbValues.getDbSchema() : "dbo";
            } else if (DbBase.POSTGRE_SQL.equals(dbValues.getDbType()) || DbBase.KINGBASE_ES.equals(dbValues.getDbType())) {
                conn.setSchema(initDbName);
                sourceSchema = StringUtil.isNotEmpty(dbValues.getDbSchema()) ? dbValues.getDbSchema() : "public";
                targetSchema = columnDbName;
                targetDbNameStr = sourceDbNameStr;
                sourceSchemaStr = sourceSchema;
            } else if (DbBase.ORACLE.equals(dbValues.getDbType()) || DbBase.DM.equals(dbValues.getDbType())) {
                conn.setSchema(columnDbName);
                sourceSchema = "";
            } else if (DbBase.MYSQL.equals(dbValues.getDbType())){
                conn.setCatalog(columnDbName);
                sourceSchema = StringUtil.isNotEmpty(dbValues.getDbSchema()) ? dbValues.getDbSchema() : "";
            } else{
                throw new RuntimeException("未知数据库");
            }
            if(StringUtil.isEmpty(targetSchema)){
                targetSchema = sourceSchema;
            }
            if(StringUtil.isNotEmpty(sourceSchema)){
                sourceDbNameStr += sourceSchema + ".";
            }
            if(StringUtil.isNotEmpty(targetSchema)){
                targetDbNameStr += targetSchema + ".";
            }

            conn.setAutoCommit(false);
            /** 1.得到获取表的SQL语句 */
            String dbType = dbValues.getDbType();
            // 初始库名
            String getTablesSQL = GetDbStrategies.getDbStrategies(dbType).getTablesSQL(sourceSchemaStr, dbValues.getDbSchema());
            /** 2.得到所有表 */

            tableNames = JdbcUtil.queryByList(conn, getTablesSQL, new ArrayList<>());
            RuleModel ruleModel = ReaderUtil.readerFile();
            List<String> ignoreTable = ruleModel.getIgnoreTable();
            List<String> reservedWords = ruleModel.getReservedWords();
            /* Disgusting one */
            for (Map<String, Object> table : tableNames) {
                log.info("正在执行添加语句，表名：" + table);
                String ignoreName = table.get("TABLE_NAME") == null ? null : table.get("TABLE_NAME").toString();
                if (!StringUtils.isNotEmpty(ignoreName)) {
                    ignoreName = table.get("table_name") == null ? null : table.get("table_name").toString();
                }
                if (ignoreTable.contains(ignoreName.toUpperCase())) {
                    continue;
                }
                /** 3.得到表的所有信息 */
                String tableName = table.get("TABLE_NAME") == null ? null : table.get("TABLE_NAME").toString();
                if (!StringUtils.isNotEmpty(tableName)) {
                    tableName = table.get("table_name") == null ? null : table.get("table_name").toString();
                }
                if (StringUtils.isNotEmpty(tableName)) {
//                    if(table.toString().equalsIgnoreCase("base_province")
//                            || table.toString().equalsIgnoreCase("base_province_atlas")){
//                        continue;
//                    }
                    /** 4.得到所有的字段类型 */
                    String selectColumn = GetDbStrategies.getDbStrategies(dbType).getSelectColumnSQL(tableName, sourceSchemaStr, dbValues.getDbSchema());
                    List<Map<String, Object>> infoList = JdbcUtil.queryByList(conn, selectColumn, new ArrayList<>());

                    // 得到查询where条件
                    String whereSQL = GetDbStrategies.getDbStrategies(dbType).getWhereSQL();

                    // 生成插入语句
                    String insertSQL = "INSERT INTO " + targetDbNameStr + tableName + "({targetColumnInfo}) select {sourceColumnInfo} from " + sourceDbNameStr + tableName + whereSQL ;
                    // 字段存储起来
                    StringJoiner sourceColumnPlaceholder = new StringJoiner(",");
                    StringJoiner targetColumnPlaceholder = new StringJoiner(",");

                    for (Map<String, Object> fieldMap : infoList) {
                        String fieldName =fieldMap.entrySet().stream()
                                .filter(entry -> entry.getKey().equalsIgnoreCase("COLUMN_NAME"))
                                .map(entry -> entry.getValue().toString()).findFirst().orElse("");
//                        String fieldName = fieldMap.getOrDefault("COLUMN_NAME", "").toString();
                        if(StringUtil.isEmpty(fieldName)){
                            throw new IllegalArgumentException("获取字段名为空：" + tableName);
                        }
                        if(reservedWords.contains(fieldName.toUpperCase())){
                            if (DbBase.SQL_SERVER.equals(dbValues.getDbType())) {
                                fieldName = "[" + fieldName + "]";
                            } else if (DbBase.MYSQL.equals(dbValues.getDbType())) {
                                fieldName = "`" + fieldName + "`";
                            } else {
                                fieldName = "\"" + fieldName + "\"";
                            }
                        }
                        // 存储字段名称
                        targetColumnPlaceholder.add(fieldName);
                        if(fieldName.equalsIgnoreCase("f_tenant_id")){
                            fieldName = "'" + newDbName + "' as f_tenant_id";
                        }
                        sourceColumnPlaceholder.add(fieldName);
                    }
                    insertSQL = insertSQL.replaceAll("\\{targetColumnInfo}", targetColumnPlaceholder.toString());
                    insertSQL = insertSQL.replaceAll("\\{sourceColumnInfo}", sourceColumnPlaceholder.toString());

                    try {
                        addBatch(conn, statements, insertSQL, Collections.EMPTY_LIST, Collections.EMPTY_LIST);
                    }catch (Exception e){
                        throw e;
                    }
//                    System.out.println(insertSQL);
                }
                //插入语句都一样 提前执行
                executeBatchStatements(statements);
            }

            conn.commit();


            if(ssoUtil.isEnabled() && StringUtils.isNotEmpty(tenantId)){
                boolean maxKeyFlag = ssoUtil.createdMaxkey(tenantId);
                if(!maxKeyFlag){
                    throw new RuntimeException("同步maxkey租户信息错误");
                }
            }
            flag = true;
        } catch (Exception e) {
            closeBatchStatements(statements);
            e.printStackTrace();
            try {
                conn.rollback();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            log.error("初始化数据库异常：" + e.getMessage());
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException throwables) {

                }
            }
        }
        return flag;
    }

    public static void deleteColumnData(DataSourceUtil dbValue, String dbName, String initData) {
        boolean flag = false;
        // 用来存放所有的参数
        Map<String, String> map = new HashMap<>(16);
        // 所有的表明
        List<Map<String, Object>> tableNames = new ArrayList<>(16);
        try {
            @Cleanup Connection conn = null;
            DbBase db = DbTypeUtil.getDb(dbValue);
            if ("Oracle".equals(dbValue.getDbType())) {
                String[] split = SpringContext.getBean(DataSource.class).getConnection().getMetaData().getURL().split(":");
                conn = JdbcUtil.getConn(db.getDriver(), initData, initData,
                        "jdbc:oracle:thin:@{host}:{port}:orcl".replace("{host}", split[3].substring(1))
                                .replace("{port}", split[4])
                                .replace("{schema}", StringUtil.isNotEmpty(dbValue.getDbSchema()) ? initData : "orcl"));
            } else {
                conn = JdbcUtil.getConn(db.getDriver(), dbValue.getUserName(), dbValue.getPassword(),
                        db.getDefaultPrepareUrl().replace("{host}", dbValue.getHost())
                                .replace("{port}", String.valueOf(dbValue.getPort())).replace("{dbname}", dbName)
                                .replace("{schema}", StringUtil.isNotEmpty(dbValue.getDbSchema()) ? dbValue.getDbSchema() :""));
            }
            /** 1.得到获取表的SQL语句 */
            String dbType = dbValue.getDbType();
            // 初始库名
            String catalog = conn.getCatalog();
            String getTablesSQL = GetDbStrategies.getDbStrategies(dbType).getTablesSQL(catalog, dbValue.getDbSchema());
            /** 2.得到所有表 */
            tableNames = JdbcUtil.queryByList(conn, getTablesSQL, new ArrayList<>());
            /* Disgusting one */
            for (Map<String, Object> tableName : tableNames) {
                String name = tableName.get("TABLE_NAME") == null ? null : tableName.get("TABLE_NAME").toString();
                if (!StringUtils.isNotEmpty(name)) {
                    name = tableName.get("table_name") == null ? null : tableName.get("table_name").toString();
                }
                if (StringUtils.isNotEmpty(name)) {
                    JdbcUtil.creDe(conn, "DELETE FROM " + name + " WHERE f_tenant_id = '" + dbName + "'", new ArrayList<>());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            log.error("删除租户报错：" + e.getMessage());
        }
    }

    public static void executeBatchStatements(Map<String, PreparedStatement> statements){
        statements.forEach((k,v)->{
            try {
                v.executeBatch();
            } catch (SQLException e) {
                log.error("错误语句：{}", k);
                throw new RuntimeException(e);
            }finally {
                try {
                    v.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        statements.clear();
    }
    public static void closeBatchStatements(Map<String, PreparedStatement> statements){
        statements.forEach((k,v)->{
            try {
                v.close();
            } catch (SQLException ee) {
            }
        });
        statements.clear();
    }

    public static void addBatch(Connection conn, Map<String, PreparedStatement> statements, String sql, List<String> fieldList, List<Object> paramList) throws SQLException {
//        if(fieldList.isEmpty() || paramList.isEmpty()) return;
        PreparedStatement statement = statements.get(sql);
        if(statement == null) {
            statement = conn.prepareStatement(sql);
            statements.put(sql, statement);
        }
        for (int i = 0; i < fieldList.size(); i++) {
            if (paramList.get(i) instanceof Date) {
                statement.setObject(i+1, new Timestamp(((Date) paramList.get(i)).getTime()));
            } else {
                if (fieldList.get(i).equals("CLOB")) {
                    Clob clob = conn.createClob();
                    clob.setString(1, Optional.ofNullable(paramList.get(i)).isPresent() ? paramList.get(i).toString() : "");
                    statement.setClob(i+1, clob);
                } else {
                    statement.setObject(i+1, paramList.get(i));
                }
            }
        }
        statement.addBatch();
    }

    public static void addBatch(Connection conn, Map<String, PreparedStatement> statements, String sql, List<Object> paramList) throws SQLException {
        if(paramList.isEmpty()) return;
        PreparedStatement statement = statements.get(sql);
        if(statement == null) {
            statement = conn.prepareStatement(sql);
            statements.put(sql, statement);
        }
        for (int ii = 0; ii < paramList.size(); ii++) {
            if (paramList.get(ii) instanceof Date) {
                statement.setObject(ii + 1, new Timestamp(((Date) paramList.get(ii)).getTime()));
            } else {
                statement.setObject(ii + 1, paramList.get(ii));
            }
        }
        statement.addBatch();
    }
}
