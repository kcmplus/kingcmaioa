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
package com.kingcmaioa.mapper;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.SupplierEntity;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.supplier.SupplierPagination;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * 供应商
 *
 */
@Mapper
public interface SupplierMapper extends SuperMapper<SupplierEntity> {
    
    default List<SupplierEntity> getList(SupplierPagination pagination) {
        QueryWrapper<SupplierEntity> queryWrapper = new QueryWrapper<>();
        String keyword = pagination.getKeyword();
        if (StringUtils.isNotEmpty(keyword)) {
            queryWrapper.lambda()
                    .and(t -> t.like(SupplierEntity::getEnCode, keyword)
                            .or()
                            .like(SupplierEntity::getFullName, keyword));
        }
        Integer enabledMark = pagination.getEnabledMark();
        if (ObjectUtil.isNotEmpty(enabledMark)) {
            queryWrapper.lambda().eq(SupplierEntity::getEnabledMark, enabledMark);
        }
        queryWrapper.lambda().orderByDesc(SupplierEntity::getCreatorTime);
        return this.selectList(queryWrapper);
    }
    
    default List<SupplierEntity> selector(SupplierPagination page) {
        QueryWrapper<SupplierEntity> queryWrapper = new QueryWrapper<>();
        String keyword = page.getKeyword();
        if (StringUtils.isNotEmpty(keyword)) {
            queryWrapper.lambda()
                    .and(t -> t.like(SupplierEntity::getEnCode, keyword)
                            .or()
                            .like(SupplierEntity::getFullName, keyword));
        }
        Integer enabledMark = page.getEnabledMark();
        if (ObjectUtil.isNotEmpty(enabledMark)) {
            queryWrapper.lambda().eq(SupplierEntity::getEnabledMark, enabledMark);
        }
        queryWrapper.lambda().orderByDesc(SupplierEntity::getCreatorTime);
        return this.selectList(queryWrapper);
    }
    
    default SupplierEntity getInfo(String id) {
        if (StringUtils.isEmpty(id)) {
            return null;
        }
        QueryWrapper<SupplierEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SupplierEntity::getId, id);
        return this.selectOne(queryWrapper);
    }
    
    default SupplierEntity getEnabledMarkInfo(String id) {
        QueryWrapper<SupplierEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SupplierEntity::getId, id);
        SupplierEntity supplier = StringUtils.isEmpty(id) ? null : this.selectOne(queryWrapper);
        if (supplier == null) {
            throw new DataException(MsgCode.FA001.get());
        }
        if (!Objects.equals(1, supplier.getEnabledMark())) {
            throw new DataException("供应商未启用");
        }
        return supplier;
    }
    
    default void create(SupplierEntity entity) {
        UserInfo userInfo = UserProvider.getUser();
        if (StringUtils.isEmpty(entity.getId())) {
            entity.setId(RandomUtil.uuId());
        }
        entity.setCreatorUserId(userInfo.getUserId());
        entity.setCreatorTime(new Date());
        this.insertOrUpdate(entity);
    }
    
    default void update(String id, SupplierEntity entity) {
        entity.setId(id);
        UserInfo userInfo = UserProvider.getUser();
        if (StringUtils.isEmpty(entity.getId())) {
            entity.setId(RandomUtil.uuId());
        }
        entity.setLastModifyUserId(userInfo.getUserId());
        entity.setLastModifyTime(new Date());
        this.updateById(entity);
    }
    
    default void delete(String id) {
        this.deleteById(id);
    }
    
    default boolean isExistByFullName(String fullName, String id) {
        QueryWrapper<SupplierEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SupplierEntity::getFullName, fullName);
        if (!StringUtils.isEmpty(id)) {
            queryWrapper.lambda().ne(SupplierEntity::getId, id);
        }
        return this.selectCount(queryWrapper) > 0;
    }
    
    default boolean isExistByEnCode(String enCode, String id) {
        QueryWrapper<SupplierEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SupplierEntity::getEnCode, enCode);
        if (!StringUtils.isEmpty(id)) {
            queryWrapper.lambda().ne(SupplierEntity::getId, id);
        }
        return this.selectCount(queryWrapper) > 0;
    }
    
}
