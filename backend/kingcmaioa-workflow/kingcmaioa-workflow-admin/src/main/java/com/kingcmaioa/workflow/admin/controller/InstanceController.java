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
import com.kingcmaioa.workflow.common.model.fo.InstanceDeleteFo;
import com.kingcmaioa.workflow.common.model.fo.InstanceStartFo;
import com.kingcmaioa.workflow.common.model.vo.HistoricInstanceVo;
import com.kingcmaioa.workflow.common.model.vo.InstanceVo;
import com.kingcmaioa.workflow.common.service.IInstanceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * 流程实例控制层
 *
 * @author KINGCMAIOA FlowableKINGCMAIOA开发组
 * @version 1.0.0
 * @since 2024/4/7 16:29
 */
@Slf4j
@Tag(name = "流程实例控制层", description = "InstanceController")
@RestController
@RequestMapping("/api/Flow/instance")
@RequiredArgsConstructor
public class InstanceController {
    private final IInstanceService instanceService;

    /**
     * 启动流程实例
     *
     * @param fo {@link InstanceStartFo}
     * @return {@link Result<InstanceVo>}
     * @since 2024/4/7 17:35
     **/
    @Operation(summary = "start", description = "启动流程实例")
    @PostMapping("/start")
    public Result<InstanceVo> start(@RequestBody @Valid InstanceStartFo fo) {
        InstanceVo vo = instanceService.startById(fo);
        if (null != vo) {
            return Result.success(vo);
        }
        return Result.failed(ResultCode.START_FAILURE);
    }

    /**
     * 获取流程实例
     *
     * @param instanceId {@link String}
     * @return {@link Result<HistoricInstanceVo>}
     * @since 2024/4/7 18:17
     **/
    @Operation(summary = "get", description = "获取流程实例")
    @GetMapping("/{instanceId}")
    public Result<HistoricInstanceVo> getInstance(@PathVariable("instanceId") String instanceId) {
        return Result.success(instanceService.getHistoricProcessInstance(instanceId));
    }

    /**
     * 删除流程实例
     *
     * @param fo {@link InstanceDeleteFo}
     * @return {@link Result<Boolean>}
     * @since 2024/4/7 17:35
     **/
    @Operation(summary = "delete", description = "删除流程实例")
    @DeleteMapping
    public Result<Boolean> delete(InstanceDeleteFo fo) {
        if (instanceService.deleteInstance(fo)) {
            return Result.success(ResultCode.DELETE_SUCCESS);
        }
        return Result.failed(ResultCode.DELETE_FAILURE);
    }
}
