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

import com.google.common.collect.ImmutableList;
import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.ServeEntity;
import com.kingcmaioa.mapper.ServeMapper;
import com.kingcmaioa.service.ServeService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * 智能服务
 */
@Service
public class ServeServiceImpl extends SuperServiceImpl<ServeMapper, ServeEntity> implements ServeService {
    
    @Override
    public List<ServeEntity> getList(Page page) {
        return this.baseMapper.getList(page);
    }
    
    @Override
    public void create(ServeEntity entity) {
        this.baseMapper.create(entity);
    }
    
    @Override
    public ServeEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public List<ServeEntity> selector() {
        List<Integer> typeList = ImmutableList.of(0);
        return this.baseMapper.selector(typeList);
    }
    
    @Override
    public boolean isExistByEnCode(String enCode, String id) {
        return this.baseMapper.isExistByEnCode(enCode, id);
    }
    
    @Override
    public void update(String id, ServeEntity entity) {
        this.baseMapper.update(id, entity);
    }
    
    @Override
    public void delete(String id) {
        ServeEntity entity = this.baseMapper.getInfo(id);
        if (entity != null && Objects.equals(entity.getType(), 1)) {
            this.baseMapper.deleteById(entity);
        }
    }
    
}
