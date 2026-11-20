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

import cn.dev33.satoken.config.SaTokenConfig;
import com.kingcmaioa.entity.TenantAccountEntity;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.LoginException;
import com.kingcmaioa.model.BaseSystemInfo;
import com.kingcmaioa.model.login.LoginForm;
import com.kingcmaioa.model.login.LoginVO;
import com.kingcmaioa.service.TenantAccountService;
import com.kingcmaioa.util.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Objects;

import static com.kingcmaioa.granter.TenantTokenGranter.GRANT_TYPE;


/**
 * 账号密码认证
 *
 * @author KINGCMAIOA开发平台组
 * @user N
 * @copyright 高玥贸易有限公司
 * @date 2024/9/17 22:13
 */
@Slf4j
@Component(GRANT_TYPE)
public class TenantTokenGranter extends AbstractTokenGranter {

    public static final String GRANT_TYPE = "tenant";
    public static final Integer ORDER = 1;
    private static final String URL_LOGIN = "";


    public TenantTokenGranter() {
        super(URL_LOGIN);
    }

    @Autowired
    private TenantAccountService tenantAccountService;
    @Autowired
    private SaTokenConfig tokenConfig;

    @Override
    public ActionResult granter(Map<String, String> loginParameters) throws LoginException {
        LoginForm loginForm = JsonUtil.getJsonToBean(loginParameters, LoginForm.class);
        UserInfo userInfo = new UserInfo();
        userInfo.setUserAccount(loginForm.getAccount());
        BaseSystemInfo baseSystemInfo = new BaseSystemInfo();
        //预检信息
        preAuthenticate(loginForm, userInfo, baseSystemInfo);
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

    /**
     * 可重写实现邮箱、短信、TOTP验证
     *
     * @param loginForm
     * @param sysConfigInfo
     * @throws LoginException
     */
    protected void preAuthenticate(LoginForm loginForm, UserInfo userInfo, BaseSystemInfo sysConfigInfo) throws LoginException {
        String possWordMd5 = Md5Util.getStringMd5((loginForm.getPassword().toLowerCase()));
        TenantAccountEntity tenantAccountEntity = tenantAccountService.getInfoByAccount(loginForm.getAccount());
        if (tenantAccountEntity == null
                || !tenantAccountEntity.getPassword().toLowerCase().equals(possWordMd5)) {
            throw new LoginException(MsgCode.LOG101.get());
        }
        if (tenantAccountEntity.getEnabledMark() == 0) {
            throw new LoginException("账号被禁用");
        }
    }

    @Override
    protected UserInfo getUserInfo(UserInfo userInfo, BaseSystemInfo sysConfigInfo) throws LoginException {
        TenantAccountEntity accountEntity = tenantAccountService.getInfoByAccount(userInfo.getUserAccount());
        userInfo.setUserId(accountEntity.getId());
        userInfo.setLoginDevice(getDeviceType().getDevice());
        userInfo.setGrantType(getGrantType());
        userInfo.setIsAdministrator(Objects.equals(1, accountEntity.getIsAdministrator()));
        userInfo.setUserName(accountEntity.getRealname());

        // 添加过期时间
        int time = (int) tokenConfig.getTimeout();
        userInfo.setOverdueTime(DateUtil.dateAddSeconds(null, time));
        userInfo.setTokenTimeout(time/60);

        userInfo.setLoginIpAddress(IpUtil.getIpAddr());
        userInfo.setLoginTime(DateUtil.getmmNow());
        userInfo.setLoginPlatForm(ServletUtil.getUserAgent());
        // 生成id
        String token = RandomUtil.uuId();
        userInfo.setId(token);
        return userInfo;
    }

    @Override
    protected void preLogin(UserInfo userInfo, BaseSystemInfo baseSystemInfo) throws LoginException {

    }

    @Override
    protected void loginSuccess(UserInfo userInfo, BaseSystemInfo baseSystemInfo) {
        super.loginSuccess(userInfo, baseSystemInfo);
    }

    protected LoginVO getLoginVo(UserInfo userInfo) {
        LoginVO loginVO = new LoginVO();
        loginVO.setAccount(userInfo.getUserAccount());
        loginVO.setRealName(userInfo.getUserName());
        loginVO.setToken(userInfo.getToken());
        return loginVO;
    }

    @Override
    public ActionResult logout() {
        UserProvider.logout();
        return ActionResult.success("注销成功");
    }

    @Override
    protected String getGrantType() {
        return GRANT_TYPE;
    }

    @Override
    protected String getUserDetailKey() {
        return null;
    }

}
