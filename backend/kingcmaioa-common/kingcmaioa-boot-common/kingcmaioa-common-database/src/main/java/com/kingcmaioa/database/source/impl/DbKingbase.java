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
import com.kingcmaioa.database.model.dbfield.DbFieldModel;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.sql.model.DbStruct;

import java.sql.ResultSet;

/**
 * 金仓模型
 *
 * @author KINGCMAIOA开发平台组 YY
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024/10/06
 */
public class DbKingbase extends DbBase {
    
    public static final String DEF_SCHEMA = "public";
    
    @Override
    protected void init() {
        setInstance(KINGBASE_ES, DbType.KINGBASE_ES, com.alibaba.druid.DbType.kingbase, "54321", "system", "kingbase8",
                "com.kingbase8.Driver", "jdbc:kingbase8://{host}:{port}/{dbname}?currentSchema={schema}");
    }
    
    @Override
    public String getConnUrl(String prepareUrl, String host, Integer port, DbStruct struct) {
        prepareUrl = super.getConnUrl(prepareUrl, host, port, null);
        return prepareUrl.replace(DbConst.DB_NAME, struct.getKingBaseDbName())
                .replace(DbConst.DB_SCHEMA, struct.getKingBaseDbSchema());
    }
    
    @Override
    public void setPartFieldModel(DbFieldModel model, ResultSet result) throws Exception {
        new DbPostgre().setPartFieldModel(model, result);
    }
    
}
