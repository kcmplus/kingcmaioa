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

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.entity.TenantLinkEntity;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.mapper.TenantLinkMapper;
import com.kingcmaioa.service.TenantLinkService;
import com.kingcmaioa.util.RandomUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * baseTenant
 * 版本： V3.1.0
 * 版权： 高玥贸易有限公司（https://www.kcm123.com）
 * 作者： KINGCMAIOA开发平台组
 * 日期： 2020-12-17 16:09:07
 */
@Service
@Slf4j
public class TenantLinkServiceImpl extends SuperServiceImpl<TenantLinkMapper, TenantLinkEntity> implements TenantLinkService {

    @Override
    public boolean create(TenantLinkEntity entity) {
        entity.setId(RandomUtil.uuId());
        entity.setCreatorTime(new Date());
        return this.save(entity);
    }

    @Override
    public List<TenantLinkEntity> queryList(String tenantId) {
        QueryWrapper<TenantLinkEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TenantLinkEntity::getTenantId, tenantId);
        return this.list(queryWrapper);
    }

    @Override
    public boolean deleteByTenantId(String tenantId) {
        QueryWrapper<TenantLinkEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TenantLinkEntity::getTenantId, tenantId);
        return this.remove(queryWrapper);
    }
}
