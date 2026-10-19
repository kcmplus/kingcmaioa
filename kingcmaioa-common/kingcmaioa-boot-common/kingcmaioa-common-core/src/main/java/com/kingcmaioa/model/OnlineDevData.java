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

import lombok.Data;

/**
 * 在线开发常用常量
 */
@Data
public class OnlineDevData {
    
    /**
     * 用于判断是否是有表数据
     */
    public static final String TABLE_CONST = "[]";
    
    /**
     * 详情id副本
     */
    public static final String INFO_ID = "_id";
    
    /**
     * 列表类型：1-普通列表
     */
    public static final Integer COLUMNTYPE_ONE = 1;
    //以下列表类型
    
    /**
     * 列表类型：2-左侧树
     */
    public static final Integer COLUMNTYPE_TOW = 2;
    
    /**
     * 列表类型：3-分组
     */
    public static final Integer COLUMNTYPE_THREE = 3;
    
    /**
     * 列表类型：4-行内编辑
     */
    public static final Integer COLUMNTYPE_FOUR = 4;
    
    /**
     * 列表类型：5-树形列表
     */
    public static final Integer COLUMNTYPE_FIVE = 5;
    
    /**
     * 禁用
     */
    public static final Integer STATE_DISABLE = 0;
    //状态启用禁用
    
    /**
     * 启用
     */
    public static final Integer STATE_ENABLE = 1;
    
    /**
     * 自定义表单
     */
    public static final Integer FORM_TYPE_DEV = 1;
    //表单类型
    
    /**
     * 系统表单
     */
    public static final Integer FORM_TYPE_SYS = 2;
    
    /**
     * 默认分类编码encode
     */
    public static final String DEFAULT_CATEGATY_ENCODE = "default";
    
    private OnlineDevData() {
    }
    
}
