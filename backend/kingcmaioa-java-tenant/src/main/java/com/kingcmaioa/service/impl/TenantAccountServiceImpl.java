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
import com.kingcmaioa.entity.TenantAccountEntity;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.mapper.TenantAccountMapper;
import com.kingcmaioa.model.user.PaginationTenantAccount;
import com.kingcmaioa.service.TenantAccountService;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.Md5Util;
import com.kingcmaioa.util.RandomUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

import static com.kingcmaioa.util.Constants.ADMIN_KEY;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 9:47
 */
@Service
public class TenantAccountServiceImpl extends SuperServiceImpl<TenantAccountMapper, TenantAccountEntity> implements TenantAccountService {


    @Override
    public List<TenantAccountEntity> getList(PaginationTenantAccount pagination){
        QueryWrapper<TenantAccountEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().ne(TenantAccountEntity::getAccount,ADMIN_KEY);
        if(StringUtils.isNotEmpty(pagination.getKeyword())){
            queryWrapper.lambda().and(
                    t -> t.like(TenantAccountEntity::getAccount, pagination.getKeyword())
                    .or().like(TenantAccountEntity::getRealname, pagination.getKeyword())
                    .or().like(TenantAccountEntity::getMobilePhone, pagination.getKeyword())
            );
        }
        if (pagination.getGender() != null) {
            queryWrapper.lambda().eq(TenantAccountEntity::getGender, pagination.getGender());
        }
        if (pagination.getEnabledMark() != null) {
            queryWrapper.lambda().eq(TenantAccountEntity::getEnabledMark, pagination.getEnabledMark());
        }
        if (pagination.getStartTime() != null && pagination.getEndTime() != null) {
            queryWrapper.lambda().between(TenantAccountEntity::getCreatorTime, new Date(pagination.getStartTime()), new Date(pagination.getEndTime()));
        }
        if (pagination.getLastModifyStartTime() != null && pagination.getLastModifyEndTime() != null) {
            queryWrapper.lambda().between(TenantAccountEntity::getLastModifyTime, new Date(pagination.getLastModifyStartTime()), new Date(pagination.getLastModifyEndTime()));
        }
        queryWrapper.lambda().orderByAsc(TenantAccountEntity::getSortCode).orderByDesc(TenantAccountEntity::getCreatorTime);
        Page<TenantAccountEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<TenantAccountEntity> userPage = this.page(page, queryWrapper);
        return pagination.setData(userPage.getRecords(), page.getTotal());
    }

    @Override
    public TenantAccountEntity getInfo(String id){
        QueryWrapper<TenantAccountEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TenantAccountEntity::getId, id);
        return this.getOne(queryWrapper);
    }

    @Override
    @Transactional
    public void create(TenantAccountEntity entity){
        entity.setId(RandomUtil.uuId());
        entity.setCreatorTime(DateUtil.getNowDate());
        entity.setPassword(Md5Util.getStringMd5("e10adc3949ba59abbe56e057f20f883e"));
        this.save(entity);
    }

    @Override
    @Transactional
    public void update(String id, TenantAccountEntity entity){
        entity.setId(id);
        entity.setLastModifyTime(DateUtil.getNowDate());
        this.updateById(entity);
    }

    @Override
    public void delete(TenantAccountEntity entity) {
        if (entity != null) {
            this.removeById(entity.getId());
        }
    }

    @Override
    public TenantAccountEntity getInfoByAccount(String account){
        QueryWrapper<TenantAccountEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TenantAccountEntity::getAccount, account);
        return this.getOne(queryWrapper);
    }
}
