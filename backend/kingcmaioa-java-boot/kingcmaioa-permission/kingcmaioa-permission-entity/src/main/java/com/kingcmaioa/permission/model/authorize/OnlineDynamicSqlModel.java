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
package com.kingcmaioa.permission.model.authorize;

import lombok.Data;
import org.mybatis.dynamic.sql.BasicColumn;
import org.mybatis.dynamic.sql.SqlTable;

import java.util.List;

/**
 * dynamicSql模型
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.4
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/9/27
 */
@Data
public class OnlineDynamicSqlModel {
    
    private List<BasicColumn> columns;
    
    private SqlTable sqlTable;
    
    private String tableName;
    
    private boolean isMain;
    
    private String foreign;
    
    private String relationKey;
    
    public OnlineDynamicSqlModel() {
    
    }
    
    public OnlineDynamicSqlModel(SqlTable sqlTable, List<BasicColumn> sqlColumns) {
        this.sqlTable = sqlTable;
        this.columns = sqlColumns;
        this.isMain = true;
    }
    
    public OnlineDynamicSqlModel(SqlTable sqlTable, List<BasicColumn> sqlColumns, String foreign, String relationKey,
            boolean b) {
        this.sqlTable = sqlTable;
        this.columns = sqlColumns;
        this.foreign = foreign;
        this.relationKey = relationKey;
        this.isMain = b;
    }
}
