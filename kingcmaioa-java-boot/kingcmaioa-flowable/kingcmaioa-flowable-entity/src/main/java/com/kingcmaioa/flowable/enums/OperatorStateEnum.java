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
 * 经办类型
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/23 17:23
 */
@Getter
public enum OperatorStateEnum {
    
    // 待去除
    WAIT_SIGN(0, "待签收"),
    
    RUNNING(1, "流转中"),
    
    ADD_SIGN(2, "加签"),
    
    TRANSFER(3, "转审"),
    
    ASSIGNED(4, "指派"),
    
    BACK(5, "退回"),
    
    RECALL(6, "撤回"),
    
    ASSIST(7, "协办"),
    
    REVOKE(8, "撤销"),
    
    TRANSFER_PROCESSING(9, "转办"),
    
    //无用节点
    FUTILITY(-1, "无用节点"),
    // 用于嵌入的任务流程
    WAITING(-2, "未激活");
    
    private final Integer code;
    
    private final String message;
    
    OperatorStateEnum(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
    
}
