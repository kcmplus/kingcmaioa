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

import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.ModelEntity;
import com.kingcmaioa.mapper.ModelMapper;
import com.kingcmaioa.model.supplier.SupplierPagination;
import com.kingcmaioa.service.ModelService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 模型
 *
 */
@Service
public class ModelServiceImpl extends SuperServiceImpl<ModelMapper, ModelEntity> implements ModelService {
    
    @Override
    public List<ModelEntity> getList(List<String> supplierIdList) {
        SupplierPagination pagination = new SupplierPagination();
        pagination.setSupplierIdList(supplierIdList);
        return getList(pagination);
    }
    
    @Override
    public List<ModelEntity> getList(SupplierPagination pagination) {
        return this.baseMapper.getList(pagination);
    }
    
    @Override
    public ModelEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public ModelEntity getEnabledMarkInfo(String id) {
        return this.baseMapper.getEnabledMarkInfo(id);
    }
    
    @Override
    public void delete(List<String> idList) {
        this.baseMapper.delete(idList);
    }
    
}
