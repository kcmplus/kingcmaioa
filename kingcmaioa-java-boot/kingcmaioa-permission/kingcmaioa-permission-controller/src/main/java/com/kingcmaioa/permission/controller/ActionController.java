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

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.permission.entity.ActionEntity;
import com.kingcmaioa.permission.model.action.ActionPagination;
import com.kingcmaioa.permission.service.ActionService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "动作管理", description = "Action")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/permission/Action")
public class ActionController {
    
    private final ActionService actionService;
    
    @Operation(summary = "查询动作列表")
    @GetMapping
    public ActionResult<PageListVO<ActionEntity>> selectAction(ActionPagination actionPagination) {
        List<ActionEntity> actionList = actionService.getActionList(actionPagination);
        PaginationVO paginationVO = JsonUtil.getJsonToBean(actionPagination, PaginationVO.class);
        return ActionResult.page(actionList, paginationVO);
    }
    
    @Operation(summary = "新增")
    @SaCheckPermission(value = {"permission.auth", "permission.role", "permission.action"}, mode = SaMode.OR)
    @PostMapping("")
    public ActionResult<T> insertAction(@RequestBody ActionEntity actionEntity) {
        actionEntity.setId(RandomUtil.uuId());
        Boolean b = actionService.insertOrUpdate(actionEntity);
        return Boolean.TRUE.equals(b) ? ActionResult.success(MsgCode.SU001.get())
                : ActionResult.fail(MsgCode.EXIST002.get());
    }
    
    @Operation(summary = "更新")
    @SaCheckPermission(value = {"permission.auth", "permission.role", "permission.action"}, mode = SaMode.OR)
    @PutMapping("/{actionId}")
    public ActionResult<T> updateAction(@RequestBody ActionEntity actionEntity, @PathVariable String actionId) {
        Boolean b = actionService.insertOrUpdate(actionEntity);
        return Boolean.TRUE.equals(b) ? ActionResult.success(MsgCode.SU004.get())
                : ActionResult.fail(MsgCode.EXIST002.get());
    }
    
    @Operation(summary = "删除")
    @SaCheckPermission(value = {"permission.auth", "permission.role", "permission.action"}, mode = SaMode.OR)
    @DeleteMapping("/{actionId}")
    public ActionResult<T> deleteAction(@PathVariable String actionId) {
        Boolean delete = actionService.deleteById(actionId);
        return Boolean.TRUE.equals(delete) ? ActionResult.success(MsgCode.SU003.get())
                : ActionResult.fail(MsgCode.FA003.get());
    }
    
    @Operation(summary = "查询动作详情")
    @GetMapping("/{actionId}")
    public ActionResult<ActionEntity> selectById(@PathVariable String actionId) {
        ActionEntity byId = actionService.getById(actionId);
        if (byId == null) {
            return ActionResult.fail(MsgCode.FA104.get());
        }
        return ActionResult.success(actionService.getById(actionId));
    }
    
}
