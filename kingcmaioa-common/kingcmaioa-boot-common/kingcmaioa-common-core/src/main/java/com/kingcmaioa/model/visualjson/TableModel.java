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
package com.kingcmaioa.model.visualjson;

import lombok.Data;

import java.util.List;

@Data
public class TableModel {
    
    /**
     * 类型：1-主表、0-子表
     */
    private String typeId;
    
    /**
     * 表名
     */
    private String table;
    
    /**
     * 说明
     */
    private String comment;
    
    /**
     * 说明
     */
    private String tableName;
    
    /**
     * 主键
     */
    private String tableKey;
    
    /**
     * 外键字段
     */
    private String tableField;
    
    /**
     * 关联主表
     */
    private String relationTable;
    
    /**
     * 关联主键
     */
    private String relationField;
    
    private List<TableFields> fields;
    
    private String initName;
    
    /**
     * 是否子表, sub:子表 sub-kingcmaioa:副表 main:主表
     */
    private String tableTag;
    
    /**
     * 别名
     */
    private String aliasName;
}
