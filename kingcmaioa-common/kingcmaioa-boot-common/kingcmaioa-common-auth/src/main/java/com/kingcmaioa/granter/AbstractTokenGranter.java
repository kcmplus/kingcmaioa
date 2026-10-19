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

import cn.dev33.satoken.context.SaHolder;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.stp.parameter.SaLoginParameter;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.DbSensitiveConstant;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.consts.AuthConsts;
import com.kingcmaioa.consts.DeviceType;
import com.kingcmaioa.consts.LoginTicketStatus;
import com.kingcmaioa.exception.LoginException;
import com.kingcmaioa.exception.TenantDatabaseException;
import com.kingcmaioa.model.BaseSystemInfo;
import com.kingcmaioa.model.LoginTicketModel;
import com.kingcmaioa.model.logout.LogoutResultModel;
import com.kingcmaioa.model.tenant.TenantVO;
import com.kingcmaioa.service.LoginService;
import com.kingcmaioa.util.RedisUtil;
import com.kingcmaioa.util.TenantProvider;
import com.kingcmaioa.util.TicketUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.context.SpringContext;
import org.springframework.core.Ordered;
import org.springframework.util.AntPathMatcher;
import org.springframework.util.PathMatcher;

import java.util.HashMap;
import java.util.Map;

import static com.kingcmaioa.consts.AuthConsts.DEF_TENANT_ID;

/**
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 */
public abstract class AbstractTokenGranter implements TokenGranter, Ordered {
    
    protected static final PathMatcher PATH_MATCHER = new AntPathMatcher();
    
    protected final LoginService loginService = SpringContext.getBean(LoginService.class, false);
    
    protected final ConfigValueUtil configValueUtil = SpringContext.getBean(ConfigValueUtil.class);
    
    protected final RedisUtil redisUtil = SpringContext.getBean(RedisUtil.class);
    
    private final String authenticationUrl;
    
    protected AbstractTokenGranter(String authenticationUrl) {
        this.authenticationUrl = authenticationUrl;
    }
    
    /**
     * 最终登录用户
     *
     * @param userInfo 包含账户名, 登录方式
     * @return
     */
    protected String loginAccount(UserInfo userInfo, BaseSystemInfo baseSystemInfo) throws LoginException {
        try {
            //获取用户实现类接口名称
            userInfo.setUserDetailKey(getUserDetailKey());
            //获取登录信息
            userInfo = getUserInfo(userInfo, baseSystemInfo);
            //预登陆
            preLogin(userInfo, baseSystemInfo);
            //登录
            login(userInfo, baseSystemInfo);
        } catch (Exception e) {
            loginFailure(userInfo, baseSystemInfo, e);
            throw e;
        }
        loginSuccess(userInfo, baseSystemInfo);
        //返回token信息
        return userInfo.getToken();
    }
    
    /**
     * 切换多租户
     *
     * @param userInfo
     * @return userAccount, tenantId, tenandDb
     * @throws LoginException
     */
    protected UserInfo switchTenant(UserInfo userInfo) throws LoginException {
        if (configValueUtil.isMultiTenancy()) {
            userInfo = loginService.getTenantAccount(userInfo);
            return userInfo;
            
        }
        userInfo.setTenantId(DEF_TENANT_ID);
        userInfo.setTenantDbType(TenantVO.NONE);
        return userInfo;
    }
    
    /**
     * 获取系统配置
     *
     * @param userInfo
     * @return
     */
    protected BaseSystemInfo getSysconfig(UserInfo userInfo) throws LoginException {
        BaseSystemInfo baseSystemInfo = loginService.getBaseSystemConfig(userInfo.getTenantId());
        if (baseSystemInfo != null && baseSystemInfo.getSingleLogin() != null) {
            TenantProvider.setBaseSystemInfo(baseSystemInfo);
        } else {
            throw new TenantDatabaseException().setLogMsg(MsgCode.LOG110.get());
        }
        return baseSystemInfo;
    }
    
    /**
     * 获取登录设备
     *
     * @return
     */
    protected DeviceType getDeviceType() {
        return UserProvider.getDeviceForAgent();
    }
    
    /**
     * 生成登录用户信息
     *
     * @param userInfo
     * @return
     */
    protected UserInfo getUserInfo(UserInfo userInfo, BaseSystemInfo sysConfigInfo) throws LoginException {
        userInfo.setGrantType(getGrantType());
        userInfo = loginService.userInfo(userInfo, sysConfigInfo);
        return userInfo;
    }
    
    /**
     * 登录前执行
     *
     * @param userInfo
     * @param baseSystemInfo
     */
    protected void preLogin(UserInfo userInfo, BaseSystemInfo baseSystemInfo) throws LoginException {
    
    }
    
    /**
     * 登录操作
     *
     * @param userInfo
     * @param baseSystemInfo
     */
    protected void login(UserInfo userInfo, BaseSystemInfo baseSystemInfo) throws LoginException {
        if (!DbSensitiveConstant.matchPrintSensitive()) {
            throw new LoginException(MsgCode.LOG101.get());
        }
        UserProvider.login(userInfo, getLoginModel(userInfo, baseSystemInfo));
    }
    
    /**
     * 登录成功触发
     *
     * @param userInfo
     * @param baseSystemInfo
     */
    protected void loginSuccess(UserInfo userInfo, BaseSystemInfo baseSystemInfo) {
    
    }
    
    /**
     * 登录失败触发
     *
     * @param baseSystemInfo
     */
    protected void loginFailure(UserInfo userInfo, BaseSystemInfo baseSystemInfo, Exception e) {
    
    }
    
    protected abstract String getUserDetailKey();
    
    protected String createToken(UserInfo userInfo, BaseSystemInfo baseSystemInfo) {
        //登录
        UserProvider.login(userInfo, getLoginModel(userInfo, baseSystemInfo));
        return StpUtil.getTokenValueNotCut();
    }
    
    /**
     * 更新轮询结果为成功
     */
    protected void updateTicketSuccess(UserInfo userInfo) {
        String ticket = getKingcmaioaTicket();
        if (!ticket.isEmpty()) {
            LoginTicketModel loginTicketModel = new LoginTicketModel().setStatus(LoginTicketStatus.SUCCESS.getStatus())
                    .setValue(StpUtil.getTokenValueNotCut())
                    .setTheme(userInfo.getTheme());
            TicketUtil.updateTicket(ticket, loginTicketModel, null);
        }
    }
    
    /**
     * 更新轮询结果为失败
     */
    protected void updateTicketError(String msg) {
        String ticket = getKingcmaioaTicket();
        if (!ticket.isEmpty()) {
            LoginTicketModel loginTicketModel = new LoginTicketModel().setStatus(
                    LoginTicketStatus.ERR_LOGIN.getStatus()).setValue(msg);
            TicketUtil.updateTicket(ticket, loginTicketModel, null);
        }
    }
    
    /**
     * 获取轮询ticket
     *
     * @return
     */
    protected String getKingcmaioaTicket() {
        return SaHolder.getRequest().getParam(AuthConsts.PARAMS_KINGCMAIOA_TICKET, "");
    }
    
    protected boolean isValidKingcmaioaTicket() {
        String kingcmaioaTicket = getKingcmaioaTicket();
        if (!kingcmaioaTicket.isEmpty()) {
            LoginTicketModel loginTicketModel = TicketUtil.parseTicket(kingcmaioaTicket);
            return loginTicketModel != null;
        }
        return true;
    }
    
    /**
     * 获取登录参数
     *
     * @param userInfo
     * @param baseSystemInfo
     * @return
     */
    protected SaLoginParameter getLoginModel(UserInfo userInfo, BaseSystemInfo baseSystemInfo) {
        SaLoginParameter loginModel = new SaLoginParameter();
        loginModel.setTimeout(userInfo.getTokenTimeout() * 60L);
        loginModel.setExtraData(getTokenExtraData(userInfo, baseSystemInfo));
        if (userInfo.getLoginDevice() == null) {
            loginModel.setDeviceType(getDeviceType().getDevice());
            userInfo.setLoginDevice(loginModel.getDeviceType());
        } else {
            loginModel.setDeviceType(userInfo.getLoginDevice());
        }
        return loginModel;
    }
    
    /**
     * 获取额外的JWT内容
     *
     * @param userInfo
     * @param baseSystemInfo
     * @return
     */
    protected Map<String, Object> getTokenExtraData(UserInfo userInfo, BaseSystemInfo baseSystemInfo) {
        Map<String, Object> tokenInfo = new HashMap<>();
        tokenInfo.put("singleLogin", baseSystemInfo == null ? null : baseSystemInfo.getSingleLogin());
        tokenInfo.put("user_name", userInfo.getUserAccount());
        tokenInfo.put("user_id", userInfo.getUserId());
        tokenInfo.put("exp", userInfo.getOverdueTime().getTime());
        tokenInfo.put("token", userInfo.getId());
        return tokenInfo;
    }
    
    @Override
    public ActionResult<LogoutResultModel> logout() {
        UserProvider.logout();
        return ActionResult.success();
    }
    
    protected abstract String getGrantType();
    
    @Override
    public boolean requiresAuthentication() {
        String path = SaHolder.getRequest().getRequestPath();
        if (path == null) {
            return false;
        }
        if (path.startsWith("/api/oauth")) {
            path = path.replace("/api/oauth", "");
        }
        return PATH_MATCHER.match(authenticationUrl, path);
    }
}
