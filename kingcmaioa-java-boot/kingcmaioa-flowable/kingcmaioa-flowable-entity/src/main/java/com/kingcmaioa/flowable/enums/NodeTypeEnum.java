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
public enum NodeTypeEnum {
    /**
     * 没有经过
     */
    NONE("-1", "没有经过"),
    /**
     * 经过
     */
    PASS("0", "经过"),
    /**
     * 当前
     */
    CURRENT("1", "当前"),
    /**
     * 未经过
     */
    NO_PASS("2", "未经过"),
    /**
     * 异常
     */
    EXCEPTION("3", "异常");
    
    private final String type;
    
    private final String message;
    
    NodeTypeEnum(String type, String message) {
        this.type = type;
        this.message = message;
    }
}
