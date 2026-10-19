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

import com.kingcmaioa.base.entity.ComFieldsEntity;
import com.kingcmaioa.base.entity.DataTypeEntity;
import com.kingcmaioa.base.entity.DataTypeMappingEntity;
import com.kingcmaioa.base.entity.DataTypeRelationEntity;
import com.kingcmaioa.base.mapper.BaseComFieldsMapper;
import com.kingcmaioa.base.mapper.DataTypeMapper;
import com.kingcmaioa.base.mapper.DataTypeMappingMapper;
import com.kingcmaioa.base.mapper.DataTypeRelationMapper;
import com.kingcmaioa.base.service.DataBaseService;
import com.kingcmaioa.base.service.DataTypeService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 基准数据类型ServiceImpl
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.1.0
 * @copyright 高玥贸易有限公司
 * @date 2026-03-18
 */
@Service
@RequiredArgsConstructor
public class DataTypeServiceImpl extends SuperServiceImpl<DataTypeMapper, DataTypeEntity> implements DataTypeService {
    
    private final DataBaseService dataBaseService;
    
    private final DataTypeRelationMapper dataTypeRelationMapper;
    
    private final DataTypeMappingMapper dataTypeMappingMapper;
    
    private final BaseComFieldsMapper baseComFieldsMapper;
    
    @Override
    public List<DataTypeEntity> getList() {
        return this.baseMapper.getList();
    }
    
    @Override
    public boolean create(DataTypeEntity entity) {
        if (StringUtil.isEmpty(entity.getId())) {
            entity.setId(RandomUtil.uuId());
        }
        entity.setType(2);
        boolean flag = this.save(entity);
        dataBaseService.createReids();
        return flag;
    }
    
    @Override
    public boolean update(String id, DataTypeEntity entity) {
        boolean flag = this.updateById(entity);
        dataBaseService.createReids();
        return flag;
    }
    
    @Override
    public boolean delete(String id) {
        boolean flag = this.removeById(id);
        dataBaseService.createReids();
        return flag;
    }
    
    @Override
    public DataTypeEntity getInfo(String id) {
        return this.getById(id);
    }
    
    @Override
    public boolean existByEncode(String id, String enCode) {
        return this.baseMapper.existByEncode(id, enCode);
    }
    
    @Override
    public boolean existByName(String id, String fullName) {
        return this.baseMapper.existByName(id, fullName);
    }
    
    @Override
    public boolean isUsed(DataTypeEntity info) {
        List<DataTypeRelationEntity> list = dataTypeRelationMapper.getListByTypeId(info.getId());
        List<DataTypeMappingEntity> list1 = dataTypeMappingMapper.getListByTypeId(info.getId());
        List<ComFieldsEntity> list2 = baseComFieldsMapper.getListByTypeCode(info.getEnCode());
        return !list.isEmpty() || !list1.isEmpty() || !list2.isEmpty();
    }
    
    @Override
    public Map<String, String> getMappingList() {
        List<DataTypeMappingEntity> data = dataTypeMappingMapper.getListAll();
        // 基础类型id encode map
        Map<String, String> idTypeMap = this.baseMapper.getList()
                .stream()
                .collect(Collectors.toMap(DataTypeEntity::getId, DataTypeEntity::getEnCode));
        // kingcmaioakey 映射基础字段类型map
        Map<String, String> kingcmaioaKeyDataTypeMap = new HashMap<>();
        for (DataTypeMappingEntity datum : data) {
            // 取映射关系里的第一个类型
            if (StringUtil.isNotEmpty(idTypeMap.get(datum.getTypeId())) && !kingcmaioaKeyDataTypeMap.containsKey(
                    datum.getKingcmaioaKey())) {
                kingcmaioaKeyDataTypeMap.put(datum.getKingcmaioaKey(), idTypeMap.get(datum.getTypeId()));
            }
        }
        return kingcmaioaKeyDataTypeMap;
    }
}
