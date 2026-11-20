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
package com.kingcmaioa.util;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.model.TaskCrForm;
import com.kingcmaioa.model.TaskInfoVO;
import com.kingcmaioa.model.TaskPage;
import com.kingcmaioa.model.TaskUpForm;
import com.kingcmaioa.properties.RegisterAddressProperty;
import com.kingcmaioa.util.context.SpringContext;
import lombok.extern.slf4j.Slf4j;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
public class RestScheduleTaskUtil {
    
    private static final String KEY_ID = "id";
    
    private static final String KEY_TENANT = "tenantId";
    
    private static final Map<String, List<String>> DEFAULT_HEADERS = new HashMap<>();
    
    private static final RegisterAddressProperty registerAddressConfig = SpringContext.getBean(
            RegisterAddressProperty.class);
    
    static {
        DEFAULT_HEADERS.put("XXL-JOB-ACCESS-TOKEN", Collections.singletonList(registerAddressConfig.getAccessToken()));
    }
    
    private RestScheduleTaskUtil() {
    
    }
    
    /**
     * 获取执行器列表
     *
     * @return
     */
    public static JSONObject getHandlerList() {
        try (HttpResponse response = HttpRequest.get(registerAddressConfig.getHandleQueryAddress())
                .header(DEFAULT_HEADERS)
                .execute()) {
            return JSON.parseObject(response.body());
        }
    }
    
    /**
     * 通过任务id获取日志列表
     *
     * @param id       任务id
     * @param taskPage 分页参数
     * @return
     */
    public static JSONObject getLogList(String id, TaskPage taskPage) {
        Map<String, Object> params = new HashMap<>();
        params.put(KEY_ID, id);
        params.put("runResult", taskPage.getRunResult());
        params.put("startTime", taskPage.getStartTime());
        params.put("endTime", taskPage.getEndTime());
        params.put("currentPage", taskPage.getCurrentPage());
        params.put("pageSize", taskPage.getPageSize());
        try (HttpResponse response = HttpRequest.get(registerAddressConfig.getLogQueryAddress())
                .header(DEFAULT_HEADERS)
                .form(params)
                .execute()) {
            return JSON.parseObject(response.body());
        }
    }
    
    /**
     * 获取分页数据
     *
     * @param pagination 分页参数
     * @return
     */
    public static JSONObject getList(Pagination pagination) {
        Map<String, Object> params = new HashMap<>();
        params.put("currentPage", pagination.getCurrentPage());
        params.put("pageSize", pagination.getPageSize());
        params.put("keyWord", pagination.getKeyword());
        params.put(KEY_TENANT, TenantHolder.getDatasourceId());
        try (HttpResponse response = HttpRequest.get(registerAddressConfig.getTaskListAddress())
                .header(DEFAULT_HEADERS)
                .form(params)
                .execute()) {
            return JSON.parseObject(response.body());
        }
    }
    
    /**
     * 通过任务id获取任务详情
     *
     * @param id 任务id
     * @return
     */
    public static TaskInfoVO getInfo(String id) {
        Map<String, Object> params = new HashMap<>();
        params.put(KEY_ID, id);
        params.put(KEY_TENANT, TenantHolder.getDatasourceId());
        try (HttpResponse response = HttpRequest.get(registerAddressConfig.getTaskInfoAddress())
                .header(DEFAULT_HEADERS)
                .form(params)
                .execute()) {
            return JSON.parseObject(response.body(), TaskInfoVO.class);
        }
    }
    
    /**
     * 保存任务调度
     *
     * @param taskCrForm
     * @return
     */
    public static JSONObject create(TaskCrForm taskCrForm) {
        try (HttpResponse response = HttpRequest.post(registerAddressConfig.getTaskSaveAddress())
                .header(DEFAULT_HEADERS)
                .body(JsonUtil.getObjectToString(taskCrForm))
                .execute()) {
            return JSON.parseObject(response.body());
        }
    }
    
    /**
     * 修改任务调度
     *
     * @param taskUpForm
     * @return
     */
    public static JSONObject update(TaskUpForm taskUpForm) {
        try (HttpResponse response = HttpRequest.put(registerAddressConfig.getTaskUpdateAddress())
                .header(DEFAULT_HEADERS)
                .body(JsonUtil.getObjectToString(taskUpForm))
                .execute()) {
            return JSON.parseObject(response.body());
        }
    }
    
    /**
     * 删除任务调度
     *
     * @param id
     * @return
     */
    public static JSONObject delete(String id) {
        Map<String, Object> params = new HashMap<>();
        params.put(KEY_ID, id);
        params.put(KEY_TENANT, TenantHolder.getDatasourceId());
        try (HttpResponse response = HttpRequest.delete(registerAddressConfig.getTaskRemoveAddress())
                .header(DEFAULT_HEADERS)
                .form(params)
                .execute()) {
            return JSON.parseObject(response.body());
        }
    }
}
