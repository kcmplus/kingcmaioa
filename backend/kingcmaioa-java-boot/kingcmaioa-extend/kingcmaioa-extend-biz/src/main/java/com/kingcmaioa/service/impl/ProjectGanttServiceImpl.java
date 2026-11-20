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

import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.ProjectGanttEntity;
import com.kingcmaioa.mapper.ProjectGanttMapper;
import com.kingcmaioa.service.ProjectGanttService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 订单明细
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 * @date 2024-09-26 上午9:18
 */
@Service
public class ProjectGanttServiceImpl extends SuperServiceImpl<ProjectGanttMapper, ProjectGanttEntity>
        implements ProjectGanttService {
    
    @Override
    public List<ProjectGanttEntity> getList(Page page) {
        return this.baseMapper.getList(page);
    }
    
    @Override
    public List<ProjectGanttEntity> getTaskList(String projectId) {
        return this.baseMapper.getTaskList(projectId);
    }
    
    @Override
    public ProjectGanttEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public boolean allowDelete(String id) {
        return this.baseMapper.allowDelete(id);
    }
    
    @Override
    public void delete(ProjectGanttEntity entity) {
        this.baseMapper.delete(entity);
    }
    
    @Override
    public void create(ProjectGanttEntity entity) {
        this.baseMapper.create(entity);
    }
    
    @Override
    public boolean update(String id, ProjectGanttEntity entity) {
        return this.baseMapper.update(id, entity);
    }
    
    @Override
    public boolean isExistByFullName(String fullName, String id) {
        return this.baseMapper.isExistByFullName(fullName, id);
    }
    
    @Override
    public boolean isExistByEnCode(String enCode, String id) {
        return this.baseMapper.isExistByEnCode(enCode, id);
    }
    
}
