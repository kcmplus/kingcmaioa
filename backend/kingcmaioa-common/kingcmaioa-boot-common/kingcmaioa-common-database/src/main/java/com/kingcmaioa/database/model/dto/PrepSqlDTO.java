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
package com.kingcmaioa.database.model.dto;

import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.util.ConnUtil;
import com.kingcmaioa.database.util.DataSourceUtil;
import com.kingcmaioa.database.util.DynamicDataSourceUtil;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.XSSEscape;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/**
 * Dynamic SQL参数传输对象
 *
 * @author KINGCMAIOA开发平台组 GuanMengYu,YanYu
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024/6/21
 */

@Data
@NoArgsConstructor
@Accessors(chain = true)
public class PrepSqlDTO {
    
    public static final String INSERT = "insert";
    
    public static final String DELETE = "delete";
    
    public static final String UPDATE = "update";
    
    public static final String SELECT = "select";
    
    public static final String CRE_UP_DE = "creUpDe";
    
    /**
     * 数据连接方法接口函数
     */
    private static Function<String, DbLinkEntity> dbLinkFun;
    
    /**
     * conn连接
     */
    private DbLinkEntity dbLinkEntity;
    
    private Connection preConnection;
    
    /**
     * 执行的sql语句用占位符代替 注意：一个对象只对应一条SQL
     */
    private String sql;
    
    /**
     * sql对应占位符的值
     */
    private List<?> dataList = new ArrayList<>();
    
    /**
     * 批量参数
     */
    private List<List<?>> multiDataList = new ArrayList<>();
    
    /**
     * SQL命令类型
     */
    private String sqlCommandType;
    
    /**
     * 无参数SQL语句
     */
    public PrepSqlDTO(String sql) {
        this.sql = sql;
    }
    
    /**
     * 快捷有参SQL语句
     */
    public PrepSqlDTO(String sql, Object... objs) {
        this.sql = sql;
        this.dataList = Arrays.asList(objs);
    }
    
    /**
     * 有参SQL语句
     */
    public PrepSqlDTO(String sql, List<?> prepareDataList) {
        this.sql = sql;
        this.dataList = prepareDataList;
    }
    
    public static Function<String, DbLinkEntity> getDbLinkFun() {
        return dbLinkFun;
    }
    
    public static void setDbLinkFun(Function<String, DbLinkEntity> dbLinkFun) {
        PrepSqlDTO.dbLinkFun = dbLinkFun;
    }
    
    /**
     * 获取切源后的数据源连接, 并清除自动切源记录
     *
     * @param dbLinkEntity
     * @return
     * @throws DataException
     */
    public static Connection getConn(DbLinkEntity dbLinkEntity) throws DataException {
        try {
            return new PrepSqlDTO().withConn(dbLinkEntity).switchConn().getConnection();
        } catch (SQLException d) {
            d.printStackTrace();
            throw new DataException(d.getMessage());
        }
    }
    
    /* =============================== 构造方法 ============================== */
    
    /**
     * 获取切源后的数据源连接, 并清除自动切源记录
     *
     * @return
     * @throws SQLException
     */
    private Connection getConnection() throws SQLException {
        try {
            Connection conn = preConnection;
            if (conn == null) {
                conn = DynamicDataSourceUtil.getCurrentConnection();
            }
            ConnUtil.switchConnectionSchema(conn);
            return conn;
        } finally {
            if (preConnection == null) {
                DynamicDataSourceUtil.clearSwitchDataSource();
            }
        }
    }
    
    /**
     * 该方法会自动将数据源切换至配置的目标源 调用完后若没有使用获取Connection方法需要手动调用 DynamicDataSourceUtil.clearSwitchDataSource()清除切源记录
     *
     * @return
     * @throws SQLException
     * @throws DataException
     */
    public PrepSqlDTO switchConn() throws SQLException, DataException {
        if (preConnection == null) {
            if (this.dbLinkEntity != null) {
                if (this.dbLinkEntity.getId() != null && !"0".equals(this.dbLinkEntity.getId())) {
                    // 增加并切换数据源
                    DynamicDataSourceUtil.switchToDataSource(dbLinkEntity);
                } else {
                    if (dbLinkEntity.getUrl() != null) {
                        DynamicDataSourceUtil.switchToDataSource(dbLinkEntity.getUserName(), dbLinkEntity.getPassword(),
                                dbLinkEntity.getUrl(), dbLinkEntity.getDbType());
                    } else {
                        //切换只主库
                        DynamicDataSourceUtil.switchToDataSource(null);
                    }
                }
            } else {
                throw new SQLException("dbLinkEntity数据库连接对象不能为空");
            }
        }
        return this;
    }
    
    public void clearSwitchDataSource() {
        if (preConnection == null) {
            DynamicDataSourceUtil.clearSwitchDataSource();
        }
    }
    
    public PrepSqlDTO withConn(String dbLinkId) {
        this.dbLinkEntity = PrepSqlDTO.dbLinkFun.apply(dbLinkId);
        return this;
    }
    
    public PrepSqlDTO withConn(DbLinkEntity dbLinkEntity) {
        this.dbLinkEntity = dbLinkEntity;
        return this;
    }
    
    public PrepSqlDTO withConn(DataSourceUtil dataSourceUtil, String dbName) {
        this.dbLinkEntity = dataSourceUtil.init(dbName);
        return this;
    }
    
    public PrepSqlDTO withConn(String user, String password, String url) {
        this.dbLinkEntity = new DbLinkEntity();
        dbLinkEntity.setUserName(user);
        dbLinkEntity.setPassword(password);
        dbLinkEntity.setUrl(url);
        return this;
    }
    
    public PrepSqlDTO withConn(Connection conn) {
        preConnection = conn;
        return this;
    }
    
    /* =================== 同一条语句，多个组参数 ======================== */
    
    public void addMultiData(List<?> prepareDataList) {
        this.multiDataList.add(prepareDataList);
    }
    
    public void addMultiData(Object... objs) {
        this.multiDataList.add(Arrays.asList(objs));
    }
    
    public Map<String, Object> getMapParams() {
        String sqlName = XSSEscape.escapeEmpty(this.sql);
        int index = 0;
        while (sqlName.contains("?") && index <= this.dataList.size()) {
            sqlName = sqlName.replaceFirst("\\?", "\\#{param_" + index + "}");
            index++;
        }
        Map<String, Object> params = new HashMap<>();
        params.put("sql", sqlName);
        for (int i = 0; i < this.dataList.size(); i++) {
            Object dataObject = this.dataList.get(i);
            params.put("param_" + i, dataObject);
        }
        return params;
    }
    
}
