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
package com.kingcmaioa.portal.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.controller.SuperController;
import com.kingcmaioa.base.entity.ModuleEntity;
import com.kingcmaioa.base.service.ModuleService;
import com.kingcmaioa.constant.KingcmaioaConst;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.portal.entity.PortalEntity;
import com.kingcmaioa.portal.model.PortalCustomPrimary;
import com.kingcmaioa.portal.model.PortalDataForm;
import com.kingcmaioa.portal.model.PortalInfoAuthVO;
import com.kingcmaioa.portal.model.PortalReleaseForm;
import com.kingcmaioa.portal.model.PortalReleaseVO;
import com.kingcmaioa.portal.model.ReleaseModel;
import com.kingcmaioa.portal.service.PortalDataService;
import com.kingcmaioa.portal.service.PortalService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 可视化门户
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2023/09/27
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@Tag(name = "门户展示界面", description = "Portal")
@RequestMapping("/api/visualdev/Portal")
public class PortalDataController extends SuperController<PortalService, PortalEntity> {
    
    private final PortalDataService portalDataService;
    
    private final PortalService portalService;
    
    private final ModuleService moduleService;
    
    @Operation(summary = "设置默认门户")
    @Parameter(name = "id", description = "主键")
    @PutMapping("/{id}/Actions/SetDefault")
    @DSTransactional
    public ActionResult<String> setDefault(@PathVariable("id") String id, String platform) {
        ModuleEntity itemInfo = moduleService.getInfo(id);
        PortalEntity itemPort = itemInfo != null ? portalService.getById(itemInfo.getModuleId()) : null;
        if (itemPort == null) {
            return ActionResult.fail(MsgCode.VS415.get());
        }
        portalDataService.setCurrentDefault(null, null, platform, id);
        return ActionResult.success(MsgCode.SU016.get());
    }
    
    @Operation(summary = "门户自定义保存")
    @Parameter(name = "id", description = "主键")
    @PutMapping("/Custom/Save/{menuId}")
    public ActionResult<String> customSave(@PathVariable("menuId") String menuId,
            @RequestBody PortalDataForm portalDataForm) throws IllegalAccessException {
        StpUtil.checkPermissionOr("onlineDev.visualPortal", menuId);
        PortalEntity entity = portalService.getInfo(menuId);
        if (entity == null) {
            ModuleEntity info = moduleService.getInfo(menuId);
            if (info == null) {
                return ActionResult.fail(MsgCode.FA001.get());
            }
            entity = portalService.getInfo(info.getModuleId());
            if (entity == null) {
                return ActionResult.fail(MsgCode.VS415.get());
            }
        }
        portalDataService.createOrUpdate(new PortalCustomPrimary(portalDataForm.getPlatform(), entity.getId()),
                portalDataForm.getFormData());
        return ActionResult.success(MsgCode.SU002.getMsg());
    }
    
    @Operation(summary = "门户发布(同步)")
    @Parameter(name = "portalId", description = "门户主键")
    @PutMapping("/Actions/release/{portalId}")
    @DSTransactional(rollbackFor = Exception.class)
    public ActionResult<PortalReleaseVO> release(@PathVariable("portalId") String portalId,
            @RequestBody @Valid PortalReleaseForm form) throws WorkFlowException, IllegalAccessException {
        ReleaseModel releaseSystemModel = new ReleaseModel();
        releaseSystemModel.setPc(form.getPc());
        releaseSystemModel.setPcSystemId(form.getPcSystemId());
        releaseSystemModel.setPcModuleParentId(form.getPcModuleParentId());
        releaseSystemModel.setApp(form.getApp());
        releaseSystemModel.setAppSystemId(form.getAppSystemId());
        releaseSystemModel.setAppModuleParentId(form.getAppModuleParentId());
        releaseSystemModel.setPcModuleParentId(form.getPcModuleParentId());
        releaseSystemModel.setAppModuleParentId(form.getAppModuleParentId());
        releaseSystemModel.setPlatformRelease(form.getPlatformRelease());
        portalDataService.releaseModule(releaseSystemModel, portalId);
        
        return ActionResult.success(MsgCode.SU011.get());
    }
    
    @Operation(summary = "个人门户详情")
    @Parameter(name = "id", description = "主键")
    @GetMapping("/{id}/auth")
    public ActionResult<PortalInfoAuthVO> infoAuth(@PathVariable("id") String id, String platform, String systemId) {
        platform = "pc".equalsIgnoreCase(platform) || platform.equalsIgnoreCase(KingcmaioaConst.WEB) ? KingcmaioaConst.WEB
                : KingcmaioaConst.APP;
        try {
            return ActionResult.success(portalDataService.getDataFormView(id, platform));
        } catch (Exception e) {
            return ActionResult.fail(e.getMessage());
        }
    }
    
}
