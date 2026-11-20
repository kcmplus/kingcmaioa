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
 * 达梦数据类型
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024/10/25
 */
@Getter
@AllArgsConstructor
public enum DtDMEnum implements DtInterface {
    /*============================ 整型 ===========================*/
    TINY_INT("TINYINT", new IntegerLimit()),
    SMALL_INT("SMALLINT", new IntegerLimit()),
    /**
     * 默认长度：10
     */
    INT("INT", new IntegerLimit()),
    INT2("INTEGER", new IntegerLimit()),
    NUMBER("NUMBER", new IntegerLimit()),
    /**
     * 默认长度：19
     */
    BIGINT("BIGINT", new IntegerLimit()),
    /*============================ 文本字符串类型 ===========================*/
    CHAR("CHAR", new StringLimit(true).charLength(32767L, 150L)),
    /**
     * 字节长度：32767，汉字:3字节，特殊字符:3字节 达梦自带迁移使用的是 (MySQL varchar) -> VARCHAR
     */
    VARCHAR("VARCHAR", new StringLimit(true).bitLength(32767L, 150L)),
    VARCHAR2("VARCHAR2", new StringLimit(true).bitLength(32767L, 150L)),
    NVARCHAR2("NVARCHAR2", new StringLimit(true).bitLength(32767L, 150L)),
    /**
     * 默认长度：2147483647
     */
    TEXT("TEXT", new StringLimit().fixedCharLength(2147483647L)),
    /**
     * 默认长度：2147483647
     */
    CLOB("CLOB", new StringLimit().fixedCharLength(2147483647L)),
    BLOB("BLOB", new StringLimit()),
    
    /*============================ 时间格式 ===========================*/
    DATE("DATE", new DateTimeLimit()),
    /**
     * 默认长度：36，默认精度：6 Mysql datetime转达梦 TIMESTAMP,手动改成DATETIME数据会报错 利用 PostGreSQL进行迁移
     */
    DATE_TIME("DATETIME", new DateTimeLimit()),
    /**
     * 默认长度：36，默认精度：6 默认工具mysql（Timestamp）--> Dm（DateTime）
     */
    TIME_STAMP("TIMESTAMP", new DateTimeLimit()),
    /**
     * 默认长度：22，默认精度：6
     */
    TIME("TIME", new DateTimeLimit()),
    /**
     * 默认长度：13
     */
    /*============================ 定点型 ===========================*/
    DECIMAL("DECIMAL", new DecimalLimit(true).precision(38, 18).scale(38, 3, 3)),
    DEC("DEC", new DecimalLimit(true).precision(38, 18).scale(38, 3, 3)),
    /*============================浮点===========================*/
    /**
     * 显示real
     */
    FLOAT("FLOAT", new FloatLimit(true).precision(24, 18).scale(30, 3)),
    DOUBLE("DOUBLE", new FloatLimit(true).precision(53, 18).scale(30, 3));
    
    /**
     * 数据库字段类型
     */
    private final String dataType;
    
    /**
     * 长度、精度、标度规则模型
     */
    private final DtLimitBase dtLimit;
    
}
