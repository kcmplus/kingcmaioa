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
 * @date ：2022/4/11 9:49
 */
public class KingbaseTestConnectionStrategies implements TestConnectionFactory {

    public final static String DBTYPE = "kingbase";

    @Override
    public boolean testConnection(TenantLinkModel model) {
        String url = "";
        if (model != null) {
            if (StringUtils.isNotEmpty(model.getConnectionStr())) {
                url = model.getConnectionStr();
            } else {
                url = "jdbc:kingbase8://{host}:{port}/{dbname}?currentSchema={schema}";
                url = ParamReplaceUtil.replaceHost(url, model.getHost());
                url = ParamReplaceUtil.replacePort(url, model.getPort());
                url = ParamReplaceUtil.replaceDbname(url, model.getServiceName());
                url = ParamReplaceUtil.replaceSchema(url, model.getDbSchema());
            }
            return JdbcUtil.testConn("com.kingbase8.Driver", model.getUserName(), model.getPassword(), url);
        }
        return false;
    }

    @Override
    public String getTablesSQL(String dbName, String schema) {
        return "SELECT DISTINCT T\n" +
                "\t.TABLE_NAME AS TABLE_NAME\n" +
                "FROM\n" +
                "\tinformation_schema.TABLES AS T\n" +
                "WHERE\n" +
                "\tTABLE_SCHEMA = '" +schema+ "' AND table_type = 'BASE TABLE'";
    }

    @Override
    public String getSelectColumnSQL(String name, String catalog, String schema) {
        return "SELECT\n" +
                "\tcol.column_name AS COLUMN_NAME,\n" +
                "\tcol.udt_name AS  DATA_TYPE\n" +
                "FROM\n" +
                "\tinformation_schema.COLUMNS AS col\n" +
                "LEFT JOIN (\n" +
                "\tSELECT\n" +
                "\t\t\t\t\t* \n" +
                "\tFROM\n" +
                "    (SELECT *,oid AS pg_oid FROM pg_class WHERE relnamespace IN ( SELECT oid FROM pg_namespace WHERE nspname = '" + schema + "' )) AS pc\n" +
                "\tLEFT JOIN\n" +
                "\t  pg_attribute AS pat \n" +
                "\tON \n" +
                "\t\tpat.attrelid = pc.pg_oid\n" +
                "\tWHERE \n" +
                "\t\t\tpc.relname = '" + catalog + "'\n" +
                "\t) AS pa \n" +
                "ON \n" +
                "\tpa.attname = col.column_name \n" +
                "WHERE\n" +
                "\tcol.table_schema = '" + schema + "' \n" +
                "\tAND TABLE_NAME = '" + name + "'";
    }
}
