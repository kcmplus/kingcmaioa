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
package com.kingcmaioa.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.AgentVersionEntity;
import com.kingcmaioa.entity.DefaultModelEntity;
import com.kingcmaioa.model.agent.AgentVersionInfoVO;

import java.util.List;

/**
 * 智能体
 *
 */
public interface AgentVersionService extends SuperService<AgentVersionEntity> {
    
    /**
     * 列表
     */
    List<AgentVersionEntity> getList(String agentId);
    
    /**
     * 列表
     */
    List<AgentVersionEntity> getList(List<String> id);
    
    /**
     * 新增
     */
    void create(AgentVersionEntity entity, DefaultModelEntity model);
    
    /**
     * 详情
     */
    AgentVersionEntity getInfo(String id);
    
    /**
     * 更新
     */
    void update(String id, AgentVersionEntity entity);
    
    /**
     * 删除
     */
    void delete(AgentVersionEntity entity);
    
    /**
     * 复制
     */
    void copy(AgentVersionEntity entity);
    
    /**
     * 获取详情
     *
     * @return PrintDevInfoVO
     */
    AgentVersionInfoVO getVersionInfo(String versionId);
    
    /**
     * 保存或发布
     */
    void save(AgentVersionInfoVO form);
    
}
