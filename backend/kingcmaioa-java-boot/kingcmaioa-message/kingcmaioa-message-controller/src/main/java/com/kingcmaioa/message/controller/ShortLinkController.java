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
package com.kingcmaioa.message.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.controller.SuperController;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.consts.DeviceType;
import com.kingcmaioa.database.util.TenantDataSourceUtil;
import com.kingcmaioa.exception.LoginException;
import com.kingcmaioa.message.entity.ShortLinkEntity;
import com.kingcmaioa.message.service.ShortLinkService;
import com.kingcmaioa.util.AuthUtil;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.NoDataSourceBind;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@Slf4j
@RestController
@RequiredArgsConstructor
@Tag(name = "短链接跳转", description = "message")
@RequestMapping("/api/message/ShortLink")
public class ShortLinkController extends SuperController<ShortLinkService, ShortLinkEntity> {
    
    protected final AuthUtil authUtil;
    
    private final ShortLinkService shortLinkService;
    
    private final ConfigValueUtil configValueUtil;
    
    /**
     * 消息发送配置弹窗列表
     *
     */
    @NoDataSourceBind
    @Operation(summary = "根据短链接获取实际链接地址")
    @Parameter(name = "shortLink", description = "短链接", required = true)
    @Parameter(name = "tenant", description = "租户")
    @GetMapping(value = {"/{shortLink}/{tenant}", "/{shortLink}"})
    public ActionResult<Object> getShortUrl(@PathVariable("shortLink") String shortLink,
            @PathVariable(value = "tenant", required = false) String tenant, HttpServletResponse response)
            throws LoginException, IOException {
        String tokenStr = "&token=";
        if (configValueUtil.isMultiTenancy()) {
            if (StringUtil.isNotEmpty(tenant)) {
                //切换成租户库
                TenantDataSourceUtil.switchTenant(tenant);
            } else {
                return ActionResult.fail(MsgCode.LOG115.get());
            }
        }
        String link;
        ShortLinkEntity entity = shortLinkService.getInfoByLink(shortLink);
        if (entity == null) {
            return ActionResult.fail(MsgCode.FA039.get());
        }
        String frontDomain = configValueUtil.getFrontDomain();
        String appDomain = configValueUtil.getAppDomain();
        String realPcLink = entity.getRealPcLink();
        String realAppLink = entity.getRealAppLink();
        if (!realPcLink.contains("http")) {
            realPcLink = frontDomain + realPcLink;
        }
        if (!realAppLink.contains("http")) {
            realAppLink = appDomain + realAppLink;
        }
        DeviceType type = UserProvider.getDeviceForAgent();
        String token = AuthUtil.loginTempUser(entity.getUserId(), tenant);
        if (StringUtil.isEmpty(token)) {
            return ActionResult.fail(MsgCode.AD104.get());
        }
        
        if (entity.getIsUsed() == 1) {
            if (entity.getClickNum() < entity.getUnableNum() && entity.getUnableTime().after(DateUtil.getNowDate())) {
                if (DeviceType.PC.equals(type)) {
                    link = realPcLink + tokenStr + token;
                } else {
                    link = realAppLink + tokenStr + token;
                }
                entity.setClickNum(entity.getClickNum() + 1);
                shortLinkService.updateById(entity);
            } else {
                return ActionResult.fail(MsgCode.FA039.get());
            }
        } else {
            if (entity.getUnableTime().after(DateUtil.getNowDate())) {
                if (DeviceType.PC.equals(type)) {
                    link = realPcLink + tokenStr + token;
                } else {
                    link = realAppLink + tokenStr + token;
                }
                entity.setClickNum(entity.getClickNum() + 1);
                shortLinkService.updateById(entity);
            } else {
                return ActionResult.fail(MsgCode.FA039.get());
            }
        }
        
        response.sendRedirect(link);
        return ActionResult.success("");
    }
    
}
