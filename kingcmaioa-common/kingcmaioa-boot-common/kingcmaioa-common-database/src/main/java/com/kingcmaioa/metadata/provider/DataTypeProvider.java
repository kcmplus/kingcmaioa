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
package com.kingcmaioa.metadata.provider;

import cn.hutool.cache.CacheUtil;
import cn.hutool.cache.impl.TimedCache;
import cn.hutool.core.collection.CollUtil;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.GlobalConst;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.metadata.model.DbBaseNew;
import com.kingcmaioa.util.TenantHolder;
import com.kingcmaioa.util.UserProvider;
import lombok.extern.slf4j.Slf4j;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

/**
 * 数据库数据类型映射配置
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/4/21 16:33:22
 */
@Slf4j
public class DataTypeProvider {
    
    private static final long CACHE_TIME = 48 * 60 * 60000L;
    
    // 租户加载锁
    private final ConcurrentHashMap<String, ReentrantLock> lockMap = new ConcurrentHashMap<>();
    
    private final ConfigValueUtil configValueUtil;
    
    // 未使用的情况下, 默认48小时失效, 使用后重新计算缓存时效
    private final TimedCache<String, Map<String, DbBase>> baseType = CacheUtil.newTimedCache(CACHE_TIME);
    
    // 内容提供者
    private final DynamicDataTypeProvider dynamicDataTypeProvider;
    
    public DataTypeProvider(ConfigValueUtil configValueUtil, DynamicDataTypeProvider dynamicDataTypeProvider) {
        this.configValueUtil = configValueUtil;
        this.dynamicDataTypeProvider = dynamicDataTypeProvider;
        // 执行定时清理
        baseType.schedulePrune(CACHE_TIME);
    }
    
    public void removeTenantCache(String tenantId) {
        baseType.remove(tenantId);
    }
    
    /**
     * 初始化各个数据库的映射
     */
    public void loadDataType(String tenantId) {
        List<DbBaseNew> allDbType = dynamicDataTypeProvider.getAllDbType();
        Map<String, DbBase> tenantMaps = baseType.get(tenantId);
        if (tenantMaps == null) {
            tenantMaps = new ConcurrentHashMap<>();
            baseType.put(tenantId, tenantMaps);
        }
        if (CollUtil.isNotEmpty(allDbType)) {
            for (DbBaseNew item : allDbType) {
                tenantMaps.put(item.getKingcmaioaDbEncode(), item);
            }
        }
    }
    
    /**
     * 获取当前租户的全部数据库配置
     */
    public Map<String, DbBase> getAllDbMap() {
        UserInfo userInfo = UserProvider.getUser();
        // 未登录不获取
        if (userInfo.getToken() == null) {
            return Collections.emptyMap();
        }
        // 默认租户或者当前租户
        String tenantId = GlobalConst.DEFAULT_TENANT_VALUE;
        if (configValueUtil.isMultiTenancy()) {
            tenantId = TenantHolder.getDatasourceId();
        }
        // 开启租户未获取到租户 不进行获取
        if (tenantId != null) {
            // 租户配置中的信息
            if (!baseType.containsKey(tenantId) || baseType.get(tenantId).isEmpty()) {
                // 租户其他线程正在加载则直接返回
                ReentrantLock lock = lockMap.computeIfAbsent(tenantId, k -> new ReentrantLock());
                boolean isLock = false;
                try {
                    isLock = lock.tryLock();
                    if (isLock) {
                        loadDataType(tenantId);
                    } else {
                        log.debug("[{}]数据库映射加载中, 直接返回", tenantId);
                        return Collections.emptyMap();
                    }
                } finally {
                    if (isLock) {
                        lock.unlock();
                    }
                }
            }
            Map<String, DbBase> dbMaps = baseType.get(tenantId);
            if (CollUtil.isNotEmpty(dbMaps)) {
                return dbMaps;
            }
        }
        return Collections.emptyMap();
    }
    
    /**
     * 获取具体数据库分类配置
     *
     * @param dbType 数据库分类
     */
    public DbBase getDbByType(String dbType) {
        Map<String, DbBase> allDbMap = this.getAllDbMap();
        if (CollUtil.isNotEmpty(allDbMap)) {
            return allDbMap.get(dbType);
        }
        return null;
    }
}
