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
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.google.common.collect.ImmutableList;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.flowable.entity.DelegateEntity;
import com.kingcmaioa.flowable.entity.OperatorEntity;
import com.kingcmaioa.flowable.entity.RecordEntity;
import com.kingcmaioa.flowable.entity.TaskEntity;
import com.kingcmaioa.flowable.enums.RecordEnum;
import com.kingcmaioa.flowable.model.task.FlowMethod;
import com.kingcmaioa.flowable.model.task.FlowModel;
import com.kingcmaioa.flowable.model.task.TaskPagination;
import com.kingcmaioa.flowable.model.util.FlowNature;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/23 9:20
 */
@Mapper
public interface RecordMapper extends SuperMapper<RecordEntity> {
    
    // 根据经办主键获取转审/转办记录
    default RecordEntity getTransferRecord(String operatorId) {
        QueryWrapper<RecordEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(RecordEntity::getOperatorId, operatorId)
                .in(RecordEntity::getHandleType, RecordEnum.TRANSFER.getCode(),
                        RecordEnum.TRANSFER_PROCESSING.getCode())
                .orderByDesc(RecordEntity::getHandleTime);
        queryWrapper.lambda().select(RecordEntity::getId, RecordEntity::getHandleId);
        List<RecordEntity> list = this.selectPage(new Page<>(1, 1, false), queryWrapper).getRecords();
        if (CollUtil.isNotEmpty(list)) {
            return list.get(0);
        }
        return new RecordEntity();
    }
    
    default List<RecordEntity> getList(String taskId) {
        QueryWrapper<RecordEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(RecordEntity::getTaskId, taskId).orderByAsc(RecordEntity::getHandleTime);
        return this.selectList(wrapper);
    }
    
    default List<RecordEntity> getList(TaskPagination pagination, List<DelegateEntity> delegateList) {
        String userId =
                StringUtil.isNotEmpty(pagination.getUserId()) ? pagination.getUserId() : UserProvider.getLoginUserId();
        List<Integer> handleStatus = ImmutableList.of(RecordEnum.REJECT.getCode(), RecordEnum.AUDIT.getCode(),
                RecordEnum.BACK.getCode(), RecordEnum.ADD_SIGN.getCode(), RecordEnum.TRANSFER.getCode(),
                RecordEnum.TRANSFER_PROCESSING.getCode());
        MPJLambdaWrapper<RecordEntity> recordWrapper = JoinWrappers.lambda(RecordEntity.class)
                .leftJoin(TaskEntity.class, TaskEntity::getId, RecordEntity::getTaskId)
                .select(RecordEntity::getHandleId)
                .select(RecordEntity::getNodeCode)
                .select(RecordEntity::getTaskId)
                .selectMax(RecordEntity::getHandleTime)
                .in(RecordEntity::getHandleType, handleStatus)
                .isNotNull(RecordEntity::getOperatorId)
                .groupBy(RecordEntity::getTaskId, RecordEntity::getNodeCode, RecordEntity::getHandleId);
        
        recordWrapper.and(t -> {
            t.eq(RecordEntity::getHandleId, userId);
            for (DelegateEntity delegate : delegateList) {
                if (StringUtil.isNotEmpty(delegate.getFlowId())) {
                    String[] flowIds = delegate.getFlowId().split(",");
                    t.or(tw -> tw.in(TaskEntity::getTemplateId, flowIds)
                            .eq(RecordEntity::getHandleId, delegate.getUserId())
                            .eq(RecordEntity::getCreatorUserId, userId)
                            .between(RecordEntity::getHandleTime, delegate.getStartTime(), delegate.getEndTime()));
                } else {
                    t.or(t1 -> t1.eq(RecordEntity::getHandleId, delegate.getUserId())
                            .eq(RecordEntity::getCreatorUserId, userId)
                            .between(RecordEntity::getHandleTime, delegate.getStartTime(), delegate.getEndTime()));
                }
            }
        });
        List<RecordEntity> record = this.selectJoinList(RecordEntity.class, recordWrapper);
        if (record.isEmpty()) {
            return new ArrayList<>();
        }
        
        Set<String> taskId = record.stream().map(RecordEntity::getTaskId).collect(Collectors.toSet());
        Set<String> nodeCode = record.stream().map(RecordEntity::getNodeCode).collect(Collectors.toSet());
        Set<String> handleId = record.stream().map(RecordEntity::getHandleId).collect(Collectors.toSet());
        List<Date> handleTime = record.stream().map(RecordEntity::getHandleTime).collect(Collectors.toList());
        
        QueryWrapper<RecordEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().select(RecordEntity::getId, RecordEntity::getHandleTime);
        wrapper.lambda().in(RecordEntity::getHandleType, handleStatus);
        wrapper.lambda().isNotNull(RecordEntity::getOperatorId);
        wrapper.lambda().in(RecordEntity::getTaskId, taskId);
        wrapper.lambda().in(RecordEntity::getNodeCode, nodeCode);
        wrapper.lambda().in(RecordEntity::getHandleId, handleId);
        
        return this.selectList(wrapper)
                .stream()
                .filter(e -> handleTime.contains(e.getHandleTime()))
                .collect(Collectors.toList());
    }
    
    default void updateRecords(List<RecordEntity> recordList) {
        if (CollUtil.isNotEmpty(recordList)) {
            this.updateById(recordList);
        }
    }
    
    // 将经办相关的记录作废
    default void invalid(List<OperatorEntity> operatorList) {
        List<String> opIds = operatorList.stream().map(OperatorEntity::getId).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(opIds)) {
            QueryWrapper<RecordEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().in(RecordEntity::getOperatorId, opIds);
            List<RecordEntity> list = this.selectList(queryWrapper);
            for (RecordEntity recordEntity : list) {
                recordEntity.setStatus(FlowNature.INVALID);
            }
            this.updateById(list);
        }
    }
    
    // 作废加签记录
    default void invalidAddSignRecord(OperatorEntity operator) {
        if (null != operator && null != operator.getId()) {
            QueryWrapper<RecordEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda()
                    .eq(RecordEntity::getOperatorId, operator.getId())
                    .eq(RecordEntity::getHandleType, RecordEnum.ADD_SIGN.getCode());
            List<RecordEntity> list = this.selectList(queryWrapper);
            if (CollUtil.isNotEmpty(list)) {
                for (RecordEntity recordEntity : list) {
                    recordEntity.setStatus(FlowNature.INVALID);
                }
                this.updateById(list);
            }
        }
    }
    
    /**
     * 创建记录
     */
    default void createRecord(FlowMethod flowMethod) {
        FlowModel flowModel = flowMethod.getFlowModel();
        String userId = flowMethod.getUserId();
        OperatorEntity operator = flowMethod.getOperatorEntity();
        Integer type = flowMethod.getType();
        String handId = flowMethod.getHandId();
        
        // 已存在同意操作的记录（说明是后加签默认同意，无需再次保存）
        if (ObjectUtil.equals(RecordEnum.AUDIT.getCode(), type)) {
            QueryWrapper<RecordEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda()
                    .eq(RecordEntity::getOperatorId, operator.getId())
                    .eq(RecordEntity::getHandleType, type)
                    .ne(RecordEntity::getStatus, FlowNature.INVALID);
            if (this.selectCount(queryWrapper) > 0) {
                return;
            }
        }
        
        RecordEntity entity = new RecordEntity();
        entity.setId(RandomUtil.uuId());
        entity.setHandleId(handId);
        if (null != operator) {
            if (StringUtils.isBlank(handId)) {
                if (ObjectUtil.equals(operator.getHandleId(), FlowNature.SYSTEM_CODE)) {
                    entity.setHandleId(FlowNature.SYSTEM_CODE);
                } else {
                    entity.setHandleId(operator.getHandleId());
                }
            }
            if (StringUtils.isBlank(entity.getHandleId())) {
                String loginUserId = UserProvider.getLoginUserId();
                entity.setHandleId(loginUserId);
            }
            entity.setNodeId(operator.getNodeId());
            entity.setNodeCode(operator.getNodeCode());
            entity.setNodeName(operator.getNodeName());
            entity.setTaskId(operator.getTaskId());
            entity.setOperatorId(operator.getId());
            entity.setHandleType(operator.getHandleStatus());
            entity.setHandleTime(operator.getHandleTime() == null ? new Date() : operator.getHandleTime());
            entity.setCreatorTime(operator.getCreatorTime() == null ? new Date() : operator.getCreatorTime());
        }
        entity.setHandleOpinion(flowModel.getHandleOpinion());
        entity.setHandleUserId(userId);
        entity.setSignImg(flowModel.getSignImg());
        if (CollUtil.isNotEmpty(flowModel.getFileList())) {
            entity.setFileList(JsonUtil.getObjectToString(flowModel.getFileList()));
        }
        // 拓展字段
        List<Map<String, Object>> expandField = flowModel.getApprovalField();
        if (CollUtil.isNotEmpty(expandField)) {
            String str = JsonUtil.getObjectToString(expandField);
            entity.setExpandField(str);
        }
        entity.setHandleType(type);
        entity.setStatus(FlowNature.NORMAL);
        
        this.insert(entity);
    }
    
    default List<RecordEntity> getRecordList(String taskId, List<Integer> statusList) {
        QueryWrapper<RecordEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RecordEntity::getTaskId, taskId);
        if (CollUtil.isNotEmpty(statusList)) {
            queryWrapper.lambda().in(RecordEntity::getHandleType, statusList);
        }
        queryWrapper.lambda().orderByAsc(RecordEntity::getHandleTime);
        return this.selectList(queryWrapper);
    }
    
    default RecordEntity getInfo(String id) {
        if (StringUtils.isBlank(id)) {
            return null;
        }
        return this.selectById(id);
    }
    
    default void create(RecordEntity entity) {
        entity.setId(RandomUtil.uuId());
        this.insert(entity);
    }
    
    default void update(String id, RecordEntity entity) {
        entity.setId(id);
        this.updateById(entity);
    }
    
    default void updateStatusToInvalid(String taskId, List<String> nodeCodeList) {
        UpdateWrapper<RecordEntity> wrapper = new UpdateWrapper<>();
        wrapper.lambda().eq(RecordEntity::getTaskId, taskId);
        if (CollUtil.isNotEmpty(nodeCodeList)) {
            wrapper.lambda().in(RecordEntity::getNodeCode, nodeCodeList);
        }
        wrapper.lambda().set(RecordEntity::getStatus, FlowNature.INVALID);
        this.update(wrapper);
    }
}
