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
package com.kingcmaioa.database.source;

import lombok.Data;

import java.sql.Connection;
import java.sql.DatabaseMetaData;

/**
 * 类功能
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024/10/21
 */
@Data
public class DbModel {
    
    /**
     * 数据库目录
     */
    private String catalog;
    
    /**
     * jdbc数据库类型
     */
    private String jdbcDbType;
    
    /**
     * 数据库版本号 例：8.0.15
     */
    private String version;
    
    /**
     * 数据库大版本 例：8
     */
    private Integer majorVersion;
    
    /**
     * 数据库连接
     */
    private String url;
    
    public DbModel(Connection connection) {
        try {
            //从conn中获取数据库的元数据
            DatabaseMetaData databaseMetaData = connection.getMetaData();
            /*============库信息===========*/
            //连接的库名目录
            this.catalog = connection.getCatalog();
            //数据库类型 MYSQL ORACLE
            this.jdbcDbType = databaseMetaData.getDatabaseProductName();
            //数据库版本号 8.0.15
            this.version = databaseMetaData.getDatabaseProductVersion();
            //数据库大版本 8
            this.majorVersion = databaseMetaData.getDatabaseMajorVersion();
            //jdbc连接的url
            this.url = databaseMetaData.getURL();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
