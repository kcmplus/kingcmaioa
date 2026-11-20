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

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.xxl.job.admin.controller.annotation.PermissionLimit;
import com.xxl.job.admin.core.conf.XxlJobAdminConfig;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.scheduletask.entity.HandlerNameEntity;
import com.kingcmaioa.scheduletask.entity.TimeTaskEntity;
import com.kingcmaioa.scheduletask.entity.XxlJobInfo;
import com.kingcmaioa.scheduletask.entity.XxlJobLog;
import com.kingcmaioa.scheduletask.model.ContentNewModel;
import com.kingcmaioa.scheduletask.model.TaskCrForm;
import com.kingcmaioa.scheduletask.model.TaskLogVO;
import com.kingcmaioa.scheduletask.model.TaskMethodsVO;
import com.kingcmaioa.scheduletask.model.TaskPage;
import com.kingcmaioa.scheduletask.model.TaskUpForm;
import com.kingcmaioa.scheduletask.model.TaskVO;
import com.kingcmaioa.scheduletask.service.HandlerNameService;
import com.kingcmaioa.scheduletask.service.TimetaskService;
import com.kingcmaioa.scheduletask.service.XxlJobLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/extend")
@RequiredArgsConstructor
public class ExtendApiController {
    
    private final HandlerNameService handlerNameService;
    
    private final XxlJobLogService xxlJobLogService;
    
    private final TimetaskService timetaskService;
    
    /* ---------- 本地任务 ---------- */
    
    @GetMapping("/queryHandlerList")
    @PermissionLimit(limit = false)
    public ActionResult<List<TaskMethodsVO>> queryHandlerList() {
        List<HandlerNameEntity> queryList = handlerNameService.queryList();
        List<TaskMethodsVO> methodsVOList = queryList.stream()
                .map(entity -> new TaskMethodsVO(entity.getId(), entity.getHandlerName(), ""))
                .collect(Collectors.toList());
        return ActionResult.success(methodsVOList);
    }
    
    /* ---------- 执行日志 ---------- */
    
    @GetMapping("/queryLogList")
    @PermissionLimit(limit = false, accesstoken = true)
    public ActionResult<PageListVO<TaskLogVO>> queryLogList(@RequestParam("id") String id, TaskPage taskPage) {
        XxlJobInfo xxlJobInfo = XxlJobAdminConfig.getAdminConfig().getXxlJobInfoService().queryByTaskId(id);
        List<TaskLogVO> voList = new ArrayList<>(16);
        if (xxlJobInfo != null) {
            List<XxlJobLog> list = xxlJobLogService.getList(xxlJobInfo.getId(), taskPage);
            for (XxlJobLog xxlJobLog : list) {
                TaskLogVO taskLogVO = new TaskLogVO();
                taskLogVO.setId(String.valueOf(xxlJobLog.getId()));
                taskLogVO.setRunTime(xxlJobLog.getTriggerTime().getTime());
                String triggerResult = xxlJobLog.getHandleMsg();
                if (triggerResult == null || triggerResult.isEmpty()) {
                    triggerResult = xxlJobLog.getTriggerMsg();
                }
                taskLogVO.setDescription(triggerResult);
                taskLogVO.setRunResult(xxlJobLog.getHandleCode() == 200 ? 0 : 1);
                voList.add(taskLogVO);
            }
        }
        PaginationVO paginationVO = BeanUtil.toBean(taskPage, PaginationVO.class);
        return ActionResult.page(voList, paginationVO);
    }
    
    /* ---------- 调度任务 ---------- */
    
    @GetMapping("/queryTaskList")
    @PermissionLimit(limit = false, accesstoken = true)
    public ActionResult<PageListVO<TaskVO>> queryTaskList(Pagination pagination) throws JsonProcessingException {
        List<TimeTaskEntity> data = timetaskService.getList(pagination);
        List<TaskVO> list = JSONUtil.toList(JSONUtil.toJsonStr(data), TaskVO.class);
        for (int i = 0; i < list.size(); i++) {
            TimeTaskEntity timeTaskEntity = data.get(i);
            TaskVO taskVO = list.get(i);
            if (timeTaskEntity == null || taskVO == null) {
                continue;
            }
            ContentNewModel contentNewModel = JSONUtil.toBean(timeTaskEntity.getExecuteContent(),
                    ContentNewModel.class);
            if (contentNewModel == null) {
                continue;
            }
            taskVO.setStartTime(contentNewModel.getStartTime());
            taskVO.setEndTime(contentNewModel.getEndTime());
            taskVO.setNextRunTime(Objects.equals(taskVO.getNextRunTime(), 0L) ? null : taskVO.getNextRunTime());
        }
        PaginationVO paginationVO = BeanUtil.toBean(pagination, PaginationVO.class);
        return ActionResult.page(list, paginationVO);
    }
    
    @GetMapping("/")
    @PermissionLimit(limit = false, accesstoken = true)
    public TimeTaskEntity getTask(@RequestParam("id") String id,
            @RequestParam(value = "tenantId", required = false) String tenantId) {
        return timetaskService.getInfo(id, tenantId);
    }
    
    @PostMapping("/")
    @PermissionLimit(limit = false, accesstoken = true)
    public ActionResult saveTask(@RequestBody TaskCrForm taskCrForm) {
        TimeTaskEntity entity = BeanUtil.toBean(taskCrForm, TimeTaskEntity.class);
        if (timetaskService.isExistByFullName(entity.getFullName(), entity.getId())) {
            return ActionResult.fail("任务名称不能重复");
        }
        entity.setCreatorUserId(taskCrForm.getUserId());
        timetaskService.create(entity);
        return ActionResult.success(MsgCode.SU001.get());
    }
    
    @PutMapping("/")
    @PermissionLimit(limit = false, accesstoken = true)
    public ActionResult updateTask(@RequestBody TaskUpForm taskUpForm) {
        TimeTaskEntity taskEntity = timetaskService.getInfo(taskUpForm.getId(), taskUpForm.getTenantId());
        if (taskEntity == null) {
            return ActionResult.fail(MsgCode.FA002.get());
        }
        if (timetaskService.isExistByFullName(taskUpForm.getFullName(), taskUpForm.getId())) {
            return ActionResult.fail("任务名称不能重复");
        }
        BeanUtils.copyProperties(taskUpForm, taskEntity, "id", "userId", "tenantId");
        taskEntity.setLastModifyUserId(taskUpForm.getUserId());
        boolean update = timetaskService.update(taskEntity);
        if (!update) {
            return ActionResult.fail(MsgCode.FA002.get());
        }
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    @DeleteMapping("/")
    @PermissionLimit(limit = false, accesstoken = true)
    public ActionResult removeTask(@RequestParam("id") String id,
            @RequestParam(value = "tenantId", required = false) String tenantId) {
        TimeTaskEntity entity = timetaskService.getInfo(id, tenantId);
        if (entity != null) {
            timetaskService.delete(entity);
            return ActionResult.success(MsgCode.SU003.get());
        }
        return ActionResult.fail(MsgCode.FA003.get());
    }
    
}
