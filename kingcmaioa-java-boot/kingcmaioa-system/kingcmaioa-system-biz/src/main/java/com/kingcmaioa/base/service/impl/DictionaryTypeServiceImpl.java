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

import com.kingcmaioa.base.entity.DictionaryTypeEntity;
import com.kingcmaioa.base.mapper.DictionaryDataMapper;
import com.kingcmaioa.base.mapper.DictionaryTypeMapper;
import com.kingcmaioa.base.service.DictionaryTypeService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 字典分类
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@Service
@RequiredArgsConstructor
public class DictionaryTypeServiceImpl extends SuperServiceImpl<DictionaryTypeMapper, DictionaryTypeEntity>
        implements DictionaryTypeService {
    
    private final DictionaryDataMapper dictionaryDataMapper;
    
    @Override
    public List<DictionaryTypeEntity> getList() {
        return this.baseMapper.getList();
    }
    
    @Override
    public DictionaryTypeEntity getInfoByEnCode(String enCode) {
        return this.baseMapper.getInfoByEnCode(enCode);
    }
    
    @Override
    public DictionaryTypeEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public boolean isExistByFullName(String fullName, String id) {
        return this.baseMapper.isExistByFullName(fullName, id);
    }
    
    @Override
    public boolean isExistByEnCode(String enCode, String id) {
        return this.baseMapper.isExistByEnCode(enCode, id);
    }
    
    @Override
    public void create(DictionaryTypeEntity entity) {
        this.baseMapper.create(entity);
    }
    
    @Override
    public boolean update(String id, DictionaryTypeEntity entity) {
        return this.baseMapper.update(id, entity);
    }
    
    @Override
    public boolean delete(DictionaryTypeEntity entity) {
        List<DictionaryTypeEntity> dictionaryTypeEntityList = list().stream()
                .filter(t -> entity.getId().equals(t.getParentId()))
                .collect(Collectors.toList());
        //没有子分类的时候才能删
        if (dictionaryTypeEntityList.isEmpty() && dictionaryDataMapper.getList(entity.getId()).isEmpty()) {
            this.removeById(entity.getId());
            return true;
        }
        
        return false;
    }
}
