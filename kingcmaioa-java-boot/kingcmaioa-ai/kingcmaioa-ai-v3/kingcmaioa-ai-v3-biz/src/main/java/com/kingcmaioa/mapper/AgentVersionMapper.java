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
package com.kingcmaioa.mapper;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.AgentVersionEntity;
import com.kingcmaioa.entity.DefaultModelEntity;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 智能体
 *
 */
@Mapper
public interface AgentVersionMapper extends SuperMapper<AgentVersionEntity> {
    
    default List<AgentVersionEntity> getList(String agentId) {
        QueryWrapper<AgentVersionEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AgentVersionEntity::getAgentId, agentId);
        List<AgentVersionEntity> list = this.selectList(queryWrapper);
        
        List<AgentVersionEntity> resList = new ArrayList<>();
        if (CollUtil.isNotEmpty(list)) {
            // 启用中
            List<AgentVersionEntity> enableList = list.stream()
                    .filter(e -> ObjectUtil.equals(e.getState(), 1))
                    .sorted(Comparator.comparing(AgentVersionEntity::getCreatorTime).reversed())
                    .collect(Collectors.toList());
            // 已归档
            List<AgentVersionEntity> historicList = list.stream()
                    .filter(e -> ObjectUtil.equals(e.getState(), 2))
                    .sorted(Comparator.comparing(AgentVersionEntity::getCreatorTime).reversed())
                    .collect(Collectors.toList());
            // 设计中
            List<AgentVersionEntity> designList = list.stream()
                    .filter(e -> ObjectUtil.equals(e.getState(), 0))
                    .sorted(Comparator.comparing(AgentVersionEntity::getCreatorTime).reversed())
                    .collect(Collectors.toList());
            
            resList.addAll(enableList);
            resList.addAll(historicList);
            resList.addAll(designList);
        }
        return resList;
    }
    
    default List<AgentVersionEntity> getList(List<String> idList) {
        if (CollUtil.isEmpty(idList)) {
            return new ArrayList<>();
        }
        QueryWrapper<AgentVersionEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(AgentVersionEntity::getId, idList);
        return this.selectList(queryWrapper);
    }
    
    default List<AgentVersionEntity> getModelIdList(List<String> modelIdList) {
        if (modelIdList.isEmpty()) {
            return new ArrayList<>();
        }
        QueryWrapper<AgentVersionEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().select(AgentVersionEntity::getId);
        queryWrapper.lambda().in(AgentVersionEntity::getModelId, modelIdList);
        return this.selectList(queryWrapper);
    }
    
    default List<AgentVersionEntity> getKnowledgeIdList(String knowledgeId) {
        QueryWrapper<AgentVersionEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().select(AgentVersionEntity::getId);
        queryWrapper.lambda().select(AgentVersionEntity::getAgentId);
        queryWrapper.lambda().like(AgentVersionEntity::getKnowledgeJson, knowledgeId);
        return this.selectList(queryWrapper);
    }
    
    default List<AgentVersionEntity> getMcpIdList(String mcpId) {
        QueryWrapper<AgentVersionEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().select(AgentVersionEntity::getId);
        queryWrapper.lambda().like(AgentVersionEntity::getSkillJson, mcpId);
        return this.selectList(queryWrapper);
    }
    
    default List<AgentVersionEntity> get(String knowledgeId) {
        QueryWrapper<AgentVersionEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().select(AgentVersionEntity::getId);
        queryWrapper.lambda().like(AgentVersionEntity::getKnowledgeJson, knowledgeId);
        return this.selectList(queryWrapper);
    }
    
    default AgentVersionEntity getInfo(String id) {
        QueryWrapper<AgentVersionEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AgentVersionEntity::getId, StringUtils.isEmpty(id) ? "" : id);
        AgentVersionEntity entity = this.selectOne(queryWrapper);
        if (entity == null) {
            throw new DataException(MsgCode.FA001.get());
        }
        return entity;
    }
    
    default void create(AgentVersionEntity entity, DefaultModelEntity model) {
        UserInfo userInfo = UserProvider.getUser();
        if (StringUtils.isEmpty(entity.getId())) {
            entity.setId(RandomUtil.uuId());
        }
        List<AgentVersionEntity> list = this.getList(entity.getAgentId()).stream().collect(Collectors.toList());
        int version = list.stream().map(AgentVersionEntity::getVersion).mapToInt(Integer::parseInt).max().orElse(0) + 1;
        entity.setVersion(String.valueOf(version));
        entity.setState(0);
        if (model != null) {
            entity.setModelId(model.getModelId());
            entity.setConfigJson(model.getConfigJson());
        }
        
        entity.setCreatorUserId(userInfo.getUserId());
        entity.setCreatorTime(new Date());
        this.insert(entity);
    }
    
    default void update(String id, AgentVersionEntity entity) {
        UserInfo userInfo = UserProvider.getUser();
        entity.setId(id);
        entity.setLastModifyUserId(userInfo.getUserId());
        entity.setLastModifyTime(new Date());
        this.updateById(entity);
    }
    
    default void delete(String agentId) {
        if (StringUtils.isNotEmpty(agentId)) {
            QueryWrapper<AgentVersionEntity> wrapper = new QueryWrapper<>();
            wrapper.lambda().select(AgentVersionEntity::getId);
            wrapper.lambda().eq(AgentVersionEntity::getAgentId, agentId);
            this.deleteByIds(this.selectList(wrapper));
        }
    }
    
}
