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
package com.kingcmaioa.socials.config;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import me.zhyd.oauth.config.AuthConfig;

/**
 * <p>
 * 自定义第三方授权配置
 * </p>
 *
 * @author KINGCMAIOA开发平台组
 * @version V5.2.0
 * @copyright 高玥贸易有限公司
 * @date 2025/6/5 15:40:14
 */
@Getter
@Setter
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class CustomAuthConfig extends AuthConfig {
    
    /**
     * 平台
     */
    private String provider;
    
    /**
     * 是否启用
     */
    private boolean enabled;
    
    /**
     * 企业微信服务商应用id 用于网页授权登录 扫码登录ID填写到clientId
     */
    private String appClientId;
    
    /**
     * 企业微信服务商应用Secret 用于网页授权登录 扫码登录Secret填写到clientSecret
     */
    private String appClientSecret;
    
    /* 用于官网快速配置 */
    
    /**
     * 企业ID
     */
    private String corpId;
    
    /**
     * 企业微信服务商扫码登录应用消息配置TOKEN
     */
    private String clientToken;
    
    /**
     * 企业微信服务商扫码登录应用消息配置EncodingAESKey
     */
    private String clientEncodingAesKey;
    
    /**
     * 企业微信服务商授权登录应用消息配置TOKEN
     */
    private String appClientToken;
    
    /**
     * 企业微信服务商授权登录应用消息配置EncodingAESKey
     */
    private String appClientEncodingAesKey;
    
}
