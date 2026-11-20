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
package com.kingcmaioa.metadata.model;

import com.baomidou.mybatisplus.annotation.DbType;
import com.kingcmaioa.database.constant.DbAliasConst;
import com.kingcmaioa.database.constant.DbConst;
import com.kingcmaioa.database.enums.DbAliasEnum;
import com.kingcmaioa.database.model.dbfield.DbFieldModel;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.source.impl.DbOracle;
import com.kingcmaioa.database.source.impl.DbSQLServer;
import com.kingcmaioa.database.sql.model.DbStruct;
import com.kingcmaioa.util.TenantHolder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.sql.ResultSet;

/**
 * 数据库 基础类模型（初始化后包含所有属性）
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/4/20 15:46:09
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Slf4j
@NoArgsConstructor
public class DbBaseNew extends DbBase {
    
    public DbBaseNew(String kingcmaioaDbEncode, DbType mpDbType, String defaultPort, String driver, String dbaUsername,
            String connUrlEncode, String defaultPrepareUrl) {
        this.kingcmaioaDbEncode = kingcmaioaDbEncode;
        this.mpDbType = mpDbType;
        this.defaultPort = defaultPort;
        this.driver = driver;
        this.dbaUsername = dbaUsername;
        this.connUrlEncode = connUrlEncode;
        this.defaultPrepareUrl = defaultPrepareUrl;
    }
    
    public static DbBaseNew getByKingcmaioaDbEncode(String kingcmaioaDbEncode) {
        DbBaseNew dbBaseNew;
        switch (kingcmaioaDbEncode) {
            case DbBase.ORACLE:
                dbBaseNew = new DbBaseNew(DbBase.ORACLE, DbType.ORACLE, "1521", "oracle.jdbc.OracleDriver", "sys",
                        "oracle", "");
                break;
            case DbBase.DM:
                dbBaseNew = new DbBaseNew(DbBase.DM, DbType.DM, "5236", "dm.jdbc.driver.DmDriver", "SYSDBA", "dm",
                        "jdbc:dm://{host}:{port}/{schema}");
                break;
            case DbBase.KINGBASE_ES:
                dbBaseNew = new DbBaseNew(DbBase.KINGBASE_ES, DbType.KINGBASE_ES, "54321", "com.kingbase8.Driver",
                        "system", "kingbase8", "jdbc:kingbase8://{host}:{port}/{dbname}?currentSchema={schema}");
                break;
            case DbBase.POSTGRE_SQL:
                dbBaseNew = new DbBaseNew(DbBase.POSTGRE_SQL, DbType.POSTGRE_SQL, "5432", "org.postgresql.Driver",
                        "postgres", "postgresql", "jdbc:postgresql://{host}:{port}/{dbname}?currentSchema={schema}");
                break;
            case DbBase.SQL_SERVER:
                dbBaseNew = new DbBaseNew(DbBase.SQL_SERVER, DbType.SQL_SERVER, "1433",
                        "com.microsoft.sqlserver.jdbc.SQLServerDriver", "sa", "sqlserver",
                        "jdbc:sqlserver://{host}:{port};databaseName={dbname};trustServerCertificate=true");
                break;
            default:
                // DbBase.MYSQL
                dbBaseNew = new DbBaseNew(DbBase.MYSQL, DbType.MYSQL, "3306", "org.mariadb.jdbc.Driver", "root",
                        "mysql", "jdbc:mysql://{host}:{port}/{dbname}?useUnicode=true&characterEncoding=utf-8"
                        + "&allowMultiQueries=true&serverTimezone=GMT%2B8&useSSL=false&permitMysqlScheme=true");
                break;
            
        }
        return dbBaseNew;
    }
    
    @Override
    protected void init() {
        log.debug("DbBaseNew初始化");
    }
    
    @Override
    protected String getConnUrl(String prepareUrl, String host, Integer port, DbStruct struct) {
        String connUrl = super.getConnUrl(prepareUrl, host, port, null);
        switch (kingcmaioaDbEncode) {
            case DbBase.ORACLE:
                connUrl = new DbOracle().getConnUrl(connUrl, host, port, struct);
                break;
            case DbBase.DM:
                connUrl = connUrl.replace(DbConst.DB_SCHEMA, struct.getDmDbSchema());
                break;
            case DbBase.KINGBASE_ES:
                connUrl = connUrl.replace(DbConst.DB_NAME, struct.getKingBaseDbName())
                        .replace(DbConst.DB_SCHEMA, struct.getKingBaseDbSchema());
                break;
            case DbBase.POSTGRE_SQL:
                connUrl = connUrl.replace(DbConst.DB_NAME, struct.getPostGreDbName())
                        .replace(DbConst.DB_SCHEMA, struct.getPostGreDbSchema());
                break;
            case DbBase.SQL_SERVER:
                connUrl = connUrl.replace(DbConst.DB_NAME, struct.getSqlServerDbName())
                        .replace(DbConst.DB_SCHEMA, struct.getSqlServerDbSchema());
                break;
            default:
                // DbBase.MYSQL
                connUrl = connUrl.replace(DbConst.DB_NAME, struct.getMysqlDbName());
                break;
            
        }
        return connUrl;
    }
    
    @Override
    public void setPartFieldModel(DbFieldModel model, ResultSet result) throws Exception {
        switch (kingcmaioaDbEncode) {
            case DbBase.ORACLE:
                if (model.getDataType().toUpperCase().contains("TIMESTAMP")) {
                    model.setDataType("TIMESTAMP");
                }
                super.setPartFieldModel(model, result);
                break;
            case DbBase.KINGBASE_ES:
            case DbBase.POSTGRE_SQL:
                String nullSignStr = result.getString(DbAliasEnum.ALLOW_NULL.getAlias(this.getKingcmaioaDbEncode()));
                model.setNullSign(DbAliasConst.ALLOW_NULL.getSign("YES".equals(nullSignStr) ? 1 : 0));
                super.setPartFieldModel(model, result);
                break;
            default:
                // DbBase.MYSQL
                super.setPartFieldModel(model, result);
                break;
        }
    }
    
    @Override
    public String getDynamicTableName(String tableName) {
        switch (kingcmaioaDbEncode) {
            case DbBase.ORACLE:
                return TenantHolder.getDatasourceName().toUpperCase() + "." + tableName;
            case DbBase.POSTGRE_SQL:
                return TenantHolder.getDatasourceName().toLowerCase() + "." + tableName;
            case DbBase.SQL_SERVER:
                return TenantHolder.getDatasourceName() + "." + DbSQLServer.DEF_SCHEMA + "." + tableName;
            default:
                return super.getDynamicTableName(tableName);
        }
    }
}
