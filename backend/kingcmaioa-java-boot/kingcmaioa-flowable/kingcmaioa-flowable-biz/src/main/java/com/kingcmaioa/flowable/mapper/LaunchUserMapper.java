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
import com.kingcmaioa.flowable.entity.LaunchUserEntity;
import com.kingcmaioa.flowable.model.util.FlowNature;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.List;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/18 9:44
 */
@Mapper
public interface LaunchUserMapper extends SuperMapper<LaunchUserEntity> {
    
    default LaunchUserEntity getInfoByTask(String taskId) {
        QueryWrapper<LaunchUserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(LaunchUserEntity::getTaskId, taskId);
        queryWrapper.lambda().eq(LaunchUserEntity::getType, FlowNature.TASK_INITIATION);
        return this.selectOne(queryWrapper);
    }
    
    default List<LaunchUserEntity> getTaskList(String taskId) {
        QueryWrapper<LaunchUserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(LaunchUserEntity::getTaskId, taskId);
        queryWrapper.lambda().eq(LaunchUserEntity::getType, FlowNature.STEP_INITIATION);
        return this.selectList(queryWrapper);
    }
    
    default void delete(String taskId) {
        delete(taskId, new ArrayList<>());
    }
    
    default void delete(String taskId, List<String> nodeCode) {
        QueryWrapper<LaunchUserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(LaunchUserEntity::getTaskId, taskId);
        if (ObjectUtil.isNotEmpty(nodeCode)) {
            queryWrapper.lambda().in(LaunchUserEntity::getNodeCode, nodeCode);
        }
        List<LaunchUserEntity> list = this.selectList(queryWrapper);
        if (CollUtil.isNotEmpty(list)) {
            this.deleteByIds(list);
        }
    }
    
    default void deleteStepUser(String taskId) {
        List<LaunchUserEntity> list = getTaskList(taskId);
        if (CollUtil.isNotEmpty(list)) {
            this.deleteByIds(list);
        }
    }
}
