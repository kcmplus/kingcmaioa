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
package com.kingcmaioa.scheduletask.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kingcmaioa.scheduletask.mapper.HandlerNameMapper;
import com.kingcmaioa.scheduletask.service.HandlerNameService;
import com.kingcmaioa.scheduletask.entity.HandlerNameEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 任务名称业务实现类
 *
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/3/29 11:10
 */
@Service
public class HandlerNameServiceImpl extends ServiceImpl<HandlerNameMapper, HandlerNameEntity> implements HandlerNameService {

    @Override
    public boolean create(HandlerNameEntity entity) {
        entity.setId(entity.getHandlerName());
        return this.save(entity);
    }

    @Override
    public boolean delete(HandlerNameEntity entity) {
        QueryWrapper<HandlerNameEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(HandlerNameEntity::getExecutor, entity.getExecutor()).eq(HandlerNameEntity::getHandlerName, entity.getHandlerName());
        return this.remove(queryWrapper);
    }

    @Override
    public List<HandlerNameEntity> queryList() {
        QueryWrapper<HandlerNameEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().groupBy(HandlerNameEntity::getHandlerName);
        return this.list();
    }
    
    @Override
    public List<HandlerNameEntity> queryList(HandlerNameEntity handlerNameEntity) {
        QueryWrapper<HandlerNameEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StringUtils.hasLength(handlerNameEntity.getHandlerName()), HandlerNameEntity::getHandlerName, handlerNameEntity.getHandlerName());
        queryWrapper.lambda().eq(StringUtils.hasLength(handlerNameEntity.getExecutor()), HandlerNameEntity::getExecutor, handlerNameEntity.getExecutor());
        return this.list(queryWrapper);
    }

    @Override
    public boolean removeAll() {
        return this.remove(new QueryWrapper<HandlerNameEntity>());
    }

    @Override
    public HandlerNameEntity getInfo(String localHostTaskId) {
        QueryWrapper<HandlerNameEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(HandlerNameEntity::getId, localHostTaskId);
        return this.getOne(queryWrapper);
    }
}
