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

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.xkcoding.http.support.HttpHeader;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.socials.enums.AuthDefaultSourceNew;
import me.zhyd.oauth.cache.AuthStateCache;
import me.zhyd.oauth.config.AuthConfig;
import me.zhyd.oauth.enums.AuthResponseStatus;
import me.zhyd.oauth.enums.AuthUserGender;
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

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/**
 * 流程设计
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司
 * @date 2024/7/15 17:19:14
 */
public class AuthDingTalkNewRequest extends AuthDefaultRequest {
    
    private static final String UNION_ID = "unionId";
    
    public AuthDingTalkNewRequest(AuthConfig config) {
        super(config, AuthDefaultSourceNew.DINGTALK);
    }
    
    public AuthDingTalkNewRequest(AuthConfig config, AuthStateCache authStateCache) {
        super(config, AuthDefaultSourceNew.DINGTALK, authStateCache);
    }
    
    @Override
    public String authorize(String state) {
        String encode = null;
        try {
            encode = URLEncoder.encode(this.config.getRedirectUri(), "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        return UrlBuilder.fromBaseUrl(this.source.authorize())
                .queryParam("response_type", "code")
                .queryParam("client_id", this.config.getClientId())
                .queryParam("scope", "openid")
                .queryParam("redirect_uri", encode)
                .queryParam("prompt", "consent")
                .build();
    }
    
    @Override
    public AuthToken getAccessToken(AuthCallback authCallback) {
        return this.getToken(this.accessTokenUrl(authCallback.getCode()), authCallback);
    }
    
    @Override
    protected String accessTokenUrl(String code) {
        return UrlBuilder.fromBaseUrl(this.source.accessToken()).build();
    }
    
    @Override
    public AuthResponse login(AuthCallback authCallback) {
        try {
            this.checkCode(authCallback);
            AuthToken authToken = this.getAccessToken(authCallback);
            AuthUser user = this.getUserInfo(authToken);
            return AuthResponse.builder().code(AuthResponseStatus.SUCCESS.getCode()).data(user).build();
        } catch (Exception exception) {
            Log.error("Failed to login with oauth authorization.", exception);
            return this.response(exception);
        }
    }
    
    private AuthResponse<Object> response(Exception e) {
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
    
    private AuthToken getToken(String accessTokenUrl, AuthCallback authCallback) {
        JSONObject map = new JSONObject();
        map.put("clientId", this.config.getClientId());
        map.put("clientSecret", this.config.getClientSecret());
        map.put("code", authCallback.getCode());
        map.put("refreshToken", authCallback.getCode());
        map.put("grantType", "authorization_code");
        String response = (new HttpUtils(this.config.getHttpConfig())).post(accessTokenUrl, map.toJSONString(),
                new HttpHeader().add("Content-Type", "application/json")).getBody();
        JSONObject accessTokenObject = JSON.parseObject(response);
        this.checkResponse(accessTokenObject);
        return AuthToken.builder()
                .accessToken(accessTokenObject.getString("accessToken"))
                .refreshToken(accessTokenObject.getString("refreshToken"))
                .expireIn(accessTokenObject.getIntValue("expireIn"))
                .openId(accessTokenObject.getString("openid"))
                .build();
    }
    
    private void checkResponse(JSONObject object) {
        if (object.containsKey("errcode")) {
            throw new AuthException(object.getIntValue("errcode"), object.getString("errmsg"));
        }
    }
    
    @Override
    public AuthUser getUserInfo(AuthToken authToken) {
        HttpHeader httpHeader = new HttpHeader().add("x-acs-dingtalk-access-token", authToken.getAccessToken())
                .add("Content-Type", "application/json");
        String response = (new HttpUtils(this.config.getHttpConfig())).get(this.userInfoUrl(authToken), null,
                httpHeader, false).getHttpResponse().getBody();
        com.alibaba.fastjson.JSONObject object = com.alibaba.fastjson.JSON.parseObject(response);
        if (object.get(UNION_ID) != null) {
            AuthToken token = AuthToken.builder()
                    .openId(object.getString("openId"))
                    .unionId(object.getString(UNION_ID))
                    .build();
            return AuthUser.builder()
                    .rawUserInfo(object)
                    .uuid(object.getString(UNION_ID))
                    .nickname(object.getString("nick"))
                    .username(object.getString("nick"))
                    .gender(AuthUserGender.UNKNOWN)
                    .source(this.source.toString())
                    .token(token)
                    .build();
        } else {
            throw new AuthException(MsgCode.OA024.get());
        }
    }
    
    @Override
    protected String userInfoUrl(AuthToken authToken) {
        return UrlBuilder.fromBaseUrl(this.source.userInfo()).build();
    }
}
