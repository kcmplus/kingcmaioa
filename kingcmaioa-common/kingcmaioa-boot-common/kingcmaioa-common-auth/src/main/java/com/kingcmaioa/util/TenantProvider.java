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
package com.kingcmaioa.util;

import cn.dev33.satoken.session.SaSession;
import cn.dev33.satoken.session.SaSessionCustomUtil;
import com.kingcmaioa.model.BaseSystemInfo;
import lombok.extern.slf4j.Slf4j;

import static com.kingcmaioa.consts.AuthConsts.DEF_TENANT_ID;
import static com.kingcmaioa.consts.AuthConsts.TENANT_SESSION;

/**
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 */
@Slf4j
public class TenantProvider {
    
    private static final long TENANT_TIMEOUT = 60 * 60 * 24 * 30L;
    
    private static final ThreadLocal<BaseSystemInfo> BASE_SYSTEM_INFO_THREAD_LOCAL = new ThreadLocal<>();
    
    private TenantProvider() {
    }
    
    /**
     * 获取租户Redis存储对象
     *
     * @param tenantId
     * @return
     */
    public static SaSession getTenantSession(String tenantId) {
        if (tenantId == null) {
            tenantId = DEF_TENANT_ID;
        }
        SaSession saSession = SaSessionCustomUtil.getSessionById(TENANT_SESSION + tenantId);
        if (saSession != null && !saSession.get("init", false)) {
            saSession.set("init", true);
            saSession.updateTimeout(TENANT_TIMEOUT);
        }
        return saSession;
    }
    
    /**
     * 存入租户缓存空间
     *
     * @param tenantId
     * @param key
     * @param value
     */
    public static void putTenantCache(String tenantId, String key, Object value) {
        SaSession saSession = getTenantSession(tenantId);
        if (saSession != null) {
            saSession.set(key, value).updateTimeout(TENANT_TIMEOUT);
        }
    }
    
    /**
     * 获取租户缓存数据
     *
     * @param tenantId
     * @param key
     * @param <T>
     * @return
     */
    public static <T> T getTenantCache(String tenantId, String key) {
        SaSession saSession = getTenantSession(tenantId);
        if (saSession != null) {
            return (T) saSession.get(key);
        }
        return null;
    }
    
    /**
     * 删除租户缓存数据
     *
     * @param tenantId
     * @param key
     */
    public static void delTenantCache(String tenantId, String key) {
        SaSession saSession = getTenantSession(tenantId);
        if (saSession != null) {
            saSession.delete(key);
        }
    }
    
    public static void renewTimeout(String tenantId, long timeout) {
        if (tenantId == null) {
            tenantId = DEF_TENANT_ID;
        }
        SaSession saSession = getTenantSession(tenantId);
        if (saSession != null) {
            saSession.updateTimeout(timeout);
        }
    }
    
    /**
     * 获取系统设置信息
     *
     * @return
     */
    public static BaseSystemInfo getBaseSystemInfo() {
        return BASE_SYSTEM_INFO_THREAD_LOCAL.get();
    }
    
    public static void setBaseSystemInfo(BaseSystemInfo baseSystemInfo) {
        BASE_SYSTEM_INFO_THREAD_LOCAL.set(baseSystemInfo);
    }
    
    public static void clearBaseSystemIfo() {
        BASE_SYSTEM_INFO_THREAD_LOCAL.remove();
    }
    
}
