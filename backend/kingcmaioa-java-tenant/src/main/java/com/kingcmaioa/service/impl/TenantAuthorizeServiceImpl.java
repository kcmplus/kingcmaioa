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
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.TenantAuthorizeEntity;
import com.kingcmaioa.entity.TenantEntity;
import com.kingcmaioa.mapper.TenantAuthorizeMapper;
import com.kingcmaioa.service.TenantAuthorizeService;
import com.kingcmaioa.service.TenantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * baseTenantlog
 * 版本： V3.1.0
 * 版权： 高玥贸易有限公司（https://www.kcm123.com）
 * 作者： KINGCMAIOA开发平台组
 * 日期： 2020-12-17 16:43:00
 */
@Service
public class TenantAuthorizeServiceImpl extends SuperServiceImpl<TenantAuthorizeMapper, TenantAuthorizeEntity> implements TenantAuthorizeService {

    @Autowired
    private TenantService tenantService;

    @Override
    @Transactional
    public boolean save(String id, List<String> ids, Map<String, Object> moduleIdsAndUrlAddress, List<String> containsUrlAddress) {
        QueryWrapper<TenantAuthorizeEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TenantAuthorizeEntity::getTenantId, id);
        this.remove(queryWrapper);
        List<TenantAuthorizeEntity> list = new ArrayList<>(ids.size());
        ids.forEach(t -> {
            TenantAuthorizeEntity entity = new TenantAuthorizeEntity();
            entity.setModuleId(t);
            Object urlAddress = moduleIdsAndUrlAddress.get(t);
            if (urlAddress != null) {
                entity.setUrlAddress(urlAddress.toString());
                if (containsUrlAddress.contains(entity.getUrlAddress())) {
                    return;
                }
            }
            entity.setTenantId(id);
            list.add(entity);
        });
        return this.saveBatch(list);
    }

    @Override
    public List<TenantAuthorizeEntity> getList(String tenantEnCode) {
        TenantEntity entity = tenantService.getInfoByEnCode(tenantEnCode, null);
        QueryWrapper<TenantAuthorizeEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TenantAuthorizeEntity::getTenantId, entity.getId());
        return this.list(queryWrapper);
    }

    @Override
    public List<String> getList(String tenantId, List<String> urlAddress) {
        if (urlAddress.size() == 0) {
            return Collections.EMPTY_LIST;
        }
        QueryWrapper<TenantAuthorizeEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TenantAuthorizeEntity::getTenantId, tenantId);
        queryWrapper.lambda().in(TenantAuthorizeEntity::getUrlAddress, urlAddress);
        return this.list(queryWrapper).stream().map(TenantAuthorizeEntity::getUrlAddress).collect(Collectors.toList());
    }

}
