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
package com.kingcmaioa.implicit.request;

import com.kingcmaioa.socials.config.CustomAuthConfig;
import com.kingcmaioa.socials.enums.AuthDefaultSourceNew;
import com.kingcmaioa.socials.request.AbstractAuthWeChatEnterpriseWWRequest;
import me.zhyd.oauth.cache.AuthStateCache;
import me.zhyd.oauth.utils.UrlBuilder;

/**
 * <p>
 * 企业微信服务商网页授权登录
 * </p>
 *
 * @author KINGCMAIOA开发平台组
 * @version 5.2.0
 * @copyright 高玥贸易有限公司
 * @date 2025/6/5 15:40:14
 */
public class ImplicitWeChatEnterpriseWWQrcodeRequest extends AbstractAuthWeChatEnterpriseWWRequest {
    
    public ImplicitWeChatEnterpriseWWQrcodeRequest(CustomAuthConfig config) {
        super(config, AuthDefaultSourceNew.WECHAT_ENTERPRISE_WW_WEB);
        config.setClientId(config.getAppClientId());
        config.setClientSecret(config.getAppClientSecret());
    }
    
    public ImplicitWeChatEnterpriseWWQrcodeRequest(CustomAuthConfig config, AuthStateCache authStateCache) {
        super(config, AuthDefaultSourceNew.WECHAT_ENTERPRISE_WW_WEB, authStateCache);
        config.setClientId(config.getAppClientId());
        config.setClientSecret(config.getAppClientSecret());
    }
    
    @Override
    public String authorize(String state) {
        return UrlBuilder.fromBaseUrl(this.source.authorize())
                .queryParam("appid", this.config.getClientId())
                .queryParam("redirect_uri", this.config.getRedirectUri())
                .queryParam("response_type", "code")
                .queryParam("scope", "snsapi_base")
                .queryParam("state", getRealState(state).concat("#wechat_redirect"))
                .build();
    }
    
}
