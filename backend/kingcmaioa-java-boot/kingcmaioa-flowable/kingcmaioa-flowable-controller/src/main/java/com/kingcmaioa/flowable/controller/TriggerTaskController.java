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
package com.kingcmaioa.flowable.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.util.ObjectUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.SystemEntity;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.model.monitor.MonitorModel;
import com.kingcmaioa.flowable.model.trigger.TriggerInfoListModel;
import com.kingcmaioa.flowable.model.trigger.TriggerPagination;
import com.kingcmaioa.flowable.model.trigger.TriggerTaskModel;
import com.kingcmaioa.flowable.model.util.FlowNature;
import com.kingcmaioa.flowable.service.TriggerTaskService;
import com.kingcmaioa.flowable.util.ServiceUtil;
import com.kingcmaioa.util.JsonUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 任务流程
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/9/21 9:57
 */
@Tag(name = "任务流程实例", description = "triggerTask")
@RestController
@RequestMapping("/api/workflow/trigger/task")
@RequiredArgsConstructor
public class TriggerTaskController {
    
    private final ServiceUtil serviceUtil;
    
    private final TriggerTaskService triggerTaskService;
    
    /**
     * 获取任务下的触发记录
     *
     * @param taskId 任务主键
     */
    @Operation(summary = "获取任务下的触发记录")
    @GetMapping("/List")
    public ActionResult<List<TriggerInfoListModel>> list(@RequestParam("taskId") String taskId,
            @RequestParam("nodeCode") String nodeCode) {
        List<TriggerInfoListModel> list = triggerTaskService.getListByTaskId(taskId, nodeCode);
        return ActionResult.success(list);
    }
    
    /**
     * 任务流程列表
     *
     * @param pagination 分页参数
     */
    @Operation(summary = "任务流程列表")
    @GetMapping
    public ActionResult<PageListVO<TriggerTaskModel>> list(TriggerPagination pagination) {
        List<TriggerTaskModel> list = triggerTaskService.getList(pagination);
        List<SystemEntity> systemList = serviceUtil.getSystemList(
                list.stream().map(TriggerTaskModel::getSystemName).collect(Collectors.toList()));
        List<TriggerTaskModel> voList = new ArrayList<>();
        for (TriggerTaskModel model : list) {
            model.setIsRetry(ObjectUtil.equals(model.getParentId(), FlowNature.PARENT_ID) ? 0 : 1);
            SystemEntity system = systemList.stream()
                    .filter(t -> Objects.equals(model.getSystemName(), t.getId()))
                    .findFirst()
                    .orElse(null);
            model.setSystemName(system != null ? system.getFullName() : "");
            voList.add(model);
        }
        PaginationVO paginationVO = JsonUtil.getJsonToBean(pagination, PaginationVO.class);
        return ActionResult.page(voList, paginationVO);
    }
    
    /**
     * 重试
     *
     * @param id 主键
     */
    @Operation(summary = "重试")
    @PostMapping("/Retry/{id}")
    @SaCheckPermission(value = {"workFlow.flowMonitor"})
    public ActionResult<String> retry(@PathVariable("id") String id) throws WorkFlowException {
        triggerTaskService.retry(id);
        return ActionResult.success(MsgCode.SU005.get());
    }
    
    /**
     * 批量删除
     *
     * @param model 参数
     */
    @Operation(summary = "批量删除")
    @DeleteMapping
    @SaCheckPermission(value = {"workFlow.flowMonitor"})
    public ActionResult<String> delete(@RequestBody MonitorModel model) {
        triggerTaskService.batchDelete(model.getIds());
        return ActionResult.success(MsgCode.SU003.get());
    }
}
