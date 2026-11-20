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

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.entity.ProvinceEntity;
import com.kingcmaioa.base.mapper.ProvinceMapper;
import com.kingcmaioa.base.model.province.PaginationProvince;
import com.kingcmaioa.base.service.ProvinceService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 行政区划
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@Service
public class ProvinceServiceImpl extends SuperServiceImpl<ProvinceMapper, ProvinceEntity> implements ProvinceService {
    
    @Override
    public boolean isExistByFullName(String fullName, String id) {
        return this.baseMapper.isExistByFullName(fullName, id);
    }
    
    @Override
    public boolean isExistByEnCode(String enCode, String id) {
        return this.baseMapper.isExistByEnCode(enCode, id);
    }
    
    @Override
    public List<ProvinceEntity> getList(String parentId) {
        return this.baseMapper.getList(parentId);
    }
    
    @Override
    public List<ProvinceEntity> getList(String parentId, PaginationProvince page) {
        return this.baseMapper.getList(parentId, page);
    }
    
    @Override
    public List<ProvinceEntity> getAllList() {
        return this.baseMapper.getAllList();
    }
    
    @Override
    public List<ProvinceEntity> getProListBytype(String type) {
        return this.list(new QueryWrapper<ProvinceEntity>().eq("type", type));
    }
    
    @Override
    public List<ProvinceEntity> getProList(List<String> proIdList) {
        return this.baseMapper.getProList(proIdList);
    }
    
    @Override
    public ProvinceEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public ProvinceEntity getInfo(String fullName, List<String> parentId) {
        return this.baseMapper.getInfo(fullName, parentId);
    }
    
    @Override
    public void delete(ProvinceEntity entity) {
        this.removeById(entity.getId());
    }
    
    @Override
    public void create(ProvinceEntity entity) {
        this.baseMapper.create(entity);
    }
    
    @Override
    public boolean update(String id, ProvinceEntity entity) {
        return this.baseMapper.update(id, entity);
    }
    
}
