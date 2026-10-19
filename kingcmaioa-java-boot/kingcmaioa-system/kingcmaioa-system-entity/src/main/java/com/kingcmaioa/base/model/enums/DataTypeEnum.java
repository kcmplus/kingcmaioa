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
package com.kingcmaioa.base.model.enums;

/**
 * 数据接口的类型枚举
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/3/30 11:10:00
 */
public enum DataTypeEnum {
    
    SQL(1, "SQL语句"),
    
    API(2, "API接口"),
    
    STATIC(3, "静态数据");
    
    private final Integer code;
    
    private final String name;
    
    DataTypeEnum(Integer code, String name) {
        this.code = code;
        this.name = name;
    }
    
    public static String getNameByCode(String code) {
        for (DataTypeEnum item : DataTypeEnum.values()) {
            if (item.getCode().toString().equals(code)) {
                return item.getName();
            }
        }
        return "";
    }
    
    public Integer getCode() {
        return code;
    }
    
    public String getName() {
        return name;
    }
}
