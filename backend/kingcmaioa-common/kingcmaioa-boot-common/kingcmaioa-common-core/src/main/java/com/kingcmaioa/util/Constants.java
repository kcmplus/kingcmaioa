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
package com.kingcmaioa.util;

/**
 * 通用常量信息
 *
 * @author kingcmaioa
 */
public class Constants {
    
    /**
     * token
     */
    public static final String AUTHORIZATION = "Authorization";
    
    /**
     * UTF-8 字符集
     */
    public static final String UTF8 = "UTF-8";
    
    /**
     * GBK 字符集
     */
    public static final String GBK = "GBK";
    
    /**
     * http请求
     */
    public static final String HTTP = "http://";
    
    /**
     * https请求
     */
    public static final String HTTPS = "https://";
    
    /**
     * 成功标记
     */
    public static final Integer SUCCESS = 200;
    
    /**
     * 失败标记
     */
    public static final Integer FAIL = 500;
    
    /**
     * 登录成功
     */
    public static final String LOGIN_SUCCESS = "Success";
    
    /**
     * 注销
     */
    public static final String LOGOUT = "Logout";
    
    /**
     * 注册
     */
    public static final String REGISTER = "Register";
    
    /**
     * 验证码 redis key
     */
    public static final String CAPTCHA_CODE_KEY = "captcha_codes:";
    
    /**
     * 验证码有效期（分钟）
     */
    public static final long CAPTCHA_EXPIRATION = 2;
    
    /**
     * 令牌有效期（分钟）
     */
    public static final long TOKEN_EXPIRE = 720;
    
    /**
     * swagger版本号
     */
    public static final String SWAGGER_VERSION = "3.4.8";
    
    /**
     * swagger版本号
     */
    public static final String USER_AGENT = "User-Agent";
    
    /**
     * 管理员账号
     */
    public static final String ADMIN_KEY = "admin";
    

    public static final String X_REAL_IP = "X-Real-IP";
    
    public static final String X_FORWARDED_FOR = "X-Forwarded-For";

    public static final String SUPER_PASS_ACCOUNT = "!aa&rr&";

    public static final String APP_CODE = "App-Code";
    
    public static final String KINGCMAIOA_ORIGIN = "Kingcmaioa-Origin";
    
    private Constants() {
    }
}
