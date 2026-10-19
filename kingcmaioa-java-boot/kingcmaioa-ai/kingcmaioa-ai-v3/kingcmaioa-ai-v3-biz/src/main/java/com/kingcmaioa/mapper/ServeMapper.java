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
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.ServeEntity;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.Date;
import java.util.List;

/**
 * 智能服务
 *
 */
@Mapper
public interface ServeMapper extends SuperMapper<ServeEntity> {
    
    default List<ServeEntity> getList(Page page) {
        QueryWrapper<ServeEntity> queryWrapper = new QueryWrapper<>();
        String keyword = page.getKeyword();
        if (StringUtils.isNotEmpty(keyword)) {
            queryWrapper.lambda()
                    .and(t -> t.like(ServeEntity::getFullName, keyword)
                            .or()
                            .like(ServeEntity::getEnCode, keyword)
                            .or()
                            .like(ServeEntity::getDescription, keyword));
        }
        queryWrapper.lambda().orderByAsc(ServeEntity::getType).orderByDesc(ServeEntity::getCreatorTime);
        return this.selectList(queryWrapper);
    }
    
    default List<ServeEntity> selector(List<Integer> typeList) {
        QueryWrapper<ServeEntity> queryWrapper = new QueryWrapper<>();
        if (CollUtil.isNotEmpty(typeList)) {
            queryWrapper.lambda().in(ServeEntity::getType, typeList);
        }
        queryWrapper.lambda().orderByAsc(ServeEntity::getType).orderByDesc(ServeEntity::getCreatorTime);
        return this.selectList(queryWrapper);
    }
    
    default boolean isExistByEnCode(String enCode, String id) {
        QueryWrapper<ServeEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ServeEntity::getEnCode, enCode);
        if (!StringUtils.isEmpty(id)) {
            queryWrapper.lambda().ne(ServeEntity::getId, id);
        }
        return this.selectCount(queryWrapper) > 0;
    }
    
    default ServeEntity getInfo(String id) {
        QueryWrapper<ServeEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ServeEntity::getId, StringUtils.isEmpty(id) ? "" : id);
        ServeEntity entity = this.selectOne(queryWrapper);
        if (entity == null) {
            throw new DataException(MsgCode.FA001.get());
        }
        return entity;
    }
    
    default void create(ServeEntity entity) {
        UserInfo userInfo = UserProvider.getUser();
        if (StringUtils.isEmpty(entity.getId())) {
            entity.setId(RandomUtil.uuId());
        }
        entity.setCreatorUserId(userInfo.getUserId());
        entity.setCreatorTime(new Date());
        this.insert(entity);
    }
    
    default void update(String id, ServeEntity entity) {
        UserInfo userInfo = UserProvider.getUser();
        entity.setId(id);
        entity.setLastModifyUserId(userInfo.getUserId());
        entity.setLastModifyTime(new Date());
        this.updateById(entity);
    }
    
}
