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

import com.kingcmaioa.base.entity.DataTypeMappingEntity;
import com.kingcmaioa.base.mapper.DataTypeMappingMapper;
import com.kingcmaioa.base.model.mapping.DataTypeMappingPage;
import com.kingcmaioa.base.service.DataTypeMappingService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 控件映射ServiceImpl
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.1.0
 * @copyright 高玥贸易有限公司
 * @date 2026-03-19
 */
@Service
public class DataTypeMappingServiceImpl extends SuperServiceImpl<DataTypeMappingMapper, DataTypeMappingEntity>
        implements DataTypeMappingService {
    
    @Override
    public List<DataTypeMappingEntity> getList(DataTypeMappingPage mappingPage) {
        return this.baseMapper.getList(mappingPage);
    }
    
    @Override
    public List<DataTypeMappingEntity> getListAll() {
        return this.baseMapper.getListAll();
    }
    
    @Override
    public boolean create(DataTypeMappingEntity entity) {
        if (StringUtil.isEmpty(entity.getId())) {
            entity.setId(RandomUtil.uuId());
        }
        return this.save(entity);
    }
    
    @Override
    public boolean update(String id, DataTypeMappingEntity entity) {
        return this.updateById(entity);
    }
    
    @Override
    public boolean delete(String id) {
        return this.removeById(id);
    }
    
    @Override
    public DataTypeMappingEntity getInfo(String id) {
        return this.getById(id);
    }
    
}
