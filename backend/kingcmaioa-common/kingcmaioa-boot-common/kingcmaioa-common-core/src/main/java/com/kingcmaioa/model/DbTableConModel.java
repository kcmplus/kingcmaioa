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
 * 数据建模DTO
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（https://www.kcm123.com）
 * @date 2024-09-26 上午9:18
 */
@Data
public class DbTableConModel {
    
    /**
     * 标识
     */
    private String id;
    
    /**
     * 表名
     */
    private String table;
    
    /**
     * 新表名
     */
    private String newTable;
    
    /**
     * 表说明
     */
    private String tableName;
    
    /**
     * 大小
     */
    private String size;
    
    /**
     * 总数
     */
    private Integer sum;
    
    /**
     * 说明
     */
    private String description;
    
    /**
     * 主键
     */
    private String primaryKey;
    
    /**
     * 数据源主键
     */
    private String dataSourceId;
}
