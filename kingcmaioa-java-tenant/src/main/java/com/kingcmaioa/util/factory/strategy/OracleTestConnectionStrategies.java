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
 * @date ：2022/4/11 9:52
 */
public class OracleTestConnectionStrategies implements TestConnectionFactory {
    @Override
    public boolean testConnection(TenantLinkModel model) {
        String url = "";
        if (model != null) {
            if (StringUtils.isNotEmpty(model.getConnectionStr())) {
                url = model.getConnectionStr();
            } else {
                url = "jdbc:oracle:thin:@//{host}:{port}/{schema}";
                url = ParamReplaceUtil.replaceHost(url, model.getHost());
                url = ParamReplaceUtil.replacePort(url, model.getPort());
                url = ParamReplaceUtil.replaceSchema(url, model.getDbSchema());
            }
            return JdbcUtil.testConn("oracle.jdbc.OracleDriver", model.getUserName(), model.getPassword(), url);
        }
        return false;
    }

    @Override
    public String getTablesSQL(String dbName, String schema) {
        return "SELECT atcs.table_name, atcs.comments FROM all_tab_comments atcs,all_tables ats WHERE atcs.table_name = ats.table_name AND ats.owner = atcs.owner AND ats.owner = '"+dbName+"'";
    }

    @Override
    public List<Object> getValuesSQL(List<Object> paramList, String dataType, String newId, StringJoiner placeholder) {
        if (dataType.equalsIgnoreCase("DATE") || dataType.startsWith("TIMESTAMP")) {
            paramList.add(DateUtil.stringToDate(newId));
            placeholder.add("?");
        } else if (dataType.equalsIgnoreCase("CLOB") || dataType.equalsIgnoreCase("BLOB")) {
            paramList.add(newId);
//            placeholder.add("TO_CHAR(?)");
            placeholder.add("?");
        } else if (dataType.equalsIgnoreCase("NUMBER")) {
            try {
                paramList.add(newId != null ? Integer.valueOf(newId) : null);
            } catch (Exception e) {
                paramList.add(newId != null ? Double.valueOf(newId) : null);
            }
            placeholder.add("?");
        } else {
            paramList.add(newId);
            placeholder.add("?");
        }
        return paramList;
    }

    @Override
    public List<Object> getUpdateValuesSQL(List<Object> paramList, String dataType, String newId, String field, StringJoiner placeholder) {
        if (dataType.equalsIgnoreCase("DATE") || dataType.startsWith("TIMESTAMP")) {
            paramList.add(DateUtil.stringToDate(newId));
            placeholder.add(field + "=?");
        } else if (dataType.equalsIgnoreCase("CLOB") || dataType.equalsIgnoreCase("BLOB")) {
            paramList.add(newId);
            placeholder.add(field + "=TO_CHAR(?)");
        } else if (dataType.equalsIgnoreCase("NUMBER")) {
            try {
                paramList.add(newId != null ? Integer.valueOf(newId) : null);
            } catch (Exception e) {
                paramList.add(newId != null ? Double.valueOf(newId) : null);
            }
            placeholder.add(field + "=?");
        } else {
            paramList.add(newId);
            placeholder.add(field + "=?");
        }
        return paramList;
    }

    @Override
    public String getSelectColumnSQL(String name, String catalog, String schema) {
        return "SELECT \n" +
                "\tA.COLUMN_NAME,A.DATA_TYPE\n" +
                "FROM \n" +
                "\tALL_TAB_COLUMNS A\n" +
                "WHERE\n" +
                "  A.OWNER = '"+catalog+"'\n" +
                "\tAND A.TABLE_NAME = '"+name+"'";
    }
}
