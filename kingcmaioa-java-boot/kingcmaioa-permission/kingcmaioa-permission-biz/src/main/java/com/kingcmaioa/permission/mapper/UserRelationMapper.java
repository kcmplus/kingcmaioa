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
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.google.common.collect.Lists;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.constant.PermissionConst;
import com.kingcmaioa.permission.entity.UserRelationEntity;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.ibatis.annotations.Mapper;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 用户关系
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-26 上午9:18
 */
@Mapper
public interface UserRelationMapper extends SuperMapper<UserRelationEntity> {
    
    default List<UserRelationEntity> getListByUserId(String userId) {
        return getListByUserIdAll(Collections.singletonList(userId));
    }
    
    default List<UserRelationEntity> getListByUserId(String userId, String objectType) {
        QueryWrapper<UserRelationEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserRelationEntity::getUserId, userId);
        queryWrapper.lambda().eq(UserRelationEntity::getObjectType, objectType);
        return this.selectList(queryWrapper);
    }
    
    default List<UserRelationEntity> getListByUserIdAndObjType(String userId, String objectType) {
        QueryWrapper<UserRelationEntity> query = new QueryWrapper<>();
        query.lambda().in(UserRelationEntity::getUserId, userId);
        query.lambda().in(UserRelationEntity::getObjectType, objectType);
        query.lambda().orderByAsc(UserRelationEntity::getSortCode).orderByDesc(UserRelationEntity::getCreatorTime);
        return this.selectList(query);
    }
    
    default List<UserRelationEntity> getListByUserIdAll(List<String> userId) {
        if (!userId.isEmpty()) {
            QueryWrapper<UserRelationEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().in(UserRelationEntity::getUserId, userId);
            return this.selectList(queryWrapper);
        }
        return new ArrayList<>();
    }
    
    default List<UserRelationEntity> getListByObjectId(String objectId) {
        return getListByObjectId(objectId, null);
    }
    
    default List<UserRelationEntity> getListByObjectId(String objectId, String objectType) {
        QueryWrapper<UserRelationEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserRelationEntity::getObjectId, objectId);
        if (objectType != null) {
            queryWrapper.lambda().eq(UserRelationEntity::getObjectType, objectType);
        }
        queryWrapper.lambda()
                .orderByAsc(UserRelationEntity::getSortCode)
                .orderByDesc(UserRelationEntity::getCreatorTime);
        return this.selectList(queryWrapper);
    }
    
    default List<UserRelationEntity> getListByObjectType(String objectType) {
        QueryWrapper<UserRelationEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserRelationEntity::getObjectType, objectType);
        return this.selectList(queryWrapper);
    }
    
    default List<UserRelationEntity> getListByObjectType(String userId, String objectType) {
        QueryWrapper<UserRelationEntity> query = new QueryWrapper<>();
        query.lambda().eq(UserRelationEntity::getUserId, userId);
        if (StringUtil.isNotEmpty(objectType)) {
            query.lambda().eq(UserRelationEntity::getObjectType, objectType);
        }
        query.lambda().orderByAsc(UserRelationEntity::getSortCode).orderByDesc(UserRelationEntity::getCreatorTime);
        return this.selectList(query);
    }
    
    default List<UserRelationEntity> getListByObjectIdAll(List<String> objectId) {
        List<UserRelationEntity> list = new ArrayList<>();
        if (!objectId.isEmpty()) {
            QueryWrapper<UserRelationEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().in(UserRelationEntity::getObjectId, objectId);
            list = this.selectList(queryWrapper);
        }
        return list;
    }
    
    default void deleteAllByObjId(String objId) {
        QueryWrapper<UserRelationEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserRelationEntity::getObjectId, objId);
        this.deleteByIds(selectList(queryWrapper));
    }
    
    default void deleteAllByUserId(List<String> userId) {
        if (CollUtil.isEmpty(userId)) {
            return;
        }
        QueryWrapper<UserRelationEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(UserRelationEntity::getUserId, userId);
        this.deleteByIds(selectList(queryWrapper));
    }
    
    default UserRelationEntity getInfo(String id) {
        return this.selectById(id);
    }
    
    default void save(String objectId, List<UserRelationEntity> entitys) {
        List<UserRelationEntity> existList = this.getListByObjectId(objectId);
        List<UserRelationEntity> relationList = new ArrayList<>();
        for (int i = 0; i < entitys.size(); i++) {
            UserRelationEntity entity = entitys.get(i);
            entity.setId(RandomUtil.uuId());
            entity.setSortCode(Long.parseLong(i + ""));
            entity.setCreatorUserId(UserProvider.getUser().getUserId());
            if (existList.stream().noneMatch(t -> t.getUserId().equals(entity.getUserId()))) {
                relationList.add(entity);
            }
        }
        for (UserRelationEntity entity : relationList) {
            this.insert(entity);
        }
    }
    
    default void save(List<UserRelationEntity> list) {
        for (UserRelationEntity entity : list) {
            this.insert(entity);
        }
    }
    
    default List<UserRelationEntity> getRelationByUserIds(List<String> userIds) {
        if (userIds.isEmpty()) {
            return new ArrayList<>();
        }
        QueryWrapper<UserRelationEntity> query = new QueryWrapper<>();
        query.lambda().in(UserRelationEntity::getUserId, userIds);
        return this.selectList(query);
    }
    
    default List<UserRelationEntity> getAllOrgRelationByUserId(String userId) {
        return this.getListByObjectType(userId, PermissionConst.ORGANIZE);
    }
    
    default Boolean existByObj(String objectType, String objectId) {
        return existByObj(objectType, Collections.singletonList(objectId));
    }
    
    default Boolean existByObj(String objectType, List<String> objectId) {
        if (CollUtil.isEmpty(objectId)) {
            return false;
        }
        QueryWrapper<UserRelationEntity> query = new QueryWrapper<>();
        query.lambda().eq(UserRelationEntity::getObjectType, objectType).in(UserRelationEntity::getObjectId, objectId);
        return this.selectCount(query) > 0;
    }
    
    default List<UserRelationEntity> getListByOrgId(List<String> orgIdList) {
        if (CollUtil.isNotEmpty(orgIdList)) {
            QueryWrapper<UserRelationEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().eq(UserRelationEntity::getObjectType, PermissionConst.ORGANIZE);
            List<List<String>> lists = Lists.partition(orgIdList, 1000);
            queryWrapper.lambda().and(t -> {
                for (List<String> ids : lists) {
                    t.or().in(UserRelationEntity::getObjectId, ids);
                }
            });
            return this.selectList(queryWrapper);
        }
        return new ArrayList<>();
    }
    
    default void deleteByPosIdAndUserId(@NotNull List<String> collect, String userId) {
        LambdaUpdateWrapper<UserRelationEntity> wrapper = new LambdaUpdateWrapper<>();
        if (CollUtil.isNotEmpty(collect)) {
            wrapper.in(UserRelationEntity::getObjectId, collect);
        }
        
        wrapper.eq(UserRelationEntity::getUserId, userId);
        wrapper.eq(UserRelationEntity::getObjectType, PermissionConst.POSITION);
        List<UserRelationEntity> userRelationEntities = this.selectList(wrapper);
        this.deleteByIds(userRelationEntities);
    }
}
