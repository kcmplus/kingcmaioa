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
package com.kingcmaioa.database.datatype.db;

import com.kingcmaioa.database.datatype.db.interfaces.DtInterface;
import com.kingcmaioa.database.datatype.db.interfaces.DtLimitBase;
import com.kingcmaioa.database.datatype.limit.DateTimeLimit;
import com.kingcmaioa.database.datatype.limit.DecimalLimit;
import com.kingcmaioa.database.datatype.limit.FloatLimit;
import com.kingcmaioa.database.datatype.limit.IntegerLimit;
import com.kingcmaioa.database.datatype.limit.StringLimit;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * PostgreSQL数据类型
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024/10/25
 */
@Getter
@AllArgsConstructor
public enum DtPostgreSQLEnum implements DtInterface {
    
    /*================================== 整数型 ========================================*/
    /**
     * 类型名称: smallint
     */
    INT2("int2", new IntegerLimit()),
    /**
     * 类型名称: integer 默认长度：32
     */
    INT4("int4", new IntegerLimit()),
    /**
     * 类型名称: bigint 默认长度：64
     */
    INT8("int8", new IntegerLimit()),
    /*================================== 文本字符串类型 ========================================*/
    CHAR("char", new StringLimit(true).charLength(10485760L, 50L)),
    VARCHAR("varchar", new StringLimit(true).charLength(10485760L, 50L)),
    /**
     * 默认长度：无
     */
    TEXT("text", new StringLimit()),
    /*================================== 浮点型 ========================================*/
    FLOAT4("float4", new FloatLimit(true).precision(24, 18).scale(18, 3)),
    /**
     * 类型名称: double
     */
    FLOAT8("float8", new FloatLimit(true).precision(53, 18).scale(18, 3)),
    /*================================== 定点型 ========================================*/
    NUMERIC("numeric", new DecimalLimit(true).precision(1000, 18).scale(100, 3)),
    /*================================== 时间日期 ========================================*/
    TIME("time", new DateTimeLimit()),
    DATE("date", new DateTimeLimit()),
    /**
     * 默认长度：6
     */
    TIMESTAMP("timestamp", new DateTimeLimit()),
    BYTEA("bytea", new StringLimit());
    
    /**
     * 数据库字段类型
     */
    private final String dataType;
    
    /**
     * 长度、精度、标度规则模型
     */
    private final DtLimitBase dtLimit;
    
}
