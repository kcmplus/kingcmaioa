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

import com.kingcmaioa.socials.enums.AuthDefaultSourceNew;
import me.zhyd.oauth.cache.AuthStateCache;
import me.zhyd.oauth.config.AuthConfig;
import me.zhyd.oauth.enums.AuthResponseStatus;
import me.zhyd.oauth.exception.AuthException;
import me.zhyd.oauth.log.Log;
import me.zhyd.oauth.model.AuthCallback;
import me.zhyd.oauth.model.AuthResponse;
import me.zhyd.oauth.model.AuthToken;
import me.zhyd.oauth.model.AuthUser;
import me.zhyd.oauth.request.AuthDefaultRequest;
import me.zhyd.oauth.utils.HttpUtils;
import me.zhyd.oauth.utils.StringUtils;
import me.zhyd.oauth.utils.UrlBuilder;

/**
 * 流程设计
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司
 * @date 2024/9/16 12:11:36
 */
public class AuthWechatAppletsRequest extends AuthDefaultRequest {
    
    public AuthWechatAppletsRequest(AuthConfig config) {
        super(config, AuthDefaultSourceNew.WECHAT_APPLETS);
    }
    
    public AuthWechatAppletsRequest(AuthConfig config, AuthStateCache authStateCache) {
        super(config, AuthDefaultSourceNew.WECHAT_APPLETS, authStateCache);
    }
    
    @Override
    public AuthToken getAccessToken(AuthCallback authCallback) {
        return null;
    }
    
    @Override
    public AuthUser getUserInfo(AuthToken authToken) {
        return null;
    }
    
    protected String getuserInfoUrl(AuthCallback authCallback) {
        return UrlBuilder.fromBaseUrl(this.source.userInfo())
                .queryParam("appid", this.config.getClientId())
                .queryParam("secret", this.config.getClientSecret())
                .queryParam("js_code", authCallback.getCode())
                .queryParam("grant_type", "authorization_code")
                .build();
        
    }
    
    protected AuthResponse<Object> response(Exception e) {
        int errorCode = AuthResponseStatus.FAILURE.getCode();
        String errorMsg = e.getMessage();
        if (e instanceof AuthException) {
            AuthException authException = (AuthException) e;
            errorCode = authException.getErrorCode();
            if (StringUtils.isNotEmpty(authException.getErrorMsg())) {
                errorMsg = authException.getErrorMsg();
            }
        }
        
        return AuthResponse.builder().code(errorCode).msg(errorMsg).build();
    }
    
    @Override
    public AuthResponse login(AuthCallback authCallback) {
        try {
            AuthUser user = this.getUserUnionid(authCallback);
            return AuthResponse.builder().code(AuthResponseStatus.SUCCESS.getCode()).data(user).build();
        } catch (Exception exception) {
            Log.error("Failed to login with oauth authorization.", exception);
            return this.response(exception);
        }
    }
    
    protected AuthUser getUserUnionid(AuthCallback authCallback) {
        String response = (new HttpUtils(this.config.getHttpConfig())).get(this.getuserInfoUrl(authCallback)).getBody();
        com.alibaba.fastjson.JSONObject object = com.alibaba.fastjson.JSON.parseObject(response);
        AuthToken authToken = new AuthToken();
        if (object.containsKey("unionid")) {
            authToken.setUnionId(object.getString("unionid"));
        }
        return AuthUser.builder().rawUserInfo(object).token(authToken).source(this.source.toString()).build();
    }
    
}
