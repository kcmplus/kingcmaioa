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

import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.flowable.entity.CandidatesEntity;
import com.kingcmaioa.flowable.entity.OperatorEntity;
import com.kingcmaioa.flowable.entity.TemplateNodeEntity;
import com.kingcmaioa.flowable.mapper.CandidatesMapper;
import com.kingcmaioa.flowable.model.task.FlowModel;
import com.kingcmaioa.flowable.service.CandidatesService;
import com.kingcmaioa.flowable.util.FlowUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/18 16:03
 */
@Service
@RequiredArgsConstructor
public class CandidatesServiceImpl extends SuperServiceImpl<CandidatesMapper, CandidatesEntity>
        implements CandidatesService {
    
    private final FlowUtil flowUtil;
    
    @Override
    public List<CandidatesEntity> getList(String taskId, String nodeCode) {
        return this.baseMapper.getList(taskId, nodeCode);
    }
    
    @Override
    public void create(FlowModel fo, String taskId, List<TemplateNodeEntity> nodeEntityList, OperatorEntity operator) {
        flowUtil.create(fo, taskId, nodeEntityList, operator);
    }
    
    @Override
    public void deleteByCodes(String taskId, List<String> nodeIds) {
        this.baseMapper.deleteByCodes(taskId, nodeIds);
    }
    
    @Override
    public void delete(String taskId, List<String> nodeIds, List<String> userId) {
        this.baseMapper.delete(taskId, nodeIds, userId);
    }
    
    @Override
    public List<String> getBranch(String taskId, String nodeCode) {
        return this.baseMapper.getBranch(taskId, nodeCode);
    }
    
    @Override
    public void createBranch(List<String> branchList, OperatorEntity operator) {
        this.baseMapper.createBranch(branchList, operator);
    }
    
    @Override
    public void deleteBranch(String taskId, String nodeCode) {
        this.baseMapper.deleteBranch(taskId, nodeCode);
    }
}
