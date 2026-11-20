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

import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.kingcmaioa.base.entity.ScheduleNewUserEntity;
import com.kingcmaioa.base.mapper.ScheduleNewUserMapper;
import com.kingcmaioa.base.service.ScheduleNewUserService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 日程
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 */
@Service
public class ScheduleNewUserServiceImpl extends SuperServiceImpl<ScheduleNewUserMapper, ScheduleNewUserEntity>
        implements ScheduleNewUserService {
    
    @Override
    public List<ScheduleNewUserEntity> getList(String scheduleId, Integer type) {
        return this.baseMapper.getList(scheduleId, type);
    }
    
    @Override
    public List<ScheduleNewUserEntity> getList() {
        return this.baseMapper.getList();
    }
    
    @Override
    public void create(ScheduleNewUserEntity entity) {
        this.baseMapper.create(entity);
    }
    
    @Override
    @DSTransactional
    public void deleteByScheduleId(List<String> scheduleIdList) {
        this.baseMapper.deleteByScheduleId(scheduleIdList);
    }
    
    @Override
    public void deleteByUserId(List<String> scheduleIdList) {
        this.baseMapper.deleteByUserId(scheduleIdList);
    }
}
