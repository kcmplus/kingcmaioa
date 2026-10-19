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
package com.kingcmaioa.filter;

import cn.dev33.satoken.context.SaHolder;
import cn.dev33.satoken.filter.SaServletFilter;
import cn.dev33.satoken.router.SaRouter;
import jakarta.annotation.PostConstruct;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.consts.AuthConsts;
import com.kingcmaioa.database.util.TenantDataSourceUtil;
import com.kingcmaioa.properties.SecurityProperties;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.core.annotation.Order;

import java.util.function.Predicate;

@Slf4j
@Order(-98)
public class SecurityFilter extends SaServletFilter {
    
    private final SecurityProperties securityProperties;
    
    private final ConfigValueUtil configValueUtil;
    
    /**
     * 请求来源验证
     */
    private Predicate<Object> checkRequestOrigin = t -> true;
    
    public SecurityFilter(SecurityProperties securityProperties, ConfigValueUtil configValueUtil) {
        this.securityProperties = securityProperties;
        this.configValueUtil = configValueUtil;
        setAuth(o -> initAuthenticationInfo());
        setBeforeAuth(o -> checkRequestOrigin.test(null));
    }
    
    protected void initAuthenticationInfo() {
        //网关续期TOKEN， 这里缓存用户
        UserProvider.getUser();
        //设置租户信息
        if (configValueUtil.isMultiTenancy()) {
            UserInfo userInfo = UserProvider.getUser();
            if (StringUtil.isNotEmpty(userInfo.getTenantId())) {
                TenantDataSourceUtil.switchTenant(userInfo.getTenantId());
            } else {
                // 没有用户信息, 只传递租户信息, 只允许内部调用
                String tenantId = SaHolder.getRequest().getHeader(AuthConsts.INNER_TENANT_ID);
                String innerToken = SaHolder.getRequest().getHeader(AuthConsts.INNER_TOKEN_KEY);
                if (StringUtil.isNotEmpty(tenantId) && UserProvider.isValidInnerToken(innerToken)) {
                    TenantDataSourceUtil.switchTenant(tenantId);
                }
            }
        }
    }
    
    /**
     * 微服务才验证请求来源
     */
    @ConditionalOnClass(name = "org.springframework.cloud.loadbalancer.annotation.LoadBalancerClient")
    @PostConstruct
    public void onCloudCheckRequestOrigin() {
        checkRequestOrigin = t -> {
            //验证请求来源, 网关, Feign
            if (securityProperties.isEnableInnerAuth()) {
                SaRouter.match("/favicon.ico").stop();
                SaRouter.match("/**").match(r -> {
                    String innerToken = SaHolder.getRequest().getHeader(AuthConsts.INNER_TOKEN_KEY);
                    String innerGatewayToken = SaHolder.getRequest().getHeader(AuthConsts.INNER_GATEWAY_TOKEN_KEY);
                    if (!UserProvider.isValidInnerToken(innerGatewayToken) && !UserProvider.isValidInnerToken(
                            innerToken)) {
                        log.error("非法请求: {}, {}", SaHolder.getRequest().getRequestPath(), innerToken);
                        return true;
                    }
                    return false;
                }).back(MsgCode.FA034.get());
            }
            return true;
        };
    }
}
