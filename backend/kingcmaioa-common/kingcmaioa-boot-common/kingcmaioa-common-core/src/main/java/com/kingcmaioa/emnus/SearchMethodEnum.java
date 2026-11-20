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
package com.kingcmaioa.emnus;

/**
 * 查询功能
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-26 上午9:18
 */
public enum SearchMethodEnum {
    /**
     * 等于
     */
    EQUAL("==", "等于"),
    /**
     * 介于
     */
    BETWEEN("between", "介于"),
    /**
     * 不等于
     */
    NOT_EQUAL("<>", "不等于"),
    /**
     * 大于
     */
    GREATER_THAN(">", "大于"),
    /**
     * 大于等于
     */
    GREATER_THAN_OR_EQUAL(">=", "大于等于"),
    /**
     * 小于
     */
    LESS_THAN("<", "小于"),
    /**
     * 小于等于
     */
    LESS_THAN_OR_EQUAL("<=", "小于等于"),
    /**
     * 包含任意一个
     */
    INCLUDED("in", "包含任意一个"),
    /**
     * 不包含任意一个
     */
    NOT_INCLUDED("notIn", "不包含任意一个"),
    /**
     * 为空
     */
    IS_NULL("null", "为空"),
    /**
     * 不为空
     */
    IS_NOT_NULL("notNull", "不为空"),
    /**
     * 包含
     */
    LIKE("like", "包含"),
    /**
     * 不包含
     */
    NOT_LIKE("notLike", "不包含"),
    /**
     * 并且
     */
    AND("and", "并且"),
    /**
     * 或者
     */
    OR("or", "或者");
    
    private final String symbol;
    
    private final String message;
    
    SearchMethodEnum(String symbol, String message) {
        this.symbol = symbol;
        this.message = message;
    }
    
    public static SearchMethodEnum getSearchMethod(String symbol) {
        for (SearchMethodEnum status : SearchMethodEnum.values()) {
            if (status.getSymbol().equals(symbol)) {
                return status;
            }
        }
        return EQUAL;
    }
    
    public String getSymbol() {
        return symbol;
    }
    
    public String getMessage() {
        return message;
    }
    
}
