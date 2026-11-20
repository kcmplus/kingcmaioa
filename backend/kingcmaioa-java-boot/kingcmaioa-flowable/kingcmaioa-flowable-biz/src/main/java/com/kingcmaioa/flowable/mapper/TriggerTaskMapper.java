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
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.flowable.entity.TemplateEntity;
import com.kingcmaioa.flowable.entity.TemplateJsonEntity;
import com.kingcmaioa.flowable.entity.TriggerTaskEntity;
import com.kingcmaioa.flowable.model.trigger.TriggerPagination;
import com.kingcmaioa.flowable.model.trigger.TriggerTaskModel;
import com.kingcmaioa.util.StringUtil;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.Date;
import java.util.List;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/9/10 17:11
 */
@Mapper
public interface TriggerTaskMapper extends SuperMapper<TriggerTaskEntity> {
    
    default void saveTriggerTask(TriggerTaskEntity entity) {
        this.insert(entity);
    }
    
    default void updateTriggerTask(TriggerTaskEntity entity) {
        this.updateById(entity);
    }
    
    default List<TriggerTaskModel> getList(TriggerPagination pagination) {
        MPJLambdaWrapper<TriggerTaskEntity> wrapper = JoinWrappers.lambda(TriggerTaskEntity.class)
                .select(TriggerTaskEntity::getId, TriggerTaskEntity::getFullName, TriggerTaskEntity::getParentId,
                        TriggerTaskEntity::getParentTime, TriggerTaskEntity::getStatus, TriggerTaskEntity::getStartTime)
                .selectAs(TemplateEntity::getStatus, TriggerTaskModel::getTemplateStatus)
                .selectAs(TemplateEntity::getSystemId, TriggerTaskModel::getSystemName)
                .leftJoin(TemplateJsonEntity.class, TemplateJsonEntity::getId, TriggerTaskEntity::getFlowId)
                .leftJoin(TemplateEntity.class, TemplateEntity::getId, TemplateJsonEntity::getTemplateId);
        
        if (ObjectUtil.isNotEmpty(pagination.getType())) {
            wrapper.eq(TemplateEntity::getType, pagination.getType());
        }
        
        String keyword = pagination.getKeyword();
        if (StringUtil.isNotEmpty(keyword)) {
            wrapper.and(
                    e -> e.like(TriggerTaskEntity::getFullName, keyword).or().like(TriggerTaskEntity::getId, keyword));
        }
        if (ObjectUtil.isNotEmpty(pagination.getStartTime()) && ObjectUtil.isNotEmpty(pagination.getEndTime())) {
            wrapper.between(TriggerTaskEntity::getStartTime, new Date(pagination.getStartTime()),
                    new Date(pagination.getEndTime()));
        }
        String systemId = pagination.getSystemId();
        if (ObjectUtil.isNotEmpty(systemId)) {
            wrapper.eq(TemplateEntity::getSystemId, systemId);
        }
        wrapper.orderByDesc(TriggerTaskEntity::getCreatorTime);
        
        Page<TriggerTaskModel> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        Page<TriggerTaskModel> iPage = this.selectJoinPage(page, TriggerTaskModel.class, wrapper);
        return pagination.setData(iPage.getRecords(), page.getTotal());
    }
    
    default List<TriggerTaskEntity> getList(String taskId, List<String> nodeCode) {
        QueryWrapper<TriggerTaskEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .select(TriggerTaskEntity::getId, TriggerTaskEntity::getTaskId, TriggerTaskEntity::getStartTime,
                        TriggerTaskEntity::getNodeCode);
        if (StringUtils.isNotBlank(taskId)) {
            queryWrapper.lambda().eq(TriggerTaskEntity::getTaskId, taskId);
        }
        if (ObjectUtil.isNotEmpty(nodeCode)) {
            queryWrapper.lambda().in(TriggerTaskEntity::getNodeCode, nodeCode);
        }
        queryWrapper.lambda().orderByDesc(TriggerTaskEntity::getStartTime);
        return this.selectList(queryWrapper);
    }
    
    default List<TriggerTaskEntity> getListByTaskId(String taskId, String nodeId) {
        QueryWrapper<TriggerTaskEntity> queryWrapper = new QueryWrapper<>();
        if (StringUtils.isNotBlank(taskId)) {
            queryWrapper.lambda().eq(TriggerTaskEntity::getTaskId, taskId);
        }
        if (StringUtils.isNotBlank(nodeId)) {
            queryWrapper.lambda().eq(TriggerTaskEntity::getNodeId, nodeId);
        }
        queryWrapper.lambda().orderByDesc(TriggerTaskEntity::getStartTime);
        return this.selectList(queryWrapper);
    }
    
    default boolean existTriggerTask(String taskId, String nodeId) {
        if (StringUtils.isBlank(taskId) || StringUtils.isBlank(nodeId)) {
            return false;
        }
        QueryWrapper<TriggerTaskEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TriggerTaskEntity::getTaskId, taskId).eq(TriggerTaskEntity::getNodeId, nodeId);
        return this.selectCount(queryWrapper) > 0;
    }
    
    default boolean checkByFlowIds(List<String> flowIds) {
        if (CollUtil.isNotEmpty(flowIds)) {
            QueryWrapper<TriggerTaskEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().in(TriggerTaskEntity::getFlowId, flowIds);
            return this.selectCount(queryWrapper) > 0;
        }
        return false;
    }
    
}
