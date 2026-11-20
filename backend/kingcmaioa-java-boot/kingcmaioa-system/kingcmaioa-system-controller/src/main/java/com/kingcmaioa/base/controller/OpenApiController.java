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
package com.kingcmaioa.base.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.ActionResultCode;
import com.kingcmaioa.base.entity.DataInterfaceEntity;
import com.kingcmaioa.base.entity.DataSetEntity;
import com.kingcmaioa.base.entity.InterfaceOauthEntity;
import com.kingcmaioa.base.model.interfaceoauth.OauthCodeModel;
import com.kingcmaioa.base.service.DataInterfaceLogService;
import com.kingcmaioa.base.service.DataInterfaceService;
import com.kingcmaioa.base.service.DataInterfaceUserService;
import com.kingcmaioa.base.service.DataSetService;
import com.kingcmaioa.base.service.InterfaceOauthService;
import com.kingcmaioa.base.util.interfaceutil.InterfacePramUtil;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.database.util.TenantDataSourceUtil;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.Constants;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.DesUtil;
import com.kingcmaioa.util.IpUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.ServletUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.Map;
import java.util.Objects;

@Slf4j
@Tag(name = "开放接口", description = "OpenApiController")
@RestController
@RequestMapping(value = "/api/system/openapi")
@RequiredArgsConstructor
public class OpenApiController {
    
    private final InterfaceOauthService interfaceOauthService;
    
    private final DataSetService dataSetService;
    
    private final DataInterfaceService dataInterfaceService;
    
    private final DataInterfaceLogService dataInterfaceLogService;
    
    private final ConfigValueUtil configValueUtil;
    
    private final DataInterfaceUserService dataInterfaceUserService;
    
    @Operation(summary = "开放接口调用(GET)")
    @Parameter(name = "appId", description = "开放路径", required = true)
    @Parameter(name = "enCode", description = "接口编码", required = true)
    @Parameter(name = "paramMap", description = "其他参数")
    @GetMapping("/{appId}/{enCode}")
    public ActionResult<Object> callDataGet(@PathVariable("appId") String appId, @PathVariable("enCode") String enCode,
            @RequestParam Map<String, Object> paramMap) {
        return doCall(appId, enCode, paramMap, HttpMethod.GET);
    }
    
    @Operation(summary = "开放接口调用(POST)")
    @Parameter(name = "appId", description = "开放路径", required = true)
    @Parameter(name = "enCode", description = "接口编码", required = true)
    @Parameter(name = "paramMap", description = "其他参数")
    @PostMapping("/{appId}/{enCode}")
    public ActionResult<Object> callDataPost(@PathVariable("appId") String appId, @PathVariable("enCode") String enCode,
            @RequestBody(required = false) Map<String, Object> paramMap) {
        return doCall(appId, enCode, paramMap, HttpMethod.POST);
    }
    
    /**
     * 调用接口
     */
    private ActionResult<Object> doCall(String appId, String enCode, Map<String, Object> paramMap,
            HttpMethod invokType) {
        OauthCodeModel codeModel;
        String tenantId;
        String interfacId;
        try {
            String encryption = DesUtil.aesOrDecode(enCode, false, true);
            codeModel = JsonUtil.getJsonToBean(encryption, OauthCodeModel.class);
            tenantId = codeModel.getTenantId();
            interfacId = codeModel.getId();
        } catch (Exception e) {
            return ActionResult.fail(MsgCode.VS009.get());
        }
        // 多租户切换成租户库
        if (configValueUtil.isMultiTenancy()) {
            try {
                TenantDataSourceUtil.switchTenant(tenantId);
            } catch (Exception e) {
                return ActionResult.fail(ActionResultCode.SESSIONOVERDUE.getMessage());
            }
        }
        
        // 开始调用的时间
        long dateTime = System.currentTimeMillis();
        InterfaceOauthEntity oauthEntity;
        DataSetEntity dataSetEntity = null;
        
        try {
            if (Objects.equals(codeModel.getType(), 0)) {
                dataSetEntity = dataSetService.getInfo(interfacId);
            } else {
                DataInterfaceEntity ditf = dataInterfaceService.getInfo(interfacId);
                if (ditf != null) {
                    if (invokType.equals(HttpMethod.GET)) {
                        return ActionResult.fail(MsgCode.SYS148.get());
                    }
                    dataSetEntity = JsonUtil.getJsonToBean(ditf, DataSetEntity.class);
                }
            }
            oauthEntity = interfaceOauthService.getInfoByAppId(appId);
            if (oauthEntity == null || dataSetEntity == null || !Objects.equals(oauthEntity.getEnabledMark(), 1)
                    || !Objects.equals(dataSetEntity.getEnabledMark(), 1) || !oauthEntity.getDataInterfaceIds()
                    .contains(dataSetEntity.getId())) {
                return ActionResult.fail(MsgCode.SYS147.get());
            }
            
            //验证权限 - 1：秘钥方式  2：公开的（无需验证）
            if (oauthEntity.getVerifySignature() == 1) {
                // 用户秘钥
                String appSecret = ServletUtil.getRequest().getHeader(Constants.AUTHORIZATION);
                //验证签名有效性
                dataInterfaceUserService.getInterfaceUserToken(tenantId, oauthEntity.getId(), appSecret);
            }
            //验证使用期限
            Date usefulLife = oauthEntity.getUsefulLife();
            //空值无限期
            if (oauthEntity.getUsefulLife() != null && usefulLife.before(DateUtil.getNowDate())) {
                return ActionResult.fail(MsgCode.SYS126.get());
            }
            //黑白名单验证
            String ipwhiteList = StringUtil.isNotEmpty(oauthEntity.getWhiteList()) ? oauthEntity.getWhiteList() : "";
            String ipAddr = IpUtil.getIpAddr();
            //不属于白名单
            if (StringUtil.isNotEmpty(ipwhiteList) && !ipwhiteList.contains(ipAddr)) {
                return ActionResult.fail(MsgCode.LOG010.get());
            }
            //组装参数
            InterfacePramUtil.paramValue(paramMap);
            //调用数据
            return dataSetService.callData(dataSetEntity.getId(), paramMap);
        } catch (DataException dataE) {
            return ActionResult.fail(dataE.getMessage());
        } catch (Exception e) {
            return ActionResult.fail(MsgCode.SYS122.get());
        } finally {
            // 调用时间
            int invokWasteTime = (int) (System.currentTimeMillis() - dateTime);
            // 添加调用日志
            dataInterfaceLogService.create(dataSetEntity, invokWasteTime, appId, invokType.name());
        }
    }
}
