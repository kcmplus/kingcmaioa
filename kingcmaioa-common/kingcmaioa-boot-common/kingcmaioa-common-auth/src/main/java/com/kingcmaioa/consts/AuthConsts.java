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
package com.kingcmaioa.consts;

import cn.dev33.satoken.same.SaSameUtil;
import com.kingcmaioa.service.UserDetailService;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 */
public class AuthConsts {
    
    public static final String DEF_TENANT_ID = "";
    
    public static final String DEF_TENANT_DB = "";
    
    public static final String ACCOUNT_TYPE_DEFAULT = "login";
    
    public static final String ACCOUNT_TYPE_TENANT = "tenant";
    
    public static final String ACCOUNT_TYPE_SSO = "sso";
    
    public static final String ACCOUNT_TYPE_LICENSE = "license";
    
    public static final String ACCOUNT_LOGIC_BEAN_DEFAULT = "defaultStpLogic";
    
    public static final String PAR_GRANT_TYPE = "grant_type";
    
    public static final String SYSTEM_INFO = "system_info";
    
    /**
     * 跨服务调用验证KEY
     */
    public static final String INNER_TOKEN_KEY = SaSameUtil.SAME_TOKEN;
    
    /**
     * 网关调用验证KEY
     */
    public static final String INNER_GATEWAY_TOKEN_KEY = INNER_TOKEN_KEY + "_GATEWAY";
    
    /**
     * 内部传递租户编码
     */
    public static final String INNER_TENANT_ID = "inner_tenant";
    
    public static final String TENANT_SESSION = "tenant:";
    
    public static final String TOKEN_PREFIX = "bearer";
    
    public static final String TOKEN_PREFIX_SP = TOKEN_PREFIX + " ";
    
    public static final String PARAMS_KINGCMAIOA_TICKET = "kingcmaioa_ticket";
    
    public static final String PARAMS_SSO_LOGOUT_TICKET = "ticket";
    
    public static final Integer REDIRECT_PAGETYPE_LOGIN = 1;
    
    public static final Integer REDIRECT_PAGETYPE_LOGOUT = 2;
    
    public static final Integer TMP_TOKEN_UNLOGIN = -1;
    
    public static final Integer TMP_TOKEN_ERRLOGIN = -2;
    
    public static final String ONLINE_TICKET_KEY = "online_ticket:";
    
    public static final String ONLINE_TICKET_TOKEN = "online_token";
    
    /**
     * clientId
     */
    public static final String CLIENT_ID = "Client_Id";
    
    /**
     * 用户信息获取方式 account
     */
    public static final String USERDETAIL_ACCOUNT = UserDetailService.USER_DETAIL_PREFIX + "UserAccount";
    
    /**
     * 用户信息获取方式 user_id
     */
    public static final String USERDETAIL_USER_ID = UserDetailService.USER_DETAIL_PREFIX + "UserId";
    
    /**
     * 认证方式 常规账号密码
     */
    public static final String GRANT_TYPE_PASSWORD = "password";
    
    /**
     * 认证方式 单点 CAS
     */
    public static final String GRANT_TYPE_CAS = "cas";
    
    /**
     * 认证方式 单点 OAUTH
     */
    public static final String GRANT_TYPE_OAUTH = "auth2";
    
    /**
     * 新多租户加密头部
     */
    public static final String KINGCMAIOA_TENANT = "KINGCMAIOA_TENANT";
    
    /**
     * 新多租户关联数据id
     */
    public static final String KINGCMAIOA_APPID = "KINGCMAIOA_APPID";
    
    private AuthConsts() {
    }
    
}
