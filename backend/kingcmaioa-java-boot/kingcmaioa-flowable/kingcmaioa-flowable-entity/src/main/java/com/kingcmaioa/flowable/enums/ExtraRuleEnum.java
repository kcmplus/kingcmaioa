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
 * 附件条件
 *
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/6/14 16:50
 */
@Getter
public enum ExtraRuleEnum {
    /**
     * 无条件
     */
    NONE(1, "无条件"),
    /**
     * 同一部门
     */
    ORGANIZE(2, "同一部门"),
    /**
     * 同一岗位
     */
    POSITION(3, "同一岗位"),
    /**
     * 发起人上级
     */
    MANAGER(4, "发起人上级"),
    /**
     * 发起人下属
     */
    SUBORDINATE(5, "发起人下属"),
    /**
     * 同一公司
     */
    DEPARTMENT(6, "同一公司"),
    /**
     * 同一角色
     */
    ROLE(7, "同一角色"),
    /**
     * 同一分组
     */
    GROUP(8, "同一分组");
    
    private final Integer code;
    
    private final String message;
    
    ExtraRuleEnum(int code, String message) {
        this.code = code;
        this.message = message;
    }
    
    /**
     * 根据状态code获取枚举名称
     *
     */
    public static ExtraRuleEnum getByCode(Integer code) {
        for (ExtraRuleEnum status : ExtraRuleEnum.values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return ExtraRuleEnum.NONE;
    }
    
}
