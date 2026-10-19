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

import com.kingcmaioa.model.TenantLinkModel;
import com.kingcmaioa.util.JdbcUtil;
import com.kingcmaioa.util.ParamReplaceUtil;
import com.kingcmaioa.util.factory.TestConnectionFactory;
import org.apache.commons.lang3.StringUtils;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/4/8 17:35
 */
public class DMTestConnectionStrategies implements TestConnectionFactory {

    @Override
    public boolean testConnection(TenantLinkModel model) {
        String url = "";
        if (model != null) {
            if (StringUtils.isNotEmpty(model.getConnectionStr())) {
                url = model.getConnectionStr();
            } else {
                url = "jdbc:dm://{host}:{port}/{schema}";
                url = ParamReplaceUtil.replaceHost(url, model.getHost());
                url = ParamReplaceUtil.replacePort(url, model.getPort());
                url = ParamReplaceUtil.replaceSchema(url, model.getDbSchema());
            }
            return JdbcUtil.testConn("dm.jdbc.driver.DmDriver", model.getUserName(), model.getPassword(), url);
        }
        return false;
    }

    @Override
    public String getTablesSQL(String dbName, String schema) {
        return "SELECT\n" +
                "ut.TABLE_NAME TABLE_NAME,utc.COMMENTS COMMENTS \n"  +
                "FROM ALL_TABLES AS ut\n" +
                "LEFT JOIN\n" +
                "all_tab_comments AS utc\n" +
                "ON\n" +
                "ut.TABLE_NAME = utc.TABLE_NAME AND ut.OWNER = utc.OWNER\n" +
                "WHERE ut.OWNER = '" + dbName + "'\n" +
                "ORDER BY TABLE_NAME;";
    }

    @Override
    public String getSelectColumnSQL(String name, String catalog, String schema) {
        return "select distinct A.column_name AS TABLE_NAME, A.data_type AS DATA_TYPE from all_tab_columns A left join user_col_comments B on A.table_name=B.table_name AND A.column_name=B.column_name AND A.OWNER = B.OWNER where A.table_name = '" + name + "' AND A.OWNER = '" + catalog + "'";
    }

}
