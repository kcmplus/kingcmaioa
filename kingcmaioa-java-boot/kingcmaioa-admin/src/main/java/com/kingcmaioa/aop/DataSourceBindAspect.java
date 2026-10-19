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
package com.kingcmaioa.aop;

import cn.dev33.satoken.context.SaHolder;
import cn.dev33.satoken.router.SaRouter;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.database.util.TenantDataSourceUtil;
import com.kingcmaioa.properties.GatewayWhite;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TenantHolder;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/15 17:12
 */
@Slf4j
@Aspect
@Component
@Order(1)
@RequiredArgsConstructor
public class DataSourceBindAspect {
    
    private final ConfigValueUtil configValueUtil;
    
    private final GatewayWhite gatewayWhite;
    
    @Pointcut("within(com.kingcmaioa.*.controller.* || com.kingcmaioa.controller.*)")
    public void bindDataSource() {
    
    }
    
    /**
     * NoDataSourceBind 不需要绑定数据库的注解
     */
    @Around("bindDataSource() && !@annotation(com.kingcmaioa.util.NoDataSourceBind)")
    public Object doAroundService(ProceedingJoinPoint pjp) throws Throwable {
        if (configValueUtil.isMultiTenancy()) {
            if (StringUtil.isEmpty(TenantHolder.getDatasourceId())) {
                String url = null;
                try {
                    url = SaHolder.getRequest().getRequestPath();
                } catch (Exception e) {
                    log.error(e.getMessage());
                }
                if (url != null) {
                    // 白名单接口不传Token, 不检查租户信息, 要查询数据库需要手动切换租户
                    boolean isWhiteUrl = SaRouter.isMatch(gatewayWhite.getExcludeUrl(), url) || SaRouter.isMatch(
                            gatewayWhite.getWhiteUrl(), url);
                    if (!isWhiteUrl) {
                        UserInfo userInfo = UserProvider.getUser();
                        log.error("未检测到租户信息, Tenant: {}, URL: {}, TOKEN: {}", userInfo.getTenantId(), url,
                                userInfo.getToken());
                        return null;
                    }
                }
            }
            return pjp.proceed();
        }
        return pjp.proceed();
    }
    
    /**
     * NoDataSourceBind 不需要绑定数据库的注解 清除租户信息
     *
     */
    @Around("bindDataSource() && @annotation(com.kingcmaioa.util.NoDataSourceBind)")
    public Object doAroundService2(ProceedingJoinPoint pjp) throws Throwable {
        //Filter中提前设置租户信息, 清除租户信息
        TenantDataSourceUtil.clearLocalTenantInfo();
        return pjp.proceed();
    }
}
