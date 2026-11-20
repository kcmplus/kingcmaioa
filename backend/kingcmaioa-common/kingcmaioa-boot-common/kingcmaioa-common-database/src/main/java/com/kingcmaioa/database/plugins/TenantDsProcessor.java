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
package com.kingcmaioa.database.plugins;

import com.baomidou.dynamic.datasource.processor.DsProcessor;
import com.kingcmaioa.database.util.DynamicDataSourceUtil;
import org.aopalliance.intercept.MethodInvocation;

import javax.sql.DataSource;
import java.util.Map;

/**
 * 切换租户专属数据源
 */
public class TenantDsProcessor extends DsProcessor {
    
    private Map<String, DataSource> dataSources = null;
    
    @Override
    public boolean matches(String key) {
        return true;
    }
    
    @Override
    public String doDetermineDatasource(MethodInvocation invocation, String key) {
        if (dataSources == null) {
            dataSources = DynamicDataSourceUtil.getDynamicRoutingDataSource().getDataSources();
        }
        key = key.substring(1);
        return DynamicDataSourceUtil.genDbLinkKey(key);
    }
}
