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
import com.kingcmaioa.base.entity.DataTypeEntity;
import com.kingcmaioa.util.StringUtil;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 基准数据类型Mapper
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.1.0
 * @copyright 高玥贸易有限公司
 * @date 2026-03-18
 */
@Mapper
public interface DataTypeMapper extends SuperMapper<DataTypeEntity> {
    
    //列表
    default List<DataTypeEntity> getList() {
        QueryWrapper<DataTypeEntity> queryWrapper = new QueryWrapper<>();
        // 排序
        queryWrapper.lambda()
                .orderByAsc(DataTypeEntity::getType)
                .orderByAsc(DataTypeEntity::getSortCode)
                .orderByAsc(DataTypeEntity::getCreatorTime);
        return this.selectList(queryWrapper);
    }
    
    // 全部数据
    default List<DataTypeEntity> getListAll() {
        QueryWrapper<DataTypeEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .orderByAsc(DataTypeEntity::getType)
                .orderByAsc(DataTypeEntity::getSortCode)
                .orderByAsc(DataTypeEntity::getCreatorTime);
        return selectList(queryWrapper);
    }
    
    default boolean existByEncode(String id, String enCode) {
        QueryWrapper<DataTypeEntity> queryWrapper = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(id)) {
            queryWrapper.lambda().ne(DataTypeEntity::getId, id);
        }
        queryWrapper.lambda().eq(DataTypeEntity::getEnCode, enCode);
        List<DataTypeEntity> list = this.selectList(queryWrapper);
        return !list.isEmpty();
    }
    
    default boolean existByName(String id, String fullName) {
        QueryWrapper<DataTypeEntity> queryWrapper = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(id)) {
            queryWrapper.lambda().ne(DataTypeEntity::getId, id);
        }
        queryWrapper.lambda().eq(DataTypeEntity::getFullName, fullName);
        List<DataTypeEntity> list = this.selectList(queryWrapper);
        return !list.isEmpty();
    }
}
