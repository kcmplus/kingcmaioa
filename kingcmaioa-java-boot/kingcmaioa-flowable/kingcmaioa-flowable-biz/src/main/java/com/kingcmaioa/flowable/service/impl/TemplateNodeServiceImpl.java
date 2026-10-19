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
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.TemplateJsonEntity;
import com.kingcmaioa.flowable.entity.TemplateNodeEntity;
import com.kingcmaioa.flowable.mapper.TemplateJsonMapper;
import com.kingcmaioa.flowable.mapper.TemplateNodeMapper;
import com.kingcmaioa.flowable.service.TemplateNodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TemplateNodeServiceImpl extends SuperServiceImpl<TemplateNodeMapper, TemplateNodeEntity>
        implements TemplateNodeService {
    
    private final TemplateJsonMapper templateJsonMapper;
    
    @Override
    public List<TemplateNodeEntity> getList(String flowId) {
        return this.baseMapper.getList(flowId);
    }
    
    @Override
    public List<TemplateNodeEntity> getList(List<String> flowIds, String nodeType) {
        return this.baseMapper.getList(flowIds, nodeType);
    }
    
    @Override
    public List<TemplateNodeEntity> getListLikeUserId(String userId) {
        return this.baseMapper.getListLikeUserId(userId);
    }
    
    @Override
    public TemplateNodeEntity getInfo(String id) throws WorkFlowException {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public void create(TemplateNodeEntity entity) {
        this.baseMapper.create(entity);
    }
    
    @Override
    public boolean update(String id, TemplateNodeEntity entity) {
        return this.baseMapper.update(id, entity);
    }
    
    @Override
    public void delete(TemplateNodeEntity entity) {
        this.baseMapper.delete(entity);
    }
    
    @Override
    public void delete(List<String> idList) {
        this.baseMapper.delete(idList);
    }
    
    @Override
    public void deleteList(List<String> idList) {
        this.baseMapper.deleteList(idList);
    }
    
    @Override
    public List<TemplateNodeEntity> getListStart() {
        List<TemplateJsonEntity> listOfEnable = templateJsonMapper.getListOfEnable();
        return this.baseMapper.getListStart(listOfEnable);
    }
}
