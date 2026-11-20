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

import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.entity.ModuleColumnEntity;
import com.kingcmaioa.base.mapper.ModuleColumnMapper;
import com.kingcmaioa.base.service.ModuleColumnService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.util.DateUtil;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 列表权限
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@Service
public class ModuleColumnServiceImpl extends SuperServiceImpl<ModuleColumnMapper, ModuleColumnEntity>
        implements ModuleColumnService {
    
    @Override
    public List<ModuleColumnEntity> getList() {
        return this.baseMapper.getList();
    }
    
    @Override
    public List<ModuleColumnEntity> getList(String moduleId, Pagination pagination) {
        return this.baseMapper.getList(moduleId, pagination);
    }
    
    @Override
    public List<ModuleColumnEntity> getList(String moduleId) {
        return this.baseMapper.getList(moduleId);
    }
    
    @Override
    public List<ModuleColumnEntity> getEnabledMarkList(String enabledMark) {
        return this.baseMapper.getEnabledMarkList(enabledMark);
    }
    
    @Override
    public ModuleColumnEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public ModuleColumnEntity getInfo(String id, String moduleId) {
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
    public void create(ModuleColumnEntity entity) {
        this.baseMapper.create(entity);
    }
    
    @Override
    @DSTransactional
    public void create(List<ModuleColumnEntity> entitys) {
        this.baseMapper.create(entitys);
    }
    
    @Override
    public boolean update(String id, ModuleColumnEntity entity) {
        entity.setId(id);
        entity.setLastModifyTime(DateUtil.getNowDate());
        return this.updateById(entity);
    }
    
    @Override
    public void delete(ModuleColumnEntity entity) {
        this.removeById(entity.getId());
    }
    
    @Override
    public List<ModuleColumnEntity> getListByModuleId(List<String> ids, Integer type) {
        return this.baseMapper.getListByModuleId(ids, type);
    }
    
    @Override
    public List<ModuleColumnEntity> getListByIds(List<String> ids) {
        return this.baseMapper.getListByIds(ids);
    }
}
