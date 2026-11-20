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
package com.kingcmaioa.util.factory;

import com.kingcmaioa.model.TenantLinkModel;

import java.util.List;
import java.util.StringJoiner;

public interface TestConnectionFactory {

    boolean testConnection(TenantLinkModel model);

    /**
     * 得到创库语句
     *
     * @param dbName
     * @param schema
     * @return
     */
    default String getTablesSQL(String dbName, String schema) {
        return "SELECT table_name as table_name, table_rows, data_length,table_comment FROM  INFORMATION_SCHEMA.TABLES WHERE  TABLE_SCHEMA = '" + dbName + "'";
    }

    default String getWhereSQL() {
        return " WHERE f_tenant_id = '0'";
    }

    default String getUpdateWhereSQL(String dbName) {
        return " WHERE f_tenant_id = '" + dbName + "'";
    }

    /**
     * 拼接参数
     *
     * @param paramList
     * @param dataType 数据库参数类型
     * @param newId
     * @param placeholder
     * @return
     */
    default List<Object> getValuesSQL(List<Object> paramList, String dataType, String newId, StringJoiner placeholder) {
        paramList.add(newId);
        placeholder.add("?");
        return paramList;
    }

    /**
     * 拼接参数
     *
     * @param paramList
     * @param dataType 数据库参数类型
     * @param newId
     * @param placeholder
     * @return
     */
    default List<Object> getUpdateValuesSQL(List<Object> paramList, String dataType, String newId, String field, StringJoiner placeholder) {
        paramList.add(newId);
        placeholder.add(field + "=?");
        return paramList;
    }

    /**
     * 查询表字段信息
     * @param name
     * @param schema
     * @return
     */
    default String getSelectColumnSQL(String name, String catalog, String schema) {
        return "SELECT COLUMN_NAME,DATA_TYPE FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_NAME = '" + name + "' AND TABLE_SCHEMA = '" + catalog + "'" ;
    }

}
