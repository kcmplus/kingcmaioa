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
package com.kingcmaioa.database.source.impl;

import com.baomidou.mybatisplus.annotation.DbType;
import com.kingcmaioa.database.constant.DbConst;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.sql.model.DbStruct;
import com.kingcmaioa.util.TenantHolder;

/**
 * SQLServer模型
 *
 * @author KINGCMAIOA开发平台组 YY
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024/10/06
 */
public class DbSQLServer extends DbBase {
    
    public static final String DEF_SCHEMA = "dbo";
    
    /**
     * 驱动程序无法通过使用安全套接字层(SSL)加密与 SQL Server 建立安全连接。 错误:“sun.security.validator.ValidatorException: PKIX path building
     * failed
     * <p>
     * 可以尝试连接：jdbc:sqlserver://{host}:{port};databaseName={dbname};encrypt=true;trustServerCertificate=true
     */
    @Override
    protected void init() {
        setInstance(SQL_SERVER, DbType.SQL_SERVER, com.alibaba.druid.DbType.sqlserver, "1433", "sa", "sqlserver",
                "com.microsoft.sqlserver.jdbc.SQLServerDriver",
                "jdbc:sqlserver://{host}:{port};databaseName={dbname};trustServerCertificate=true");
    }
    
    @Override
    public String getConnUrl(String prepareUrl, String host, Integer port, DbStruct struct) {
        prepareUrl = super.getConnUrl(prepareUrl, host, port, null);
        return prepareUrl.replace(DbConst.DB_NAME, struct.getSqlServerDbName())
                .replace(DbConst.DB_SCHEMA, struct.getSqlServerDbSchema());
    }
    
    @Override
    public String getDynamicTableName(String tableName) {
        return TenantHolder.getDatasourceName() + "." + DEF_SCHEMA + "." + tableName;
    }
    
}
