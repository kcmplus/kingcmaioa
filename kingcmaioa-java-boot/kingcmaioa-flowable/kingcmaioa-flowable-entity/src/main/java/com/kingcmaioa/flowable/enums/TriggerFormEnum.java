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
public enum TriggerFormEnum {
    /**
     * 无
     */
    NONE(0, "无"),
    /**
     * 表单中获取
     */
    FORM(1, "表单中获取"),
    /**
     * 流程中获取
     */
    FLOW(2, "流程中获取"),
    /**
     * 数据接口获取
     */
    INTERFACE(3, "数据接口获取"),
    /**
     * 子表获取
     */
    SUBLIST(4, "子表获取");
    
    private final Integer code;
    
    private final String message;
    
    TriggerFormEnum(int code, String message) {
        this.code = code;
        this.message = message;
    }
    
    /**
     * 根据状态code获取枚举名称
     *
     */
    public static TriggerFormEnum getByCode(Integer code) {
        for (TriggerFormEnum status : TriggerFormEnum.values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return TriggerFormEnum.NONE;
    }
    
}
