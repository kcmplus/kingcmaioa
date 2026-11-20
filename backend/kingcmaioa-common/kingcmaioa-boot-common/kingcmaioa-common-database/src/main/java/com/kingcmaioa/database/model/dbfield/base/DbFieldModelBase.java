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
package com.kingcmaioa.database.model.dbfield.base;

import lombok.Data;

/**
 * 类功能
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.3
 * @copyright 高玥贸易有限公司
 * @date 2024-06-09
 */
@Data
public class DbFieldModelBase {
    
    /**
     * 数据长度
     */
    protected String length;
    
    /**
     * 数据类型
     */
    protected String dataType;
    
    /**
     * 原数据类型
     */
    protected String dataTypeReal;
    
    /**
     * 字段名
     */
    protected String field;
    
    /**
     * 是否主键
     */
    protected Boolean isPrimaryKey;
    
    /**
     * 是否非空 （允空非空及0与1较容易混淆，故使用标识传作参数）
     */
    protected String nullSign;
    
    /**
     * 是否自增
     */
    protected Boolean isAutoIncrement;
    
    /**
     * 注释
     */
    protected String comment;
    
    /**
     * 默认值
     */
    protected String defaultValue;
    
}
