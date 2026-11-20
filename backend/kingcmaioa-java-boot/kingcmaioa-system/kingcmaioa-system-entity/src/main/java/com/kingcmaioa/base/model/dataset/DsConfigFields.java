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
package com.kingcmaioa.base.model.dataset;

import lombok.Data;

/**
 * 配置式字段属性
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/9/9 17:27:00
 */
@Data
public class DsConfigFields {
    
    /**
     * 字段名
     */
    private String field;
    
    /**
     * 字段备注
     */
    private String fieldName;
    
    /**
     * 字段类型
     */
    private String dataType;
    
    //一下用于组装sql
    
    /**
     * 表名
     */
    private String table;
    
    /**
     * 字段别名
     */
    private String fieldAlias;
}
