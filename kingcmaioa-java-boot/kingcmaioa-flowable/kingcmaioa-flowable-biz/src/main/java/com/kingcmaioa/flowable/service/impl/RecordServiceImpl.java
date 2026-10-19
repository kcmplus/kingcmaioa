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
package com.kingcmaioa.flowable.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.flowable.entity.RecordEntity;
import com.kingcmaioa.flowable.mapper.RecordMapper;
import com.kingcmaioa.flowable.model.operator.OperatorVo;
import com.kingcmaioa.flowable.model.record.RecordVo;
import com.kingcmaioa.flowable.model.task.TaskPagination;
import com.kingcmaioa.flowable.service.RecordService;
import com.kingcmaioa.flowable.util.FlowUtil;
import com.kingcmaioa.flowable.util.RecordUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/23 9:22
 */
@Service
@RequiredArgsConstructor
public class RecordServiceImpl extends SuperServiceImpl<RecordMapper, RecordEntity> implements RecordService {
    
    private final RecordUtil recordUtil;
    
    private final FlowUtil flowUtil;
    
    @Override
    public List<RecordEntity> getList(String taskId) {
        return this.baseMapper.getList(taskId);
    }
    
    @Override
    public List<OperatorVo> getList(TaskPagination pagination) {
        return flowUtil.getRecordList(pagination);
    }
    
    @Override
    public List<RecordVo> getList(String taskId, String nodeId) {
        QueryWrapper<RecordEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(RecordEntity::getTaskId, taskId)
                .like(RecordEntity::getNodeId, nodeId)
                .orderByDesc(RecordEntity::getHandleTime)
                .orderByDesc(RecordEntity::getId);
        List<RecordEntity> list = this.list(queryWrapper);
        return recordUtil.getRecordList(list);
    }
    
    @Override
    public List<RecordEntity> getRecordList(String taskId, List<Integer> statusList) {
        return this.baseMapper.getRecordList(taskId, statusList);
    }
    
    @Override
    public RecordEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public void create(RecordEntity entity) {
        this.baseMapper.create(entity);
    }
    
    @Override
    public void update(String id, RecordEntity entity) {
        this.baseMapper.update(id, entity);
    }
    
    @Override
    public void updateStatusToInvalid(String taskId, List<String> nodeCodeList) {
        this.baseMapper.updateStatusToInvalid(taskId, nodeCodeList);
    }
    
}
