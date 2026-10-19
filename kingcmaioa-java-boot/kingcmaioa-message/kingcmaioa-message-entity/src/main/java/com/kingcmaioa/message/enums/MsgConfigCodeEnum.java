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
 * 消息发送配置的编码枚举
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/6/11 16:03:01
 */
public enum MsgConfigCodeEnum {
    
    NOTICE("PZGG001", "公告发布提醒"),
    
    APP_DEV("PZYY002", "变更应用开发者提醒"),
    
    APP_CREATE("PZYY001", "移交应用创建者提醒"),
    
    SYNC("PZXT001", "同步提醒"),
    
    SCHEDULE_DEL("PZXT002", "日程删除提醒"),
    
    SCHEDULE_UPDATE("PZXT003", "日程删除提醒"),
    
    SCHEDULE_CREATE("PZXT004", "日程邀请提醒"),
    
    DOC_SHARE("PZXT005", "文档共享提醒"),
    
    //    LOGIN_ABNORNMAL("PZXT006", "异常登录提醒"),
    
    //    HIGH_RISK_OPERATION("PZXT007", "高危操作提醒"),
    
    USER_LOCK("PZXT008", "账户锁定提醒"),
    
    SOCIALS_BINDING("PZXT009", "社交账号绑定提醒"),
    
    SOCIALS_UNBIND("PZXT010", "社交账号解绑提醒"),
    
    //    LOGIN_DIFF_LOCATION("PZXT011", "异地登录提醒"),
    
    //    LOGIN_OTHER_DEVICE("PZXT012", "多设备登录提醒"),
    
    PASSWORD_INSECURE("PZXT013", "密码安全提醒"),
    
    PASSWORD_EXPIRED("PZXT014", "密码过期提醒"),
    
    PASSWORD_CHANGE("PZXT015", "密码修改提醒");
    
    private final String enCode;
    
    private final String fullName;
    
    MsgConfigCodeEnum(String enCode, String fullName) {
        this.enCode = enCode;
        this.fullName = fullName;
    }
    
    public String get() {
        return enCode;
    }
    
    public String getFullName() {
        return fullName;
    }
}
