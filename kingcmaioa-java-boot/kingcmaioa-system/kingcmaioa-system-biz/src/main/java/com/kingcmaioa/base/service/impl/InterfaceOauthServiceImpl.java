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

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.entity.InterfaceOauthEntity;
import com.kingcmaioa.base.mapper.DataInterfaceUserMapper;
import com.kingcmaioa.base.mapper.InterfaceOauthMapper;
import com.kingcmaioa.base.model.interfaceoauth.PaginationOauth;
import com.kingcmaioa.base.service.InterfaceOauthService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.exception.DataException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 接口认证服务
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司
 * @date 2024/6/8 9:50
 */
@Service
@RequiredArgsConstructor
public class InterfaceOauthServiceImpl extends SuperServiceImpl<InterfaceOauthMapper, InterfaceOauthEntity>
        implements InterfaceOauthService {
    
    private final DataInterfaceUserMapper dataInterfaceUserMapper;
    
    @Override
    public boolean isExistByAppName(String appName, String id) {
        return this.baseMapper.isExistByAppName(appName, id);
    }
    
    @Override
    public boolean isExistByAppId(String appId, String id) {
        return this.baseMapper.isExistByAppId(appId, id);
    }
    
    @Override
    public List<InterfaceOauthEntity> getList(PaginationOauth pagination) {
        return this.baseMapper.getList(pagination);
    }
    
    @Override
    public InterfaceOauthEntity getInfo(String id) {
        QueryWrapper<InterfaceOauthEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InterfaceOauthEntity::getId, id);
        return this.getOne(queryWrapper);
    }
    
    @Override
    public void create(InterfaceOauthEntity entity) {
        this.baseMapper.create(entity);
    }
    
    @Override
    public boolean update(InterfaceOauthEntity entity, String id) throws DataException {
        return this.baseMapper.update(entity, id);
    }
    
    @Override
    public void delete(InterfaceOauthEntity entity) {
        this.baseMapper.delete(entity);
        dataInterfaceUserMapper.delByOauthId(entity.getId());
    }
    
    @Override
    public InterfaceOauthEntity getInfoByAppId(String appId) {
        return this.baseMapper.getInfoByAppId(appId);
    }
}
