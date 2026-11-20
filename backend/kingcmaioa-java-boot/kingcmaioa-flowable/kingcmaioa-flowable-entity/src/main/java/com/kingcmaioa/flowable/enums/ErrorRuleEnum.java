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
 * 异常规则
 *
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/6/17 10:57
 */
@Getter
public enum ErrorRuleEnum {
    /**
     * 1.超级管理员
     */
    ADMINISTRATOR(1, "超级管理员"),
    /**
     * 2.指定人员
     */
    INITIATOR(2, "指定人员"),
    /**
     * 3.上一个节点审批人指定处理人
     */
    NODE(3, "上一节点审批人指定处理人"),
    /**
     * 4.默认审批通过
     */
    PASS(4, "默认审批通过"),
    /**
     * 5.无法提交
     */
    NOT_SUBMIT(5, "无法提交"),
    /**
     * 6.发起者本人处理
     */
    CREATOR_USER_ID(6, "发起者本人处理");
    
    private final Integer code;
    
    private final String message;
    
    ErrorRuleEnum(int code, String message) {
        this.code = code;
        this.message = message;
    }
    
    /**
     * 根据状态code获取枚举名称
     *
     */
    public static ErrorRuleEnum getByCode(Integer code) {
        for (ErrorRuleEnum status : ErrorRuleEnum.values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return ErrorRuleEnum.ADMINISTRATOR;
    }
    
}
