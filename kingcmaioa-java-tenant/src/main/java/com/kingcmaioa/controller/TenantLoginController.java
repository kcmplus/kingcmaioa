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
package com.kingcmaioa.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.exception.LoginException;
import com.kingcmaioa.granter.TenantTokenGranter;
import com.kingcmaioa.granter.TokenGranterBuilder;
import com.kingcmaioa.model.login.LoginForm;
import com.kingcmaioa.model.login.LoginVO;
import com.kingcmaioa.util.JsonUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


/**
 * 登录控制器
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-26 上午9:18
 */
@Tag(name = "登陆数据", description = "oauth")
@Slf4j
@RestController
@RequestMapping("/api/tenant")
public class TenantLoginController {

    @Autowired
    private TokenGranterBuilder tokenGranterBuilder;

    /**
     * 登陆
     *
     * @param loginForm 登录模型
     * @return
     */
    @Operation(summary = "登陆")
    @PostMapping(value = "/login")
    @Parameters({
            @Parameter(name = "loginForm", description = "登录模型",required = true),
    })
    public ActionResult<LoginVO> login(@RequestBody LoginForm loginForm) throws LoginException {
        return tokenGranterBuilder.getGranter(TenantTokenGranter.GRANT_TYPE).granter(JsonUtil.entityToMaps(loginForm));
    }

    /**
     * 登录注销
     *
     * @return
     */
    @Operation(summary = "退出")
    @GetMapping("/logout")
    public ActionResult logout() throws LoginException {
        return tokenGranterBuilder.getGranter(TenantTokenGranter.GRANT_TYPE).logout();
    }


}
