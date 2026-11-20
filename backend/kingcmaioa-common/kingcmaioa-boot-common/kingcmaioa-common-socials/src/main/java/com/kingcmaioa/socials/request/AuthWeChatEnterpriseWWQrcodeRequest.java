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
package com.kingcmaioa.socials.request;

import com.kingcmaioa.socials.config.CustomAuthConfig;
import com.kingcmaioa.socials.enums.AuthDefaultSourceNew;
import me.zhyd.oauth.cache.AuthStateCache;
import me.zhyd.oauth.utils.UrlBuilder;

/**
 * <p>
 * 企业微信服务商二维码登录
 * </p>
 *
 * @author KINGCMAIOA开发平台组
 * @version V5.2.0
 * @copyright 高玥贸易有限公司
 * @date 2025/6/5 15:40:14
 */
public class AuthWeChatEnterpriseWWQrcodeRequest extends AbstractAuthWeChatEnterpriseWWRequest {
    
    public AuthWeChatEnterpriseWWQrcodeRequest(CustomAuthConfig config) {
        super(config, AuthDefaultSourceNew.WECHAT_ENTERPRISE_WW_QRCODE_THIRD);
    }
    
    public AuthWeChatEnterpriseWWQrcodeRequest(CustomAuthConfig config, AuthStateCache authStateCache) {
        super(config, AuthDefaultSourceNew.WECHAT_ENTERPRISE_WW_QRCODE_THIRD, authStateCache);
    }
    
    @Override
    public String authorize(String state) {
        return UrlBuilder.fromBaseUrl(source.authorize())
                .queryParam("login_type", "ServiceApp")
                .queryParam("appid", this.config.getClientId())
                .queryParam("redirect_uri", config.getRedirectUri())
                .queryParam("state", getRealState(state))
                .build();
    }
    
}
