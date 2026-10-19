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
import com.kingcmaioa.workflow.common.model.fo.DefinitionDeleteFo;
import com.kingcmaioa.workflow.common.model.fo.DefinitionDeployFo;
import com.kingcmaioa.workflow.common.model.vo.DefinitionVo;
import com.kingcmaioa.workflow.common.model.vo.DeploymentVo;
import com.kingcmaioa.workflow.common.service.IDefinitionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 流程定义控制层
 *
 * @author KINGCMAIOA FlowableKINGCMAIOA开发组
 * @version 1.0.0
 * @since 2024/4/7 10:36
 */
@Slf4j
@Tag(name = "流程定义控制层", description = "DefinitionController")
@RestController
@RequestMapping("/api/Flow/definition")
@RequiredArgsConstructor
public class DefinitionController {
    private final IDefinitionService definitionService;

    /**
     * 部署流程定义
     *
     * @param fo {@link DefinitionDeployFo}
     * @return {@link Result<DeploymentVo>}
     * @since 2024/4/7 13:39
     **/
    @Operation(summary = "deploy", description = "部署流程定义")
    @PostMapping("/deploy")
    public Result<DeploymentVo> deploy(@RequestBody @Valid DefinitionDeployFo fo) {
        DeploymentVo vo = definitionService.deployDefinition(fo);
        if (null != vo) {
            return Result.success(vo);
        }
        return Result.failed(ResultCode.DEPLOY_FAILURE);
    }

    /**
     * 列表查询流程定义
     *
     * @return {@link Result<List<DefinitionVo>>}
     * @since 2024/4/7 13:39
     **/
    @Operation(summary = "list", description = "列表查询流程定义")
    @GetMapping("/list")
    public Result<List<DefinitionVo>> list() {
        return Result.success(definitionService.listDefinition());
    }

    /**
     * 删除流程定义
     *
     * @param fo {@link DefinitionDeleteFo}
     * @return {@link Result<Boolean>}
     * @since 2024/4/7 13:39
     **/
    @Operation(summary = "delete", description = "删除流程定义")
    @DeleteMapping
    public Result<Boolean> delete(@Valid DefinitionDeleteFo fo) {
        if (definitionService.deleteDefinition(fo)) {
            return Result.success(ResultCode.DELETE_SUCCESS);
        }
        return Result.failed(ResultCode.DELETE_FAILURE);
    }

    /**
     * 获取流程元素
     *
     * @param deploymentId 部署ID
     */
    @Operation(summary = "get", description = "获取流程元素")
    @GetMapping("/{deploymentId}")
    public Result getStructure(@PathVariable("deploymentId") String deploymentId) {
        return Result.success(definitionService.getStructure(deploymentId));
    }
}
