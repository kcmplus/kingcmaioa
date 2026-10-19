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
import com.kingcmaioa.database.constant.DbAliasConst;
import com.kingcmaioa.database.constant.DbConst;
import com.kingcmaioa.database.enums.DbAliasEnum;
import com.kingcmaioa.database.model.dbfield.DbFieldModel;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.sql.model.DbStruct;
import com.kingcmaioa.util.TenantHolder;

import java.sql.ResultSet;
import java.util.regex.Pattern;

/**
 * PostgreSQL模型
 *
 * @author KINGCMAIOA开发平台组 YY
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024/10/06
 */
public class DbPostgre extends DbBase {
    
    public static final String DEF_SCHEMA = "public";
    
    /**
     * 表存在大写与小写，导致大小写敏感，需要双引号
     *
     * @param originTable 原始表名
     * @return 表名
     */
    public static String getTable(String originTable) {
        if (Pattern.compile("[A-Z]").matcher(originTable).find()) {
            return "\"" + originTable + "\"";
        } else {
            return originTable;
        }
    }
    
    @Override
    protected void init() {
        setInstance(POSTGRE_SQL, DbType.POSTGRE_SQL, com.alibaba.druid.DbType.postgresql, "5432", "postgres",
                "postgresql", "org.postgresql.Driver",
                "jdbc:postgresql://{host}:{port}/{dbname}?currentSchema={schema}");
    }
    
    @Override
    public String getConnUrl(String prepareUrl, String host, Integer port, DbStruct struct) {
        prepareUrl = super.getConnUrl(prepareUrl, host, port, null);
        return prepareUrl.replace(DbConst.DB_NAME, struct.getPostGreDbName())
                .replace(DbConst.DB_SCHEMA, struct.getPostGreDbSchema());
    }
    
    @Override
    public String getDynamicTableName(String tableName) {
        return TenantHolder.getDatasourceName().toLowerCase() + "." + tableName;
    }
    
    @Override
    public void setPartFieldModel(DbFieldModel model, ResultSet result) throws Exception {
        String nullSignStr = result.getString(DbAliasEnum.ALLOW_NULL.getAlias(this.getKingcmaioaDbEncode()));
        model.setNullSign(DbAliasConst.ALLOW_NULL.getSign("YES".equals(nullSignStr) ? 1 : 0));
        super.setPartFieldModel(model, result);
    }
    
}
