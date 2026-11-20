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
package com.kingcmaioa.base.model.online;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/4/6
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuthFlieds {
    
    private String id;
    
    /**
     * 字段名
     */
    private String fullName;
    
    /**
     * 是否启用
     */
    private Boolean status;
    
    /**
     * encode
     */
    private String enCode;
    
    /**
     * 规则 （0.主表规则 1.副表规则 2.子表规则）
     */
    private Integer rule;
    
    /**
     * 控件类型
     */
    private String kingcmaioaKey;
    
    /**
     * 数据权限条件
     */
    private String authCondition;
    
    /**
     * 表名
     */
    private String bindTableName;
    
    /**
     * 子表规则key
     */
    private String childTableKey;
}
