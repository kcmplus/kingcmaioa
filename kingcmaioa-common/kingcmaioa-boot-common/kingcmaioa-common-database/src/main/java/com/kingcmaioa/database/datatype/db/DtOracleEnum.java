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

import com.kingcmaioa.constant.KeyConst;
import com.kingcmaioa.database.datatype.db.interfaces.DtInterface;
import com.kingcmaioa.database.datatype.db.interfaces.DtLimitBase;
import com.kingcmaioa.database.datatype.limit.DateTimeLimit;
import com.kingcmaioa.database.datatype.limit.FloatLimit;
import com.kingcmaioa.database.datatype.limit.NumberLimit;
import com.kingcmaioa.database.datatype.limit.StringLimit;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Oracle数据类型
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024/10/25
 */
@Getter
@AllArgsConstructor
public enum DtOracleEnum implements DtInterface {
    
    
    /*================================== 整数型 ========================================*/
    /**
     * 长度:1---38 精度:-84---127
     */
    NUMBER(KeyConst.NUMBER, new NumberLimit(true).precision(38, 11).scale(127, 3)),
    INTEGER(KeyConst.NUMBER, new NumberLimit(true).precision(9, 5).scale(0, 0)),
    BIGINT(KeyConst.NUMBER, new NumberLimit(true).precision(18, 10).scale(0, 0)),
    /* =============================== 文本字符串类型 =============================== */
    CHAR("CHAR", new StringLimit(true).charLength(2000L, 50L)),
    NCHAR("VARCHAR2", new StringLimit(true).charLength(2000L, 50L)),
    /**
     * VARCHAR2支持4000个字节，4000个字母，1333个汉字，汉字:3个字节 NVARCHAR2支持2000个字符，2000个字母，2000个汉字，不管是汉字还是字母，每个字符的长度都是2个字节，不受数据库字符集
     */
    VARCHAR2("VARCHAR2", new StringLimit(true).bitLength(4000L, 50L)),
    NVARCHAR2("NVARCHAR2", new StringLimit(true).charLength(2000L, 50L)),
    /**
     * 默认长度：4000
     * TEXT与BLOB的主要差别就是BLOB保存二进制数据，TEXT保存字符数据
     */
    /**
     * 1.BLOB BLOB全称为二进制大型对象（Binary Large Object)。它用于存储数据库中的大型二进制对象。可存储的最大大小为4G字节 2.CLOB CLOB全称为字符大型对象（Character Large
     * Object)。它与LONG数据类型类似，只不过CLOB用于存储数据库中的大型单字节字符数据块，不支持宽度不等的字符集。可存储的最大大小为4G字节 3.NCLOB
     * 基于国家语言字符集的NCLOB数据类型用于存储数据库中的固定宽度单字节或多字节字符的大型数据块，不支持宽度不等的字符集。可存储的最大大小为4G字节
     */
    CLOB("CLOB", new StringLimit()),
    BLOB("BLOB", new StringLimit()),
    NCLOB("NCLOB", new StringLimit()),
    /* =============================== 浮点类型  =============================== */
    /**
     * 除了oracle其他库浮点型，都无法修改参数
     */
    FLOAT("FLOAT", new FloatLimit(true).precision(126, 18).scale(126, 3)),
    /* =============================== 日期时间类型:  =============================== */
    /**
     * 默认长度：7
     */
    DATE("DATE", new DateTimeLimit()),
    TIMESTAMP("TIMESTAMP", new DateTimeLimit());
    
    /**
     * 数据库字段类型
     */
    private final String dataType;
    
    /**
     * 长度、精度、标度规则模型
     */
    private final DtLimitBase dtLimit;
    
}
