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
package com.kingcmaioa.workflow.admin.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import com.kingcmaioa.workflow.admin.result.Result;
import com.kingcmaioa.workflow.common.exception.ResultCode;
import com.kingcmaioa.workflow.common.model.fo.*;
import com.kingcmaioa.workflow.common.model.vo.HistoricNodeVo;
import com.kingcmaioa.workflow.common.model.vo.NodeElementVo;
import com.kingcmaioa.workflow.common.model.vo.TaskVo;
import com.kingcmaioa.workflow.common.service.ITaskService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 流程任务控制层
 *
 * @author KINGCMAIOA FlowableKINGCMAIOA开发组
 * @version 1.0.0
 * @since 2024/4/8 14:17
 */
@Slf4j
@Tag(name = "流程任务控制层", description = "TaskController")
@RestController
@RequestMapping("/api/Flow/task")
@RequiredArgsConstructor
public class TaskController {
    private final ITaskService taskService;

    /**
     * 根据流程实例ID获取任务
     *
     * @param instanceId {@link String}
     * @return {@link Result<List<TaskVo>>}
     * @since 2024/4/8 15:10
     **/
    @Operation(summary = "list", description = "根据流程实例ID获取任务")
    @GetMapping("/list/{instanceId}")
    public Result<List<TaskVo>> list(@PathVariable("instanceId") String instanceId) {
        return Result.success(taskService.getTask(instanceId));
    }

    /**
     * 完成任务
     *
     * @param fo {@link TaskCompleteFo}
     * @return {@link Result<Boolean>}
     * @since 2024/4/8 15:10
     **/
    @Operation(summary = "complete", description = "完成任务")
    @PostMapping("/complete")
    public Result<Boolean> complete(@RequestBody @Valid TaskCompleteFo fo) {
        if (taskService.complete(fo)) {
            return Result.success(ResultCode.COMPLETE_SUCCESS);
        }
        return Result.failed(ResultCode.COMPLETE_FAILURE);
    }

    /**
     * 单节点跳转多节点
     *
     * @param fo {@link MoveSingleToMultiFo}
     * @return {@link Result<Boolean>}
     * @since 2024/4/10 10:30
     **/
    @Operation(summary = "moveSingleToMulti", description = "单节点跳转多节点")
    @PostMapping("/move/single/to/multi")
    public Result<Boolean> moveSingleToMulti(@RequestBody @Valid MoveSingleToMultiFo fo) {
        if (taskService.moveSingleToMulti(fo)) {
            return Result.success(ResultCode.JUMP_SUCCESS);
        }
        return Result.failed(ResultCode.JUMP_FAILURE);
    }

    /**
     * 多节点跳转单节点
     *
     * @param fo {@link MoveMultiToSingleFo}
     * @return {@link Result<Boolean>}
     * @since 2024/4/10 10:30
     **/
    @Operation(summary = "moveMultiToSingle", description = "多节点跳转单节点")
    @PostMapping("/move/multi/to/single")
    public Result<Boolean> moveMultiToSingle(@RequestBody @Valid MoveMultiToSingleFo fo) {
        if (taskService.moveMultiToSingle(fo)) {
            return Result.success(ResultCode.JUMP_SUCCESS);
        }
        return Result.failed(ResultCode.JUMP_FAILURE);
    }

    /**
     * 节点跳转
     *
     * @param fo {@link JumpFo}
     * @return {@link Result<Boolean>}
     * @since 2024/4/10 11:50
     **/
    @Operation(summary = "jump", description = "节点跳转")
    @PostMapping("/jump")
    public Result<Boolean> jump(@RequestBody JumpFo fo) {
        if (taskService.jump(fo)) {
            return Result.success(ResultCode.JUMP_SUCCESS);
        }
        return Result.failed(ResultCode.JUMP_FAILURE);
    }

    /**
     * 获取可回退的节点ID
     *
     * @param taskId {@link String}
     * @return {@link Result<List<String>>}
     * @since 2024/4/8 16:03
     **/
    @Operation(summary = "fallbacks", description = "获取可回退的节点ID")
    @GetMapping("/fallbacks/{taskId}")
    public Result<List<String>> fallbacks(@PathVariable("taskId") String taskId) {
        return Result.success(taskService.getFallbacks(taskId));
    }

    /**
     * 退回
     *
     * @param fo {@link TaskBackFo}
     * @return {@link Result<List<String>>}
     * @since 2024/4/9 9:27
     **/
    @Operation(summary = "back", description = "退回")
    @PostMapping("/back")
    public Result<List<String>> back(@RequestBody @Valid TaskBackFo fo) {
        return Result.success(taskService.back(fo));
    }

    /**
     * 获取上一级任务节点ID集合
     *
     * @param fo {@link TaskPrevFo}
     * @return {@link Result<List<String>>}
     * @since 2024/4/9 9:27
     **/
    @Operation(summary = "get", description = "获取上一级任务节点ID集合")
    @GetMapping("/prev")
    public Result<List<String>> getPrev(TaskPrevFo fo) {
        return Result.success(taskService.getPrevUserTask(fo));
    }

    /**
     * 获取下一级任务节点集合
     *
     * @param fo {@link TaskNextFo}
     * @return {@link Result<List< NodeElementVo >>}
     * @since 2024/4/9 9:27
     **/
    @Operation(summary = "get", description = "获取下一级任务节点集合")
    @GetMapping("/next")
    public Result<List<NodeElementVo>> getNext(TaskNextFo fo) {
        return Result.success(taskService.getNextUserTask(fo));
    }

    /**
     * 撤回
     *
     * @param taskId {@link String}
     * @return {@link Result<Boolean>}
     * @since 2024/4/9 11:08
     **/
    @Operation(summary = "retract", description = "撤回")
    @PostMapping("/retract/{taskId}")
    public Result<Boolean> retract(@PathVariable("taskId") String taskId) {
        if (taskService.retract(taskId)) {
            return Result.success(ResultCode.RETRACT_SUCCESS);
        }
        return Result.failed(ResultCode.RETRACT_FAILURE);
    }

    /**
     * 获取出线Key集合（若出线的出口为网关，则一并获取网关的出线）
     *
     * @param fo {@link TaskOutgoingFo}
     * @return {@link Result<List<String>>}
     * @since 2024/4/9 11:08
     **/
    @Operation(summary = "outgoingFlows", description = "获取出线Key集合（若出线的出口为网关，则一并获取网关的出线）")
    @GetMapping("/outgoing/flows")
    public Result<List<String>> getOutgoingFlows(TaskOutgoingFo fo) {
        return Result.success(taskService.getOutgoingFlows(fo));
    }

    /**
     * 获取完成的节点Key
     *
     * @param instanceId {@link String}
     * @return {@link Result<List<String>>}
     * @since 2024/4/9 13:54
     **/
    @Operation(summary = "get", description = "获取完成的节点Key")
    @GetMapping("/finished/keys/{instanceId}")
    public Result<List<String>> getKeysOfFinished(@PathVariable("instanceId") String instanceId) {
        return Result.success(taskService.getKeysOfFinished(instanceId));
    }

    /**
     * 获取进线的Key
     *
     * @param taskId {@link String}
     * @return {@link Result<List<String>>}
     * @since 2024/4/9 13:58
     **/
    @Operation(summary = "get", description = "获取进线的Key")
    @GetMapping("/incoming/flows/{taskId}")
    public Result<List<String>> getIncomingFlows(@PathVariable("taskId") String taskId) {
        return Result.success(taskService.getIncomingFlows(taskId));
    }

    /**
     * 获取线之后的任务节点
     *
     * @param fo {@link FlowTargetTaskFo}
     * @return {@link Result<String>}
     * @since 2024/4/17 17:48
     **/
    @Operation(summary = "get", description = "获取线之后的任务节点")
    @GetMapping("/flow/target")
    public Result<List<String>> getTaskKeyAfterFlow(FlowTargetTaskFo fo) {
        return Result.success(taskService.getTaskKeyAfterFlow(fo));
    }

    /**
     * 获取未经过的节点
     *
     * @param instanceId {@link String}
     * @return {@link Result<List<String>>}
     * @since 2024/4/29 10:08
     **/
    @Operation(summary = "get", description = "获取未经过的节点")
    @GetMapping("/tobe/pass/{instanceId}")
    public Result<List<String>> getToBePass(@PathVariable("instanceId") String instanceId) {
        return Result.success(taskService.getToBePass(instanceId));
    }

    /**
     * 获取节点的后续节点
     *
     * @param fo 参数
     */
    @Operation(summary = "get", description = "获取节点的后续节点")
    @PostMapping("/after")
    public Result<List<String>> getAfter(@RequestBody TaskAfterFo fo) {
        return Result.success(taskService.getAfter(fo));
    }

    /**
     * 异常补偿
     *
     * @param fo 参数
     */
    @Operation(summary = "compensate", description = "异常补偿")
    @PostMapping("/compensate")
    public Result<List<TaskVo>> compensate(@RequestBody CompensateFo fo) {
        return Result.success(taskService.compensate(fo));
    }

    /**
     * 获取历史节点
     *
     * @param instanceId 实例主键
     */
    @Operation(summary = "historic", description = "获取历史节点")
    @GetMapping("/historic/{instanceId}")
    public Result<List<HistoricNodeVo>> getHistoric(@PathVariable("instanceId") String instanceId) {
        return Result.success(taskService.getHistoric(instanceId));
    }

    /**
     * 获取历史结束节点
     *
     * @param instanceId 实例主键
     */
    @Operation(summary = "historicEnd", description = "获取历史结束节点")
    @GetMapping("/historic/end/{instanceId}")
    public Result<List<String>> getHistoricEnd(@PathVariable("instanceId") String instanceId) {
        return Result.success(taskService.getHistoricEnd(instanceId));
    }

    /**
     * 获取元素信息
     *
     * @param model 参数
     */
    @Operation(summary = "elementInfo", description = "获取元素信息")
    @GetMapping("/element/info")
    public Result getElementInfo(InfoModel model) {
        return Result.success(taskService.getElementInfo(model));
    }
}
