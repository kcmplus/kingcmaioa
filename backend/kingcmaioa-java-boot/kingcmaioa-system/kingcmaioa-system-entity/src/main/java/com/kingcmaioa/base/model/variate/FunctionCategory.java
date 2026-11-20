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
package com.kingcmaioa.base.model.variate;

import lombok.Getter;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 函数分类枚举
 */
@Getter
public enum FunctionCategory {
    ALL("全部函数"),
    ENCRYPTION("加解密函数"),
    MASKING("脱敏函数"),
    OBJECT("对象函数"),
    MATH("数学函数"),
    COMMON("常用函数"),
    TIME("时间函数"),
    CONVERSION("转换函数"),
    COLLECTION("集合函数"),
    TEXT("文字函数"),
    LOGIC("逻辑函数");
    
    private final String categoryName;
    
    FunctionCategory(String categoryName) {
        this.categoryName = categoryName;
    }
    
    public static FunctionCategory[] getAllCategoryNames() {
        return values();
    }
    
    public static List<String> getAllCategoryNamesString() {
        return Arrays.stream(values()).map(FunctionCategory::getCategoryName).collect(Collectors.toList());
    }
    
    public static FunctionCategory getCategoryByName(String categoryName) {
        for (FunctionCategory value : values()) {
            if (value.name().equals(categoryName)) {
                return value;
            }
        }
        return null;
    }
}

