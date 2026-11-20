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
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.JdbcUtil;
import com.kingcmaioa.util.ParamReplaceUtil;
import com.kingcmaioa.util.factory.TestConnectionFactory;
import org.apache.commons.lang3.StringUtils;

import java.util.List;
import java.util.StringJoiner;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/4/11 9:11
 */
public class PostgreTestConnectionStrategies implements TestConnectionFactory {

    public final static String DBTYPE = "postgre";

    @Override
    public boolean testConnection(TenantLinkModel model) {
        String url = "";
        if (model != null) {
            if (StringUtils.isNotEmpty(model.getConnectionStr())) {
                url = model.getConnectionStr();
            } else {
                url = "jdbc:postgresql://{host}:{port}/{dbname}";
                url = ParamReplaceUtil.replaceHost(url, model.getHost());
                url = ParamReplaceUtil.replacePort(url, model.getPort());
                url = ParamReplaceUtil.replaceDbname(url, model.getServiceName());
            }
            return JdbcUtil.testConn("org.postgresql.Driver", model.getUserName(), model.getPassword(), url);
        }
        return false;
    }

    @Override
    public String getTablesSQL(String dbName, String schema) {
        return "SELECT\n" +
                "        pg_tab.relname AS TABLE_NAME,\n" +
                "        CAST ( obj_description ( pg_tab.relfilenode, 'pg_class' ) AS VARCHAR ) AS COMMENT\n" +
                "FROM\n" +
                "        pg_tables pt\n" +
                "LEFT JOIN        \n" +
                "(SELECT \n" +
                "        * \n" +
                "FROM\n" +
                "        pg_class pc\n" +
                "LEFT JOIN \n" +
                "        pg_namespace pns\n" +
                "ON\n" +
                "          pns.oid = pc.relnamespace\n" +
                "WHERE\n" +
                "         pns.nspname = '" + schema + "') AS pg_tab\n" +
                "ON\n" +
                "        pt.tablename = pg_tab.relname\n" +
                "WHERE pt.schemaname = '" + schema + "'";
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

    @Override
    public List<Object> getValuesSQL(List<Object> paramList, String dataType, String newId, StringJoiner placeholder) {
        if (dataType.equalsIgnoreCase("date") || dataType.equalsIgnoreCase("timestamp")) {
            paramList.add(DateUtil.stringToDate(newId));
        } else if (dataType.equalsIgnoreCase("int4")
                || dataType.equalsIgnoreCase("int2")) {
            paramList.add(newId != null ? Integer.valueOf(newId) : null);
        } else if (dataType.equalsIgnoreCase("int8")) {
            paramList.add(newId != null ? Long.valueOf(newId) : null);
        } else if (dataType.equalsIgnoreCase("numeric")) {
            paramList.add(newId != null ? Double.parseDouble(newId) : null);
        } else {
            paramList.add(newId);
        }
        placeholder.add("?");
        return paramList;
    }

    @Override
    public List<Object> getUpdateValuesSQL(List<Object> paramList, String dataType, String newId, String field, StringJoiner placeholder) {
        if (dataType.equalsIgnoreCase("date") || dataType.equalsIgnoreCase("timestamp")) {
            paramList.add(DateUtil.stringToDate(newId));
        } else if (dataType.equalsIgnoreCase("int4")
                || dataType.equalsIgnoreCase("int2")) {
            paramList.add(newId != null ? Integer.valueOf(newId) : null);
        } else if (dataType.equalsIgnoreCase("int8")) {
            paramList.add(newId != null ? Long.valueOf(newId) : null);
        } else if (dataType.equalsIgnoreCase("numeric")) {
            paramList.add(newId != null ? Double.parseDouble(newId) : null);
        } else {
            paramList.add(newId);
        }
        placeholder.add(field + "=?");
        return paramList;
    }
}
