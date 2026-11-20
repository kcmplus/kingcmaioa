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

import com.kingcmaioa.base.entity.SystemTopEntity;
import com.kingcmaioa.base.mapper.SystemTopMapper;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.base.service.SystemTopService;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.UserProvider;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 应用置顶ServiceImpl
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.1.0
 * @copyright 高玥贸易有限公司
 * @date 2025-09-05
 */
@Service
public class SystemTopServiceImpl extends SuperServiceImpl<SystemTopMapper, SystemTopEntity>
        implements SystemTopService {
    
    @Override
    public void saveTop(SystemTopEntity entity, List<String> hasSysIds) {
        List<SystemTopEntity> list = this.baseMapper.getList(entity.getUserId(), entity.getType(), entity.getStandId());
        //实际有置顶的应用id
        List<String> realBaseSysIds = new ArrayList<>();
        //移除当前列表没有的脏数据（没有权限的数据）
        for (SystemTopEntity item : list) {
            if (hasSysIds.contains(item.getObjectId())) {
                realBaseSysIds.add(item.getObjectId());
            } else {
                this.baseMapper.deleteById(item);
            }
        }
        //置顶
        if (realBaseSysIds.size() >= 3) {
            throw new DataException(MsgCode.SYS108.get());
        }
        if (!realBaseSysIds.contains(entity.getObjectId())) {
            entity.setId(RandomUtil.uuId());
            this.baseMapper.insert(entity);
        }
    }
    
    @Override
    public void canleTop(SystemTopEntity entity) {
        List<SystemTopEntity> list = this.baseMapper.getList(entity.getUserId(), entity.getType(), entity.getStandId());
        SystemTopEntity delEntity = list.stream()
                .filter(item -> item.getObjectId().equals(entity.getObjectId()))
                .findFirst()
                .orElse(null);
        if (delEntity != null) {
            this.baseMapper.deleteById(delEntity);
        }
    }
    
    @Override
    public List<String> getObjectIdList(String type, String standId) {
        return this.baseMapper.getList(UserProvider.getUser().getUserId(), type, standId)
                .stream()
                .map(SystemTopEntity::getObjectId)
                .collect(Collectors.toList());
    }
    
}
