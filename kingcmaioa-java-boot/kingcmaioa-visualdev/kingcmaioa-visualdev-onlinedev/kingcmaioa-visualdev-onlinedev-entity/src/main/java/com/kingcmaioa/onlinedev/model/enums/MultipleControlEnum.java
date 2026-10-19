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
package com.kingcmaioa.onlinedev.model.enums;

/**
 * 控件多选字符
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.3
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/2/14
 */

public enum MultipleControlEnum {
    /**
     * 数组
     */
    MULTIPLE_JSON_ONE("[", 1),
    /**
     * 二维数组
     */
    MULTIPLE_JSON_TWO("[[", 2),
    /**
     * 普通字符
     */
    MULTIPLE_JSON_THREE("", 3);
    
    private final String multipleChar;
    
    private final int dataType;
    
    MultipleControlEnum(String multipleChar, int dataType) {
        this.multipleChar = multipleChar;
        this.dataType = dataType;
    }
    
    public String getMultipleChar() {
        return multipleChar;
    }
    
    public int getDataType() {
        return dataType;
    }
    
}
