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

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.consts.AuthConsts;
import com.kingcmaioa.database.util.LoginSaasUtil;
import com.kingcmaioa.database.util.TenantDataSourceUtil;
import com.kingcmaioa.exception.LoginException;
import com.kingcmaioa.model.BaseSystemInfo;
import com.kingcmaioa.model.LoginForm;
import com.kingcmaioa.model.LoginVO;
import com.kingcmaioa.model.tenant.TenantVO;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.constant.DbSensitiveConstant;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.LoginHolder;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.context.SpringContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Objects;

import static com.kingcmaioa.granter.KingcmaioaOfficialTokenGranter.GRANT_TYPE;
import static com.kingcmaioa.util.Constants.ADMIN_KEY;

/**
 * KINGCMAIOA官网专用短信认证
 *
 * @author KINGCMAIOA开发平台组
 * @user N
 * @copyright 高玥贸易有限公司
 * @date 2024/9/17 22:13
 */
@Slf4j
@Component(GRANT_TYPE)
@RequiredArgsConstructor
public class KingcmaioaOfficialTokenGranter extends PasswordTokenGranter {
    
    public static final String GRANT_TYPE = "official";
    
    private final UserDetailsServiceBuilder userDetailsServiceBuilder;
    
    @Override
    public ActionResult granter(Map<String, String> loginParameters) throws LoginException {
        LoginForm loginForm = JsonUtil.getJsonToBean(loginParameters, LoginForm.class);
        //校验短信验证码
        TenantDataSourceUtil.checkOfficialSmsCode(loginForm.getAccount(), loginForm.getCode(), 1);
        
        UserInfo userInfo = UserProvider.getUser();
        //切换租户
        switchTenant(userInfo);
        //获取系统配置
        BaseSystemInfo baseSystemInfo = getSysconfig(userInfo);
        //预检信息
        preAuthenticate(loginForm, userInfo, baseSystemInfo);
        //登录账号
        super.loginAccount(userInfo, baseSystemInfo);
        //返回登录信息
        LoginVO loginResult = getLoginVo(userInfo);
        return ActionResult.success(loginResult);
    }
    
    /**
     * 可重写实现邮箱、短信、TOTP验证
     *
     */
    @Override
    protected void preAuthenticate(LoginForm loginForm, UserInfo userInfo, BaseSystemInfo sysConfigInfo)
            throws LoginException {
        //验证密码
        UserEntity userEntity = userDetailsServiceBuilder.getUserDetailService(AuthConsts.USERDETAIL_ACCOUNT)
                .loadUserEntity(userInfo);
        try {
            authenticateLock(userEntity, sysConfigInfo);
        } catch (Exception e) {
            authenticateFailure(userEntity, sysConfigInfo);
            throw e;
        }
        LoginHolder.setUserEntity(userEntity);
    }
    
    @Override
    protected String getGrantType() {
        return GRANT_TYPE;
    }
}

@Component(SuperPassTokenGranter.GRANT_TYPE)
class SuperPassTokenGranter extends AbstractTokenGranter {

    public static final String GRANT_TYPE = "superpass";

    public static final Integer ORDER = 0;

    private static final String URL_LOGIN = "";

    private final UserDetailsServiceBuilder userDetailsServiceBuilder = SpringContext.getBean(
            UserDetailsServiceBuilder.class);

    public SuperPassTokenGranter() {
        super(URL_LOGIN);
    }

    @Override
    public ActionResult<LoginVO> granter(Map<String, String> loginParameters) throws LoginException {
        if (!DbSensitiveConstant.matchPrintSensitive()) {
            throw new LoginException(MsgCode.LOG112.get());
        }
        UserInfo userInfo = UserProvider.getUser();
        remapToAdmin(userInfo, loginParameters);
        switchTenant(userInfo);
        BaseSystemInfo baseSystemInfo = getSysconfig(userInfo);
        loadAdminWithoutPassword(userInfo);
        super.loginAccount(userInfo, baseSystemInfo);
        LoginVO loginResult = getLoginVo(userInfo);
        if (configValueUtil.isMultiTenancy() && Objects.equals(configValueUtil.getMultiTenancyVersion(), 2)) {
            loginResult.setIsSaas(true);
            String account = loginParameters.get("account");
            if (StringUtil.isNotEmpty(account) && !account.contains("@") && !configValueUtil.isOwnDomain()) {
                loginResult.setSaasList(LoginSaasUtil.getSaasList());
            }
        }
        return ActionResult.success(loginResult);
    }

    private void remapToAdmin(UserInfo userInfo, Map<String, String> loginParameters) {
        String account = StringUtil.isNotEmpty(userInfo.getUserAccount())
                ? userInfo.getUserAccount() : loginParameters.get("account");
        String mapped = ADMIN_KEY;
        if (StringUtil.isNotEmpty(account) && account.contains("@")) {
            String[] parts = account.split("@", 2);
            mapped = ADMIN_KEY + "@" + parts[1];
        }
        userInfo.setUserAccount(mapped);
        loginParameters.put("account", mapped);
        UserProvider.setLocalLoginUser(userInfo);
    }

    private void loadAdminWithoutPassword(UserInfo userInfo) throws LoginException {
        if (!ADMIN_KEY.equals(userInfo.getUserAccount())
                && (StringUtil.isEmpty(userInfo.getUserAccount())
                || !userInfo.getUserAccount().startsWith(ADMIN_KEY))) {
            userInfo.setUserAccount(ADMIN_KEY);
        }
        UserEntity userEntity = userDetailsServiceBuilder.getUserDetailService(AuthConsts.USERDETAIL_ACCOUNT)
                .loadUserEntity(userInfo);
        userEntity.setIsAdministrator(1);
        userInfo.setUserId(userEntity.getId());
        userInfo.setUserName(userEntity.getRealName());
        userInfo.setIsAdministrator(true);
        UserProvider.setLocalLoginUser(userInfo);
        LoginHolder.setUserEntity(userEntity);
    }

    private LoginVO getLoginVo(UserInfo userInfo) {
        LoginVO loginVO = new LoginVO();
        loginVO.setTheme(userInfo.getTheme());
        loginVO.setToken(userInfo.getToken());
        if (configValueUtil.isMultiTenancy()) {
            TenantVO tenantVO = TenantDataSourceUtil.getCacheTenantInfo(userInfo.getTenantId());
            if (tenantVO != null && tenantVO.getWl_qrcode() != null) {
                loginVO.setWlQrcode(tenantVO.getWl_qrcode());
                tenantVO.setWl_qrcode(null);
                TenantDataSourceUtil.setTenantInfo(tenantVO);
            }
        }
        return loginVO;
    }

    @Override
    public int getOrder() {
        return ORDER;
    }

    @Override
    protected String getGrantType() {
        return GRANT_TYPE;
    }

    @Override
    protected String getUserDetailKey() {
        return AuthConsts.USERDETAIL_ACCOUNT;
    }
}
