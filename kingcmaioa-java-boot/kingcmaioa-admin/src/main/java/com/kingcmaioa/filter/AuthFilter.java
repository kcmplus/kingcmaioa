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
import cn.dev33.satoken.exception.NotLoginException;
import cn.dev33.satoken.filter.SaFilterAuthStrategy;
import cn.dev33.satoken.filter.SaServletFilter;
import cn.dev33.satoken.router.SaRouter;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import com.kingcmaioa.base.ActionResultCode;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.consts.AuthConsts;
import com.kingcmaioa.properties.GatewayWhite;
import com.kingcmaioa.util.Constants;
import com.kingcmaioa.util.DesUtil;
import com.kingcmaioa.util.GatewayUtil;
import com.kingcmaioa.util.IpUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 网关验证token
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-03-24
 */
@Slf4j
@Configuration
@RequiredArgsConstructor
public class AuthFilter {
    
    private final GatewayWhite gatewayWhite;
    
    private final SaFilterAuthStrategy defaultBeforeAuthStrategy;
    
    public static String getIpAddr() {
        return IpUtil.getIpAddr();
    }
    
    // 注册 Sa-Token全局过滤器
    @Bean
    public SaServletFilter getSaReactorFilter() {
        return new SaServletFilter()
                // 拦截地址
                .addInclude("/**").setExcludeList(gatewayWhite.getExcludeUrl())
                // 鉴权方法：每次访问进入
                .setAuth(obj -> {
                    if (log.isInfoEnabled()) {
                        log.info("请求路径: {}", SaHolder.getRequest().getRequestPath());
                    }
                    //拦截路径
                    SaRouter.match(gatewayWhite.getBlockUrl()).match(o -> {
                        //禁止访问URL 排除白名单
                        String ip = getIpAddr();
                        for (String o1 : gatewayWhite.getWhiteIp()) {
                            if (ip.startsWith(o1)) {
                                return false;
                            }
                        }
                        log.info("非白名单IP访问限制接口：{}, {}", SaHolder.getRequest().getRequestPath(), ip);
                        return false;
                    }).back(MsgCode.AD101.get());
                    //白名单不拦截
                    SaRouter.match(gatewayWhite.getWhiteUrl()).stop();
                    //内部请求不拦截
                    SaRouter.match(t -> {
                        String innerToken = SaHolder.getRequest().getHeader(AuthConsts.INNER_TOKEN_KEY);
                        return UserProvider.isValidInnerToken(innerToken);
                    }).stop();
                    // AppSecret校验
                    SaRouter.match(gatewayWhite.getAppSecretUrl()).check(() -> {
                        String innerToken = SaHolder.getRequest().getHeader(Constants.AUTHORIZATION);
                        try {
                            if (StringUtil.isNotEmpty(innerToken) && innerToken.toLowerCase()
                                    .startsWith(AuthConsts.TOKEN_PREFIX_SP)) {
                                innerToken = innerToken.substring(AuthConsts.TOKEN_PREFIX_SP.length());
                            }
                            DesUtil.aesOrDecode(innerToken, false, true);
                        } catch (Exception e) {
                            throw NotLoginException.newInstance(null, null, MsgCode.SYS125.get(), null);
                        }
                    }).stop();
                    // 登录校验 -- 拦截所有路由
                    SaRouter.match("/**", r -> {
                        StpUtil.checkLogin();
                        GatewayUtil.renewToken(StpUtil.getTokenValue());
                    }).stop();
                }).setError(e -> {
                    SaHolder.getResponse().addHeader("Content-Type", "application/json; charset=utf-8");
                    if (e instanceof NotLoginException) {
                        return SaResult.error(ActionResultCode.SESSIONOVERDUE.getMessage())
                                .setCode(ActionResultCode.SESSIONOVERDUE.getCode());
                    }
                    log.error(e.getMessage(), e);
                    return SaResult.error(MsgCode.AD102.get()).setCode(ActionResultCode.EXCEPTION.getCode());
                })
                // 前置函数：在每次认证函数之前执行
                .setBeforeAuth(defaultBeforeAuthStrategy);
    }
    
}
