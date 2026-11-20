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

import cn.hutool.core.text.StrPool;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.consts.AuthConsts;
import com.kingcmaioa.consts.DeviceType;
import com.kingcmaioa.exception.LoginException;
import com.kingcmaioa.model.BaseSystemInfo;
import com.kingcmaioa.model.LoginVO;
import com.kingcmaioa.util.Constants;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Map;
import java.util.Objects;

import static com.kingcmaioa.granter.TempUserTokenGranter.GRANT_TYPE;

/**
 * 临时用户认证
 *
 * @author KINGCMAIOA开发平台组
 * @user N
 * @copyright 高玥贸易有限公司
 * @date 2024/9/16 21:25
 */
@Slf4j
@Component(GRANT_TYPE)
public class TempUserTokenGranter extends AbstractTokenGranter {
    
    public static final String GRANT_TYPE = "tempuser";
    
    public static final Integer ORDER = 4;
    
    private static final String URL_LOGIN = "";
    
    public TempUserTokenGranter() {
        super(URL_LOGIN);
    }
    
    /**
     *
     * @param loginParameters {userId, tenantId}
     */
    @Override
    public ActionResult granter(Map<String, String> loginParameters) throws LoginException {
        String token = loginParameters.get("token");
        //验证是否由内部发起
        if (!UserProvider.isValidInnerToken(token)) {
            throw new LoginException(MsgCode.OA018.get());
        }
        String userId = loginParameters.get("userId");
        String tenantId = loginParameters.get("tenantId");
        boolean limited = Boolean.parseBoolean(loginParameters.get("limited"));
        String device = limited ? DeviceType.TEMPUSERLIMITED.getDevice() : DeviceType.TEMPUSER.getDevice();
        //尝试获取已经登录的用户信息
        UserInfo userInfo;
        if (limited) {
            //只获取限制类型的TOKEN
            userInfo = UserProvider.getUser(userId, tenantId,
                    Collections.singletonList(DeviceType.TEMPUSERLIMITED.getDevice()), null);
        } else {
            //排除限制类型的TOKEN
            userInfo = UserProvider.getUser(userId, tenantId, null,
                    Collections.singletonList(DeviceType.TEMPUSERLIMITED.getDevice()));
        }
        if (userInfo.getUserId() != null) {
            UserProvider.setLocalLoginUser(userInfo);
            return ActionResult.success(getLoginVo(userInfo));
        }
        userInfo = UserProvider.getUser();
        
        if (configValueUtil.isMultiTenancy()) {
            if (StringUtil.isEmpty(tenantId)) {
                throw new LoginException(MsgCode.LOG102.get());
            }
            // 设置账号用于切租户
            if (Objects.equals(configValueUtil.getMultiTenancyVersion(), 2)) {
                // 新租户格式 账号@租户
                userInfo.setUserAccount(Constants.ADMIN_KEY + StrPool.AT + tenantId);
            } else {
                // 旧租户格式 租户@账号
                userInfo.setUserAccount(tenantId);
            }
        }
        // 用于获取用户信息
        userInfo.setUserId(userId);
        //切换租户
        switchTenant(userInfo);
        //获取系统配置
        BaseSystemInfo baseSystemInfo = getSysconfig(userInfo);
        //先设置用户类型
        userInfo.setLoginDevice(device);
        //登录账号
        super.loginAccount(userInfo, baseSystemInfo);
        //返回登录信息
        LoginVO loginResult = getLoginVo(userInfo);
        return ActionResult.success(loginResult);
    }
    
    @Override
    public int getOrder() {
        return ORDER;
    }
    
    @Override
    protected void login(UserInfo userInfo, BaseSystemInfo baseSystemInfo) throws LoginException {
        UserProvider.loginNoRequest(userInfo, this.getLoginModel(userInfo, baseSystemInfo));
    }
    
    @Override
    protected DeviceType getDeviceType() {
        return DeviceType.TEMPUSER;
    }
    
    protected LoginVO getLoginVo(UserInfo userInfo) {
        LoginVO loginVO = new LoginVO();
        loginVO.setTheme(userInfo.getTheme());
        loginVO.setToken(userInfo.getToken());
        return loginVO;
    }
    
    @Override
    public ActionResult logout() {
        //非临时用户不注销
        UserInfo userInfo = UserProvider.getUser();
        if (UserProvider.isTempUser(userInfo)) {
            UserProvider.logoutByToken(userInfo.getToken());
        }
        return ActionResult.success(MsgCode.OA014.get());
    }
    
    @Override
    protected String getGrantType() {
        return GRANT_TYPE;
    }
    
    @Override
    protected String getUserDetailKey() {
        return AuthConsts.USERDETAIL_USER_ID;
    }
}
