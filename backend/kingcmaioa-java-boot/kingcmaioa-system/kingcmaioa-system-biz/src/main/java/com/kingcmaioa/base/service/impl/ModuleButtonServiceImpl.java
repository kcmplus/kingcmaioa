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
package com.kingcmaioa.base.service.impl;

import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.entity.ModuleButtonEntity;
import com.kingcmaioa.base.mapper.ModuleButtonMapper;
import com.kingcmaioa.base.service.ModuleButtonService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.util.DateUtil;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 按钮权限
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@Service
public class ModuleButtonServiceImpl extends SuperServiceImpl<ModuleButtonMapper, ModuleButtonEntity>
        implements ModuleButtonService {
    
    @Override
    public List<ModuleButtonEntity> getList() {
        return this.baseMapper.getList();
    }
    
    @Override
    public List<ModuleButtonEntity> getEnabledMarkList(String enabledMark) {
        return this.baseMapper.getEnabledMarkList(enabledMark);
    }
    
    @Override
    public List<ModuleButtonEntity> getListByModuleIds(String moduleId) {
        return this.baseMapper.getListByModuleIds(moduleId);
    }
    
    @Override
    public List<ModuleButtonEntity> getListByModuleIds(String moduleId, Pagination pagination) {
        return this.baseMapper.getListByModuleIds(moduleId, pagination);
    }
    
    @Override
    public ModuleButtonEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public ModuleButtonEntity getInfo(String id, String moduleId) {
        return this.baseMapper.getInfo(id, moduleId);
    }
    
    @Override
    public boolean isExistByFullName(String moduleId, String fullName, String id) {
        return this.baseMapper.isExistByFullName(moduleId, fullName, id);
    }
    
    @Override
    public boolean isExistByEnCode(String moduleId, String enCode, String id) {
        return this.baseMapper.isExistByEnCode(moduleId, enCode, id);
    }
    
    @Override
    public void create(ModuleButtonEntity entity) {
        this.baseMapper.create(entity);
    }
    
    @Override
    public boolean update(String id, ModuleButtonEntity entity) {
        entity.setId(id);
        entity.setLastModifyTime(DateUtil.getNowDate());
        return this.updateById(entity);
    }
    
    @Override
    public void delete(ModuleButtonEntity entity) {
        this.removeById(entity.getId());
    }
    
    @Override
    public List<ModuleButtonEntity> getListByIds(List<String> ids) {
        return this.baseMapper.getListByIds(ids);
    }
}
