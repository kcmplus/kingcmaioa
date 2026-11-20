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
public enum EventEnum {
    /**
     * 无
     */
    NONE(0, "无"),
    /**
     * 发起
     */
    INIT(1, "发起"),
    /**
     * 结束
     */
    END(2, "结束"),
    /**
     * 发起撤回
     */
    FLOW_RECALL(3, "发起撤回"),
    /**
     * 同意
     */
    APPROVE(4, "同意"),
    /**
     * 拒绝
     */
    REJECT(5, "拒绝"),
    /**
     * 节点撤回
     */
    RECALL(6, "节点撤回"),
    /**
     * 超时
     */
    OVERTIME(7, "超时"),
    /**
     * 提醒
     */
    NOTICE(8, "提醒"),
    /**
     * 退回
     */
    BACK(9, "退回");
    
    private final Integer status;
    
    private final String message;
    
    EventEnum(int status, String message) {
        this.status = status;
        this.message = message;
    }
    
    /**
     * 根据状态status获取枚举名称
     *
     */
    public static EventEnum getEventStatus(Integer status) {
        for (EventEnum eventEnum : EventEnum.values()) {
            if (eventEnum.getStatus().equals(status)) {
                return eventEnum;
            }
        }
        return EventEnum.NONE;
    }
}
