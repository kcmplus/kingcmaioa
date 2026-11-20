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
import com.kingcmaioa.entity.AppDataEntity;
import com.kingcmaioa.mapper.AppDataMapper;
import com.kingcmaioa.service.AppDataService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * app常用数据
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-08-08
 */
@Service
public class AppDataServiceImpl extends SuperServiceImpl<AppDataMapper, AppDataEntity> implements AppDataService {
    
    @Override
    public List<AppDataEntity> getList() {
        return this.baseMapper.getList();
    }
    
    @Override
    public AppDataEntity getInfo(String objectId) {
        return this.baseMapper.getInfo(objectId);
    }
    
    @Override
    public boolean isExistByObjectId(String objectId, String systemId) {
        return this.baseMapper.isExistByObjectId(objectId, systemId);
    }
    
    @Override
    public void create(AppDataEntity entity) {
        this.baseMapper.create(entity);
    }
    
    @Override
    public void delete(AppDataEntity entity) {
        this.baseMapper.delete(entity);
    }
    
}
