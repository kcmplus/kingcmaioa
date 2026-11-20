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
import com.kingcmaioa.entity.DefaultModelEntity;
import com.kingcmaioa.entity.ModelEntity;
import com.kingcmaioa.mapper.DefaultModelMapper;
import com.kingcmaioa.mapper.ModelMapper;
import com.kingcmaioa.service.DefaultModelService;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 默认模型
 *
 */
@Service
@RequiredArgsConstructor
public class DefaultModelServiceImpl extends SuperServiceImpl<DefaultModelMapper, DefaultModelEntity>
        implements DefaultModelService {
    
    private final ModelMapper modelMapper;
    
    @Override
    public List<DefaultModelEntity> getList(Page page) {
        return this.baseMapper.getList(page);
    }
    
    @Override
    public DefaultModelEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public void update(String id, DefaultModelEntity entity) {
        entity.setSupplierId(null);
        if (StringUtils.isNotEmpty(entity.getModelId())) {
            ModelEntity info = modelMapper.getInfo(entity.getModelId());
            if (info != null) {
                entity.setSupplierId(info.getSupplierId());
            }
        }
        this.baseMapper.update(id, entity);
    }
    
}
