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

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.kingcmaioa.base.entity.DataTypeEntity;
import com.kingcmaioa.base.entity.DataTypeRelationEntity;
import com.kingcmaioa.base.model.relation.DataTypeRelationPage;
import com.kingcmaioa.util.StringUtil;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 数据库字段类型映射Mapper
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.1.0
 * @copyright 高玥贸易有限公司
 * @date 2026-03-18
 */
@Mapper
public interface DataTypeRelationMapper extends SuperMapper<DataTypeRelationEntity> {
    
    //列表
    default List<DataTypeRelationEntity> getList(DataTypeRelationPage relationPage) {
        MPJLambdaWrapper<DataTypeRelationEntity> wrapper = JoinWrappers.lambda(DataTypeRelationEntity.class)
                .selectAll(DataTypeRelationEntity.class)
                .leftJoin(DataTypeEntity.class, DataTypeEntity::getId, DataTypeRelationEntity::getTypeId);
        if (StringUtil.isNotEmpty(relationPage.getKeyword())) {
            wrapper.and(t -> {
                t.like(DataTypeRelationEntity::getEnCode, relationPage.getKeyword())
                        .or()
                        .like(DataTypeEntity::getEnCode, relationPage.getKeyword())
                        .or()
                        .like(DataTypeEntity::getFullName, relationPage.getKeyword());
            });
        }
        if (StringUtil.isNotEmpty(relationPage.getBaseId())) {
            wrapper.eq(DataTypeRelationEntity::getBaseId, relationPage.getBaseId());
        }
        // 排序
        wrapper.orderByAsc(DataTypeRelationEntity::getType)
                .orderByAsc(DataTypeRelationEntity::getSortCode)
                .orderByAsc(DataTypeRelationEntity::getCreatorTime);
        Page<DataTypeRelationEntity> page = new Page<>(relationPage.getCurrentPage(), relationPage.getPageSize());
        IPage<DataTypeRelationEntity> iPage = this.selectJoinPage(page, DataTypeRelationEntity.class, wrapper);
        return relationPage.setData(iPage.getRecords(), page.getTotal());
    }
    
    // 全部数据
    default List<DataTypeRelationEntity> getListAll() {
        QueryWrapper<DataTypeRelationEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .orderByAsc(DataTypeRelationEntity::getType)
                .orderByAsc(DataTypeRelationEntity::getSortCode)
                .orderByAsc(DataTypeRelationEntity::getCreatorTime);
        return selectList(queryWrapper);
    }
    
    default boolean existByEncode(String id, String enCode, String baseId) {
        QueryWrapper<DataTypeRelationEntity> queryWrapper = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(id)) {
            queryWrapper.lambda().ne(DataTypeRelationEntity::getId, id);
        }
        queryWrapper.lambda().eq(DataTypeRelationEntity::getEnCode, enCode);
        queryWrapper.lambda().eq(DataTypeRelationEntity::getBaseId, baseId);
        List<DataTypeRelationEntity> list = this.selectList(queryWrapper);
        return !list.isEmpty();
    }
    
    //根据typeId查询列表
    default List<DataTypeRelationEntity> getListByTypeId(String typeId) {
        QueryWrapper<DataTypeRelationEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DataTypeRelationEntity::getTypeId, typeId);
        return this.selectList(queryWrapper);
    }
}
