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
package com.kingcmaioa.util.type;

import lombok.Data;

/**
 * 权限类型常量表
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（https://www.kcm123.com）
 * @date 2024-03-23
 */
@Data
public class AuthorizeType {
    
    /**
     * 用户权限
     */
    public static final String USER = "User";
    
    /**
     * 岗位权限
     */
    public static final String POSITION = "Position";
    
    /**
     * 角色权限
     */
    public static final String ROLE = "Role";
    
    /**
     * 按钮权限
     */
    public static final String BUTTON = "button";
    
    /**
     * 菜单权限
     */
    public static final String MODULE = "module";
    
    /**
     * 列表权限
     */
    public static final String COLUMN = "column";
    
    /**
     * 数据权限
     */
    public static final String RESOURCE = "resource";
    
    /**
     * 表单权限
     */
    public static final String FORM = "form";
    
    private AuthorizeType() {
    }
}
