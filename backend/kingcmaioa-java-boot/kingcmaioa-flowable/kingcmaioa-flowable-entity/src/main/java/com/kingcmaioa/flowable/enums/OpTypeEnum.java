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
public enum OpTypeEnum {
    
    /**
     * 我发起的新建/编辑
     */
    LAUNCH_CREATE("-1", "我发起的新建/编辑"),
    /**
     * 我发起的详情
     */
    LAUNCH_DETAIL("0", "我发起的详情"),
    /**
     * 待签事宜
     */
    SIGN("1", "待签事宜"),
    /**
     * 待办事宜
     */
    TODO("2", "待办事宜"),
    /**
     * 在办事宜
     */
    DOING("3", "在办事宜"),
    /**
     * 已办事宜
     */
    DONE("4", "已办事宜"),
    /**
     * 抄送事宜
     */
    CIRCULATE("5", "抄送事宜"),
    /**
     * 流程监控
     */
    MONITOR("6", "流程监控");
    
    private final String type;
    
    private final String message;
    
    OpTypeEnum(String type, String message) {
        this.type = type;
        this.message = message;
    }
    
    /**
     * 根据状态code获取枚举名称
     *
     */
    public static OpTypeEnum getType(String type) {
        for (OpTypeEnum status : OpTypeEnum.values()) {
            if (status.getType().equals(type)) {
                return status;
            }
        }
        return OpTypeEnum.LAUNCH_CREATE;
    }
}
