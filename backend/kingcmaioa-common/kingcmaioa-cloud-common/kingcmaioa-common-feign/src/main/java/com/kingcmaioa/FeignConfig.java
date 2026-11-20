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
package com.kingcmaioa;

import feign.Logger;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import jakarta.servlet.http.HttpServletRequest;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.constant.GlobalConst;
import com.kingcmaioa.consts.AuthConsts;
import com.kingcmaioa.properties.SecurityProperties;
import com.kingcmaioa.util.Constants;
import com.kingcmaioa.util.ServletUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TenantHolder;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.utils.FeignHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 10:51
 */
@Configuration
public class FeignConfig implements RequestInterceptor {
    
    private SecurityProperties securityProperties;
    
    @Autowired
    public void setSecurityProperties(SecurityProperties securityProperties) {
        this.securityProperties = securityProperties;
    }
    
    @Override
    public void apply(RequestTemplate template) {
        //添加token
        Map<String, String> headers = FeignHolder.get();
        String token = null;
        String tenantId = null;
        boolean hasRequest = false;
        //Web环境直接调用
        HttpServletRequest request = ServletUtil.getRequest();
        try {
            if (request != null) {
                hasRequest = request.getSession() != null;
            }
        } catch (Exception e) {
            // 忽略错误
        }
        if (headers != null) {
            //通过FeignHolder调用
            template.header(Constants.USER_AGENT, headers.get(Constants.USER_AGENT));
            template.header(Constants.AUTHORIZATION, headers.get(Constants.AUTHORIZATION));
            template.header(Constants.X_REAL_IP, headers.get(Constants.X_REAL_IP));
            template.header(Constants.X_FORWARDED_FOR, headers.get(Constants.X_FORWARDED_FOR));
            template.header(Constants.APP_CODE, headers.get(Constants.APP_CODE));
            template.header(Constants.KINGCMAIOA_ORIGIN, headers.get(Constants.KINGCMAIOA_ORIGIN));
            template.header(AuthConsts.INNER_TENANT_ID, AuthConsts.INNER_TENANT_ID);
        } else {
            //先获取当前本地缓存中UserInfo的TOKEN
            //适配临时切换用户
            UserInfo userInfo = UserProvider.getLocalLoginUser();
            if (userInfo != null && userInfo.getToken() != null) {
                token = userInfo.getToken();
                template.header(Constants.AUTHORIZATION, token);
                tenantId = userInfo.getTenantId();
            }
            if (hasRequest) {
                if (token == null) {
                    template.header(Constants.AUTHORIZATION, request.getHeader(Constants.AUTHORIZATION));
                }
                template.header(Constants.USER_AGENT, request.getHeader(Constants.USER_AGENT));
                template.header(Constants.X_REAL_IP, request.getHeader(Constants.X_REAL_IP));
                template.header(Constants.X_FORWARDED_FOR, request.getHeader(Constants.X_FORWARDED_FOR));
                template.header(Constants.APP_CODE, request.getHeader(Constants.APP_CODE));
                template.header(Constants.KINGCMAIOA_ORIGIN, request.getHeader(Constants.KINGCMAIOA_ORIGIN));
            }
            if (StringUtil.isNotEmpty(tenantId)) {
                tenantId = TenantHolder.getDatasourceId();
            }
            template.header(AuthConsts.INNER_TENANT_ID, tenantId);
        }
        if (securityProperties.isEnableInnerAuth() || securityProperties.isEnablePreAuth()) {
            template.header(AuthConsts.INNER_TOKEN_KEY, UserProvider.getInnerAuthToken());
        }
        if (hasRequest) {
            template.header(GlobalConst.HEADER_HOST, ServletUtil.getRequestHost());
        }
    }
    
    /**
     * Openfeign调用日志 NONE,BASIC,HEADERS,FULL共有四种等级
     *
     * @return
     */
    @Bean
    public Logger.Level feignLoggerLeave() {
        return Logger.Level.FULL;
    }
}
