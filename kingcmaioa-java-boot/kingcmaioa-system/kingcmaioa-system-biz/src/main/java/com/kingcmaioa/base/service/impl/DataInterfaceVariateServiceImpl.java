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

import cn.hutool.core.collection.CollUtil;
import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.entity.DataInterfaceVariateEntity;
import com.kingcmaioa.base.mapper.DataInterfaceVariateMapper;
import com.kingcmaioa.base.service.DataInterfaceVariateService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.util.JsonUtil;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class DataInterfaceVariateServiceImpl
        extends SuperServiceImpl<DataInterfaceVariateMapper, DataInterfaceVariateEntity>
        implements DataInterfaceVariateService {
    
    @Override
    public List<DataInterfaceVariateEntity> getList(String id, Page page) {
        return this.baseMapper.getList(id, page);
    }
    
    @Override
    public DataInterfaceVariateEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public boolean isExistByFullName(DataInterfaceVariateEntity entity) {
        return this.baseMapper.isExistByFullName(entity);
    }
    
    @Override
    public boolean create(DataInterfaceVariateEntity entity) {
        return this.baseMapper.create(entity);
    }
    
    @Override
    public boolean update(DataInterfaceVariateEntity entity) {
        return this.updateById(entity);
    }
    
    @Override
    public void update(Map<String, String> map, List<DataInterfaceVariateEntity> variateEntities) {
        this.baseMapper.update(map, variateEntities);
    }
    
    @Override
    public boolean delete(DataInterfaceVariateEntity entity) {
        return this.removeById(entity);
    }
    
    @Override
    public List<DataInterfaceVariateEntity> getListByIds(List<String> ids) {
        return this.baseMapper.getListByIds(ids);
    }
    
    @Override
    public void saveVariateOut(String itfId, String variateJson) {
        List<DataInterfaceVariateEntity> jsonToList = JsonUtil.getJsonToList(variateJson,
                DataInterfaceVariateEntity.class);
        for (DataInterfaceVariateEntity item : jsonToList) {
            item.setInterfaceId(itfId);
            this.saveOrUpdate(item);
        }
    }
    
    @Override
    public void saveList(List<DataInterfaceVariateEntity> list, String datasetId) {
        if (CollUtil.isNotEmpty(list)) {
            for (DataInterfaceVariateEntity item : list) {
                item.setInterfaceId(datasetId);
                this.create(item);
            }
        }
    }
}
