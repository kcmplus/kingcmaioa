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
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.consts.AuthConsts;
import com.kingcmaioa.consts.DeviceType;
import com.kingcmaioa.database.util.LoginSaasUtil;
import com.kingcmaioa.database.util.TenantDataSourceUtil;
import com.kingcmaioa.exception.LoginException;
import com.kingcmaioa.model.BaseSystemInfo;
import com.kingcmaioa.model.LoginVO;
import com.kingcmaioa.model.login.LoginSaasVo;
import com.kingcmaioa.model.tenant.TenantVO;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Objects;

import static com.kingcmaioa.granter.TenantSaasGranter.GRANT_TYPE;

/**
 * 主租户选择关联租户登录
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 * @date 2025/9/12 11:35
 */
@Slf4j
@Component(GRANT_TYPE)
@ConditionalOnProperty(prefix = "config", name = "MultiTenancy", havingValue = "true")
public class TenantSaasGranter extends AbstractTokenGranter {
    
    public static final String GRANT_TYPE = "saas";
    
    public static final Integer ORDER = 1;
    
    private static final String URL_LOGIN = "";
    
    private final UserService userApi;
    
    @Autowired
    public TenantSaasGranter(UserService userApi) {
        this(URL_LOGIN, userApi);
    }
    
    public TenantSaasGranter(String authenticationUrl, UserService userApi) {
        super(authenticationUrl);
        this.userApi = userApi;
    }
    
    private static void checkTenantUser(String tenantId, String account) {
        UserInfo olduserInfo = UserProvider.getUser(UserProvider.getAuthorize());
        if (StringUtil.isEmpty(olduserInfo.getUserId())) {
            throw new LoginException(MsgCode.GT105.get());
        }
        UserInfo backUser = UserProvider.getLocalLoginUser();
        UserProvider.setLocalLoginUser(olduserInfo);
        TenantDataSourceUtil.switchTenant(olduserInfo.getTenantId());
        List<LoginSaasVo> saasList = LoginSaasUtil.getSaasList();
        boolean isMatch = false;
        for (LoginSaasVo item : saasList) {
            if (Objects.equals(tenantId, item.getTenantId()) && Objects.equals(account, item.getAccount())) {
                isMatch = true;
                break;
            }
        }
        if (!isMatch) {
            throw new LoginException(MsgCode.GT105.get());
        }
        UserProvider.setLocalLoginUser(backUser);
    }
    
    @Override
    public ActionResult<LoginVO> granter(Map<String, String> loginParameters) throws LoginException {
        String account = loginParameters.get("account");
        String tenantId = loginParameters.get("tenantId");
        checkTenantUser(tenantId, account);
        UserInfo userInfo = UserProvider.getUser();
        //验证用户信息
        userInfo.setUserAccount(account + "@" + tenantId);
        //切换租户
        switchTenant(userInfo);
        //获取系统配置
        BaseSystemInfo baseSystemInfo = getSysconfig(userInfo);
        //用户验证
        UserEntity userByAccount = userApi.getUserByAccount(account);
        if (userByAccount == null) {
            throw new LoginException(MsgCode.LOG119.get());
        }
        //登录账号
        super.loginAccount(userInfo, baseSystemInfo);
        //返回登录信息
        LoginVO loginResult = getLoginVo(userInfo);
        return ActionResult.success(loginResult);
    }
    
    protected LoginVO getLoginVo(UserInfo userInfo) {
        LoginVO loginVO = new LoginVO();
        loginVO.setTheme(userInfo.getTheme());
        loginVO.setToken(userInfo.getToken());
        if (configValueUtil.isMultiTenancy()) {
            //删除卫翎信息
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
    public ActionResult logout() {
        UserInfo userInfo = UserProvider.getUser();
        if (userInfo.getUserId() != null) {
            if ("1".equals(String.valueOf(loginService.getBaseSystemConfig(userInfo.getTenantId()).getSingleLogin()))) {
                UserProvider.logoutByUserId(userInfo.getUserId(), DeviceType.valueOf(userInfo.getLoginDevice()));
            } else {
                UserProvider.logoutByToken(userInfo.getToken());
            }
        }
        return ActionResult.success(MsgCode.OA014.get());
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
