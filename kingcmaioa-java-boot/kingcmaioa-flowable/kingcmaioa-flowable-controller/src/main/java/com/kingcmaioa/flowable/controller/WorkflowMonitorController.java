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
import com.kingcmaioa.flowable.model.monitor.MonitorVo;
import com.kingcmaioa.flowable.model.task.FlowModel;
import com.kingcmaioa.flowable.model.task.FlowTodoVO;
import com.kingcmaioa.flowable.model.task.TaskPagination;
import com.kingcmaioa.flowable.model.task.TaskTo;
import com.kingcmaioa.flowable.service.TaskService;
import com.kingcmaioa.flowable.util.OperatorUtil;
import com.kingcmaioa.flowable.util.ServiceUtil;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.model.authorize.AuthorizeVO;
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

import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 流程监控
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/5/15 10:15
 */
@Tag(name = "流程监控", description = "Monitor")
@RestController
@RequestMapping("/api/workflow/monitor")
@RequiredArgsConstructor
public class WorkflowMonitorController {
    
    private final ServiceUtil serviceUtil;
    
    private final OperatorUtil operatorUtil;
    
    private final TaskService taskService;
    
    /**
     * 监控列表
     *
     * @param pagination 分页参数
     */
    @Operation(summary = "流程监控列表")
    @GetMapping
    public ActionResult<PageListVO<MonitorVo>> list(TaskPagination pagination) {
        List<MonitorVo> list = taskService.getMonitorList(pagination);
        List<UserEntity> userList = serviceUtil.getUserName(
                list.stream().map(MonitorVo::getCreatorUser).collect(Collectors.toList()));
        List<SystemEntity> systemList = serviceUtil.getSystemList(
                list.stream().map(MonitorVo::getSystemName).collect(Collectors.toList()));
        List<MonitorVo> voList = new LinkedList<>();
        for (MonitorVo vo : list) {
            UserEntity user = userList.stream()
                    .filter(t -> t.getId().equals(vo.getCreatorUser()))
                    .findFirst()
                    .orElse(null);
            vo.setCreatorUser(user != null ? user.getRealName() + "/" + user.getAccount() : "");
            SystemEntity system = systemList.stream()
                    .filter(t -> t.getId().equals(vo.getSystemName()))
                    .findFirst()
                    .orElse(null);
            vo.setSystemName(system != null ? system.getFullName() : "");
            if (ObjectUtil.equals(vo.getIsFile(), "0")) {
                vo.setIsFile("否");
            } else if (ObjectUtil.equals(vo.getIsFile(), "1")) {
                vo.setIsFile("是");
            } else {
                vo.setIsFile("");
            }
            voList.add(vo);
        }
        PaginationVO paginationVO = JsonUtil.getJsonToBean(pagination, PaginationVO.class);
        return ActionResult.page(voList, paginationVO);
    }
    
    /**
     * 批量删除流程监控
     *
     * @param model 参数
     */
    @Operation(summary = "批量删除流程监控")
    @DeleteMapping
    @SaCheckPermission(value = {"workFlow.flowMonitor"})
    public ActionResult<String> delete(@RequestBody MonitorModel model) throws WorkFlowException {
        taskService.deleteBatch(model.getIds());
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    /**
     * 判断是否存在异步子流程
     *
     * @param id 任务主键
     */
    @Operation(summary = "判断是否存在异步子流程")
    @GetMapping("/AnySubFlow/{id}")
    public ActionResult<Boolean> checkAsync(@PathVariable("id") String id) {
        return ActionResult.success(taskService.checkAsync(id));
    }
    
    /**
     * 暂停
     *
     * @param id        主键
     * @param flowModel 参数
     */
    @Operation(summary = "暂停")
    @PostMapping("/Pause/{id}")
    @SaCheckPermission(value = {"workFlow.flowMonitor"})
    public ActionResult<String> pause(@PathVariable("id") String id, @RequestBody FlowModel flowModel)
            throws WorkFlowException {
        taskService.pause(id, flowModel, true);
        operatorUtil.handleTaskStatus();
        return ActionResult.success(MsgCode.WF074.get());
    }
    
    /**
     * 恢复
     *
     * @param id        主键
     * @param flowModel 参数
     */
    @Operation(summary = "恢复")
    @PostMapping("/Reboot/{id}")
    @SaCheckPermission(value = {"workFlow.flowMonitor"})
    public ActionResult<String> reboot(@PathVariable("id") String id, @RequestBody FlowModel flowModel)
            throws WorkFlowException {
        taskService.pause(id, flowModel, false);
        operatorUtil.handleTaskStatus();
        return ActionResult.success(MsgCode.WF016.get());
    }
    
    /**
     * 终止
     *
     * @param id        任务主键
     * @param flowModel 参数
     */
    @Operation(summary = "终止")
    @PostMapping("/Cancel/{id}")
    @SaCheckPermission(value = {"workFlow.flowMonitor"})
    public ActionResult<String> cancel(@PathVariable("id") String id, @RequestBody FlowModel flowModel)
            throws WorkFlowException {
        taskService.cancel(id, flowModel, true);
        operatorUtil.handleTaskStatus();
        return ActionResult.success(MsgCode.SU009.get());
    }
    
    /**
     * 复活
     *
     * @param id        任务主键
     * @param flowModel 参数
     */
    @Operation(summary = "复活")
    @PostMapping("/Activate/{id}")
    @SaCheckPermission(value = {"workFlow.flowMonitor"})
    public ActionResult<String> activate(@PathVariable("id") String id, @RequestBody FlowModel flowModel)
            throws WorkFlowException {
        taskService.cancel(id, flowModel, false);
        operatorUtil.handleTaskStatus();
        return ActionResult.success(MsgCode.WF013.get());
    }
    
    /**
     * 指派
     *
     * @param id        主键
     * @param flowModel 参数
     */
    @Operation(summary = "指派")
    @PostMapping("/Assign/{id}")
    @SaCheckPermission(value = {"workFlow.flowMonitor"})
    public ActionResult<String> assign(@PathVariable("id") String id, @RequestBody FlowModel flowModel)
            throws WorkFlowException {
        taskService.assign(id, flowModel);
        operatorUtil.handleOperator();
        return ActionResult.success(MsgCode.WF010.get());
    }
    
    /**
     * 获取我的待办
     *
     */
    @Operation(summary = "获取我的待办")
    @PostMapping("/FlowTodoCount")
    public ActionResult<TaskTo> getFlowTodoCount(@RequestBody TaskTo taskTo) {
        AuthorizeVO authorize = serviceUtil.getAuthorizeByUser();
        taskTo.setModuleList(authorize.getModuleList());
        TaskTo vo = taskService.getFlowTodoCount(taskTo);
        return ActionResult.success(vo);
    }
    
    /**
     * 获取待办事项
     *
     */
    @Operation(summary = "获取待办事项")
    @GetMapping("/FlowTodo")
    public ActionResult<FlowTodoVO> getFlowTodo(@RequestParam("type") String type) {
        TaskPagination pagination = new TaskPagination();
        pagination.setDelegateType(true);
        pagination.setPageSize(10L);
        pagination.setCurrentPage(1L);
        pagination.setCategory(type);
        FlowTodoVO flowTodo = taskService.getFlowTodo(pagination);
        return ActionResult.success(flowTodo);
    }
    
}
