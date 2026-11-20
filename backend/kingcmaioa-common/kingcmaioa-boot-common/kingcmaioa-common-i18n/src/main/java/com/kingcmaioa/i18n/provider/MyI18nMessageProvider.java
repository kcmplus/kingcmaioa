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
package com.kingcmaioa.i18n.provider;

import cn.hutool.cache.CacheUtil;
import cn.hutool.cache.impl.TimedCache;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.GlobalConst;
import com.kingcmaioa.constant.model.MCode;
import com.kingcmaioa.util.TenantHolder;
import com.kingcmaioa.util.UserProvider;
import lombok.extern.slf4j.Slf4j;

import java.util.Locale;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

/**
 * 国际化语言翻译
 */
@Slf4j
public class MyI18nMessageProvider implements I18nMessageProvider {
    
    private static final long CACHE_TIME = 48 * 60 * 60000L;
    
    // 租户语言加载锁
    private final ConcurrentHashMap<String, ReentrantLock> lockMap = new ConcurrentHashMap<>();
    
    private final ConfigValueUtil configValueUtil;
    
    // 未使用的情况下, 默认48小时失效, 使用后重新计算缓存时效
    private final TimedCache<String, TimedCache<String, Properties>> tenantMessageProperties = CacheUtil.newTimedCache(
            CACHE_TIME);
    
    // 翻译内容提供者
    private final DynamicMessageProvider dynamicMessageProvider;
    
    private final Properties emptyProperties = new Properties();
    
    public MyI18nMessageProvider(ConfigValueUtil configValueUtil, DynamicMessageProvider dynamicMessageProvider) {
        this.configValueUtil = configValueUtil;
        this.dynamicMessageProvider = dynamicMessageProvider;
        // 执行定时清理
        tenantMessageProperties.schedulePrune(CACHE_TIME);
    }
    
    public void removeTenantCache(String tenantId) {
        tenantMessageProperties.remove(tenantId);
    }
    
    public void loadTenantMessage(String tenantId, Locale locale) {
        Properties i18nListProperties = dynamicMessageProvider.getI18nListProperties(locale);
        TimedCache<String, Properties> tenantProperties = tenantMessageProperties.get(tenantId);
        if (tenantProperties == null) {
            tenantProperties = CacheUtil.newTimedCache(CACHE_TIME);
            tenantMessageProperties.put(tenantId, tenantProperties);
        }
        if (i18nListProperties == null) {
            // 语言加载失败, 一分钟后重新加载, 避免高频请求
            tenantProperties.put(locale.toLanguageTag(), emptyProperties, 60000L);
        } else {
            // 无论是否有内容返回都是加载成功, 如果properties为空没有翻译数据, 服务端新增翻译时会清空缓存重新加载
            tenantProperties.put(locale.toLanguageTag(), i18nListProperties);
        }
    }
    
    @Override
    public MCode getI18nMessage(String code, Locale locale) {
        UserInfo userInfo = UserProvider.getUser();
        // 未登录不获取
        if (userInfo.getToken() == null) {
            return null;
        }
        // 默认租户或者当前租户
        String tenantId = GlobalConst.DEFAULT_TENANT_VALUE;
        if (configValueUtil.isMultiTenancy()) {
            tenantId = TenantHolder.getDatasourceId();
        }
        // 开启租户未获取到租户 不进行翻译获取
        if (tenantId != null) {
            // 租户配置中的语言配置
            String languageTag = locale.toLanguageTag();
            if (!tenantMessageProperties.containsKey(tenantId) || !tenantMessageProperties.get(tenantId)
                    .containsKey(languageTag)) {
                // 租户其他线程正在加载多语言则直接返回
                ReentrantLock lock = lockMap.computeIfAbsent(tenantId, k -> new ReentrantLock());
                boolean isLock = false;
                try {
                    isLock = lock.tryLock();
                    if (isLock) {
                        loadTenantMessage(tenantId, locale);
                    } else {
                        log.debug("[{}]语言加载中, 直接返回", tenantId);
                        return null;
                    }
                } finally {
                    if (isLock) {
                        lock.unlock();
                    }
                }
            }
            Properties languageProperty = tenantMessageProperties.get(tenantId).get(languageTag, false);
            if (languageProperty != null) {
                Object message = languageProperty.get(code);
                if (message != null) {
                    return new MCode("", code, message.toString());
                }
            }
        }
        return null;
    }
}
