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
package com.kingcmaioa.database.datatype.viewshow;

import com.kingcmaioa.database.datatype.db.DtMySQLEnum;
import com.kingcmaioa.database.datatype.db.interfaces.DtInterface;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 数据库数据类型向前端显示 转换规则
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.3
 * @copyright 高玥贸易有限公司
 * @date 2024-05-26
 */
@Getter
@AllArgsConstructor
public enum DtViewEnum {
    /**
     * 整型
     */
    INT("int", new DtInterface[] {DtMySQLEnum.INT}),
    /**
     * 长整型
     */
    BIGINT("bigint", new DtInterface[] {DtMySQLEnum.BIGINT}),
    /**
     * 字符串
     */
    VARCHAR("varchar", new DtInterface[] {DtMySQLEnum.CHAR, DtMySQLEnum.VARCHAR}),
    /**
     * 文本
     */
    TEXT("text", new DtInterface[] {DtMySQLEnum.TINY_TEXT, DtMySQLEnum.TEXT, DtMySQLEnum.MEDIUM_TEXT,
            DtMySQLEnum.LONG_TEXT}),
    /**
     * 浮点型
     */
    DECIMAL("decimal", new DtInterface[] {DtMySQLEnum.DECIMAL}),
    /**
     * 日期时间
     */
    DATE_TIME("datetime", new DtInterface[] {DtMySQLEnum.DATE, DtMySQLEnum.DATE_TIME});
    
    private final String view;
    
    private final DtInterface[] dtMySQLEnum;
    
}
