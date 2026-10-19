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
package com.kingcmaioa.database.sql;

import com.kingcmaioa.database.model.interfaces.DbSourceOrDbLink;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.source.impl.DbMySQL;
import com.kingcmaioa.database.util.DbTypeUtil;
import com.kingcmaioa.exception.DataException;
import lombok.Data;

/**
 * SQL语句模板基类 用以一些SQL语句不同库的特殊处理
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024/10/6
 */
@Data
public abstract class SqlBase {
    
    /**
     * 数据基类
     */
    protected String dbEncode;
    
    protected DbBase getDb() {
        try {
            return DbTypeUtil.getEncodeDb(this.dbEncode);
        } catch (DataException e) {
            e.printStackTrace();
        }
        return new DbMySQL();
    }
    
    /**
     * 初始结构参数
     */
    public abstract void initStructParams(String table, DbSourceOrDbLink dbSourceOrDbLink);
    
}
