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
public enum BatchEnum {
    
    /**
     * 无
     */
    NONE(-1, "无"),
    /**
     * 同意
     */
    AUDIT(0, "同意"),
    /**
     * 拒绝
     */
    REJECT(1, "拒绝"),
    /**
     * 转办
     */
    TRANSFER(2, "转办"),
    /**
     * 退回
     */
    BACK(3, "退回");
    
    private final Integer code;
    
    private final String message;
    
    BatchEnum(int code, String message) {
        this.code = code;
        this.message = message;
    }
    
    /**
     * 根据状态code获取枚举名称
     *
     */
    public static BatchEnum getByCode(Integer code) {
        for (BatchEnum status : BatchEnum.values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return BatchEnum.NONE;
    }
}
