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
package com.kingcmaioa.flowable.mapper;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONConfig;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.google.common.collect.ImmutableList;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.flowable.entity.TriggerRecordEntity;
import com.kingcmaioa.flowable.entity.TriggerTaskEntity;
import com.kingcmaioa.flowable.enums.TriggerRecordEnum;
import com.kingcmaioa.flowable.model.flowable.FlowableTaskModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.NodeModel;
import com.kingcmaioa.flowable.model.util.FlowNature;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/9/10 17:14
 */
@Mapper
public interface TriggerRecordMapper extends SuperMapper<TriggerRecordEntity> {
    
    default List<TriggerRecordEntity> getList(String triggerTaskId) {
        if (StringUtils.isBlank(triggerTaskId)) {
            return new ArrayList<>();
        }
        return getList(ImmutableList.of(triggerTaskId));
    }
    
    default List<TriggerRecordEntity> getList(List<String> triggerTaskIdList) {
        if (CollUtil.isEmpty(triggerTaskIdList)) {
            return new ArrayList<>();
        }
        QueryWrapper<TriggerRecordEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .in(TriggerRecordEntity::getTriggerId, triggerTaskIdList)
                .orderByAsc(TriggerRecordEntity::getSortCode);
        return this.selectList(queryWrapper);
    }
    
    default List<TriggerRecordEntity> getListByTaskId(String taskId) {
        if (StringUtils.isBlank(taskId)) {
            return new ArrayList<>();
        }
        QueryWrapper<TriggerRecordEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TriggerRecordEntity::getTaskId, taskId).orderByDesc(TriggerRecordEntity::getStartTime);
        return this.selectList(queryWrapper);
    }
    
    default void create(TriggerRecordEntity entity) {
        if (StringUtil.isEmpty(entity.getId())) {
            entity.setId(RandomUtil.uuId());
        }
        entity.setCreatorTime(new Date());
        this.insert(entity);
    }
    
    default void create(TriggerTaskEntity triggerTask, NodeModel nodeModel, FlowableTaskModel taskModel) {
        TriggerRecordEntity entity = new TriggerRecordEntity();
        entity.setId(RandomUtil.uuId());
        entity.setStatus(TriggerRecordEnum.PASSED.getCode());
        Date date = new Date();
        entity.setStartTime(date);
        entity.setEndTime(date);
        
        entity.setNodeCode(nodeModel.getNodeId());
        entity.setNodeName(nodeModel.getNodeName());
        entity.setNodeId(taskModel.getTaskId());
        
        entity.setTriggerId(triggerTask.getId());
        if (StringUtil.isNotEmpty(triggerTask.getTaskId())) {
            entity.setTaskId(triggerTask.getTaskId());
        }
        
        this.insert(entity);
    }
    
    default void createStart(String triggerId, Map<String, Object> decisionData) {
        TriggerRecordEntity entity = new TriggerRecordEntity();
        entity.setId(RandomUtil.uuId());
        entity.setStatus(TriggerRecordEnum.PASSED.getCode());
        Date date = new Date();
        entity.setStartTime(date);
        entity.setEndTime(date);
        entity.setTriggerId(triggerId);
        entity.setNodeCode(FlowNature.START_CODE);
        entity.setNodeName(FlowNature.START_NAME);
        entity.setSortCode(1L);
        entity.setResultData(
                JSONUtil.parse(decisionData, JSONConfig.create().setIgnoreNullValue(false)).toStringPretty());
        this.insert(entity);
    }
    
    default void createEnd(TriggerTaskEntity triggerTask, NodeModel nodeModel, Map<String, Object> decisionData,
            Long sortCode) {
        TriggerRecordEntity entity = new TriggerRecordEntity();
        entity.setId(RandomUtil.uuId());
        entity.setSortCode(sortCode);
        entity.setStatus(TriggerRecordEnum.PASSED.getCode());
        Date date = new Date();
        entity.setStartTime(date);
        entity.setEndTime(date);
        entity.setTriggerId(triggerTask.getId());
        if (StringUtil.isNotEmpty(triggerTask.getTaskId())) {
            entity.setTaskId(triggerTask.getTaskId());
        }
        entity.setNodeCode(FlowNature.END_CODE);
        entity.setNodeName(FlowNature.END_NAME);
        if (nodeModel != null) {
            entity.setNodeCode(nodeModel.getNodeId());
            entity.setNodeName(nodeModel.getNodeName());
        }
        entity.setResultData(
                JSONUtil.parse(decisionData, JSONConfig.create().setIgnoreNullValue(false)).toStringPretty());
        this.insert(entity);
    }
    
    default void delete(List<String> triggerTaskIds) {
        if (CollUtil.isNotEmpty(triggerTaskIds)) {
            QueryWrapper<TriggerRecordEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().in(TriggerRecordEntity::getTriggerId, triggerTaskIds);
            this.delete(queryWrapper);
        }
    }
}
