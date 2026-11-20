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
import com.kingcmaioa.flowable.entity.EventLogEntity;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Mapper
public interface EventLogMapper extends SuperMapper<EventLogEntity> {
    
    default List<EventLogEntity> getList(String taskId) {
        return getList(taskId, null);
    }
    
    default List<EventLogEntity> getList(String taskId, List<String> nodeCode) {
        if (StringUtils.isBlank(taskId)) {
            return new ArrayList<>();
        }
        QueryWrapper<EventLogEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(EventLogEntity::getTaskId, taskId);
        if (CollUtil.isNotEmpty(nodeCode)) {
            queryWrapper.lambda().in(EventLogEntity::getNodeCode, nodeCode);
        }
        queryWrapper.lambda().orderByDesc(EventLogEntity::getCreatorTime);
        return this.selectList(queryWrapper);
    }
    
    default void delete(String taskId, List<String> nodeCode) {
        if (StringUtils.isBlank(taskId)) {
            return;
        }
        QueryWrapper<EventLogEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(EventLogEntity::getTaskId, taskId);
        if (CollUtil.isNotEmpty(nodeCode)) {
            queryWrapper.lambda().in(EventLogEntity::getNodeCode, nodeCode);
        }
        this.delete(queryWrapper);
    }
    
    default void create(EventLogEntity entity) {
        if (StringUtil.isEmpty(entity.getId())) {
            entity.setId(RandomUtil.uuId());
        }
        entity.setCreatorTime(new Date());
        entity.setSortCode(0L);
        this.insert(entity);
    }
}
