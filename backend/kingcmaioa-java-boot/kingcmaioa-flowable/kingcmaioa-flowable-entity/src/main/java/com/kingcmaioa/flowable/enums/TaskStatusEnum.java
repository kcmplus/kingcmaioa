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

/**
 * 任务状态枚举
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/17 19:03
 */
@Getter
public enum TaskStatusEnum {
    /**
     * 待提交
     */
    TO_BE_SUBMIT(0, "待提交"),
    /**
     * 进行中
     */
    RUNNING(1, "进行中"),
    /**
     * 已通过
     */
    PASSED(2, "已通过"),
    /**
     * 已拒绝
     */
    REJECTED(3, "已拒绝"),
    /**
     * 已终止
     */
    CANCEL(4, "已终止"),
    /**
     * 已暂停
     */
    PAUSED(5, "已暂停"),
    /**
     * 撤销中
     */
    REVOKING(6, "撤销中"),
    /**
     * 已撤销
     */
    REVOKED(7, "已撤销"),
    /**
     * 已退回
     */
    BACKED(8, "已退回"),
    /**
     * 已撤回
     */
    RECALL(9, "已撤回"),
    /**
     * 异常
     */
    EXCEPTION(10, "异常"),
    /**
     * 用于嵌入的任务流程
     */
    WAITING(-2, "未激活");
    
    private final Integer code;
    
    private final String message;
    
    TaskStatusEnum(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
