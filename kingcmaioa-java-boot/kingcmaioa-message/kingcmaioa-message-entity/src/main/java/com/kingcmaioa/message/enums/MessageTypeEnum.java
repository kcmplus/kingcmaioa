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

/**
 * 消息类型枚举
 *
 * @版本： V3.1.0
 * @版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2021/4/23 17:45
 */
public enum MessageTypeEnum {
    /**
     * 站内消息
     */
    SYS_MESSAGE("1", "站内信"),
    /**
     * 发送邮件
     */
    MAIL_MESSAGE("2", "邮件"),
    /**
     * 发送短信
     */
    SMS_MESSAGE("3", "短信"),
    /**
     * 钉钉消息
     */
    DING_MESSAGE("4", "钉钉"),
    /**
     * 企业微信
     */
    QY_MESSAGE("5", "企业微信"),
    /**
     * webhook
     */
    WEB_HOOK_MESSAGE("6", "群机器人"),
    /**
     * 微信公众号
     */
    WECHAT_MESSAGE("7", "微信公众号"),
    /**
     * 飞书
     */
    FEISHU_MESSAGE("8", "飞书");
    
    /**
     * 为防止与系统后续更新的功能的消息类型code冲突，客户自定义添加的消息类型code请以ZDY开头。例如：ZDY1
     */
    
    private final String code;
    
    private final String message;
    
    MessageTypeEnum(String code, String message) {
        this.code = code;
        this.message = message;
    }
    
    /**
     * 根据状态code获取枚举值
     */
    public static MessageTypeEnum getByCode(String code) {
        for (MessageTypeEnum status : MessageTypeEnum.values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }
    
    public static MessageTypeEnum getByMessage(String message) {
        for (MessageTypeEnum status : MessageTypeEnum.values()) {
            if (status.getMessage().equals(message)) {
                return status;
            }
        }
        return null;
    }
    
    public String getCode() {
        return code;
    }
    
    public String getMessage() {
        return message;
    }
}
