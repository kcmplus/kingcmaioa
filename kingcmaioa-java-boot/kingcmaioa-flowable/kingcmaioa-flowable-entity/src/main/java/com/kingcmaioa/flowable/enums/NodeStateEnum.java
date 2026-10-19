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
public enum NodeStateEnum {
    /**
     * 已提交
     */
    SUBMIT(1, "已提交"),
    /**
     * 已通过
     */
    PASS(2, "已通过"),
    /**
     * 已拒绝
     */
    REJECT(3, "已拒绝"),
    /**
     * 审批中
     */
    APPROVAL(4, "审批中"),
    /**
     * 已退回
     */
    BACK(5, "已退回"),
    /**
     * 已撤回
     */
    RECALL(6, "已撤回"),
    /**
     * 等待中
     */
    WAIT(7, "等待中"),
    /**
     * 待办理
     */
    TRANSACT(8, "待办理");
    
    private final Integer code;
    
    private final String message;
    
    NodeStateEnum(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
}
