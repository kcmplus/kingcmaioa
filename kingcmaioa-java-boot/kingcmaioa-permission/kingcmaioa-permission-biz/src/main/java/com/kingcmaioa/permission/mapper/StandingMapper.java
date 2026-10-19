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
package com.kingcmaioa.permission.mapper;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.toolkit.SqlHelper;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.permission.entity.StandingEntity;
import com.kingcmaioa.permission.model.standing.StandingPagination;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collections;
import java.util.List;

/**
 * 身份管理mapper
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.0.0
 * @copyright 高玥贸易有限公司
 * @date 2025/3/4 18:22:19
 */
@Mapper
public interface StandingMapper extends SuperMapper<StandingEntity> {
    
    default List<StandingEntity> getList(StandingPagination pagination) {
        boolean flag = false;
        QueryWrapper<StandingEntity> queryWrapper = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            flag = true;
            queryWrapper.lambda()
                    .and(t -> t.like(StandingEntity::getFullName, pagination.getKeyword())
                            .or()
                            .like(StandingEntity::getEnCode, pagination.getKeyword()));
        }
        //排序
        queryWrapper.lambda().orderByAsc(StandingEntity::getSortCode).orderByAsc(StandingEntity::getCreatorTime);
        if (flag) {
            queryWrapper.lambda().orderByDesc(StandingEntity::getLastModifyTime);
        }
        return this.selectList(queryWrapper);
    }
    
    default void crete(StandingEntity entity) {
        entity.setId(RandomUtil.uuId());
        entity.setCreatorUserId(UserProvider.getUser().getUserId());
        entity.setCreatorTime(DateUtil.getNowDate());
        entity.setIsSystem(2);
        entity.setEnabledMark(1);
        this.insert(entity);
    }
    
    default Boolean update(String id, StandingEntity entity) {
        entity.setId(id);
        entity.setLastModifyUserId(UserProvider.getUser().getUserId());
        entity.setLastModifyTime(DateUtil.getNowDate());
        entity.setEnabledMark(1);
        return SqlHelper.retBool(this.updateById(entity));
    }
    
    default StandingEntity getInfo(String id) {
        return this.selectById(id);
    }
    
    default Boolean isExistByFullName(String fullName, String id) {
        QueryWrapper<StandingEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StandingEntity::getFullName, fullName);
        if (!StringUtil.isEmpty(id)) {
            queryWrapper.lambda().ne(StandingEntity::getId, id);
        }
        return this.selectCount(queryWrapper) > 0;
    }
    
    default Boolean isExistByEnCode(String enCode, String id) {
        if (StringUtil.isEmpty(enCode)) {
            return false;
        }
        QueryWrapper<StandingEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StandingEntity::getEnCode, enCode);
        if (!StringUtil.isEmpty(id)) {
            queryWrapper.lambda().ne(StandingEntity::getId, id);
        }
        return this.selectCount(queryWrapper) > 0;
    }
    
    default List<StandingEntity> getListByIds(List<String> idList) {
        if (CollUtil.isEmpty(idList)) {
            return Collections.emptyList();
        }
        QueryWrapper<StandingEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(StandingEntity::getId, idList);
        queryWrapper.lambda().eq(StandingEntity::getEnabledMark, 1);
        queryWrapper.lambda().orderByAsc(StandingEntity::getSortCode).orderByAsc(StandingEntity::getCreatorTime);
        return this.selectList(queryWrapper);
    }
}
