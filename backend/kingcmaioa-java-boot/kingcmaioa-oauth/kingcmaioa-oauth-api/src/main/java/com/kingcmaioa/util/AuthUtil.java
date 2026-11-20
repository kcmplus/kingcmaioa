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
package com.kingcmaioa.util;

import com.google.common.collect.ImmutableMap;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.exception.LoginException;
import com.kingcmaioa.model.LoginVO;
import com.kingcmaioa.service.AuthService;
import com.kingcmaioa.util.context.SpringContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Optional;

/**
 * 内部登录、退出用户工具
 */
@Slf4j
@Component
public class AuthUtil {
    
    private static final AuthService AUTH_API = SpringContext.getBean(AuthService.class);
    
    AuthUtil() {
    
    }
    
    /**
     * 登录临时用户 此用户已经登录将返回现有用户Token 未登录将直接使用用户ID进行免密登录返回Token
     *
     * @param userId   用户ID
     * @param tenantId 租户ID
     */
    public static String loginTempUser(String userId, String tenantId) {
        return loginTempUser(userId, tenantId, false);
    }
    
    /**
     * 登录临时用户 此用户已经登录将返回现有用户Token 未登录将直接使用用户ID进行免密登录返回Token
     *
     * @param userId   用户ID
     * @param tenantId 租户ID
     * @param limited  是否是限制型临时用户(无法登录主系统前端)
     */
    public static String loginTempUser(String userId, String tenantId, boolean limited) {
        Map<String, String> loginInfo = ImmutableMap.of("grant_type", "tempuser", "token",
                UserProvider.getInnerAuthToken(), "userId", userId, "tenantId",
                Optional.ofNullable(tenantId).orElse(StringUtil.NULLSTR), "limited", String.valueOf(limited));
        ActionResult<LoginVO> result = AUTH_API.login(loginInfo);
        if (Constants.SUCCESS.equals(result.getCode())) {
            return result.getData().getToken();
        }
        log.error("登录临时用户失败: {}", result.getMsg());
        throw new LoginException(result.getMsg());
    }
    
    /**
     * 踢出用户, 用户将收到Websocket下线通知 执行流程：认证服务退出用户->用户踢出监听->消息服务发送Websocket推送退出消息
     *
     */
    public static void kickoutByToken(String... tokens) {
        AUTH_API.kickoutByToken(tokens);
    }
    
    /**
     * 踢出用户, 用户将收到Websocket下线通知 执行流程：认证服务退出用户->用户踢出监听->消息服务发送Websocket推送退出消息
     *
     */
    public static void kickoutByUserId(String userId) {
        String tenantId = TenantHolder.getDatasourceId();
        if (tenantId == null) {
            UserInfo userInfo = UserProvider.getUser();
            if (userInfo.getUserId() == null) {
                throw new IllegalArgumentException("请设置UserInfo");
            }
            tenantId = userInfo.getTenantId();
        }
        AUTH_API.kickoutByUserId(userId, tenantId);
    }
}
