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
package com.kingcmaioa.service.impl;

import com.kingcmaioa.constant.DbSensitiveConstant;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.LoginException;
import com.kingcmaioa.exception.TenantDatabaseException;
import com.kingcmaioa.exception.TenantInvalidException;
import com.kingcmaioa.granter.TokenGranter;
import com.kingcmaioa.granter.TokenGranterBuilder;
import com.kingcmaioa.model.LoginVO;
import com.kingcmaioa.model.logout.LogoutResultModel;
import com.kingcmaioa.service.AuthService;
import com.kingcmaioa.service.LogService;
import com.kingcmaioa.util.LoginHolder;
import com.kingcmaioa.util.RedisUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TenantProvider;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 登录与退出服务 其他服务调用
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    
    @Lazy
    private final TokenGranterBuilder tokenGranterBuilder;
    
    private final LogService logApi;
    
    private final ConfigValueUtil configValueUtil;
    
    private final RedisUtil redisUtil;
    
    /**
     * 登录
     *
     * @param parameters {grant_type}
     */
    @Override
    public ActionResult<LoginVO> login(Map<String, String> parameters) throws LoginException {
        if (!DbSensitiveConstant.matchPrintSensitive()) {
            throw new LoginException(MsgCode.LOG112.get());
        }
        long millis = System.currentTimeMillis();
        TokenGranter tokenGranter = tokenGranterBuilder.getGranter(parameters.getOrDefault("grant_type", ""));
        ActionResult<LoginVO> result;
        UserInfo userInfo = new UserInfo();
        try {
            String account = parameters.get("account");
            userInfo.setUserAccount(account);
            UserProvider.setLocalLoginUser(userInfo);
            result = tokenGranter.granter(parameters);
            //写入日志
            if (userInfo.getUserId() != null && !UserProvider.isTempUser(userInfo)) {
                logApi.writeLogAsync(userInfo.getUserId(), userInfo.getUserName() + "/" + userInfo.getUserAccount(),
                        MsgCode.OA015.get(), (System.currentTimeMillis() - millis));
            }
        } catch (TenantDatabaseException tdex) {
            throw tdex;
        } catch (Exception e) {
            if (!(e instanceof LoginException || e instanceof TenantInvalidException)) {
                String msg = e.getMessage();
                if (msg == null) {
                    msg = MsgCode.OA007.get();
                }
                log.error("{}, Account: {}, Error: {}", MsgCode.OA007.get(), parameters.getOrDefault("account", ""),
                        e.getMessage(), e);
                throw new LoginException(msg);
            }
            String userName = StringUtil.isNotEmpty(userInfo.getUserName()) ? userInfo.getUserName() + "/"
                                                                              + userInfo.getUserAccount()
                    : userInfo.getUserAccount();
            logApi.writeLogAsync(userInfo.getUserId(), userName, e.getMessage(), userInfo, 0, null,
                    (System.currentTimeMillis() - millis));
            throw e;
        } finally {
            LoginHolder.clearUserEntity();
            TenantProvider.clearBaseSystemIfo();
            // 请求之后就删除验证码 不论结果
            String imgCode = parameters.get("timestamp");
            if (StringUtil.isNotEmpty(imgCode)) {
                redisUtil.del(imgCode);
            }
        }
        return result;
    }
    
    /**
     * 踢出用户, 用户将收到Websocket下线通知 执行流程：认证服务退出用户->用户踢出监听->消息服务发送Websocket推送退出消息
     *
     */
    @Override
    public ActionResult<Object> kickoutByToken(String... tokens) {
        UserProvider.kickoutByToken(tokens);
        return ActionResult.success();
    }
    
    /**
     * 踢出用户, 用户将收到Websocket下线通知 执行流程：认证服务退出用户->用户踢出监听->消息服务发送Websocket推送退出消息
     *
     */
    @Override
    public ActionResult<Object> kickoutByUserId(String userId, String tenantId) {
        UserProvider.kickoutByUserId(userId, tenantId);
        return ActionResult.success();
    }
    
    /**
     * 退出登录
     *
     */
    @Override
    public ActionResult<LogoutResultModel> logout(String grandtype) {
        long millis = System.currentTimeMillis();
        TokenGranter tokenGranter = tokenGranterBuilder.getGranterByLogin(grandtype);
        if (tokenGranter != null) {
            UserInfo userInfo = UserProvider.getUser();
            logApi.writeLogAsync(userInfo.getUserId(), userInfo.getUserName() + "/" + userInfo.getUserAccount(),
                    "退出登录", userInfo, 1, 1, (System.currentTimeMillis() - millis));
            return tokenGranter.logout();
        }
        return ActionResult.success();
    }
}
