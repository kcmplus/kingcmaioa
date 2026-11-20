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
package com.kingcmaioa.listener;

import cn.dev33.satoken.listener.SaTokenListenerForSimple;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.stp.parameter.SaLoginParameter;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.message.service.NoticeService;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.IpUtil;
import com.kingcmaioa.util.LoginHolder;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class LoginListener extends SaTokenListenerForSimple {
    
    public static final String BRACKET = "：{}, ";
    
    private final NoticeService messageApi;
    
    private final UserService userApi;
    
    @Override
    public void doLogin(String loginType, Object loginId, String tokenValue, SaLoginParameter loginModel) {
        println(MsgCode.OA001.get() + BRACKET + MsgCode.OA002.get() + BRACKET + MsgCode.OA003.get() + "：{}", loginId,
                loginType, tokenValue);
        UserInfo userInfo = UserProvider.getUser();
        //临时用户登录不记录
        if (!UserProvider.isTempUser(userInfo)) {
            
            UserEntity entity = LoginHolder.getUserEntity();
            entity.setLogErrorCount(0);
            entity.setUnlockTime(null);
            entity.setEnabledMark(1);
            entity.setPrevLogIp(IpUtil.getIpAddr());
            entity.setPrevLogTime(DateUtil.getNowDate());
            entity.setLastLogIp(IpUtil.getIpAddr());
            entity.setLastLogTime(DateUtil.getNowDate());
            entity.setLogSuccessCount(entity.getLogSuccessCount() != null ? entity.getLogSuccessCount() + 1 : 1);
            
            userApi.updateById(entity);
        }
    }
    
    @Override
    public void doLogout(String loginType, Object loginId, String tokenValue) {
        println(MsgCode.OA004.get() + BRACKET + MsgCode.OA002.get() + BRACKET + MsgCode.OA003.get() + "：{}", loginId,
                loginType, tokenValue);
    }
    
    @Override
    public void doKickout(String loginType, Object loginId, String tokenValue) {
        println(MsgCode.OA005.get() + BRACKET + MsgCode.OA002.get() + BRACKET + MsgCode.OA003.get() + "：{}", loginId,
                loginType, tokenValue);
        messageApi.logoutWebsocketByToken(tokenValue, null);
        //删除用户信息缓存, 保留Token状态记录等待自动过期, 如果用户不在线下次打开浏览器会提示被踢下线
        StpUtil.getTokenSessionByToken(tokenValue).logout();
    }
    
    @Override
    public void doReplaced(String loginType, Object loginId, String tokenValue) {
        println(MsgCode.OA006.get() + BRACKET + MsgCode.OA002.get() + BRACKET + MsgCode.OA003.get() + "：{}", loginId,
                loginType, tokenValue);
        messageApi.logoutWebsocketByToken(tokenValue, null);
        StpUtil.getTokenSessionByToken(tokenValue).logout();
    }
    
    /**
     * 打印指定字符串
     *
     * @param str 字符串
     */
    public void println(String str, Object... params) {
        if (log.isDebugEnabled()) {
            log.debug(str, params);
        }
    }
}
