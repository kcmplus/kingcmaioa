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
package com.kingcmaioa.socials.enums;

import com.kingcmaioa.implicit.request.ImplicitWeChatEnterpriseWWQrcodeRequest;
import com.kingcmaioa.socials.request.AuthWeChatEnterpriseWWQrcodeRequest;
import com.kingcmaioa.socials.request.AuthWechatAppletsRequest;
import me.zhyd.oauth.config.AuthSource;
import me.zhyd.oauth.request.AuthDefaultRequest;
import me.zhyd.oauth.request.AuthDingTalkRequest;

/**
 * 流程设计
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司
 * @date 2024/7/15 17:20:40
 */
public enum AuthDefaultSourceNew implements AuthSource {
    YMSSO {
        @Override
        public String authorize() {
            return "/api/oauth2/authorize";
        }
        
        @Override
        public String accessToken() {
            return "/api/oauth2/token";
        }
        
        @Override
        public String userInfo() {
            return "/api/oauth2/me";
        }
        
        @Override
        public Class<? extends AuthDefaultRequest> getTargetClass() {
            return AuthDingTalkRequest.class;
        }
    },
    DINGTALK {
        @Override
        public String authorize() {
            return "https://login.dingtalk.com/oauth2/auth";
        }
        
        @Override
        public String accessToken() {
            return "https://api.dingtalk.com/v1.0/oauth2/userAccessToken";
            
        }
        
        @Override
        public String userInfo() {
            return "https://api.dingtalk.com/v1.0/contact/users/me";
        }
        
        @Override
        public Class<? extends AuthDefaultRequest> getTargetClass() {
            return AuthDingTalkRequest.class;
        }
    },
    WECHAT_APPLETS {
        @Override
        public String authorize() {
            return null;
        }
        
        @Override
        public String accessToken() {
            return null;
        }
        
        @Override
        public String userInfo() {
            return "https://api.weixin.qq.com/sns/jscode2session";
        }
        
        @Override
        public Class<? extends AuthDefaultRequest> getTargetClass() {
            return AuthWechatAppletsRequest.class;
        }
    },
    //企业微信服务商网页授权
    WECHAT_ENTERPRISE_WW_WEB {
        @Override
        public String authorize() {
            return "https://open.weixin.qq.com/connect/oauth2/authorize";
        }
        
        @Override
        public String accessToken() {
            return "https://qyapi.weixin.qq.com/cgi-bin/service/get_suite_token";
        }
        
        @Override
        public String userInfo() {
            return "https://qyapi.weixin.qq.com/cgi-bin/service/auth/getuserinfo3rd";
        }
        
        @Override
        public Class<? extends AuthDefaultRequest> getTargetClass() {
            return ImplicitWeChatEnterpriseWWQrcodeRequest.class;
        }
    },
    //企业微信服务商扫码
    WECHAT_ENTERPRISE_WW_QRCODE_THIRD {
        @Override
        public String authorize() {
            return "https://login.work.weixin.qq.com/wwlogin/sso/login";
        }
        
        @Override
        public String accessToken() {
            return "https://qyapi.weixin.qq.com/cgi-bin/service/get_suite_token";
        }
        
        @Override
        public String userInfo() {
            return "https://qyapi.weixin.qq.com/cgi-bin/service/auth/getuserinfo3rd";
        }
        
        @Override
        public Class<? extends AuthDefaultRequest> getTargetClass() {
            return AuthWeChatEnterpriseWWQrcodeRequest.class;
        }
    },
    
    DINGTALK_ACCOUNT {
        @Override
        public String authorize() {
            return "https://oapi.dingtalk.com/connect/oauth2/sns_authorize";
        }
        
        @Override
        public String accessToken() {
            return "https://oapi.dingtalk.com/gettoken";
        }
        
        @Override
        public String userInfo() {
            return "https://oapi.dingtalk.com/topapi/v2/user/getuserinfo";
        }
        
        @Override
        public Class<? extends AuthDefaultRequest> getTargetClass() {
            return AuthDingTalkRequest.class;
        }
    };
    
    AuthDefaultSourceNew() {
    }
}
