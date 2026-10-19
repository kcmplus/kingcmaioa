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
package com.kingcmaioa.granter;

import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.config.KingcmaioaOauthConfig;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.consts.AuthConsts;
import com.kingcmaioa.exception.LoginException;
import com.kingcmaioa.util.UserProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 */
@Component
public class TokenGranterBuilder {
    
    private final Map<String, TokenGranter> granterPool = new ConcurrentHashMap<>();
    
    private KingcmaioaOauthConfig oauthConfig;
    
    public TokenGranterBuilder(Map<String, TokenGranter> granterPool) {
        this.granterPool.putAll(granterPool);
    }
    
    @Autowired
    public void setOauthConfig(KingcmaioaOauthConfig oauthConfig) {
        this.oauthConfig = oauthConfig;
    }
    
    /**
     * 获取TokenGranter
     *
     * @param grantType 授权类型
     * @return ITokenGranter
     */
    public TokenGranter getGranter(String grantType) throws LoginException {
        TokenGranter tokenGranter = granterPool.get(grantType);
        
        if (tokenGranter == null) {
            //URL匹配
            for (TokenGranter value : granterPool.values()) {
                if (value.requiresAuthentication()) {
                    tokenGranter = value;
                    break;
                }
            }
        }
        if (tokenGranter == null) {
            if (Boolean.TRUE.equals(oauthConfig.getSsoEnabled()) && !Boolean.TRUE.equals(oauthConfig.getKingcmaioaSso())) {
                throw new LoginException(MsgCode.LOG111.get());
            } else {
                throw new LoginException(MsgCode.LOG112.get());
            }
        }
        return tokenGranter;
    }
    
    /**
     * 获取当前登录用户的TokenGranter
     *
     * @return
     * @throws LoginException
     */
    public TokenGranter getGranterByLogin(String grandType) {
        if (grandType == null || grandType.isEmpty()) {
            UserInfo userInfo = UserProvider.getUser();
            if (userInfo.getGrantType() != null) {
                grandType = userInfo.getGrantType();
            } else {
                grandType = AuthConsts.GRANT_TYPE_PASSWORD;
            }
        }
        return granterPool.get(grandType);
    }
    
}
