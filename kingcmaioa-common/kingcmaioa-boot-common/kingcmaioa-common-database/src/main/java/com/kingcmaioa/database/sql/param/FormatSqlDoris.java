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
package com.kingcmaioa.database.sql.param;

import com.kingcmaioa.database.model.dbfield.DbFieldModel;
import com.kingcmaioa.database.model.dbtable.DbTableFieldModel;
import com.kingcmaioa.database.source.DbBase;
import lombok.Data;

import java.util.List;

/**
 * 类功能
 *
 * @author KINGCMAIOA开发平台组
 * @version v3.4.5
 * @copyrignt 高玥贸易有限公司
 * @date 2024-12-23
 */
@Data
public class FormatSqlDoris {
    
    private String primaryField;
    
    /**
     * 添加主键相关内容
     *
     * @param sql               建表SQL
     * @param dbTableFieldModel 表字段对象
     * @param dbType            数据类型
     * @return sql语句
     */
    public static String getPrimaryFieldSql(String sql, DbTableFieldModel dbTableFieldModel, String dbType) {
        if (dbType.equals(DbBase.DORIS)) {
            List<DbFieldModel> dbFieldModelList = dbTableFieldModel.getDbFieldModelList();
            for (DbFieldModel dbFieldModel : dbFieldModelList) {
                if (Boolean.TRUE.equals(dbFieldModel.getIsPrimaryKey())) {
                    sql = sql.replace("{primary_column}", dbFieldModel.getField());
                }
            }
            sql = sql.replace("{tableComment}", dbTableFieldModel.getComment());
        }
        return sql;
    }
    
}
