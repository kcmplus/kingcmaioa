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
package com.kingcmaioa.database.sql.model;

import com.kingcmaioa.database.source.impl.DbSQLServer;
import lombok.Data;

/**
 * 类功能
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.3
 * @copyright 高玥贸易有限公司
 * @date 2024-06-10
 */
@Data
public class DbStruct {
    
    /* ============= 通用 ============= */
    
    /**
     * 用户名
     */
    private String userName;
    
    /**
     * 表空间
     */
    private String dbTableSpace;
    
    /* ============= Mysql ============= */
    
    /**
     * 库名 Mysql目前没有使用到模式
     */
    private String mysqlDbName;
    
    /* ============= Oracle ============= */
    
    /**
     * 模式 Oracle目前没有使用库名 与用户同名
     */
    private String oracleDbSchema;
    
    /**
     * Oracle 额外参数
     */
    private String oracleParam;
    /* ============= SqlServer ============= */
    
    /**
     * 库名
     */
    private String sqlServerDbName;
    
    /**
     * 模式（暂时不使用） 默认：dbo 可选：guest
     */
    private String sqlServerDbSchema = DbSQLServer.DEF_SCHEMA;
    
    /* ============= Dm ============= */
    
    /**
     * 模式 Dm目前没有使用库名 与用户同名
     */
    private String dmDbSchema;
    
    /* ============= KingBase ============= */
    
    /**
     * 库名
     */
    private String kingBaseDbName;
    
    /**
     * 模式 默认：public
     */
    private String kingBaseDbSchema = "public";
    
    /* ============= PostGre ============= */
    
    /**
     * 库名
     */
    private String postGreDbName;
    
    /**
     * 模式（暂时不使用） 默认：public
     */
    private String postGreDbSchema = "public";
    
}
