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
package com.kingcmaioa.constant;

import com.google.common.collect.ImmutableList;

import java.util.List;

/**
 * 数据集参数类型常量
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/9/13 16:15:14
 */
public class DsKeyConst {
    
    public static final String TEXT = "text";
    
    public static final String DOUBLE = "double";
    
    public static final String BIGINT = "bigint";
    
    public static final String DATE = "date";
    
    public static final String TIME = "time";
    
    private static final List<String> DATE_SELECT = ImmutableList.of(DATE, TIME);
    
    private static final List<String> BETWEEN_SELECT = ImmutableList.of(DATE, TIME, BIGINT, DOUBLE);
    
    private DsKeyConst() {
    }
    
    public static List<String> getBetweenSelect() {
        return BETWEEN_SELECT;
    }
    
    public static List<String> getDateSelect() {
        return DATE_SELECT;
    }
}
