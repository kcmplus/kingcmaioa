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
import com.kingcmaioa.flowable.entity.TriggerLaunchflowEntity;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.List;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/18 16:00
 */
@Mapper
public interface TriggerLaunchflowMapper extends SuperMapper<TriggerLaunchflowEntity> {
    
    default List<TriggerLaunchflowEntity> getTriggerList(List<String> triggerId) {
        if (CollUtil.isEmpty(triggerId)) {
            return new ArrayList<>();
        }
        QueryWrapper<TriggerLaunchflowEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(TriggerLaunchflowEntity::getTriggerId, triggerId);
        queryWrapper.lambda()
                .select(TriggerLaunchflowEntity::getId, TriggerLaunchflowEntity::getTriggerId,
                        TriggerLaunchflowEntity::getTaskId, TriggerLaunchflowEntity::getNodeCode);
        return this.selectList(queryWrapper);
    }
    
    default void create(TriggerLaunchflowEntity entity) {
        if (StringUtil.isEmpty(entity.getId())) {
            entity.setId(RandomUtil.uuId());
        }
        this.insert(entity);
    }
    
    default List<TriggerLaunchflowEntity> getTaskList(List<String> taskId, List<String> nodeCode) {
        if (CollUtil.isEmpty(taskId)) {
            return new ArrayList<>();
        }
        QueryWrapper<TriggerLaunchflowEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(TriggerLaunchflowEntity::getTaskId, taskId);
        if (CollUtil.isNotEmpty(nodeCode)) {
            queryWrapper.lambda().in(TriggerLaunchflowEntity::getNodeCode, nodeCode);
        }
        queryWrapper.lambda()
                .select(TriggerLaunchflowEntity::getId, TriggerLaunchflowEntity::getTriggerId,
                        TriggerLaunchflowEntity::getTaskId, TriggerLaunchflowEntity::getNodeCode);
        return this.selectList(queryWrapper);
    }
    
    default List<TriggerLaunchflowEntity> getTaskIds(String taskId) {
        if (StringUtil.isEmpty(taskId)) {
            return new ArrayList<>();
        }
        QueryWrapper<TriggerLaunchflowEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().like(TriggerLaunchflowEntity::getTaskIds, taskId);
        return this.selectList(queryWrapper);
    }
    
    default void delete(TriggerLaunchflowEntity entity) {
        if (entity != null) {
            this.deleteById(entity.getId());
        }
    }
    
}
