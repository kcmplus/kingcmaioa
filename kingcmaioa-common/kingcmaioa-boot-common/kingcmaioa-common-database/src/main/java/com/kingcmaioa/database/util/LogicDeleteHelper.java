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

/**
 * 调用setIsIgnoreLogicDelete 设置后续Mapper查询忽略字段多租户 调用setDeleteAction 表示当前是删除操作
 *
 * @author KINGCMAIOA开发平台组
 * @user N
 * @copyright 高玥贸易有限公司
 * @date 2024/10/14 17:12
 */
public class LogicDeleteHelper {
    
    private static final ThreadLocal<Boolean> ISIGNORELOGICDELETE_HOLDER = new ThreadLocal<>();
    
    private static final ThreadLocal<Boolean> ISDELETEACTION_HOLDER = new ThreadLocal<>();
    
    private LogicDeleteHelper() {
    }
    
    public static boolean isIgnoreLogicDelete() {
        return Boolean.TRUE.equals(ISIGNORELOGICDELETE_HOLDER.get());
    }
    
    public static void setIgnoreLogicDelete() {
        ISIGNORELOGICDELETE_HOLDER.set(true);
    }
    
    public static void clearIgnoreLogicDelete() {
        ISIGNORELOGICDELETE_HOLDER.remove();
    }
    
    public static boolean isDeleteAction() {
        return Boolean.TRUE.equals(ISDELETEACTION_HOLDER.get());
    }
    
    public static void setDeleteAction() {
        ISDELETEACTION_HOLDER.set(true);
    }
    
    public static void clearDeleteAction() {
        ISDELETEACTION_HOLDER.remove();
    }
    
    public static boolean isMybatisPlusMethod(String msId) {
        return msId.startsWith("com.baomidou.mybatisplus.core.injector.methods") || msId.startsWith(
                "com.github.yulichang.method.mp");
    }
    
}
