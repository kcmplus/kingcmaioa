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
package com.kingcmaioa.permission.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.config.KingcmaioaOauthConfig;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.database.util.TenantDataSourceUtil;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.exception.LoginException;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.model.sso.SsoUserForm;
import com.kingcmaioa.permission.model.sso.SsoUserModel;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.DesUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.Md5Util;
import com.kingcmaioa.util.NoDataSourceBind;
import com.kingcmaioa.util.ServletUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Slf4j
@Tag(name = "单点登录对接接口", description = "SsoUserController")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/permission/sso")
public class SsoUserController {
    
    private final UserService userService;
    
    private final KingcmaioaOauthConfig oauthConfig;
    
    private final ConfigValueUtil configValueUtil;
    
    @Value("${oauth.sso.auth2.clientId:}")
    private String clientId;
    
    @Operation(summary = "获取用户列表")
    @GetMapping("/userList")
    @NoDataSourceBind
    public ActionResult<List<SsoUserModel>> list(@RequestParam(value = "account", required = false) String account) {
        parsSecretKey();
        switchTenant();
        List<SsoUserModel> res = new ArrayList<>();
        List<UserEntity> list = new ArrayList<>();
        if (StringUtil.isNotEmpty(account)) {
            UserEntity userByAccount = userService.getUserByAccount(account);
            list.add(userByAccount);
        } else {
            list = userService.getList(true);
        }
        for (UserEntity item : list) {
            SsoUserModel model = JsonUtil.getJsonToBean(item, SsoUserModel.class);
            model.setPhone(item.getMobilePhone());
            model.setFullName(item.getRealName());
            res.add(model);
        }
        return ActionResult.success(res);
    }
    
    @Operation(summary = "验证用户")
    @PostMapping("/authUser")
    @NoDataSourceBind
    public ActionResult<SsoUserModel> authUser(@RequestBody SsoUserForm form) {
        parsSecretKey();
        switchTenant();
        UserEntity userEntity = userService.getUserByAccount(form.getAccount());
        if (userEntity == null || !userEntity.getPassword()
                .equals(Md5Util.getStringMd5(
                        Md5Util.getStringMd5(form.getPassword()) + userEntity.getSecretkey().toLowerCase()))) {
            throw new LoginException(MsgCode.LOG101.get());
        }
        SsoUserModel model = JsonUtil.getJsonToBean(userEntity, SsoUserModel.class);
        model.setPhone(userEntity.getMobilePhone());
        model.setFullName(userEntity.getRealName());
        return ActionResult.success(model);
    }
    
    private void switchTenant() {
        if (configValueUtil.isMultiTenancy()) {
            //切换成租户库
            TenantDataSourceUtil.switchTenant("defaulttenant");
        }
    }
    
    private void parsSecretKey() {
        if (Boolean.TRUE.equals(oauthConfig.getSsoEnabled())) { //获取加密的数据
            String encrySecret = ServletUtil.getHeader("KINGCMAIOA-SSO");
            if (StringUtil.isEmpty(encrySecret)) {
                throw new DataException("统一身份认证接口请求头秘钥不存在");
            }
            String decrypt = DesUtil.aesOrDecode(encrySecret, false, true);
            if (StringUtil.isEmpty(decrypt) || !decrypt.contains("|")) {
                throw new DataException("统一身份认证接口请求头秘钥错误");
            }
            String[] split = decrypt.split("\\|");
            long now = new Date().getTime();
            //超过一分钟失效
            if ((now - Long.parseLong(split[1])) > 60000) {
                throw new DataException("统一身份认证接口请求秘钥已超时");
            }
            if (StringUtil.isEmpty(clientId) || !clientId.equals(split[0])) {
                throw new DataException("应用配置不匹配");
            }
        } else {
            throw new DataException("统一身份认证未启用");
        }
    }
}
