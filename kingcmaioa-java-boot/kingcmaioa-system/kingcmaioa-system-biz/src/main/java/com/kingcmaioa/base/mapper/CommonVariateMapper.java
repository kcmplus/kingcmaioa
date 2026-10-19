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
import com.kingcmaioa.base.entity.CommonVariate;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CommonVariateMapper extends SuperMapper<CommonVariate> {
    
    default List<CommonVariate> getList(boolean b) {
        QueryWrapper<CommonVariate> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(SuperExtendEntity.SuperExtendDEEntity::getEnabledMark, b ? 1 : 0);
        wrapper.lambda().orderByDesc(SuperExtendEntity.SuperExtendDEEntity::getCreatorTime);
        return selectList(wrapper);
    }
    
    default List<CommonVariate> getByEnCode(List<String> enCodeList) {
        QueryWrapper<CommonVariate> wrapper = new QueryWrapper<>();
        wrapper.lambda().in(CommonVariate::getField, enCodeList);
        return selectList(wrapper);
    }
    
    default List<CommonVariate> getByIds(List<String> ids) {
        QueryWrapper<CommonVariate> wrapper = new QueryWrapper<>();
        wrapper.lambda().in(CommonVariate::getId, ids);
        return selectList(wrapper);
    }
}
