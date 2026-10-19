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
package com.kingcmaioa.message.service.impl;

import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.message.entity.UserDeviceEntity;
import com.kingcmaioa.message.mapper.UserDeviceMapper;
import com.kingcmaioa.message.service.UserDeviceService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 消息模板（新） 版本： V3.2.0 版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>） 作者： KINGCMAIOA开发平台组 日期： 2022-08-18
 */
@Service
public class UserDeviceServiceImpl extends SuperServiceImpl<UserDeviceMapper, UserDeviceEntity>
        implements UserDeviceService {
    
    @Override
    public UserDeviceEntity getInfoByUserId(String userId) {
        return this.baseMapper.getInfoByUserId(userId);
    }
    
    @Override
    public List<String> getCidList(String userId) {
        return this.baseMapper.getCidList(userId);
    }
    
    @Override
    public UserDeviceEntity getInfoByClientId(String clientId) {
        return this.baseMapper.getInfoByClientId(clientId);
    }
    
    @Override
    public void create(UserDeviceEntity entity) {
        this.save(entity);
    }
    
    @Override
    public boolean update(String id, UserDeviceEntity entity) {
        entity.setId(id);
        return this.updateById(entity);
    }
    
    @Override
    public void delete(UserDeviceEntity entity) {
        if (entity != null) {
            this.removeById(entity.getId());
        }
    }
    
}
