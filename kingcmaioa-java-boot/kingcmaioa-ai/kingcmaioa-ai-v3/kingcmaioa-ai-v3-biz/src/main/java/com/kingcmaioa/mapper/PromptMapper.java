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
import com.kingcmaioa.entity.PromptEntity;
import com.kingcmaioa.model.prompt.PromptPage;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 *
 * 提示词库
 *
 */
@Mapper
public interface PromptMapper extends SuperMapper<PromptEntity> {
    
    default List<PromptEntity> getList(PromptPage pagination) {
        UserInfo userInfo = UserProvider.getUser();
        QueryWrapper<PromptEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().select(PromptEntity::getId, PromptEntity::getFullName, PromptEntity::getDescription);
        String keyword = pagination.getKeyword();
        if (StringUtils.isNotEmpty(keyword)) {
            queryWrapper.lambda()
                    .and(t -> t.like(PromptEntity::getDescription, keyword)
                            .or()
                            .like(PromptEntity::getFullName, keyword));
        }
        Integer type = pagination.getType();
        if (ObjectUtil.isNotEmpty(type)) {
            if (Objects.equals(1, type)) {
                queryWrapper.lambda().eq(PromptEntity::getCreatorUserId, userInfo.getUserId());
            }
            queryWrapper.lambda().eq(PromptEntity::getType, type);
        }
        queryWrapper.lambda().orderByDesc(PromptEntity::getCreatorTime);
        return this.selectList(queryWrapper);
    }
    
    default PromptEntity getInfo(String id) {
        if (StringUtils.isEmpty(id)) {
            return null;
        }
        QueryWrapper<PromptEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PromptEntity::getId, id);
        return this.selectOne(queryWrapper);
    }
    
    default void create(PromptEntity entity) {
        UserInfo userInfo = UserProvider.getUser();
        if (StringUtils.isEmpty(entity.getId())) {
            entity.setId(RandomUtil.uuId());
        }
        entity.setCreatorUserId(userInfo.getUserId());
        entity.setCreatorTime(new Date());
        entity.setType(1);
        entity.setSortCode(0L);
        this.insertOrUpdate(entity);
    }
    
    default boolean isExistByFullName(String fullName, String id) {
        UserInfo userInfo = UserProvider.getUser();
        QueryWrapper<PromptEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PromptEntity::getFullName, fullName);
        queryWrapper.lambda().eq(PromptEntity::getType, 1);
        queryWrapper.lambda().eq(PromptEntity::getCreatorUserId, userInfo.getUserId());
        if (!StringUtils.isEmpty(id)) {
            queryWrapper.lambda().ne(PromptEntity::getId, id);
        }
        return this.selectCount(queryWrapper) > 0;
    }
    
    default void update(String id, PromptEntity entity) {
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
    
}
