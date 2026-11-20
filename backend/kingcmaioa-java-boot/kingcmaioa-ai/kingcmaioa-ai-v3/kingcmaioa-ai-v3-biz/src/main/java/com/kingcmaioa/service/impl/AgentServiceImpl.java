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
package com.kingcmaioa.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.AgentEntity;
import com.kingcmaioa.entity.AgentVersionEntity;
import com.kingcmaioa.entity.DefaultModelEntity;
import com.kingcmaioa.entity.ServeEntity;
import com.kingcmaioa.enums.ModelNodeEnum;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.mapper.AgentMapper;
import com.kingcmaioa.mapper.AgentVersionMapper;
import com.kingcmaioa.mapper.DefaultModelMapper;
import com.kingcmaioa.mapper.ServeMapper;
import com.kingcmaioa.service.AgentService;
import com.kingcmaioa.util.RandomUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * 智能体
 */
@Service
@RequiredArgsConstructor
public class AgentServiceImpl extends SuperServiceImpl<AgentMapper, AgentEntity> implements AgentService {
    
    private final ServeMapper serveMapper;
    
    private final AgentVersionMapper agentVersionMapper;
    
    private final DefaultModelMapper defaultModelMapper;
    
    @Override
    public List<AgentEntity> getList(Page page) {
        return this.baseMapper.getList(page);
    }
    
    @Override
    public List<AgentEntity> getList(List<String> idList) {
        return this.baseMapper.getList(idList);
    }
    
    @Override
    public List<AgentEntity> getRelationList(String id) {
        List<AgentVersionEntity> agentVersionList = agentVersionMapper.getKnowledgeIdList(id);
        List<String> idList = agentVersionList.stream()
                .map(AgentVersionEntity::getAgentId)
                .collect(Collectors.toList());
        return getList(idList);
    }
    
    @Override
    public List<AgentEntity> selector() {
        return this.baseMapper.selector();
    }
    
    @Override
    public void create(AgentEntity entity) {
        this.baseMapper.create(entity);
        DefaultModelEntity model = defaultModelMapper.getInfo(ModelNodeEnum.LLM.getCode());
        
        AgentVersionEntity version = new AgentVersionEntity();
        version.setAgentId(entity.getId());
        version.setId(RandomUtil.uuId());
        agentVersionMapper.create(version, model);
    }
    
    @Override
    public AgentEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public void copy(String id) {
        AgentEntity entity = getInfo(id);
        if (entity != null) {
            entity.setId(RandomUtil.uuId());
            String copyNum = UUID.randomUUID().toString().substring(0, 5);
            entity.setFullName(entity.getFullName() + ".副本" + copyNum);
            this.baseMapper.create(entity);
            AgentVersionEntity info = agentVersionMapper.getInfo(entity.getVersionId());
            AgentVersionEntity version = info != null ? info : new AgentVersionEntity();
            version.setAgentId(entity.getId());
            version.setId(RandomUtil.uuId());
            agentVersionMapper.create(version, null);
        }
    }
    
    @Override
    public void update(String id, AgentEntity entity) {
        this.baseMapper.update(id, entity);
    }
    
    @Override
    public void delete(String id) {
        QueryWrapper<ServeEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().select(ServeEntity::getId);
        wrapper.lambda().eq(ServeEntity::getAgentId, id);
        List<ServeEntity> list = serveMapper.selectList(wrapper);
        if (!list.isEmpty()) {
            throw new DataException("已被智能服务关联，不能删除");
        }
        
        AgentEntity entity = this.baseMapper.getInfo(id);
        if (entity != null) {
            this.baseMapper.deleteById(entity);
        }
        agentVersionMapper.delete(id);
    }
    
}
