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

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.text.StrPool;
import com.alibaba.druid.pool.DruidDataSource;
import com.baomidou.dynamic.datasource.DynamicRoutingDataSource;
import com.baomidou.dynamic.datasource.creator.DataSourceProperty;
import com.baomidou.dynamic.datasource.creator.DefaultDataSourceCreator;
import com.baomidou.dynamic.datasource.creator.druid.DruidConfig;
import com.baomidou.dynamic.datasource.ds.ItemDataSource;
import com.baomidou.dynamic.datasource.enums.DdConstants;
import com.baomidou.dynamic.datasource.spring.boot.autoconfigure.DynamicDataSourceProperties;
import com.baomidou.dynamic.datasource.toolkit.DynamicDataSourceContextHolder;
import com.kingcmaioa.database.constant.DbConst;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.source.impl.DbOracle;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.LockObjectUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TenantHolder;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.map.LRUMap;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Map;
import java.util.Optional;
import java.util.Properties;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * 动态切换数据源， 配合DynamicDatasource数据源
 *
 * @author KINGCMAIOA开发平台组
 * @user N
 * @copyright 高玥贸易有限公司
 * @date 2024/9/26 20:57
 */
@Slf4j
public class DynamicDataSourceUtil {
    
    private static final int MAX_DATASOURCE_COUNT = 300;
    
    //最多保存三百个数据源， 按使用率淘汰
    private static final LRUMap<String, DbLinkEntity> LINK_CACHE = new LRUMap<>(MAX_DATASOURCE_COUNT);
    
    private static final Lock REENTRANT_LOCK = new ReentrantLock();
    
    public static DataSourceUtil dataSourceUtil;
    
    @Getter
    public static DynamicRoutingDataSource dynamicRoutingDataSource;
    
    @Getter
    public static DynamicDataSourceProperties dynamicDataSourceProperties;
    
    private static DefaultDataSourceCreator defaultDataSourceCreator;
    
    private DynamicDataSourceUtil() {
    }
    
    public static void init(DataSource dynamicRoutingDataSource,
            DynamicDataSourceProperties dynamicDataSourceProperties, DefaultDataSourceCreator defaultDataSourceCreator,
            DataSourceUtil dataSourceUtil) {
        DynamicDataSourceUtil.dynamicRoutingDataSource = (DynamicRoutingDataSource) dynamicRoutingDataSource;
        DynamicDataSourceUtil.dynamicDataSourceProperties = dynamicDataSourceProperties;
        DynamicDataSourceUtil.defaultDataSourceCreator = defaultDataSourceCreator;
        DynamicDataSourceUtil.dataSourceUtil = new DataSourceUtil();
        BeanUtils.copyProperties(dataSourceUtil, DynamicDataSourceUtil.dataSourceUtil);
    }
    
    /**
     * 创建并切换至远程数据源
     *
     * @param userName
     * @param password
     * @param url
     * @throws DataException
     * @throws SQLException
     */
    public static DbLinkEntity switchToDataSource(String userName, String password, String url, String dbType)
            throws DataException, SQLException {
        String dbKey = genDbLinkKey(userName + password + url);
        DbLinkEntity dbLinkEntity = new DbLinkEntity();
        dbLinkEntity.setId(dbKey);
        dbLinkEntity.setUserName(userName);
        dbLinkEntity.setPassword(password);
        dbLinkEntity.setUrl(url);
        if (StringUtil.isEmpty(dbType)) {
            dbLinkEntity.setDbType(DbTypeUtil.getDb(url).getKingcmaioaDbEncode());
        } else {
            dbLinkEntity.setDbType(dbType);
        }
        switchToDataSource(dbLinkEntity);
        return dbLinkEntity;
    }
    
    /**
     * 创建并切换至远程数据源 dbLinkEntity 为空不或ID为空切换为默认数据源 多数据源层级 +1
     *
     * @param dbLinkEntity
     * @throws DataException
     */
    public static void switchToDataSource(DbLinkEntity dbLinkEntity) throws DataException, SQLException {
        //切换目标为系统主库 数据源层级+1
        if (dbLinkEntity == null || StringUtils.isEmpty(dbLinkEntity.getId()) || "0".equals(dbLinkEntity.getId())) {
            if (TenantHolder.isRemote()) {
                //租户指定数据源
                String dbKey = genDbLinkKey(StrPool.DASHED + DdConstants.MASTER);
                DynamicDataSourceContextHolder.push(dbKey);
            } else {
                DynamicDataSourceContextHolder.push(null);
            }
            return;
        }
        String dbKey = genDbLinkKey(dbLinkEntity.getId());
        addDataSource(dbLinkEntity);
        DynamicDataSourceContextHolder.push(dbKey);
    }
    
    /**
     * 创建并切换至远程数据源 dbLinkEntity 为空不或ID为空切换为默认数据源 多数据源层级 +1
     *
     * @param dbLinkEntity
     * @throws DataException
     */
    public static void addDataSource(DbLinkEntity dbLinkEntity) throws DataException, SQLException {
        addDataSource(null, dbLinkEntity);
    }
    
    /**
     * 创建并切换至远程数据源 dbLinkEntity 为空不或ID为空切换为默认数据源 多数据源层级 +1
     *
     * @param dbKey
     * @param dbLinkEntity
     * @throws DataException
     */
    public static void addDataSource(String dbKey, DbLinkEntity dbLinkEntity) throws DataException, SQLException {
        //主数据源不添加
        if (dbLinkEntity == null || StringUtils.isEmpty(dbLinkEntity.getId()) || "0".equals(dbLinkEntity.getId())) {
            return;
        }
        if (StringUtil.isEmpty(dbKey)) {
            dbKey = genDbLinkKey(dbLinkEntity.getId());
        }
        String removeKey = null;
        boolean insert = true;
        Lock lock = LockObjectUtil.lockObject(dbKey);
        lock.lock();
        try {
            if (dynamicRoutingDataSource.getDataSources().containsKey(dbKey)) {
                REENTRANT_LOCK.lock();
                try {
                    if (LINK_CACHE.get(dbKey).equals(dbLinkEntity)) {
                        insert = false;
                    }
                } finally {
                    REENTRANT_LOCK.unlock();
                }
            }
            if (insert) {
                DataSource ds = createDataSource(dbLinkEntity);
                //单独设置动态切换的数据源参数
                if (ds instanceof ItemDataSource
                        && ((ItemDataSource) ds).getRealDataSource() instanceof DruidDataSource) {
                    //运行中创建的连接， 30分钟空闲后不保留
                    ((DruidDataSource) ((ItemDataSource) ds).getRealDataSource()).setMinIdle(0);
                }
                
                dynamicRoutingDataSource.addDataSource(dbKey, ds);
                REENTRANT_LOCK.lock();
                try {
                    if (LINK_CACHE.size() == MAX_DATASOURCE_COUNT) {
                        removeKey = LINK_CACHE.firstKey();
                    }
                    LINK_CACHE.put(dbKey, dbLinkEntity);
                } finally {
                    REENTRANT_LOCK.unlock();
                }
            }
        } finally {
            lock.unlock();
        }
        if (removeKey != null) {
            try {
                dynamicRoutingDataSource.removeDataSource(removeKey);
            } catch (Exception e) {
                log.error("移除数据源失败：{}", e.getMessage());
            }
        }
    }
    
    public static String genDbLinkKey(String linkId) {
        String tenantId = Optional.ofNullable(TenantHolder.getDatasourceId()).orElse("");
        return tenantId + linkId;
    }
    
    /**
     * 移除当前设置的远程数据源， 清除上次清除之后切换的所有数据源 需要先调用 switchToDataSource切换数据源
     */
    public static void clearSwitchDataSource() {
        DynamicDataSourceContextHolder.poll();
    }
    
    /**
     * 获取当前数据源的数据链接(切库后的) 用完之后一定要关闭
     *
     * @return
     * @throws SQLException
     */
    public static Connection getCurrentConnection() throws SQLException {
        return dynamicRoutingDataSource.getConnection();
    }
    
    /**
     * 创建数据源
     *
     * @param dbLinkEntity
     * @param <T>
     * @return
     * @throws DataException
     * @throws SQLException
     */
    public static <T extends DataSourceUtil> DataSource createDataSource(T dbLinkEntity)
            throws DataException, SQLException {
        return createDataSource(dbLinkEntity, dbLinkEntity.getUrl());
    }
    
    /**
     * 创建数据源
     *
     * @param dbLinkEntity
     * @param url          覆盖自动生成的连接地址
     * @param <T>
     * @return
     * @throws DataException
     * @throws SQLException
     */
    public static <T extends DataSourceUtil> DataSource createDataSource(T dbLinkEntity, String url)
            throws DataException {
        DataSourceProperty dataSourceProperty = createDataSourceProperty(dbLinkEntity, url);
        return defaultDataSourceCreator.createDataSource(dataSourceProperty);
    }
    
    public static <T extends DataSourceUtil> DataSourceProperty createDataSourceProperty(T dbLinkEntity, String url) {
        if (StringUtil.isEmpty(url)) {
            url = ConnUtil.getUrl(dbLinkEntity, dbLinkEntity.getDbName());
        }
        DataSourceProperty dataSourceProperty = new DataSourceProperty();
        dataSourceProperty.setUsername(dbLinkEntity.getAutoUsername());
        dataSourceProperty.setPassword(dbLinkEntity.getAutoPassword());
        dataSourceProperty.setUrl(url);
        dataSourceProperty.setDriverClassName(
                Optional.ofNullable(dbLinkEntity.getDriver()).orElse(DbTypeUtil.getDb(dbLinkEntity).getDriver()));
        DruidConfig druidConfig = BeanUtil.copyProperties(dynamicDataSourceProperties.getDruid(), DruidConfig.class);
        dataSourceProperty.setLazy(true);
        druidConfig.setBreakAfterAcquireFailure(true);
        //不同库设置检查SQL语句,SqlServer, Mysql, Oracle, Postgre已有默认SQL检查器
        if (druidConfig.getValidationQuery() == null && (DbTypeUtil.checkMySQL(dbLinkEntity)
                || DbTypeUtil.checkKingbase(dbLinkEntity) || DbTypeUtil.checkDM(dbLinkEntity))) {
            druidConfig.setValidationQuery("select 1;");
        }
        // oracle参数处理
        if (DbTypeUtil.checkOracle(dbLinkEntity)) {
            Properties connectionProperties = druidConfig.getConnectionProperties();
            Properties aDefault = DbOracle.setConnProp("Default", dbLinkEntity.getUserName(),
                    dbLinkEntity.getPassword());
            if (connectionProperties == null) {
                connectionProperties = aDefault;
            } else {
                connectionProperties.putAll(aDefault);
            }
            druidConfig.setConnectionProperties(connectionProperties);
        }
        
        // 数据连接动态调整转码配置
        if (dbLinkEntity instanceof DbLinkEntity) {
            DbLinkEntity link = (DbLinkEntity) dbLinkEntity;
            if (StringUtils.isNotEmpty(link.getId()) && !"0".equals(dbLinkEntity.getId())) {
                String param = dbLinkEntity.getOracleParam();
                String serverEncoding = null;
                String clientEncoding = null;
                if (StringUtil.isNotEmpty(param)) {
                    Map<String, Object> params = JsonUtil.stringToMap(dbLinkEntity.getOracleParam());
                    if (!params.isEmpty()) {
                        serverEncoding = (String) params.get(DbConst.ENCODING_CONVERT_SERVER);
                        clientEncoding = (String) params.get(DbConst.ENCODING_CONVERT_CLIENT);
                    }
                }
                if ((StringUtil.isEmpty(serverEncoding) || StringUtil.isEmpty(clientEncoding))) {
                    if (dataSourceProperty.getDruid().getConnectionProperties() != null) {
                        dataSourceProperty.getDruid()
                                .getConnectionProperties()
                                .put(DbConst.ENCODING_CONVERT_SERVER, "");
                        dataSourceProperty.getDruid()
                                .getConnectionProperties()
                                .put(DbConst.ENCODING_CONVERT_CLIENT, "");
                    }
                } else {
                    String filters = dataSourceProperty.getDruid().getFilters();
                    if (StringUtil.isEmpty(filters)) {
                        filters = DbConst.ENCODING_CONVERT_FILTER;
                    } else {
                        filters += "," + DbConst.ENCODING_CONVERT_FILTER;
                    }
                    dataSourceProperty.getDruid().setFilters(filters);
                    if (dataSourceProperty.getDruid().getConnectionProperties() == null) {
                        dataSourceProperty.getDruid().setConnectionProperties(new Properties());
                    }
                    dataSourceProperty.getDruid()
                            .getConnectionProperties()
                            .put(DbConst.ENCODING_CONVERT_SERVER, serverEncoding);
                    dataSourceProperty.getDruid()
                            .getConnectionProperties()
                            .put(DbConst.ENCODING_CONVERT_CLIENT, clientEncoding);
                }
            }
        }
        dataSourceProperty.setDruid(druidConfig);
        return dataSourceProperty;
    }
    
    /**
     * 当前是否是主库环境
     *
     * @return
     */
    public static boolean isPrimaryDataSoure() {
        String dsKey = DynamicDataSourceContextHolder.peek();
        return StringUtil.isEmpty(dsKey) || dynamicDataSourceProperties.getPrimary().equals(dsKey);
    }
    
    /**
     * 获取主库数据源类型
     *
     * @return
     */
    public static String getPrimaryDbType() {
        return dataSourceUtil.getDbType();
    }
    
    public static DataSourceUtil getDataSourceUtil() {
        return dataSourceUtil;
    }
    
    public static boolean containsLink(String key) {
        return LINK_CACHE.containsKey(key);
    }
    
}
