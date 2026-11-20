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
package com.kingcmaioa.base.mapper;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.entity.DataSetEntity;
import com.kingcmaioa.base.model.dataset.DataSetPagination;
import com.kingcmaioa.util.StringUtil;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author KINGCMAIOA开发平台组
 * @version v5.0.0
 * @copyright 高玥贸易有限公司
 * @date 2024/5/7 9:15:22
 */
@Mapper
public interface DataSetMapper extends SuperMapper<DataSetEntity> {
    
    default List<DataSetEntity> getList(DataSetPagination pagination) {
        QueryWrapper<DataSetEntity> queryWrapper = new QueryWrapper<>();
        boolean flag = false;
        if (!StringUtil.isEmpty(pagination.getKeyword())) {
            flag = true;
            queryWrapper.lambda()
                    .and(t -> t.like(DataSetEntity::getFullName, pagination.getKeyword())
                            .or()
                            .like(DataSetEntity::getEnCode, pagination.getKeyword()));
        }
        if (StringUtil.isNotEmpty(pagination.getCategory())) {
            queryWrapper.lambda().eq(DataSetEntity::getCategory, pagination.getCategory());
        }
        if (Objects.nonNull(pagination.getReturnType())) {
            queryWrapper.lambda().eq(DataSetEntity::getReturnType, pagination.getReturnType());
        }
        if (Objects.nonNull(pagination.getType())) {
            queryWrapper.lambda().eq(DataSetEntity::getType, pagination.getType());
        }
        if (Objects.nonNull(pagination.getEnabledMark())) {
            queryWrapper.lambda().eq(DataSetEntity::getEnabledMark, pagination.getEnabledMark());
        }
        queryWrapper.lambda().orderByAsc(DataSetEntity::getSortCode).orderByDesc(DataSetEntity::getCreatorTime);
        if (flag) {
            queryWrapper.lambda().orderByDesc(DataSetEntity::getLastModifyTime);
        }
        Page<DataSetEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<DataSetEntity> iPage = this.selectPage(page, queryWrapper);
        return pagination.setData(iPage.getRecords(), iPage.getTotal());
    }
    
    default List<DataSetEntity> getList(List<String> ids) {
        if (CollUtil.isEmpty(ids)) {
            return new ArrayList<>();
        }
        QueryWrapper<DataSetEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(DataSetEntity::getId, ids);
        return this.selectList(queryWrapper);
    }
    
    default List<DataSetEntity> getList(boolean enabled) {
        QueryWrapper<DataSetEntity> queryWrapper = new QueryWrapper<>();
        if (enabled) {
            queryWrapper.lambda().eq(DataSetEntity::getEnabledMark, 1);
        }
        queryWrapper.lambda().orderByAsc(DataSetEntity::getSortCode).orderByDesc(DataSetEntity::getCreatorTime);
        return this.selectList(queryWrapper);
    }
    
    default boolean isExist(String id, String fullName, String enCode) {
        QueryWrapper<DataSetEntity> queryWrapper = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(fullName)) {
            queryWrapper.lambda().eq(DataSetEntity::getFullName, fullName);
        }
        if (StringUtil.isNotEmpty(enCode)) {
            queryWrapper.lambda().eq(DataSetEntity::getEnCode, enCode);
        }
        if (StringUtil.isNotEmpty(id)) {
            queryWrapper.lambda().ne(DataSetEntity::getId, id);
        }
        return this.selectCount(queryWrapper) > 0;
    }
    
    default DataSetEntity getByEnCode(String enCode) {
        QueryWrapper<DataSetEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DataSetEntity::getEnCode, enCode);
        queryWrapper.lambda().eq(DataSetEntity::getEnabledMark, 1);
        List<DataSetEntity> dataSetEntities = this.selectList(queryWrapper);
        return dataSetEntities.isEmpty() ? null : dataSetEntities.get(0);
    }
}
