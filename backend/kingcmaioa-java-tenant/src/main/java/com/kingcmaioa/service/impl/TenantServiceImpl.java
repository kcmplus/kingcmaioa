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
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.config.EnvironmentConfig;
import com.kingcmaioa.entity.TenantEntity;
import com.kingcmaioa.entity.TenantLinkEntity;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.database.util.DataSourceUtil;
import com.kingcmaioa.mapper.TenantMapper;
import com.kingcmaioa.model.PaginationTenant;
import com.kingcmaioa.model.TenantDeForm;
import com.kingcmaioa.model.TenantLinkModel;
import com.kingcmaioa.service.TenantLinkService;
import com.kingcmaioa.service.TenantService;
import com.kingcmaioa.util.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.function.Consumer;

/**
 * baseTenant
 * 版本： V3.1.0
 * 版权： 高玥贸易有限公司（https://www.kcm123.com）
 * 作者： KINGCMAIOA开发平台组
 * 日期： 2020-12-17 16:09:07
 */
@Service
@Slf4j
public class TenantServiceImpl extends SuperServiceImpl<TenantMapper, TenantEntity> implements TenantService {

    @Autowired
    private DataSourceUtil dbValue;

    @Autowired
    private TenantLinkService tenantLinkService;
    @Autowired
    private SsoUtil ssoUtil;
    @Autowired
    private EnvironmentConfig environmentConfig;

    @Override
    public List<TenantEntity> getList(PaginationTenant tenantPage) {
        QueryWrapper<TenantEntity> queryWrapper = new QueryWrapper<>();
        // 关键字
        if (StringUtils.isNotEmpty(tenantPage.getKeyword())) {
            queryWrapper.lambda().and(
                    t -> t.like(TenantEntity::getFullName, tenantPage.getKeyword())
                            .or().like(TenantEntity::getEnCode, tenantPage.getKeyword())
            );
        }
        // 类型
        if (tenantPage.getType() != null) {
            queryWrapper.lambda().eq(TenantEntity::getType, tenantPage.getType());
        }
        // 状态
        if (tenantPage.getEnabledMark() != null) {
            queryWrapper.lambda().eq(TenantEntity::getEnabledMark, tenantPage.getEnabledMark());
        }
        // 时间
        if (tenantPage.getStartTime() != null && tenantPage.getEndTime() != null) {
            queryWrapper.lambda().between(TenantEntity::getStartTime, new Date(tenantPage.getStartTime()), new Date(tenantPage.getEndTime()));
        }
        // 过期时间
        if (tenantPage.getExpiresStartTime() != null && tenantPage.getExpiresEndTime() != null) {
            queryWrapper.lambda().between(TenantEntity::getEndTime, new Date(tenantPage.getExpiresStartTime()), new Date(tenantPage.getExpiresEndTime()));
        }
        queryWrapper.lambda().orderByAsc(TenantEntity::getSortCode).orderByDesc(TenantEntity::getCreatorTime);
        Page<TenantEntity> page = new Page<>(tenantPage.getCurrentPage(), tenantPage.getPageSize());
        IPage<TenantEntity> iPage = this.page(page, queryWrapper);
        return tenantPage.setData(iPage.getRecords(), iPage.getTotal());
    }

    @Override
    public TenantEntity getInfo(String id) {
        QueryWrapper<TenantEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TenantEntity::getId, id);
        return this.getOne(queryWrapper);
    }

    @Override
    public TenantEntity getInfoByEnCode(String enCode, String id) {
        QueryWrapper<TenantEntity> queryWrapper = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(id)) {
            queryWrapper.lambda().ne(TenantEntity::getId, id);
        }
        queryWrapper.lambda().eq(TenantEntity::getEnCode, enCode);
        return this.getOne(queryWrapper);
    }

    @Override
    public TenantEntity getInfoByFullName(String fullName, String id) {
        QueryWrapper<TenantEntity> queryWrapper = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(id)) {
            queryWrapper.lambda().ne(TenantEntity::getId, id);
        }
        queryWrapper.lambda().eq(TenantEntity::getFullName, fullName);
        return this.getOne(queryWrapper);
    }

    @Override
    @Transactional
    public void create(TenantEntity entity, List<TenantLinkModel> linkList) {
        entity.setId(RandomUtil.uuId());
        for (TenantLinkModel model : linkList) {
            TenantLinkEntity linkEntity = JsonUtil.getJsonToBean(model, TenantLinkEntity.class);
            linkEntity.setTenantId(entity.getId());
            tenantLinkService.create(linkEntity);
        }
        this.save(entity);
    }

    @Override
    @Transactional
    public boolean update(String id, TenantEntity entity, List<TenantLinkModel> linkList) {
        entity.setId(id);
        // 删除已有的数据连接
        tenantLinkService.deleteByTenantId(id);
        for (TenantLinkModel model : linkList) {
            TenantLinkEntity linkEntity = JsonUtil.getJsonToBean(model, TenantLinkEntity.class);
            linkEntity.setTenantId(id);
            tenantLinkService.create(linkEntity);
        }
        return this.updateById(entity);
    }

    @Override
    public boolean createDb(String dbName) {
        boolean flag = CreateDataUtil.createData(dbValue, environmentConfig.getDbInit(), dbName,environmentConfig.getFile(),ssoUtil,null, null);
        return flag;
    }
    @Override
    public boolean createDb(String dbName, String tenantId, Consumer<String> dbNameCallback) {
        boolean flag = CreateDataUtil.createData(dbValue, environmentConfig.getDbInit(), dbName,environmentConfig.getFile(),ssoUtil,tenantId, dbNameCallback);
        return flag;
    }

    @Override
    public boolean createColumnDb(String dbName, String tenantId) {
        boolean flag = CreateDataUtil.createColumnData(dbValue, environmentConfig.getColumnDbName(), environmentConfig.getDbInit(), dbName, ssoUtil, tenantId);
        return flag;
    }

    @Override
    public void deleteColumnData(TenantEntity entity, TenantDeForm deForm) {
        if (entity != null) {
            if ("1".equals(String.valueOf(String.valueOf(deForm.getIsClear())))) {
                CreateDataUtil.deleteColumnData(dbValue, entity.getDbName(), environmentConfig.getDbInit());
            }
            this.removeById(entity.getId());
        }
    }

    @Override
    public boolean delete(TenantEntity entity) {
        return this.removeById(entity.getId());
    }

    @Override
    public void delete(TenantEntity entity, TenantDeForm deForm) {
        if (entity != null) {
            if ("1".equals(String.valueOf(deForm))) {
                CreateDataUtil.deleteDatabase(dbValue, entity.getDbName());
            }
            this.removeById(entity.getId());
        }
    }
}
