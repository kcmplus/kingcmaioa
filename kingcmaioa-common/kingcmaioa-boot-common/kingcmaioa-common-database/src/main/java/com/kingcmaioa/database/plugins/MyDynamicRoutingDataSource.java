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

import com.baomidou.dynamic.datasource.DynamicRoutingDataSource;
import com.baomidou.dynamic.datasource.provider.DynamicDataSourceProvider;
import com.baomidou.dynamic.datasource.toolkit.DynamicDataSourceContextHolder;
import com.baomidou.dynamic.datasource.tx.ConnectionFactory;
import com.baomidou.dynamic.datasource.tx.ConnectionProxy;
import com.baomidou.dynamic.datasource.tx.TransactionContext;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.database.util.ConnUtil;
import com.kingcmaioa.database.util.DynamicDataSourceUtil;
import com.kingcmaioa.database.util.TenantDataSourceUtil;
import com.kingcmaioa.exception.ConnectDatabaseException;
import com.kingcmaioa.util.TenantHolder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/**
 * 自定义动态数据源类
 *
 * @author KINGCMAIOA开发平台组
 * @user N
 * @copyright 高玥贸易有限公司
 * @date 2024/10/8 16:06
 */
@Slf4j
public class MyDynamicRoutingDataSource extends DynamicRoutingDataSource {
    
    public MyDynamicRoutingDataSource(List<DynamicDataSourceProvider> providers) {
        super(providers);
    }
    
    @Override
    public Connection getConnection() throws SQLException {
        String xid = TransactionContext.getXID();
        String ds = DynamicDataSourceContextHolder.peek();
        boolean switchDs = false;
        if (DynamicDataSourceUtil.isPrimaryDataSoure() && TenantHolder.isRemote()) {
            //租户系统指定数据源, 如果当前源为主库 直接切换至指定源, 处理事务开启时Spring先行获取连接未切库问题
            ds = TenantDataSourceUtil.getTenantAssignDataSourceMasterKeyName();
            DynamicDataSourceContextHolder.push(ds);
            switchDs = true;
        }
        try {
            if (!StringUtils.hasText(xid)) {
                return getMyDataSource(ds);
            } else {
                String tKey = !StringUtils.hasText(ds) ? "default" : ds;
                ConnectionProxy connection = ConnectionFactory.getConnection(xid, tKey);
                return connection == null ? getConnectionProxy(xid, tKey, getMyDataSource(ds)) : connection;
            }
        } finally {
            if (switchDs) {
                DynamicDataSourceContextHolder.poll();
            }
        }
    }
    
    private Connection getMyDataSource(String dsKey) throws SQLException {
        try {
            DataSource dataSource = getDataSource(dsKey);
            Connection connection = dataSource.getConnection();
            ConnUtil.switchConnectionSchema(connection);
            return connection;
        } catch (SQLException e) {
            //移除运行中动态创建的数据源
            //避免第三方数据库关闭后一直尝试重新创建连接
            if (DynamicDataSourceUtil.containsLink(dsKey)) {
                try {
                    removeDataSource(dsKey);
                } catch (Exception exception) {
                    log.error("关闭动态数据源【" + dsKey + "】失败", exception);
                }
            } else if (TenantHolder.isRemote()) {
                //租户指定数据源 连接失败全部移除
                TenantDataSourceUtil.removeAllAssignDataSource();
            }
            throw new ConnectDatabaseException(MsgCode.DB302.get(), e);
        }
    }
    
    private Connection getConnectionProxy(String xid, String ds, Connection connection) {
        ConnectionProxy connectionProxy = new ConnectionProxy(connection, ds);
        ConnectionFactory.putConnection(xid, ds, connectionProxy);
        return connectionProxy;
    }
}
