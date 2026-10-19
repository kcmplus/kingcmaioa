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

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.ModelEntity;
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
 * 模型
 *
 */
@Mapper
public interface ModelMapper extends SuperMapper<ModelEntity> {
    
    default List<ModelEntity> getList(List<String> supplierIdList) {
        QueryWrapper<ModelEntity> queryWrapper = new QueryWrapper<>();
        if (CollUtil.isNotEmpty(supplierIdList)) {
            queryWrapper.lambda().in(ModelEntity::getSupplierId, supplierIdList);
        }
        return this.selectList(queryWrapper);
    }
    
    default List<ModelEntity> getList(SupplierPagination pagination) {
        QueryWrapper<ModelEntity> queryWrapper = new QueryWrapper<>();
        List<String> supplierIdList = pagination.getSupplierIdList();
        if (CollUtil.isNotEmpty(supplierIdList)) {
            queryWrapper.lambda().in(ModelEntity::getSupplierId, supplierIdList);
        }
        Integer enabledMark = pagination.getEnabledMark();
        if (ObjectUtil.isNotEmpty(enabledMark)) {
            queryWrapper.lambda().eq(ModelEntity::getEnabledMark, enabledMark);
        }
        String type = pagination.getType();
        if (StringUtils.isNotEmpty(type)) {
            queryWrapper.lambda().like(ModelEntity::getType, type);
        }
        queryWrapper.lambda().orderByAsc(ModelEntity::getSortCode);
        return this.selectList(queryWrapper);
    }
    
    default ModelEntity getInfo(String id) {
        if (StringUtils.isEmpty(id)) {
            return null;
        }
        QueryWrapper<ModelEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelEntity::getId, id);
        return this.selectOne(queryWrapper);
    }
    
    default ModelEntity getEnabledMarkInfo(String id) {
        QueryWrapper<ModelEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelEntity::getId, id);
        ModelEntity model = StringUtils.isEmpty(id) ? null : this.selectOne(queryWrapper);
        if (model == null) {
            throw new DataException(MsgCode.FA001.get());
        }
        if (!Objects.equals(1, model.getEnabledMark())) {
            throw new DataException("模型未启用");
        }
        return model;
    }
    
    default void create(List<ModelEntity> list) {
        UserInfo userInfo = UserProvider.getUser();
        for (ModelEntity entity : list) {
            if (StringUtils.isEmpty(entity.getId())) {
                entity.setId(RandomUtil.uuId());
            }
            entity.setCreatorUserId(userInfo.getUserId());
            entity.setCreatorTime(new Date());
            this.insert(entity);
        }
    }
    
    default void update(List<ModelEntity> list) {
        UserInfo userInfo = UserProvider.getUser();
        for (ModelEntity entity : list) {
            entity.setLastModifyUserId(userInfo.getUserId());
            entity.setLastModifyTime(new Date());
            this.updateById(entity);
        }
    }
    
    default void delete(List<String> idList) {
        if (CollUtil.isNotEmpty(idList)) {
            QueryWrapper<ModelEntity> wrapper = new QueryWrapper<>();
            wrapper.lambda().select(ModelEntity::getId);
            wrapper.lambda().in(ModelEntity::getId, idList);
            this.deleteByIds(this.selectList(wrapper));
        }
    }
    
    default void delete(String supplierId) {
        if (StringUtils.isNotEmpty(supplierId)) {
            QueryWrapper<ModelEntity> wrapper = new QueryWrapper<>();
            wrapper.lambda().select(ModelEntity::getId);
            wrapper.lambda().eq(ModelEntity::getSupplierId, supplierId);
            this.deleteByIds(this.selectList(wrapper));
        }
    }
    
}
