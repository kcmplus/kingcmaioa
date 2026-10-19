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
package com.kingcmaioa.constant;

import com.google.common.collect.ImmutableList;

import java.util.List;

/**
 * 消息系统参数key
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.0.0
 * @copyright 高玥贸易有限公司
 * @date 2025/11/6 14:13:42
 */
public class MsgSysParam {
    
    public static final String FLOW_LINK = "@FlowLink";
    
    public static final String SEND_TIME = "@SendTime";
    
    public static final String CREATOR_USER_NAME = "@CreatorUserName";
    
    public static final String TITLE = "@Title";
    
    public static final String FORM_DATA_ID = "@FormDataId";
    
    public static final String FORM_TEMPLATE_ID = "@FormTemplateId";
    
    public static final String CONTENT = "@Content";
    
    public static final String REMARK = "@Remark";
    
    public static final String MANDATOR = "@Mandator";
    
    public static final String MANDATARY = "@Mandatary";
    
    public static final String APPROVER = "@Approver";
    
    // 应用名称
    public static final String APPNAME = "@APPName";
    
    // 应用创建人
    public static final String CREATOR = "@Creator";
    
    // 同步时间
    public static final String SYNC_TIME = "@Synctime";
    
    // 平台名称
    public static final String PLATFORM_NAME = "@PlatformName";
    
    // 文档名称
    public static final String DOCUMENT_NAME = "@DocumentName";
    
    // 账号
    public static final String ACCOUNT = "@Account";
    
    // 社交账号
    public static final String SOCIAL_ACCOUNT = "@SocialAccount";
    
    // 登录时间
    public static final String LOGIN_TIME = "@LoginTime";
    
    // 登录地点
    public static final String LOGIN_LOCATION = "@LoginLocation";
    
    /**
     * 系统参数不展示字段
     */
    public static final List<String> SYS_KEY = ImmutableList.of(FLOW_LINK, CREATOR_USER_NAME, SEND_TIME, MANDATOR,
            MANDATARY, APPROVER);
    
    private MsgSysParam() {
    
    }
    
}
