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
import com.kingcmaioa.entity.TenantLogEntity;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.mapper.TenantLogMapper;
import com.kingcmaioa.service.TenantLogService;
import com.kingcmaioa.util.IpUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.ServletUtil;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * baseTenantlog
 * 版本： V3.1.0
 * 版权： 高玥贸易有限公司（https://www.kcm123.com）
 * 作者： KINGCMAIOA开发平台组
 * 日期： 2020-12-17 16:43:00
 */
@Service
public class TenantLogServiceImpl extends SuperServiceImpl<TenantLogMapper, TenantLogEntity> implements TenantLogService {

    @Override
    public TenantLogEntity getInfo(String id) {
        QueryWrapper<TenantLogEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TenantLogEntity::getId, id);
        return this.getOne(queryWrapper);
    }

    @Override
    public void create(TenantLogEntity entity) {
        entity.setId(RandomUtil.uuId());
        this.save(entity);
    }

    @Override
    public boolean update(String id, TenantLogEntity entity) {
        entity.setId(id);
        return this.updateById(entity);
    }

    @Override
    public void delete(TenantLogEntity entity) {
        if (entity != null) {
            this.removeById(entity.getId());
        }
    }

    @Override
    public void logAsync(String id, String encode) {
        TenantLogEntity entity = new TenantLogEntity();
        entity.setId(RandomUtil.uuId());
        entity.setLoginIpaddress(IpUtil.getIpAddr());
        entity.setTenantId(id);
        entity.setLoginAccount(encode);
        entity.setLoginIpaddressName(IpUtil.getIpCity(IpUtil.getIpAddr()));
        entity.setLoginTime(new Date());
        entity.setDescription("java:"+ ServletUtil.getUserAgent());
        this.save(entity);
    }
}
