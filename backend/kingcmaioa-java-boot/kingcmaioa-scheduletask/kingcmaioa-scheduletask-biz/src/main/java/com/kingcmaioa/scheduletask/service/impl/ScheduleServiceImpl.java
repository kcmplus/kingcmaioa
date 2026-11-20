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
package com.kingcmaioa.scheduletask.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.service.DataSetService;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.emnus.TemplateEnum;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.ContentNewModel;
import com.kingcmaioa.model.TaskCrForm;
import com.kingcmaioa.model.TaskInfoVO;
import com.kingcmaioa.model.TaskPage;
import com.kingcmaioa.model.TaskUpForm;
import com.kingcmaioa.model.visualjson.TemplateJsonModel;
import com.kingcmaioa.scheduletask.service.ScheduleService;
import com.kingcmaioa.util.AuthUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RestScheduleTaskUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TenantHolder;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 任务调度服务
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ScheduleServiceImpl implements ScheduleService {
    
    private final DataSetService dataSetApi;
    
    private final ConfigValueUtil configValueUtil;
    
    @Override
    public JSONObject getList(Pagination pagination) {
        return RestScheduleTaskUtil.getList(pagination);
    }
    
    @Override
    public TaskInfoVO getInfo(String id) {
        return RestScheduleTaskUtil.getInfo(id);
    }
    
    @Override
    public JSONObject create(TaskCrForm taskCrForm) {
        taskCrForm.setUserId(UserProvider.getLoginUserId());
        taskCrForm.setTenantId(TenantHolder.getDatasourceId());
        return RestScheduleTaskUtil.create(taskCrForm);
    }
    
    @Override
    public JSONObject update(String id, TaskUpForm taskUpForm) {
        taskUpForm.setUserId(UserProvider.getLoginUserId());
        taskUpForm.setTenantId(TenantHolder.getDatasourceId());
        return RestScheduleTaskUtil.update(taskUpForm);
    }
    
    @Override
    public JSONObject delete(String id) {
        return RestScheduleTaskUtil.delete(id);
    }
    
    @Override
    public ActionResult<Object> triggerTaskCallback(ContentNewModel task) {
        String taskId = task.getId();
        String tenantId = StringUtil.isNotEmpty(task.getTenantId()) ? task.getTenantId() : "";
        String userId = StringUtil.isNotEmpty(task.getUserId()) ? task.getUserId() : "";
        try {
            log.info("Trigger Task: {}", task.getId());
            if ((configValueUtil.isMultiTenancy() && StringUtil.isEmpty(tenantId)) || StringUtil.isEmpty(userId)) {
                throw new IllegalArgumentException(MsgCode.LOG116.get());
            }
            String token = AuthUtil.loginTempUser(userId, tenantId, true);
            UserInfo userInfo = UserProvider.getUser(token);
            UserProvider.setLocalLoginUser(userInfo);
        } catch (Exception e) {
            // 租户无效 禁用任务
            log.error("调度任务执行失败：{}, {}, {}", e.getMessage(), userId, tenantId);
            disableTask(taskId, userId, tenantId);
            throw new DataException(e.getMessage());
        }
        
        try {
            // 得到数据接口信息
            Map<String, Object> map = null;
            if (task.getParameter() != null && !task.getParameter().isEmpty()) {
                map = new HashMap<>(16);
                List<TemplateJsonModel> parameter = JsonUtil.getJsonToList(task.getParameter(),
                        TemplateJsonModel.class);
                for (TemplateJsonModel parameterModel : parameter) {
                    String value = Objects.equals(parameterModel.getSourceType(), TemplateEnum.EMPTY.getCode()) ? ""
                            : parameterModel.getRelationField();
                    map.put(parameterModel.getField(), value);
                }
            }
            return dataSetApi.callData(task.getInterfaceId(), map);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return ActionResult.fail(e.getMessage());
        }
    }
    
    @Override
    public JSONObject getHandlerList() {
        return RestScheduleTaskUtil.getHandlerList();
    }
    
    @Override
    public JSONObject getLogList(String taskId, TaskPage pagination) {
        return RestScheduleTaskUtil.getLogList(taskId, pagination);
    }
    
    @Override
    public void disableTask(String taskId, String userId, String tenantId) {
        TaskInfoVO vo = RestScheduleTaskUtil.getInfo(taskId);
        vo.setEnabledMark(0);
        TaskUpForm taskUpForm = JsonUtil.getJsonToBean(vo, TaskUpForm.class);
        taskUpForm.setUserId(userId);
        taskUpForm.setTenantId(tenantId);
        RestScheduleTaskUtil.update(taskUpForm);
    }
}
