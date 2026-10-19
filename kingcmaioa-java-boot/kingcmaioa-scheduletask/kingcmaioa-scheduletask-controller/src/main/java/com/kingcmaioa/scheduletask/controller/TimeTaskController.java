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
package com.kingcmaioa.scheduletask.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.alibaba.fastjson2.JSONObject;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.ContentNewModel;
import com.kingcmaioa.model.TaskCrForm;
import com.kingcmaioa.model.TaskInfoVO;
import com.kingcmaioa.model.TaskPage;
import com.kingcmaioa.model.TaskUpForm;
import com.kingcmaioa.properties.RegisterAddressProperty;
import com.kingcmaioa.scheduletask.service.ScheduleService;
import com.kingcmaioa.util.ServletUtil;
import com.kingcmaioa.util.StringUtil;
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

import java.util.Objects;

/**
 * 任务调度
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@Tag(name = "任务调度", description = "TimeTask")
@Slf4j
@RestController
@RequestMapping("/api/scheduletask")
@RequiredArgsConstructor
public class TimeTaskController {
    
    private final ScheduleService scheduleService;
    
    private final RegisterAddressProperty registerAddressProperty;
    
    /**
     * 获取任务调度列表
     *
     */
    @Operation(summary = "获取任务调度列表")
    @SaCheckPermission("sysService.task")
    @GetMapping
    public JSONObject list(Pagination pagination) {
        return scheduleService.getList(pagination);
    }
    
    /**
     * 获取任务调度日志列表
     *
     * @param taskId 任务Id
     */
    @Operation(summary = "获取任务调度日志列表")
    @SaCheckPermission("sysService.task")
    @GetMapping("/{id}/TaskLog")
    public JSONObject list(@PathVariable("id") String taskId, TaskPage pagination) {
        return scheduleService.getLogList(taskId, pagination);
    }
    
    /**
     * 获取本地任务列表
     *
     */
    @Operation(summary = "获取任务调度列表")
    @SaCheckPermission("sysService.task")
    @GetMapping("/TaskMethods")
    public JSONObject taskMethods() {
        return scheduleService.getHandlerList();
    }
    
    /**
     * 获取任务调度信息
     *
     * @param id 主键值
     */
    @Operation(summary = "获取任务调度信息")
    @SaCheckPermission("sysService.task")
    @GetMapping("/Info/{id}")
    public ActionResult<TaskInfoVO> info(@PathVariable("id") String id) throws DataException {
        return ActionResult.success(scheduleService.getInfo(id));
    }
    
    /**
     * 新建任务调度
     *
     */
    @Operation(summary = "新建任务调度")
    @SaCheckPermission("sysService.task")
    @PostMapping
    public JSONObject create(@RequestBody @Valid TaskCrForm taskCrForm) {
        return scheduleService.create(taskCrForm);
    }
    
    /**
     * 修改任务调度
     *
     * @param id 主键值
     */
    @Operation(summary = "修改任务调度")
    @SaCheckPermission("sysService.task")
    @PutMapping("/{id}")
    public JSONObject update(@PathVariable("id") String id, @RequestBody @Valid TaskUpForm taskUpForm) {
        return scheduleService.update(id, taskUpForm);
    }
    
    /**
     * 删除任务
     *
     * @param id 主键值
     */
    @Operation(summary = "删除任务")
    @SaCheckPermission("sysService.task")
    @DeleteMapping("/{id}")
    public JSONObject delete(@PathVariable("id") String id) {
        return scheduleService.delete(id);
    }
    
    /**
     * 触发任务调度
     *
     */
    @Operation(summary = "触发任务调度")
    @PostMapping("/white/trigger")
    public ActionResult<Object> triggerTaskCallback(@RequestBody ContentNewModel task) {
        if (StringUtil.isNotEmpty(registerAddressProperty.getAccessToken())) {
            String accessToken = ServletUtil.getHeader("XXL-JOB-ACCESS-TOKEN");
            if (!Objects.equals(registerAddressProperty.getAccessToken(), accessToken)) {
                throw new DataException(MsgCode.AD105.get());
            }
        }
        return scheduleService.triggerTaskCallback(task);
    }
    
}
