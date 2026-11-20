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

import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.AgentEntity;
import com.kingcmaioa.entity.AgentVersionEntity;
import com.kingcmaioa.entity.DefaultModelEntity;
import com.kingcmaioa.mapper.AgentMapper;
import com.kingcmaioa.mapper.AgentVersionMapper;
import com.kingcmaioa.mapper.ChatMapper;
import com.kingcmaioa.model.agent.AgentVersionInfoVO;
import com.kingcmaioa.service.AgentVersionService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * 智能体
 */
@Service
@RequiredArgsConstructor
public class AgentVersionServiceImpl extends SuperServiceImpl<AgentVersionMapper, AgentVersionEntity>
        implements AgentVersionService {
    
    private final AgentMapper agentMapper;
    
    private final ChatMapper chatMapper;
    
    @Override
    public List<AgentVersionEntity> getList(String agentId) {
        return this.baseMapper.getList(agentId);
    }
    
    @Override
    public List<AgentVersionEntity> getList(List<String> id) {
        return this.baseMapper.getList(id);
    }
    
    @Override
    public void create(AgentVersionEntity entity, DefaultModelEntity model) {
        this.baseMapper.create(entity, model);
    }
    
    @Override
    public AgentVersionEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public void update(String id, AgentVersionEntity entity) {
        this.baseMapper.update(id, entity);
    }
    
    @Override
    public void delete(AgentVersionEntity entity) {
        if (entity != null) {
            this.baseMapper.deleteById(entity);
        }
    }
    
    @Override
    public void copy(AgentVersionEntity entity) {
        this.create(entity, null);
    }
    
    @Override
    public AgentVersionInfoVO getVersionInfo(String versionId) {
        AgentVersionEntity versionEntity = this.getInfo(versionId);
        AgentVersionInfoVO vo = JsonUtil.getJsonToBean(versionEntity, AgentVersionInfoVO.class);
        vo.setVersionId(versionId);
        vo.setId(versionEntity.getAgentId());
        return vo;
    }
    
    @Override
    public void save(AgentVersionInfoVO from) {
        String id = from.getId();
        String versionId = from.getVersionId();
        AgentVersionEntity version = JsonUtil.getJsonToBean(from, AgentVersionEntity.class);
        AgentEntity entity = agentMapper.getInfo(id);
        if (Objects.equals(from.getType(), 1) && StringUtil.isNotEmpty(id)) {
            //改版本
            AgentVersionEntity info = getList(id).stream()
                    .filter(t -> Objects.equals(t.getState(), 1))
                    .findFirst()
                    .orElse(null);
            int state = version.getState();
            if (info != null) {
                // 变更归档状态，排序码
                info.setState(2);
                this.update(info.getId(), info);
            }
            version.setState(1);
            entity.setState(1);
            entity.setVersionId(versionId);
            // 归档状态的仅启用
            if (Objects.equals(2, state)) {
                agentMapper.update(entity.getId(), entity);
                this.update(versionId, version);
                return;
            }
        }
        agentMapper.update(entity.getId(), entity);
        this.update(versionId, version);
    }
    
}
