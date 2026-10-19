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
package com.kingcmaioa.onlinedev.controller;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.ObjectUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.onlinedev.entity.VisualPersonalEntity;
import com.kingcmaioa.onlinedev.model.personal.VisualPersConst;
import com.kingcmaioa.onlinedev.model.personal.VisualPersPagiantion;
import com.kingcmaioa.onlinedev.model.personal.VisualPersonalForm;
import com.kingcmaioa.onlinedev.model.personal.VisualPersonalInfo;
import com.kingcmaioa.onlinedev.model.personal.VisualPersonalVo;
import com.kingcmaioa.onlinedev.service.VisualPersonalService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 个性化列表视图控制器
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/11/6 10:25:31
 */
@Slf4j
@Tag(name = "在线开发个性化列表", description = "OnlinePersonal")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/visualdev/personal")
public class VisualPersonalController {
    
    private final VisualPersonalService visualPersonalService;
    
    @Operation(summary = "列表")
    @Parameter(name = "menuId", description = "菜单id")
    @GetMapping
    public ActionResult<Object> getList(VisualPersPagiantion pagiantion) {
        StpUtil.checkPermissionOr(pagiantion.getMenuId());
        List<VisualPersonalVo> listVo = visualPersonalService.getListVo(pagiantion.getMenuId());
        return ActionResult.success(listVo);
    }
    
    @Operation(summary = "新建")
    @Parameter(name = "form", description = "个性化列表视图表单")
    @PostMapping
    public ActionResult<Object> create(@RequestBody VisualPersonalForm form) {
        StpUtil.checkPermissionOr(form.getMenuId());
        VisualPersonalEntity entity = JsonUtil.getJsonToBean(form, VisualPersonalEntity.class);
        if (ObjectUtil.isEmpty(form.getId()) || VisualPersConst.SYSTEM_ID.equals(form.getId())) {
            if (form.getFullName().length() > 6) {
                return ActionResult.fail(MsgCode.EXIST005.get());
            }
            if (visualPersonalService.isExistByFullName(form.getFullName(), null, form.getMenuId())) {
                return ActionResult.fail(MsgCode.EXIST001.get());
            }
            List<VisualPersonalEntity> list = visualPersonalService.getList(form.getMenuId());
            if (list.size() >= 5) {
                return ActionResult.fail(MsgCode.VS028.get());
            }
            entity.setId(RandomUtil.uuId());
            entity.setStatus(0);
            entity.setType(1);
            visualPersonalService.save(entity);
        }
        return ActionResult.success(MsgCode.SU001.get(), entity.getId());
    }
    
    @Operation(summary = "详情")
    @Parameter(name = "id", description = "个性化id")
    @Parameter(name = "menuId", description = "菜单id")
    @GetMapping("/{id}")
    public ActionResult<Object> info(@PathVariable("id") String id, VisualPersPagiantion pagiantion) {
        StpUtil.checkPermissionOr(pagiantion.getMenuId());
        VisualPersonalInfo info = visualPersonalService.getInfo(id);
        return ActionResult.success(info);
    }
    
    @Operation(summary = "修改")
    @Parameter(name = "id", description = "视图id")
    @Parameter(name = "form", description = "表单数据")
    @PutMapping("/{id}")
    public ActionResult<Object> update(@PathVariable("id") String id, @RequestBody VisualPersonalForm form) {
        StpUtil.checkPermissionOr(form.getMenuId());
        if (visualPersonalService.getById(id) != null) {
            if (form.getFullName().length() > 6) {
                return ActionResult.fail(MsgCode.EXIST005.get());
            }
            if (visualPersonalService.isExistByFullName(form.getFullName(), id, form.getMenuId())) {
                return ActionResult.fail(MsgCode.EXIST001.get());
            }
            VisualPersonalEntity entity = JsonUtil.getJsonToBean(form, VisualPersonalEntity.class);
            boolean b = visualPersonalService.updateById(entity);
            if (b) {
                return ActionResult.success(MsgCode.SU004.get());
            }
        }
        return ActionResult.success(MsgCode.FA002.get());
    }
    
    @Operation(summary = "设置默认")
    @Parameter(name = "id", description = "视图id")
    @Parameter(name = "menuId", description = "菜单id")
    @PutMapping("/{id}/setDefault")
    public ActionResult<Object> updateStatus(@PathVariable("id") String id, VisualPersPagiantion pagiantion) {
        StpUtil.checkPermissionOr(pagiantion.getMenuId());
        
        List<VisualPersonalEntity> list = visualPersonalService.getList(pagiantion.getMenuId());
        for (VisualPersonalEntity entity : list) {
            if (entity.getId().equals(id)) {
                entity.setStatus(1);
            } else {
                entity.setStatus(0);
            }
        }
        boolean b = visualPersonalService.updateBatchById(list);
        if (b) {
            return ActionResult.success(MsgCode.SU004.get());
        }
        return ActionResult.success(MsgCode.FA002.get());
    }
    
    @Operation(summary = "删除")
    @Parameter(name = "id", description = "视图id")
    @Parameter(name = "menuId", description = "菜单id")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable("id") String id, VisualPersPagiantion pagiantion) {
        StpUtil.checkPermissionOr(pagiantion.getMenuId());
        if (visualPersonalService.getById(id) != null) {
            boolean b = visualPersonalService.removeById(id);
            if (b) {
                return ActionResult.success(MsgCode.SU003.get());
            }
        }
        return ActionResult.success(MsgCode.FA003.get());
    }
}
