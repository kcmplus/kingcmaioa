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
package com.kingcmaioa.socials.utils;

import cn.hutool.core.text.StrPool;
import com.xkcoding.http.config.HttpConfig;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.consts.RedisConst;
import com.kingcmaioa.socials.config.CustomAuthConfig;
import com.kingcmaioa.socials.config.SocialsConfig;
import com.kingcmaioa.socials.request.AuthDingTalkNewRequest;
import com.kingcmaioa.socials.request.AuthWeChatEnterpriseWWQrcodeRequest;
import com.kingcmaioa.socials.request.AuthYmSsoRequest;
import com.kingcmaioa.util.Constants;
import com.kingcmaioa.util.RedisUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.context.SpringContext;
import me.zhyd.oauth.config.AuthSource;
import me.zhyd.oauth.enums.scope.AuthBaiduScope;
import me.zhyd.oauth.enums.scope.AuthCodingScope;
import me.zhyd.oauth.enums.scope.AuthFacebookScope;
import me.zhyd.oauth.enums.scope.AuthGiteeScope;
import me.zhyd.oauth.enums.scope.AuthGithubScope;
import me.zhyd.oauth.enums.scope.AuthGitlabScope;
import me.zhyd.oauth.enums.scope.AuthGoogleScope;
import me.zhyd.oauth.enums.scope.AuthHuaweiV3Scope;
import me.zhyd.oauth.enums.scope.AuthMicrosoftScope;
import me.zhyd.oauth.enums.scope.AuthWeiboScope;
import me.zhyd.oauth.exception.AuthException;
import me.zhyd.oauth.request.AuthBaiduRequest;
import me.zhyd.oauth.request.AuthCodingRequest;
import me.zhyd.oauth.request.AuthFacebookRequest;
import me.zhyd.oauth.request.AuthFeishuRequest;
import me.zhyd.oauth.request.AuthGiteeRequest;
import me.zhyd.oauth.request.AuthGithubRequest;
import me.zhyd.oauth.request.AuthGitlabRequest;
import me.zhyd.oauth.request.AuthGoogleRequest;
import me.zhyd.oauth.request.AuthHuaweiV3Request;
import me.zhyd.oauth.request.AuthMicrosoftRequest;
import me.zhyd.oauth.request.AuthPinterestRequest;
import me.zhyd.oauth.request.AuthQqRequest;
import me.zhyd.oauth.request.AuthRequest;
import me.zhyd.oauth.request.AuthTwitterRequest;
import me.zhyd.oauth.request.AuthWeChatEnterpriseQrcodeRequest;
import me.zhyd.oauth.request.AuthWeChatOpenRequest;
import me.zhyd.oauth.request.AuthWeiboRequest;
import me.zhyd.oauth.utils.AuthScopeUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Arrays;

/**
 * 流程设计
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司
 * @date 2024/7/21 12:00:56
 */
@Component
public class AuthSocialsUtil {
    
    private static final String SUITACCESSTOKEN = "suitaccesstoken";
    
    private static final RedisUtil REDIS_UTIL = SpringContext.getBean(RedisUtil.class);
    
    // 针对国外平台配置代理
    private static final HttpConfig HTTP_CONFIG = null;
    
    private SocialsConfig socialsConfig;
    
    private ConfigValueUtil configValueUtil;
    
    public static void setSuitTicket(String suitId, String ticket) {
        REDIS_UTIL.set(RedisConst.getRedisLock4JPrefix() + "suitticket" + StrPool.COLON + suitId, ticket, 1800000);
        REDIS_UTIL.del(RedisConst.getRedisLock4JPrefix() + SUITACCESSTOKEN + StrPool.COLON + suitId);
    }
    
    public static String getSuitTicket(String suitId) {
        String key = RedisConst.getRedisLock4JPrefix() + "suitticket" + StrPool.COLON + suitId;
        return REDIS_UTIL.get(key);
    }
    
    public static void setSuitAccessToken(String suitId, String token) {
        REDIS_UTIL.set(RedisConst.getRedisLock4JPrefix() + SUITACCESSTOKEN + StrPool.COLON + suitId, token, 72000000);
    }
    
    public static String getSuitAccessToken(String suitId) {
        String key = RedisConst.getRedisLock4JPrefix() + SUITACCESSTOKEN + StrPool.COLON + suitId;
        return REDIS_UTIL.get(key);
    }
    
    public static com.alibaba.fastjson.JSONObject checkResponse(String response, AuthSource source) {
        com.alibaba.fastjson.JSONObject object = com.alibaba.fastjson.JSON.parseObject(response);
        if (object.containsKey("errcode") && object.getIntValue("errcode") != 0) {
            throw new AuthException(object.getString("errmsg"), source);
        } else {
            return object;
        }
    }
    
    @Autowired
    public void setSocialsConfig(SocialsConfig socialsConfig) {
        this.socialsConfig = socialsConfig;
    }
    
    @Autowired
    public void setConfigValueUtil(ConfigValueUtil configValueUtil) {
        this.configValueUtil = configValueUtil;
    }
    
    /**
     * 根据配置信息获取请求对象
     *
     * @copyright 高玥贸易有限公司
     * @date 2024/7/21
     */
    public AuthRequest getAuthRequest(String source, String userId, boolean isLogin, String ticket, String tenantId) {
        String addUrlStr = "";
        String urlStr = configValueUtil.getApiDomain() + "/api/oauth/Login/socials?source=" + source;
        if (!isLogin) {
            urlStr = configValueUtil.getApiDomain() + "/api/oauth/Login/socials?source=" + source;
        }
        if (StringUtil.isNotEmpty(userId)) {
            addUrlStr = "&userId=" + userId;
        }
        if (StringUtil.isNotEmpty(ticket)) {
            addUrlStr = "&kingcmaioa_ticket=" + ticket;
        }
        if (StringUtil.isNotEmpty(tenantId)) {
            addUrlStr += "&tenantId=" + tenantId;
        }
        String url = urlStr + addUrlStr;
        String platform = source.toLowerCase();
        CustomAuthConfig socialConfig = socialsConfig.getSocialMap().get(platform);
        CustomAuthConfig newSocialConfig = new CustomAuthConfig();
        BeanUtils.copyProperties(socialConfig, newSocialConfig);
        newSocialConfig.setRedirectUri(url);
        String encode = null;
        try {
            encode = URLEncoder.encode(newSocialConfig.getRedirectUri(), Constants.UTF8);
        } catch (UnsupportedEncodingException e) {
            e.getStackTrace();
        }
        
        AuthRequest authRequest = null;
        // 针对国外平台配置代理
        switch (platform) {
            case "ymsso":
                newSocialConfig.setRedirectUri(encode);
                authRequest = new AuthYmSsoRequest(newSocialConfig);
                break;
            case "dingtalk":
                authRequest = new AuthDingTalkNewRequest(newSocialConfig);
                break;
            case "qq":
                authRequest = new AuthQqRequest(newSocialConfig);
                break;
            case "wechat_open":
                newSocialConfig.setRedirectUri(encode);
                authRequest = new AuthWeChatOpenRequest(newSocialConfig);
                break;
            case "github":
                newSocialConfig.setRedirectUri(encode);
                newSocialConfig.setScopes(AuthScopeUtils.getScopes(AuthGithubScope.values()));
                if (HTTP_CONFIG != null) {
                    newSocialConfig.setHttpConfig(HTTP_CONFIG);
                }
                authRequest = new AuthGithubRequest(newSocialConfig);
                break;
            case "wechat_enterprise":
                newSocialConfig.setRedirectUri(encode);
                authRequest = new AuthWeChatEnterpriseQrcodeRequest(newSocialConfig);
                break;
            case "wechat_enterprise_ww":
                newSocialConfig.setRedirectUri(encode);
                authRequest = new AuthWeChatEnterpriseWWQrcodeRequest(newSocialConfig);
                break;
            case "feishu":
                authRequest = new AuthFeishuRequest(newSocialConfig);
                break;
            case "baidu":
                newSocialConfig.setScopes(
                        Arrays.asList(AuthBaiduScope.BASIC.getScope(), AuthBaiduScope.SUPER_MSG.getScope(),
                                AuthBaiduScope.NETDISK.getScope()));
                authRequest = new AuthBaiduRequest(newSocialConfig);
                break;
            case "gitee":
                newSocialConfig.setScopes(AuthScopeUtils.getScopes(AuthGiteeScope.values()));
                authRequest = new AuthGiteeRequest(newSocialConfig);
                break;
            case "weibo":
                newSocialConfig.setScopes(Arrays.asList(AuthWeiboScope.EMAIL.getScope(),
                        AuthWeiboScope.FRIENDSHIPS_GROUPS_READ.getScope(),
                        AuthWeiboScope.STATUSES_TO_ME_READ.getScope()));
                authRequest = new AuthWeiboRequest(newSocialConfig);
                break;
            case "coding":
                newSocialConfig.setDomainPrefix("");
                newSocialConfig.setScopes(
                        Arrays.asList(AuthCodingScope.USER.getScope(), AuthCodingScope.USER_EMAIL.getScope(),
                                AuthCodingScope.USER_PHONE.getScope()));
                authRequest = new AuthCodingRequest(newSocialConfig);
                break;
            case "google":
                newSocialConfig.setScopes(
                        AuthScopeUtils.getScopes(AuthGoogleScope.USER_EMAIL, AuthGoogleScope.USER_PROFILE,
                                AuthGoogleScope.USER_OPENID));
                if (HTTP_CONFIG != null) {
                    newSocialConfig.setHttpConfig(HTTP_CONFIG);
                }
                authRequest = new AuthGoogleRequest(socialConfig);
                break;
            case "facebook":
                newSocialConfig.setScopes(AuthScopeUtils.getScopes(AuthFacebookScope.values()));
                if (HTTP_CONFIG != null) {
                    newSocialConfig.setHttpConfig(HTTP_CONFIG);
                }
                authRequest = new AuthFacebookRequest(newSocialConfig);
                break;
            case "microsoft":
                newSocialConfig.setScopes(Arrays.asList(AuthMicrosoftScope.USER_READ.getScope(),
                        AuthMicrosoftScope.USER_READWRITE.getScope(), AuthMicrosoftScope.USER_READBASIC_ALL.getScope(),
                        AuthMicrosoftScope.USER_READ_ALL.getScope(), AuthMicrosoftScope.USER_READWRITE_ALL.getScope(),
                        AuthMicrosoftScope.USER_INVITE_ALL.getScope(), AuthMicrosoftScope.USER_EXPORT_ALL.getScope(),
                        AuthMicrosoftScope.USER_MANAGEIDENTITIES_ALL.getScope(),
                        AuthMicrosoftScope.FILES_READ.getScope()));
                authRequest = new AuthMicrosoftRequest(newSocialConfig);
                break;
            case "pinterest":
                if (HTTP_CONFIG != null) {
                    newSocialConfig.setHttpConfig(HTTP_CONFIG);
                }
                authRequest = new AuthPinterestRequest(newSocialConfig);
                break;
            case "huawei":
                newSocialConfig.setScopes(Arrays.asList(AuthHuaweiV3Scope.BASE_PROFILE.getScope(),
                        AuthHuaweiV3Scope.MOBILE_NUMBER.getScope(), AuthHuaweiV3Scope.ACCOUNTLIST.getScope(),
                        AuthHuaweiV3Scope.SCOPE_DRIVE_FILE.getScope(),
                        AuthHuaweiV3Scope.SCOPE_DRIVE_APPDATA.getScope()));
                authRequest = new AuthHuaweiV3Request(newSocialConfig);
                break;
            case "gitlab":
                newSocialConfig.setScopes(AuthScopeUtils.getScopes(AuthGitlabScope.values()));
                authRequest = new AuthGitlabRequest(newSocialConfig);
                break;
            case "twitter":
                if (HTTP_CONFIG != null) {
                    newSocialConfig.setHttpConfig(HTTP_CONFIG);
                }
                authRequest = new AuthTwitterRequest(newSocialConfig);
                break;
            default:
                break;
        }
        if (null == authRequest) {
            throw new AuthException(MsgCode.OA024.get());
        }
        return authRequest;
    }
    
}
