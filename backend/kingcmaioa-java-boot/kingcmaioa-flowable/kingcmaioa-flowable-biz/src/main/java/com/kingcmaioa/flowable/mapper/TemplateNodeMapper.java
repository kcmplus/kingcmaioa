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
package com.kingcmaioa.flowable.mapper;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.TemplateJsonEntity;
import com.kingcmaioa.flowable.entity.TemplateNodeEntity;
import com.kingcmaioa.flowable.enums.NodeEnum;
import com.kingcmaioa.util.RandomUtil;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Mapper
public interface TemplateNodeMapper extends SuperMapper<TemplateNodeEntity> {
    
    default List<TemplateNodeEntity> getList(String flowId) {
        QueryWrapper<TemplateNodeEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TemplateNodeEntity::getFlowId, flowId);
        return this.selectList(queryWrapper);
    }
    
    default List<TemplateNodeEntity> getList(List<String> flowIds, String nodeType) {
        if (flowIds.isEmpty()) {
            return new ArrayList<>();
        }
        QueryWrapper<TemplateNodeEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(TemplateNodeEntity::getFlowId, flowIds);
        if (StringUtils.isNotBlank(nodeType)) {
            queryWrapper.lambda().eq(TemplateNodeEntity::getNodeType, nodeType);
        }
        return this.selectList(queryWrapper);
    }
    
    default List<TemplateNodeEntity> getListLikeUserId(String userId) {
        QueryWrapper<TemplateNodeEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().like(TemplateNodeEntity::getNodeJson, userId);
        return this.selectList(queryWrapper);
    }
    
    default TemplateNodeEntity getInfo(String id) throws WorkFlowException {
        QueryWrapper<TemplateNodeEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TemplateNodeEntity::getId, id);
        return this.selectOne(queryWrapper);
    }
    
    default void create(TemplateNodeEntity entity) {
        entity.setId(RandomUtil.uuId());
        this.insert(entity);
    }
    
    default boolean update(String id, TemplateNodeEntity entity) {
        entity.setId(id);
        return this.updateById(entity) > 0;
    }
    
    default void delete(TemplateNodeEntity entity) {
        if (entity != null) {
            this.deleteById(entity.getId());
        }
    }
    
    default void delete(List<String> idList) {
        if (!idList.isEmpty()) {
            this.deleteByIds(idList);
        }
    }
    
    default void deleteList(List<String> idList) {
        if (!idList.isEmpty()) {
            QueryWrapper<TemplateNodeEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().in(TemplateNodeEntity::getId, idList);
            this.delete(queryWrapper);
        }
    }
    
    default List<TemplateNodeEntity> getListStart(List<TemplateJsonEntity> listOfEnable) {
        List<String> flowIds = listOfEnable.stream().map(TemplateJsonEntity::getId).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(flowIds)) {
            QueryWrapper<TemplateNodeEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().select(TemplateNodeEntity::getFlowId, TemplateNodeEntity::getFormId);
            queryWrapper.lambda()
                    .eq(TemplateNodeEntity::getNodeType, NodeEnum.START.getType())
                    .in(TemplateNodeEntity::getFlowId, flowIds);
            return this.selectList(queryWrapper);
        }
        return new ArrayList<>();
    }
    
}
