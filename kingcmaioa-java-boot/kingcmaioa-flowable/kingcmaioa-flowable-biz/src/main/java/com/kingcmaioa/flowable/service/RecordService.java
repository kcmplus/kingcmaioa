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
import com.kingcmaioa.flowable.entity.RecordEntity;
import com.kingcmaioa.flowable.model.operator.OperatorVo;
import com.kingcmaioa.flowable.model.record.RecordVo;
import com.kingcmaioa.flowable.model.task.TaskPagination;

import java.util.List;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/23 9:21
 */
public interface RecordService extends SuperService<RecordEntity> {
    
    /**
     * 列表
     *
     * @param taskId 任务主键
     */
    List<RecordEntity> getList(String taskId);
    
    /**
     * 分页列表
     *
     * @param pagination 分页
     */
    List<OperatorVo> getList(TaskPagination pagination);
    
    /**
     * 记录列表
     *
     * @param taskId 任务主键
     * @param nodeId 节点id
     */
    List<RecordVo> getList(String taskId, String nodeId);
    
    /**
     * 消息汇总列表
     *
     * @param taskId     任务主键
     * @param statusList 状态
     */
    List<RecordEntity> getRecordList(String taskId, List<Integer> statusList);
    
    /**
     * 详情
     *
     * @param id 记录主键
     */
    RecordEntity getInfo(String id);
    
    /**
     * 保存
     *
     * @param entity 记录实体
     */
    void create(RecordEntity entity);
    
    /**
     * 修改
     *
     * @param id     主键
     * @param entity 实体
     */
    void update(String id, RecordEntity entity);
    
    /**
     * 变更状态为作废
     *
     * @param taskId       任务主键
     * @param nodeCodeList 节点编码
     */
    void updateStatusToInvalid(String taskId, List<String> nodeCodeList);
    
}
