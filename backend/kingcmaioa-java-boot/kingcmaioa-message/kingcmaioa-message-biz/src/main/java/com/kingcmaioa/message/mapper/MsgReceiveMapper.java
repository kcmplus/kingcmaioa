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
package com.kingcmaioa.message.mapper;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.kingcmaioa.base.entity.BusinessCategoryEntity;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.base.model.businesscategory.ReceiveVo;
import com.kingcmaioa.message.entity.MsgReceiveEntity;
import com.kingcmaioa.util.StringUtil;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * @author YinMai
 */
@Mapper
public interface MsgReceiveMapper extends SuperMapper<MsgReceiveEntity> {
    
    default List<ReceiveVo> getListByCategoryList(List<String> categoryIds) {
        if (categoryIds == null || categoryIds.isEmpty()) {
            return Collections.emptyList();
        }
        MPJLambdaWrapper<MsgReceiveEntity> wrapper = new MPJLambdaWrapper<>();
        wrapper.leftJoin(BusinessCategoryEntity.class, BusinessCategoryEntity::getId, MsgReceiveEntity::getCategory);
        wrapper.in(MsgReceiveEntity::getCategory, categoryIds);
        wrapper.selectAs(MsgReceiveEntity::getCategory, ReceiveVo::getCategory);
        wrapper.selectAs(MsgReceiveEntity::getConfigJson, ReceiveVo::getChannels);
        wrapper.selectAs(BusinessCategoryEntity::getFullName, ReceiveVo::getCategoryName);
        wrapper.selectAs(MsgReceiveEntity::getId, ReceiveVo::getId);
        wrapper.selectAs(MsgReceiveEntity::getEnabledMark, ReceiveVo::getEnabledMark);
        
        return selectJoinList(ReceiveVo.class, wrapper);
    }
    
    default List<ReceiveVo> getListByCreateUser(String id) {
        MPJLambdaWrapper<MsgReceiveEntity> wrapper = new MPJLambdaWrapper<>();
        wrapper.leftJoin(BusinessCategoryEntity.class, BusinessCategoryEntity::getId, MsgReceiveEntity::getCategory);
        wrapper.eq(MsgReceiveEntity::getCreatorUserId, id);
        wrapper.eq(MsgReceiveEntity::getType, 1);
        wrapper.selectAs(MsgReceiveEntity::getCategory, ReceiveVo::getCategory);
        wrapper.selectAs(MsgReceiveEntity::getConfigJson, ReceiveVo::getChannels);
        wrapper.selectAs(BusinessCategoryEntity::getFullName, ReceiveVo::getCategoryName);
        wrapper.selectAs(MsgReceiveEntity::getId, ReceiveVo::getId);
        wrapper.selectAs(MsgReceiveEntity::getEnabledMark, ReceiveVo::getEnabledMark);
        return selectJoinList(ReceiveVo.class, wrapper);
    }
    
    default List<ReceiveVo> getListByType(Integer type) {
        MPJLambdaWrapper<MsgReceiveEntity> wrapper = new MPJLambdaWrapper<>();
        wrapper.leftJoin(BusinessCategoryEntity.class, BusinessCategoryEntity::getId, MsgReceiveEntity::getCategory);
        wrapper.eq(MsgReceiveEntity::getType, type);
        wrapper.selectAs(MsgReceiveEntity::getCategory, ReceiveVo::getCategory);
        wrapper.selectAs(MsgReceiveEntity::getConfigJson, ReceiveVo::getChannels);
        wrapper.selectAs(BusinessCategoryEntity::getFullName, ReceiveVo::getCategoryName);
        wrapper.selectAs(MsgReceiveEntity::getId, ReceiveVo::getId);
        wrapper.selectAs(MsgReceiveEntity::getEnabledMark, ReceiveVo::getEnabledMark);
        return selectJoinList(ReceiveVo.class, wrapper);
    }
    
    default List<MsgReceiveEntity> getList(Integer type, String category, List<String> userList) {
        LambdaQueryWrapper<MsgReceiveEntity> wrapper = new LambdaQueryWrapper<>();
        if (!Objects.isNull(type)) {
            wrapper.eq(MsgReceiveEntity::getType, type);
        }
        if (StringUtil.isNotEmpty(category)) {
            wrapper.eq(MsgReceiveEntity::getCategory, category);
        }
        if (CollUtil.isNotEmpty(userList)) {
            wrapper.in(MsgReceiveEntity::getCreatorUserId, userList);
        }
        return selectList(wrapper);
    }
}
