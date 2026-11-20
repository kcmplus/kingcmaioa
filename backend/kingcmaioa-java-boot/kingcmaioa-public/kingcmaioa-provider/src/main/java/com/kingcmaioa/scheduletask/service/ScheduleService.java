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
package com.kingcmaioa.scheduletask.service;

import com.alibaba.fastjson2.JSONObject;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.model.ContentNewModel;
import com.kingcmaioa.model.TaskCrForm;
import com.kingcmaioa.model.TaskInfoVO;
import com.kingcmaioa.model.TaskPage;
import com.kingcmaioa.model.TaskUpForm;

/**
 * 任务调度服务
 */
public interface ScheduleService {
    
    /**
     * 列表
     *
     * @param pagination 条件
     */
    JSONObject getList(Pagination pagination);
    
    /**
     * 信息
     *
     * @param id ID
     */
    TaskInfoVO getInfo(String id);
    
    /**
     * 创建
     *
     * @param taskCrForm 任务
     */
    JSONObject create(TaskCrForm taskCrForm);
    
    /**
     * 创建
     *
     * @param id         ID
     * @param taskUpForm 任务
     */
    JSONObject update(String id, TaskUpForm taskUpForm);
    
    /**
     * 删除
     *
     * @param id ID
     */
    JSONObject delete(String id);
    
    /**
     * 数据接口触发
     */
    ActionResult<Object> triggerTaskCallback(ContentNewModel task);
    
    /**
     * 获取本地任务列表
     *
     */
    JSONObject getHandlerList();
    
    /**
     * 获取任务日志列表
     *
     */
    JSONObject getLogList(String taskId, TaskPage pagination);
    
    /**
     * 禁用任务
     *
     */
    void disableTask(String taskId, String userId, String tenantId);
}
