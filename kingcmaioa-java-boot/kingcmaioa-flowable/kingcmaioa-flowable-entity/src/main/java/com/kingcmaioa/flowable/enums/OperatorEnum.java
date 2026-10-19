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
 * 经办对象
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-26 上午9:18
 */
@Getter
public enum OperatorEnum {
    
    /**
     * 发起者主管
     */
    LAUNCH_CHARGE(1, "发起者主管"),
    /**
     * 部门经理
     */
    DEPARTMENT_CHARGE(2, "部门经理"),
    /**
     * 发起者本人
     */
    INITIATOR_ME(3, "发起者本人"),
    /**
     * 变量
     */
    VARIATE(4, "变量"),
    /**
     * 环节
     */
    LINK(5, "环节"),
    /**
     * 指定人
     */
    NOMINATOR(6, "指定人"),
    /**
     * 服务
     */
    SERVE(9, "服务"),
    /**
     * 逐级
     */
    STEP(10, "逐级");
    
    private final Integer code;
    
    private final String message;
    
    OperatorEnum(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
    
}
