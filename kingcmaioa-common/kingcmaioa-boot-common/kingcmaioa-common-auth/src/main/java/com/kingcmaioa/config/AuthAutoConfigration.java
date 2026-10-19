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
package com.kingcmaioa.config;

import cn.dev33.satoken.config.SaTokenConfig;
import cn.dev33.satoken.jwt.StpLogicJwtForSimple;
import cn.dev33.satoken.stp.StpLogic;
import com.kingcmaioa.consts.AuthConsts;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 */
@Configuration
public class AuthAutoConfigration {
    
    @Primary
    @Bean
    @ConfigurationProperties(prefix = "oauth.login")
    public SaTokenConfig getKingcmaioaTokenConfig() {
        return new KingcmaioaTokenConfig();
    }
    
    @Bean
    @ConditionalOnMissingBean
    @ConfigurationProperties(prefix = KingcmaioaOauthConfig.PREFIX)
    public KingcmaioaOauthConfig getKingcmaioaOauthConfig() {
        return new KingcmaioaOauthConfig();
    }
    
    @Bean(AuthConsts.ACCOUNT_LOGIC_BEAN_DEFAULT)
    @ConditionalOnMissingBean(name = AuthConsts.ACCOUNT_LOGIC_BEAN_DEFAULT)
    public StpLogic getKingcmaioaTokenJwtLogic() {
        return new StpLogicJwtForSimple(AuthConsts.ACCOUNT_TYPE_DEFAULT);
    }
    
}
