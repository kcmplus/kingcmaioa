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

import com.kingcmaioa.model.tenant.TenantVO;

/**
 * 租户线程缓存工具类
 *
 * @author KINGCMAIOA开发平台组
 * @user N
 * @copyright 高玥贸易有限公司
 * @date 2023/12/01 16:16
 */
public class TenantHolder {
    
    private static final ThreadLocal<TenantVO> TENANT_CACHE = new ThreadLocal<>();
    
    private TenantHolder() {
    }
    
    public static TenantVO getLocalTenantCache() {
        return TENANT_CACHE.get();
    }
    
    public static void setLocalTenantCache(TenantVO tenantInfo) {
        TENANT_CACHE.set(tenantInfo);
    }
    
    public static void clearLocalTenantCache() {
        TENANT_CACHE.remove();
    }
    
    public static String getDatasourceId() {
        return getLocalTenantCache() == null ? null : getLocalTenantCache().getEnCode();
    }
    
    /**
     * 取得当前数据源名称
     */
    public static String getDatasourceName() {
        return getLocalTenantCache() == null ? null : getLocalTenantCache().getDbName();
    }
    
    public static boolean isSchema() {
        return getLocalTenantCache() != null && getLocalTenantCache().isSchema();
    }
    
    public static boolean isColumn() {
        return getLocalTenantCache() != null && getLocalTenantCache().isColumn();
    }
    
    public static boolean isRemote() {
        return getLocalTenantCache() != null && getLocalTenantCache().isRemote();
    }
    
    public static String getCurrentAppName() {
        return getLocalTenantCache() != null ? getLocalTenantCache().getCurrentAppName() : null;
    }
}
