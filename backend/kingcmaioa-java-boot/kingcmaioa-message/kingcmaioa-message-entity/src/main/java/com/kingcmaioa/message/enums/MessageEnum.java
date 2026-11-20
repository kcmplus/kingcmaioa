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
package com.kingcmaioa.message.enums;

import lombok.Getter;

@Getter
public enum MessageEnum {
    
    ALI_YUN("AlibabaCloud", "阿里云"),
    
    TENCENT("TencentCloud", "腾讯云"),
    
    SMTP("SMTP", "自建邮箱"),
    
    DING("DingTalk", "钉钉"),
    
    LARK("Feishu", "飞书"),
    
    QY("WeWork", "企业微信"),
    
    WECHAT_MESSAGE("WeMP", "微信公众号");
    
    private final String code;
    
    private final String categoryName;
    
    MessageEnum(String code, String categoryName) {
        this.code = code;
        this.categoryName = categoryName;
    }
    
    /**
     * 根据状态code获取枚举值
     */
    public static MessageEnum getByCode(String code) {
        for (MessageEnum status : MessageEnum.values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }
    
}
