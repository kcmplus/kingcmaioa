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
package com.kingcmaioa.database.model.dto;

import com.kingcmaioa.database.model.interfaces.DbSourceOrDbLink;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.util.DataSourceUtil;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Connection;
import java.util.function.Function;

/**
 * 数据连接相关数据传输对象
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024/10/12
 */
@Data
@NoArgsConstructor
public class DbConnDTO {
    
    /**
     * 数据库基类
     */
    private DbBase dbBase;
    
    /**
     * 数据源信息
     */
    private DbSourceOrDbLink dbSourceInfo;
    
    /**
     * 数据连接
     */
    private Connection conn;
    
    private Function<String, Connection> connFunc;
    
    public DbConnDTO(DbBase dbBase, DataSourceUtil dbSource, Connection conn) {
        this.dbBase = dbBase;
        this.dbSourceInfo = dbSource;
        this.conn = conn;
    }
    
}
