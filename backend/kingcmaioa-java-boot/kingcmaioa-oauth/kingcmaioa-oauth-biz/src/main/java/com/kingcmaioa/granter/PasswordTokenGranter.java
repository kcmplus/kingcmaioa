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
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.constant.DbSensitiveConstant;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.consts.AuthConsts;
import com.kingcmaioa.consts.DeviceType;
import com.kingcmaioa.database.util.LoginSaasUtil;
import com.kingcmaioa.database.util.TenantDataSourceUtil;
import com.kingcmaioa.exception.LoginException;
import com.kingcmaioa.message.entity.UserDeviceEntity;
import com.kingcmaioa.message.service.UserDeviceService;
import com.kingcmaioa.model.BaseSystemInfo;
import com.kingcmaioa.model.LoginForm;
import com.kingcmaioa.model.LoginTicketModel;
import com.kingcmaioa.model.LoginVO;
import com.kingcmaioa.model.SocialUnbindModel;
import com.kingcmaioa.model.tenant.TenantVO;
import com.kingcmaioa.permission.controller.SocialsUserController;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.DesUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.LoginHolder;
import com.kingcmaioa.util.Md5Util;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TicketUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.context.SpringContext;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.Map;
import java.util.Objects;

import static com.kingcmaioa.granter.PasswordTokenGranter.GRANT_TYPE;
import static com.kingcmaioa.util.Constants.ADMIN_KEY;

/**
 * 账号密码认证
 *
 * @author KINGCMAIOA开发平台组
 * @user N
 * @copyright 高玥贸易有限公司
 * @date 2024/9/17 22:13
 */
@SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
@Slf4j
@Component(GRANT_TYPE)
public class PasswordTokenGranter extends AbstractTokenGranter {
    
    public static final String GRANT_TYPE = "password";
    
    public static final Integer ORDER = 1;
    
    private static final String URL_LOGIN = "";
    
    private final UserService userApi = SpringContext.getBean(UserService.class);
    
    private final UserDetailsServiceBuilder userDetailsServiceBuilder = SpringContext.getBean(
            UserDetailsServiceBuilder.class);
    
    private final SocialsUserController socialsUserApi = SpringContext.getBean(SocialsUserController.class);
    
    private final UserDeviceService userDeviceService = SpringContext.getBean(UserDeviceService.class);
    
    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    @Autowired
    public PasswordTokenGranter() {
        super(URL_LOGIN);
    }
    
    public PasswordTokenGranter(String authenticationUrl) {
        super(authenticationUrl);
    }
    
    @Override
    public ActionResult<LoginVO> granter(Map<String, String> loginParameters) throws LoginException {
        LoginForm loginForm = JsonUtil.getJsonToBean(loginParameters, LoginForm.class);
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
        //新租户标识，及租户列表（用于切换）
        if (configValueUtil.isMultiTenancy() && Objects.equals(configValueUtil.getMultiTenancyVersion(), 2)) {
            loginResult.setIsSaas(true);
            if (!loginForm.getAccount().contains("@") && !configValueUtil.isOwnDomain()) {
                loginResult.setSaasList(LoginSaasUtil.getSaasList());
            }
        }
        return ActionResult.success(loginResult);
    }
    
    @Override
    public int getOrder() {
        return ORDER;
    }
    
    /**
     * 可重写实现邮箱、短信、TOTP验证
     *
     */
    protected void preAuthenticate(LoginForm loginForm, UserInfo userInfo, BaseSystemInfo sysConfigInfo)
            throws LoginException {
        //验证密码
        UserEntity userEntity = userDetailsServiceBuilder.getUserDetailService(AuthConsts.USERDETAIL_ACCOUNT)
                .loadUserEntity(userInfo);
        userInfo.setUserId(userEntity.getId());
        userInfo.setUserName(userEntity.getRealName());
        UserProvider.setLocalLoginUser(userInfo);
        // 判断是否开启验证码
        if (Objects.nonNull(sysConfigInfo) && "1".equals(String.valueOf(sysConfigInfo.getEnableVerificationCode()))) {
            // 验证验证码
            String timestamp = redisUtil.get(loginForm.getTimestamp());
            if (StringUtil.isEmpty(timestamp)) {
                throw new LoginException(MsgCode.LOG107.get());
            }
            if (!loginForm.getCode().equalsIgnoreCase(timestamp)) {
                throw new LoginException(MsgCode.LOG104.get());
            }
        }
        try {
            authenticate(loginForm, userEntity, sysConfigInfo);
        } catch (Exception e) {
            authenticateFailure(userEntity, sysConfigInfo);
            throw e;
        }
        LoginHolder.setUserEntity(userEntity);
    }
    
    protected void authenticate(LoginForm loginForm, UserEntity userEntity, BaseSystemInfo systemInfo)
            throws LoginException {
        authenticateLock(userEntity, systemInfo);
        authenticatePassword(loginForm, userEntity);
    }
    
    protected void authenticateLock(UserEntity userEntity, BaseSystemInfo systemInfo) throws LoginException {
        // 判断当前账号是否被锁定
        Integer lockMark = userEntity.getEnabledMark();
        if (Objects.nonNull(lockMark) && lockMark == 2) {
            // 获取解锁时间
            Date unlockTime = userEntity.getUnlockTime();
            // 账号锁定
            if (systemInfo.getLockType() == 1 || Objects.isNull(unlockTime)) {
                throw new LoginException(MsgCode.LOG012.get());
            }
            // 延迟登陆锁定
            long millis = System.currentTimeMillis();
            if (unlockTime.getTime() > millis) {
                // 转成分钟
                int time = (int) ((unlockTime.getTime() - millis) / (1000 * 60));
                throw new LoginException(MsgCode.LOG108.get(time + 1));
            } else if (unlockTime.getTime() < millis
                    && userEntity.getLogErrorCount() >= systemInfo.getPasswordErrorsNumber()) {
                // 已经接触错误时间锁定的话就重置错误次数
                userEntity.setLogErrorCount(0);
                userEntity.setEnabledMark(1);
                userApi.updateById(userEntity);
            }
        }
    }
    
    protected void authenticatePassword(LoginForm loginForm, UserEntity userEntity) throws LoginException {
        String inputPwd = loginForm.getPassword();
        try {
            //前端md5后进行aes加密
            inputPwd = DesUtil.aesOrDecode(inputPwd, false, true);
        } catch (Exception e) {
            log.error("{}:{}", MsgCode.OA013.get(), inputPwd, e);
            inputPwd = "";
        }
        String secret = userEntity.getSecretkey().toLowerCase();
        if (!DbSensitiveConstant.matchPrintSensitive()) {
            secret = Md5Util.getStringMd5(secret);
        }
        if (!userEntity.getPassword().equals(Md5Util.getStringMd5(inputPwd + secret))) {
            throw new LoginException(MsgCode.LOG101.get());
        }
    }
    
    protected void authenticateFailure(UserEntity entity, BaseSystemInfo sysConfigInfo) {
        if (entity != null && !ADMIN_KEY.equals(entity.getAccount())) {
            // 判断是否需要锁定账号，哪种锁定方式
            // 大于2则判断有效
            Integer errorsNumber = sysConfigInfo.getPasswordErrorsNumber();
            // 判断是否开启
            if (errorsNumber != null && errorsNumber > 2) {
                // 加入错误次数
                Integer errorCount = entity.getLogErrorCount() != null ? entity.getLogErrorCount() + 1 : 1;
                entity.setLogErrorCount(errorCount);
                Integer lockType = sysConfigInfo.getLockType();
                if (errorCount >= errorsNumber) {
                    entity.setEnabledMark(2);
                    // 如果是延时锁定
                    if (Objects.nonNull(lockType) && lockType == 2) {
                        Integer lockTime = sysConfigInfo.getLockTime();
                        Date date = new Date((System.currentTimeMillis() + (lockTime * 60 * 1000L)));
                        entity.setUnlockTime(date);
                    }
                }
                if (lockType != null && lockType == 1) {
                    entity.setUnlockTime(null);
                }
                userApi.updateById(entity);
            }
        }
        
    }
    
    @Override
    protected void loginSuccess(UserInfo userInfo, BaseSystemInfo baseSystemInfo) {
        super.loginSuccess(userInfo, baseSystemInfo);
        //登录成功绑定第三方
        if (SaHolder.getRequest().hasParam(AuthConsts.PARAMS_KINGCMAIOA_TICKET)) {
            String ticket = SaHolder.getRequest().getParam(AuthConsts.PARAMS_KINGCMAIOA_TICKET);
            LoginTicketModel ticketModel = TicketUtil.parseTicket(ticket);
            if (ticketModel != null) {
                SocialUnbindModel jsonToBean = JsonUtil.getJsonToBean(ticketModel.getValue(), SocialUnbindModel.class);
                if (jsonToBean != null) {
                    socialsUserApi.loginAutoBinding(jsonToBean.getSocialType(), jsonToBean.getSocialUnionid(),
                            jsonToBean.getSocialName(), userInfo.getUserId(), userInfo.getTenantId());
                }
            }
        }
        if (SaHolder.getRequest().hasParam(AuthConsts.CLIENT_ID)) {
            String clientId = SaHolder.getRequest().getParam(AuthConsts.CLIENT_ID);
            if (StringUtils.isNotBlank(clientId) && !"null".equals(clientId)) {
                UserDeviceEntity userDeviceEntity = userDeviceService.getInfoByClientId(clientId);
                if (userDeviceEntity != null) {
                    userDeviceEntity.setUserId(userInfo.getUserId());
                    userDeviceEntity.setLastModifyTime(DateUtil.getNowDate());
                    userDeviceEntity.setLastModifyUserId(userInfo.getUserId());
                    userDeviceService.update(userDeviceEntity.getId(), userDeviceEntity);
                } else {
                    userDeviceEntity = new UserDeviceEntity();
                    userDeviceEntity.setId(RandomUtil.uuId());
                    userDeviceEntity.setUserId(userInfo.getUserId());
                    userDeviceEntity.setClientId(clientId);
                    userDeviceEntity.setCreatorTime(DateUtil.getNowDate());
                    userDeviceEntity.setCreatorUserId(userInfo.getUserId());
                    userDeviceService.create(userDeviceEntity);
                }
            }
        }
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
