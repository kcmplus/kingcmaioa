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

import java.sql.ResultSet;

/**
 * 在SqlSessionFactory.openSession().select方法里ResultHandler中获取 mybatis执行完后resultSet已关闭不可用
 * <p>
 * 此缓存会在ResultSetInterceptor自动清空， 无需手动清空
 *
 * @author KINGCMAIOA开发平台组
 * @user N
 * @copyright 高玥贸易有限公司
 * @date 2024/10/14 17:12
 */
public class ResetSetHolder {
    
    private static final ThreadLocal<ResultSet> RESULTSET_HOLDER = new ThreadLocal<>();
    
    private ResetSetHolder() {
    }
    
    public static ResultSet getResultSet() {
        return RESULTSET_HOLDER.get();
    }
    
    public static void setResultSet(ResultSet resultSet) {
        RESULTSET_HOLDER.set(resultSet);
    }
    
    public static void clear() {
        RESULTSET_HOLDER.remove();
    }
    
}
