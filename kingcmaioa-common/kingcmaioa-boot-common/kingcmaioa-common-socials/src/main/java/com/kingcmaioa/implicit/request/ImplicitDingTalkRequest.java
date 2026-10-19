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

import com.alibaba.fastjson2.JSONObject;
import com.xkcoding.http.support.HttpHeader;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.socials.enums.AuthDefaultSourceNew;
import com.kingcmaioa.socials.utils.AuthSocialsUtil;
import com.kingcmaioa.util.Constants;
import me.zhyd.oauth.config.AuthConfig;
import me.zhyd.oauth.enums.AuthUserGender;
import me.zhyd.oauth.exception.AuthException;
import me.zhyd.oauth.model.AuthCallback;
import me.zhyd.oauth.model.AuthToken;
import me.zhyd.oauth.model.AuthUser;
import me.zhyd.oauth.request.AuthDefaultRequest;
import me.zhyd.oauth.utils.HttpUtils;
import me.zhyd.oauth.utils.UrlBuilder;
import org.apache.commons.codec.binary.Base64;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Date;

public class ImplicitDingTalkRequest extends AuthDefaultRequest {
    
    public ImplicitDingTalkRequest(AuthConfig config) {
        super(config, AuthDefaultSourceNew.DINGTALK_ACCOUNT);
    }
    
    @Override
    public String authorize(String state) {
        return UrlBuilder.fromBaseUrl(this.source.authorize())
                .queryParam("appid", this.config.getClientId())
                .queryParam("redirect_uri", this.config.getRedirectUri())
                .queryParam("response_type", "code")
                .queryParam("scope", "snsapi_auth")
                .queryParam("state", "STATE")
                .build();
    }
    
    @Override
    public AuthToken getAccessToken(AuthCallback authCallback) {
        return AuthToken.builder().code(authCallback.getCode()).build();
    }
    
    @Override
    public AuthUser getUserInfo(AuthToken authToken) {
        String response = this.doGetUserByCode(authToken);
        com.alibaba.fastjson.JSONObject object = AuthSocialsUtil.checkResponse(response, this.source);
        if (object.get("user_info") != null) {
            com.alibaba.fastjson.JSONObject userInfo = object.getJSONObject("user_info");
            AuthToken token = AuthToken.builder()
                    .openId(userInfo.getString("openid"))
                    .unionId(userInfo.getString("unionid"))
                    .build();
            return AuthUser.builder()
                    .rawUserInfo(userInfo)
                    .uuid(userInfo.getString("unionid"))
                    .nickname(userInfo.getString("nick"))
                    .username(object.getString("nick"))
                    .gender(AuthUserGender.UNKNOWN)
                    .source(this.source.toString())
                    .token(token)
                    .build();
        } else {
            throw new AuthException(MsgCode.OA024.get());
        }
    }
    
    /**
     * 钉钉签名计算
     *
     * @param time
     * @return
     */
    private String getSignature(long time) {
        // 根据timestamp, appSecret计算签名值
        String appSecret = this.config.getClientSecret();
        // 根据timestamp, appSecret计算签名值
        String stringToSign = "" + time;
        Mac mac = null;
        try {
            mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(appSecret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            byte[] signatureBytes = mac.doFinal(stringToSign.getBytes(StandardCharsets.UTF_8));
            String signature = new String(Base64.encodeBase64(signatureBytes));
            if (signature.isEmpty()) {
                return "";
            }
            String encoded = URLEncoder.encode(signature, Constants.UTF8);
            return encoded.replace("+", "%20").replace("*", "%2A").replace("~", "%7E").replace("/", "%2F");
        } catch (Exception e) {
            throw new DataException(e.getMessage());
        }
    }
    
    protected String doGetUserByCode(AuthToken authToken) {
        long time = new Date().getTime();
        String signature = this.getSignature(time);
        String url = UrlBuilder.fromBaseUrl("https://oapi.dingtalk.com/sns/getuserinfo_bycode")
                .queryParam("accessKey", this.config.getClientId())
                .queryParam("timestamp", time)
                .queryParam("signature", signature)
                .build();
        JSONObject map = new JSONObject();
        map.put("tmp_auth_code", authToken.getCode());
        return (new HttpUtils(this.config.getHttpConfig())).post(url, map.toJSONString(),
                new HttpHeader().add("Content-Type", "application/json")).getBody();
    }
}
