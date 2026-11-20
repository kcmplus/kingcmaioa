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
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.controller.SuperController;
import com.kingcmaioa.entity.TenantAuthorizeEntity;
import com.kingcmaioa.model.tenant.TenantMenuModel;
import com.kingcmaioa.service.TenantAuthorizeService;
import com.kingcmaioa.util.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;


/**
 * 租户权限
 *
 * @版本： V3.2.0
 * @版权： 高玥贸易有限公司（https://www.kcm123.com）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2021-09-18
 */
@Slf4j
@RestController
@Tag(name = "base_tenant_authorize", description = "租户权限")
@RequestMapping("/api/tenant")
public class TenantAuthorizeController extends SuperController<TenantAuthorizeService, TenantAuthorizeEntity> {

    @Autowired
    private TenantAuthorizeService tenantAuthorizeService;

    /**
     * 列表
     *
     * @return
     */
    @Operation(summary = "列表")
    @GetMapping("/DbName/authorize/{tenantId}")
    public TenantMenuModel list(@PathVariable("tenantId") String tenantId) {
        TenantMenuModel model = new TenantMenuModel();
        List<TenantAuthorizeEntity> list = tenantAuthorizeService.getList(tenantId);
        model.setIds(list.stream().filter(t -> StringUtil.isNotEmpty(t.getModuleId())).map(TenantAuthorizeEntity::getModuleId).distinct().collect(Collectors.toList()));
        model.setUrlAddressList(list.stream().filter(t -> StringUtil.isNotEmpty(t.getUrlAddress())).map(TenantAuthorizeEntity::getUrlAddress).distinct().collect(Collectors.toList()));
        return model;
    }


}
