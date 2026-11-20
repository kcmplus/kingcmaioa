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

import cn.hutool.core.collection.CollUtil;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.google.common.collect.ImmutableList;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.AgentVersionEntity;
import com.kingcmaioa.entity.McpEntity;
import com.kingcmaioa.entity.McpToolEntity;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.mapper.AgentVersionMapper;
import com.kingcmaioa.mapper.McpMapper;
import com.kingcmaioa.mapper.McpToolMapper;
import com.kingcmaioa.model.mcp.McpForm;
import com.kingcmaioa.model.mcp.McpInfo;
import com.kingcmaioa.model.mcp.McpModel;
import com.kingcmaioa.model.mcp.McpPage;
import com.kingcmaioa.model.mcp.McpSelectorVO;
import com.kingcmaioa.service.McpService;
import com.kingcmaioa.tool.McpJsonModel;
import com.kingcmaioa.tool.McpUtil;
import com.kingcmaioa.tool.ToolModel;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * mcp
 */
@Service
@RequiredArgsConstructor
public class McpServiceImpl extends SuperServiceImpl<McpMapper, McpEntity> implements McpService {
    
    private final McpToolMapper mcpToolMapper;
    
    private final ConfigValueUtil configValueUtil;
    
    private final AgentVersionMapper agentVersionMapper;
    
    @Override
    public List<McpEntity> getList(McpPage page) {
        return this.baseMapper.getList(page);
    }
    
    @Override
    public List<McpEntity> getList(List<String> id) {
        return this.baseMapper.getList(id);
    }
    
    @Override
    @DSTransactional
    public void create(McpForm form) {
        McpEntity entity = JsonUtil.getJsonToBean(form, McpEntity.class);
        entity.setId(RandomUtil.uuId());
        entity.setState(0);
        entity.setNum(0);
        this.baseMapper.create(entity);
        boolean isSync = form.getIsSync();
        if (isSync) {
            sync(entity.getId());
        }
    }
    
    @Override
    @DSTransactional
    public void update(String id, McpForm form) {
        McpEntity entity = JsonUtil.getJsonToBean(form, McpEntity.class);
        this.baseMapper.update(id, entity);
        boolean isSync = form.getIsSync();
        if (isSync) {
            sync(id);
        }
    }
    
    @Override
    public void delete(String id) {
        List<AgentVersionEntity> mcpIdList = agentVersionMapper.getMcpIdList(id);
        if (CollUtil.isNotEmpty(mcpIdList)) {
            throw new DataException("已引用不可删除");
        }
        McpEntity entity = this.baseMapper.getInfo(id);
        List<McpToolEntity> toolList = mcpToolMapper.getMcpList(ImmutableList.of(id));
        if (entity != null) {
            this.baseMapper.deleteById(entity);
            mcpToolMapper.deleteByIds(toolList);
        }
    }
    
    @Override
    public void sync(String id) {
        McpEntity entity = this.baseMapper.getInfo(id);
        if (entity == null) {
            throw new DataException(MsgCode.FA001.get());
        }
        McpJsonModel jsonModel = JsonUtil.getJsonToBean(entity.getMcpJson(), McpJsonModel.class);
        jsonModel.setAppSecret(UserProvider.getUser().getAppSecret());
        jsonModel.setApiDomain(configValueUtil.getApiDomain());
        jsonModel.setMcpType(entity.getMcpType());
        List<ToolModel> toolList = McpUtil.getToolList(jsonModel, true);
        entity.setState(1);
        entity.setNum(toolList.size());
        this.baseMapper.update(id, entity);
        List<McpToolEntity> mcpList = mcpToolMapper.getMcpList(ImmutableList.of(id));
        mcpToolMapper.deleteByIds(mcpList);
        for (ToolModel toolModel : toolList) {
            McpToolEntity mcpToolEntity = new McpToolEntity();
            mcpToolEntity.setMcpId(id);
            mcpToolEntity.setFullName(toolModel.getFullName());
            mcpToolEntity.setDescription(toolModel.getDescription());
            mcpToolEntity.setToolJson(toolModel.getToolJson());
            mcpToolMapper.create(mcpToolEntity);
        }
    }
    
    @Override
    public List<McpSelectorVO> selector(McpPage page) {
        List<McpEntity> list = getList(page);
        List<String> idList = list.stream().map(McpEntity::getId).collect(Collectors.toList());
        List<McpToolEntity> toolList = mcpToolMapper.getMcpList(idList);
        List<McpSelectorVO> listVO = new ArrayList<>();
        for (McpEntity entity : list) {
            McpSelectorVO vo = JsonUtil.getJsonToBean(entity, McpSelectorVO.class);
            vo.setHasChildren(true);
            List<McpToolEntity> child = toolList.stream()
                    .filter(e -> Objects.equals(e.getMcpId(), entity.getId()))
                    .collect(Collectors.toList());
            if (child.isEmpty()) {
                continue;
            }
            List<McpSelectorVO> childList = new ArrayList<>();
            for (McpToolEntity mcpToolEntity : child) {
                McpSelectorVO model = JsonUtil.getJsonToBean(mcpToolEntity, McpSelectorVO.class);
                model.setHasChildren(false);
                model.setToolJson(mcpToolEntity.getToolJson());
                childList.add(model);
            }
            vo.setChildren(childList);
            listVO.add(vo);
        }
        return listVO;
    }
    
    @Override
    public McpInfo getInfo(String id) {
        McpEntity entity = this.baseMapper.getInfo(id);
        if (entity == null) {
            return null;
        }
        McpInfo info = JsonUtil.getJsonToBean(entity, McpInfo.class);
        List<McpToolEntity> mcpList = mcpToolMapper.getMcpList(ImmutableList.of(id));
        List<McpModel> list = JsonUtil.getJsonToList(mcpList, McpModel.class);
        info.setToolList(list);
        return info;
    }
}
