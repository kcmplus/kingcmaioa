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
package com.kingcmaioa.flowable.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.TriggerTaskEntity;
import com.kingcmaioa.flowable.model.trigger.TriggerInfoListModel;
import com.kingcmaioa.flowable.model.trigger.TriggerInfoModel;
import com.kingcmaioa.flowable.model.trigger.TriggerPagination;
import com.kingcmaioa.flowable.model.trigger.TriggerTaskModel;

import java.util.List;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/9/10 17:12
 */
public interface TriggerTaskService extends SuperService<TriggerTaskEntity> {
    
    /**
     * 获取任务下的触发记录
     *
     * @param taskId 任务主键
     * @param nodeId 节点主键
     */
    List<TriggerInfoListModel> getListByTaskId(String taskId, String nodeId);
    
    /**
     * 判断是否有任务流程
     *
     * @param taskId   任务主键
     * @param nodeCode 节点编码
     */
    boolean existTriggerTask(String taskId, String nodeCode);
    
    /**
     * 列表
     *
     * @param pagination 分页参数
     */
    List<TriggerTaskModel> getList(TriggerPagination pagination);
    
    /**
     * 详情
     *
     * @param id 主键
     */
    TriggerInfoModel getInfo(String id) throws WorkFlowException;
    
    /**
     * 重试
     *
     * @param id 主键
     */
    void retry(String id) throws WorkFlowException;
    
    /**
     * 保存
     *
     * @param entity 实体
     */
    void saveTriggerTask(TriggerTaskEntity entity);
    
    /**
     * 更新
     *
     * @param entity 实体
     */
    void updateTriggerTask(TriggerTaskEntity entity);
    
    /**
     * 批量删除
     *
     * @param ids 任务流程实例主键
     */
    void batchDelete(List<String> ids);
    
    /**
     * 判断流程版本下是否存在任务流程
     *
     * @param flowIds 流程版本主键集合
     */
    boolean checkByFlowIds(List<String> flowIds);
}
