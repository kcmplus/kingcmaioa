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
package com.kingcmaioa.util.factory.strategy;

import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.util.DbTypeUtil;
import com.kingcmaioa.model.TenantLinkModel;
import com.kingcmaioa.util.JdbcUtil;
import com.kingcmaioa.util.ParamReplaceUtil;
import com.kingcmaioa.util.factory.TestConnectionFactory;
import org.apache.commons.lang3.StringUtils;

/**
 * 抽象类
 *
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/4/2 9:11
 */
public class MysqlTestConnectionStrategies implements TestConnectionFactory {
    
    public final static String DBTYPE = "mysql";
    
    @Override
    public boolean testConnection(TenantLinkModel model) {
        String url = "";
        if (model != null) {
            if (StringUtils.isNotEmpty(model.getConnectionStr())) {
                url = model.getConnectionStr();
            } else {
                url = "jdbc:mysql://{host}:{port}/{dbname}&permitMysqlScheme=true";
                url = ParamReplaceUtil.replaceHost(url, model.getHost());
                url = ParamReplaceUtil.replacePort(url, model.getPort());
                url = ParamReplaceUtil.replaceDbname(url, model.getServiceName());
            }
            return JdbcUtil.testConn(DbTypeUtil.getEncodeDb(DbBase.MYSQL).getDriver(), model.getUserName(),
                    model.getPassword(), url);
        }
        return false;
    }
    
}
