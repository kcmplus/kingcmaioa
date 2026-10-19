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
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.flowable.entity.NodeRecordEntity;
import com.kingcmaioa.flowable.enums.NodeStateEnum;
import com.kingcmaioa.flowable.model.record.NodeRecordModel;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/6/25 17:06
 */
@Mapper
public interface NodeRecordMapper extends SuperMapper<NodeRecordEntity> {
    
    default List<NodeRecordEntity> getNodeRecord(String taskId) {
        QueryWrapper<NodeRecordEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(NodeRecordEntity::getTaskId, taskId)
                .ne(NodeRecordEntity::getNodeStatus, NodeStateEnum.BACK.getCode())
                .orderByDesc(NodeRecordEntity::getSortCode);
        return this.selectList(queryWrapper);
    }
    
    default List<NodeRecordEntity> getList(String taskId, boolean isAsc) {
        return getList(taskId, null, isAsc);
    }
    
    default List<NodeRecordEntity> getList(String taskId, String nodeId, boolean isAsc) {
        QueryWrapper<NodeRecordEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(NodeRecordEntity::getTaskId, taskId);
        if (StringUtils.isNotEmpty(nodeId)) {
            wrapper.lambda().eq(NodeRecordEntity::getNodeId, nodeId);
        }
        if (isAsc) {
            wrapper.lambda().orderByAsc(NodeRecordEntity::getSortCode);
        } else {
            wrapper.lambda().orderByDesc(NodeRecordEntity::getSortCode);
        }
        return this.selectList(wrapper);
    }
    
    default void create(NodeRecordModel model) {
        QueryWrapper<NodeRecordEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(NodeRecordEntity::getTaskId, model.getTaskId());
        queryWrapper.lambda().select(NodeRecordEntity::getId, NodeRecordEntity::getSortCode);
        List<NodeRecordEntity> recordList = this.selectList(queryWrapper);
        long sortCode = recordList.stream()
                .map(NodeRecordEntity::getSortCode)
                .filter(ObjectUtil::isNotEmpty)
                .mapToLong(Long::longValue)
                .max()
                .orElse(0L) + 1L;
        NodeRecordEntity entity = JsonUtil.getJsonToBean(model, NodeRecordEntity.class);
        entity.setId(RandomUtil.uuId());
        entity.setSortCode(sortCode);
        this.insert(entity);
    }
    
    default void update(NodeRecordModel model) {
        QueryWrapper<NodeRecordEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda()
                .eq(NodeRecordEntity::getTaskId, model.getTaskId())
                .eq(NodeRecordEntity::getNodeCode, model.getNodeCode());
        if (ObjectUtil.isNotEmpty(model.getNodeId())) {
            wrapper.lambda().eq(NodeRecordEntity::getNodeId, model.getNodeId());
        }
        wrapper.lambda().orderByDesc(NodeRecordEntity::getCreatorTime);
        List<NodeRecordEntity> list = this.selectList(wrapper);
        if (CollUtil.isNotEmpty(list)) {
            NodeRecordEntity entity = list.get(0);
            entity.setNodeStatus(model.getNodeStatus());
            this.updateById(entity);
        }
    }
}
