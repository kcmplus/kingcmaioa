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
import com.kingcmaioa.entity.TenantSocialsEntity;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.mapper.TenantSocialsMapper;
import com.kingcmaioa.service.TenantSocialsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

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
public class TenantSocialsServiceImpl extends SuperServiceImpl<TenantSocialsMapper, TenantSocialsEntity> implements TenantSocialsService {


    @Override
    public List<TenantSocialsEntity> getByUserIdAndTenantIdAndType(String userId, String tenantId, String socialType) {
        QueryWrapper<TenantSocialsEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TenantSocialsEntity::getUserId, userId);
        queryWrapper.lambda().eq(TenantSocialsEntity::getTenantId, tenantId);
        queryWrapper.lambda().eq(TenantSocialsEntity::getSocialType, socialType);
        return this.list(queryWrapper);
    }

    @Override
    public List<TenantSocialsEntity> getBySocialsId(String socialsId) {
        QueryWrapper<TenantSocialsEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TenantSocialsEntity::getSocialId, socialsId);
        return this.list(queryWrapper);
    }
}
