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
package com.kingcmaioa.database.util;

import com.kingcmaioa.database.model.dbfield.JdbcColumnModel;
import com.kingcmaioa.database.model.dbtable.JdbcTableModel;
import lombok.Cleanup;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 类功能
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024/10/21
 */
public class JdbcOriginUtil {
    
    private JdbcOriginUtil() {
    }
    
    /**
     * 获取字段元数据map集合(所有表)
     *
     * @param conn 数据连接
     * @return ignore
     * @throws SQLException ignore
     */
    public static List<Map<String, String>> getColumnMataMapList(Connection conn, String table) throws SQLException {
        @Cleanup ResultSet rs = JdbcColumnModel.getColumnMetaDateRs(conn, table);
        List<Map<String, String>> mapList = new ArrayList<>();
        while (rs.next()) {
            /*===================遍历表字段所有元数据=====================*/
            Map<String, String> map = new HashMap<>(16);
            for (int i = 1; i <= rs.getMetaData().getColumnCount(); i++) {
                map.put(rs.getMetaData().getColumnName(i), rs.getString(i));
            }
            mapList.add(map);
        }
        return mapList;
    }
    
    /**
     * 获取表元数据map集合
     *
     * @param conn 数据连接
     * @return ignore
     * @throws SQLException ignore
     */
    public static List<Map<String, String>> getTableMapList(Connection conn) throws SQLException {
        @Cleanup ResultSet rs = JdbcTableModel.getTableMetaDateRs(conn, null);
        List<Map<String, String>> mapList = new ArrayList<>();
        while (rs.next()) {
            Map<String, String> map = new HashMap<>();
            // 模式下所有表元数据
            ResultSetMetaData resultSetMetaData = rs.getMetaData();
            // 遍历表所有元数据信息,一个map包含一张表
            for (int i = 1; i <= resultSetMetaData.getColumnCount(); i++) {
                map.put(resultSetMetaData.getColumnName(i), rs.getString(i));
            }
            mapList.add(map);
        }
        return mapList;
    }
    
}
