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
package com.kingcmaioa.util.dbcolum;

import lombok.Data;

/**
 * 常用字段常量类
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（https://www.kcm123.com）
 * @date 2024-03-15 09:00
 */
@Data
public class ColumnType {
    
    /**
     * MySQL字段常量
     */
    public static final String MYSQL_VARCHAR = "varchar";
    
    public static final String MYSQL_DATETIME = "datetime";
    
    public static final String MYSQL_DECIMAL = "decimal";
    
    public static final String MYSQL_TEXT = "text";
    
    /**
     * Oracle字段常量
     */
    public static final String ORACLE_NVARCHAR = "NVARCHAR2";
    
    public static final String ORACLE_DATE = "DATE";
    
    public static final String ORACLE_DECIMAL = "DECIMAL";
    
    public static final String ORACLE_CLOB = "CLOB";
    
    private ColumnType() {
    }
    
}
