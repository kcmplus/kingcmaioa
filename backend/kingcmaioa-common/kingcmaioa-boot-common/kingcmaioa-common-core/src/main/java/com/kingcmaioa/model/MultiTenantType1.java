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
package com.kingcmaioa.model;

import lombok.Getter;

/**
 * @author KINGCMAIOA开发平台组
 * @user N
 * @copyright 高玥贸易有限公司
 * @date 2024/9/26 20:32
 */
@Getter
public enum MultiTenantType1 {
    
    /**
     * 表中字段过滤租户数据
     */
    COLUMN("字段模式"),
    
    /**
     * 动态替换SQL {租户ID}.表名
     */
    SCHEMA("SCHEMA模式");
    
    private final String directions;
    
    MultiTenantType1(String directions) {
        this.directions = directions;
    }
    
    public boolean eq(String val) {
        return this.name().equalsIgnoreCase(val);
    }
    
    public boolean eq(MultiTenantType1 val) {
        if (val == null) {
            return false;
        }
        return eq(val.name());
    }
}
