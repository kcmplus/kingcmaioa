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
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.AIDocumentEntity;
import com.kingcmaioa.model.knowledge.KnowledgePage;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 知识文档
 *
 */
@Mapper
public interface AIDocumentMapper extends SuperMapper<AIDocumentEntity> {
    
    default List<AIDocumentEntity> getList(KnowledgePage page) {
        QueryWrapper<AIDocumentEntity> queryWrapper = new QueryWrapper<>();
        List<String> idList = page.getKnowledgeIdList();
        if (CollUtil.isNotEmpty(idList)) {
            queryWrapper.lambda().in(AIDocumentEntity::getKnowledgeId, idList);
        }
        String keyword = page.getKeyword();
        if (StringUtils.isNotEmpty(keyword)) {
            queryWrapper.lambda().like(AIDocumentEntity::getFullName, keyword);
        }
        Integer state = page.getState();
        if (ObjectUtil.isNotEmpty(state)) {
            queryWrapper.lambda().eq(AIDocumentEntity::getState, state);
        }
        queryWrapper.lambda().orderByDesc(AIDocumentEntity::getCreatorTime);
        return this.selectList(queryWrapper);
    }
    
    default AIDocumentEntity getInfo(String id) {
        if (StringUtils.isEmpty(id)) {
            return null;
        }
        QueryWrapper<AIDocumentEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AIDocumentEntity::getId, id);
        return this.selectOne(queryWrapper);
    }
    
    default void create(AIDocumentEntity entity) {
        UserInfo userInfo = UserProvider.getUser();
        if (StringUtils.isEmpty(entity.getId())) {
            entity.setId(RandomUtil.uuId());
        }
        entity.setCreatorUserId(userInfo.getUserId());
        entity.setCreatorTime(new Date());
        this.insert(entity);
    }
    
    default void update(String id, AIDocumentEntity entity) {
        UserInfo userInfo = UserProvider.getUser();
        entity.setId(id);
        entity.setLastModifyUserId(userInfo.getUserId());
        entity.setLastModifyTime(new Date());
        this.updateById(entity);
    }
    
    default void delete(String knowledgeId) {
        if (StringUtils.isNotEmpty(knowledgeId)) {
            QueryWrapper<AIDocumentEntity> wrapper = new QueryWrapper<>();
            wrapper.lambda().select(AIDocumentEntity::getId);
            wrapper.lambda().eq(AIDocumentEntity::getKnowledgeId, knowledgeId);
            this.deleteByIds(this.selectList(wrapper));
        }
    }
    
    default List<AIDocumentEntity> getIdList(List<String> idList) {
        if (CollUtil.isNotEmpty(idList)) {
            QueryWrapper<AIDocumentEntity> wrapper = new QueryWrapper<>();
            wrapper.lambda().select(AIDocumentEntity::getId, AIDocumentEntity::getFullName);
            wrapper.lambda().in(AIDocumentEntity::getId, idList);
            return this.selectList(wrapper);
        }
        return new ArrayList<>();
    }
    
}
