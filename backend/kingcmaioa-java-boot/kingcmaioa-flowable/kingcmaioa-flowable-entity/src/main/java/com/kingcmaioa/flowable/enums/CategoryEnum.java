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
package com.kingcmaioa.flowable.enums;

import lombok.Getter;

@Getter
public enum CategoryEnum {
    /**
     * 没有经过
     */
    NONE("-1", "无"),
    /**
     * 待签事宜
     */
    SIGN("0", "待签事宜"),
    /**
     * 待办事宜
     */
    TODO("1", "待办事宜"),
    /**
     * 在办事宜
     */
    DOING("2", "在办事宜"),
    /**
     * 已办事宜
     */
    DONE("3", "已办事宜"),
    /**
     * 抄送事宜
     */
    CIRCULATE("4", "抄送事宜"),
    /**
     * 批量在办事宜
     */
    BATCH_DOING("5", "批量在办事宜");
    
    private final String type;
    
    private final String message;
    
    CategoryEnum(String type, String message) {
        this.type = type;
        this.message = message;
    }
    
    public static CategoryEnum getType(String type) {
        for (CategoryEnum status : CategoryEnum.values()) {
            if (status.getType().equals(type)) {
                return status;
            }
        }
        return CategoryEnum.NONE;
    }
}
