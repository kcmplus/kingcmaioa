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
import com.kingcmaioa.entity.KnowledgeEntity;
import com.kingcmaioa.enums.WayEnum;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 知识库信息
 *
 */
@Mapper
public interface KnowledgeMapper extends SuperMapper<KnowledgeEntity> {
    
    default List<KnowledgeEntity> getList(Page page) {
        QueryWrapper<KnowledgeEntity> queryWrapper = new QueryWrapper<>();
        String keyword = page.getKeyword();
        if (StringUtils.isNotEmpty(keyword)) {
            queryWrapper.lambda().like(KnowledgeEntity::getFullName, keyword);
        }
        queryWrapper.lambda().orderByDesc(KnowledgeEntity::getCreatorTime);
        return this.selectList(queryWrapper);
    }
    
    default List<KnowledgeEntity> getList(List<String> idList) {
        if (CollUtil.isEmpty(idList)) {
            return new ArrayList<>();
        }
        QueryWrapper<KnowledgeEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(KnowledgeEntity::getId, idList);
        return this.selectList(queryWrapper);
    }
    
    default List<KnowledgeEntity> getModelIdList(List<String> modelIdList) {
        if (modelIdList.isEmpty()) {
            return new ArrayList<>();
        }
        QueryWrapper<KnowledgeEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().select(KnowledgeEntity::getId);
        queryWrapper.lambda().in(KnowledgeEntity::getModelId, modelIdList);
        return this.selectList(queryWrapper);
    }
    
    default List<KnowledgeEntity> getWayModelIdList(List<String> modelIdList) {
        if (modelIdList.isEmpty()) {
            return new ArrayList<>();
        }
        QueryWrapper<KnowledgeEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(KnowledgeEntity::getWay, WayEnum.AI.getCode());
        queryWrapper.lambda().and(t -> {
            for (String id : modelIdList) {
                t.like(KnowledgeEntity::getWayJson, id).or();
            }
        });
        return this.selectList(queryWrapper);
    }
    
    default KnowledgeEntity getInfo(String id) {
        if (StringUtils.isEmpty(id)) {
            return null;
        }
        QueryWrapper<KnowledgeEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(KnowledgeEntity::getId, id);
        return this.selectOne(queryWrapper);
    }
    
    default void create(KnowledgeEntity entity) {
        UserInfo userInfo = UserProvider.getUser();
        if (StringUtils.isEmpty(entity.getId())) {
            entity.setId(RandomUtil.uuId());
        }
        entity.setCreatorUserId(userInfo.getUserId());
        entity.setCreatorTime(new Date());
        this.insertOrUpdate(entity);
    }
    
    default void update(String id, KnowledgeEntity entity) {
        entity.setId(id);
        this.updateById(entity);
    }
    
    default boolean isExistByFullName(String fullName, String id) {
        QueryWrapper<KnowledgeEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(KnowledgeEntity::getFullName, fullName);
        if (!StringUtils.isEmpty(id)) {
            queryWrapper.lambda().ne(KnowledgeEntity::getId, id);
        }
        return this.selectCount(queryWrapper) > 0;
    }
    
    default void delete(String id) {
        this.deleteById(id);
    }
    
}
