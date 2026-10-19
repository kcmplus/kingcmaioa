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
package com.kingcmaioa.util.data;

/**
 * 数据库上下文切换
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 8:49
 * @see com.kingcmaioa.util.TenantHolder
 * @deprecated 后续版本删除，请使用TenantHolder
 */
@Deprecated
public class DataSourceContextHolder {
    
    private static final ThreadLocal<String> CONTEXT_DB_NAME_HOLDER = new ThreadLocal<>();
    
    private static final ThreadLocal<String> CONTEXT_DB_ID_HOLDER = new ThreadLocal<>();
    
    private static final ThreadLocal<Boolean> CONTEXT_ASSIGN_HOLDER = new ThreadLocal<>();
    
    private DataSourceContextHolder() {
    }
    
    /**
     * 设置当前数据库
     */
    public static void setDatasource(String dbId, String dbName, boolean assign) {
        CONTEXT_DB_NAME_HOLDER.set(dbName);
        CONTEXT_DB_ID_HOLDER.set(dbId);
        CONTEXT_ASSIGN_HOLDER.set(assign);
    }
    
    /**
     * 取得当前数据源Id
     */
    public static String getDatasourceId() {
        return CONTEXT_DB_ID_HOLDER.get();
    }
    
    /**
     * 取得当前数据源名称
     */
    public static String getDatasourceName() {
        return CONTEXT_DB_NAME_HOLDER.get();
    }
    
    public static Boolean isAssignDataSource() {
        return Boolean.TRUE.equals(CONTEXT_ASSIGN_HOLDER.get());
    }
    
    /**
     * 清除上下文数据
     */
    public static void clearDatasourceType() {
        CONTEXT_DB_NAME_HOLDER.remove();
        CONTEXT_DB_ID_HOLDER.remove();
        CONTEXT_ASSIGN_HOLDER.remove();
    }
}
