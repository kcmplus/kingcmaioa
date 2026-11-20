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
package com.kingcmaioa.flowable.service.impl;

import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.flowable.entity.RevokeEntity;
import com.kingcmaioa.flowable.entity.TaskLineEntity;
import com.kingcmaioa.flowable.mapper.RevokeMapper;
import com.kingcmaioa.flowable.mapper.TaskLineMapper;
import com.kingcmaioa.flowable.service.TaskLineService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/8/23 17:37
 */
@Service
@RequiredArgsConstructor
public class TaskLineServiceImpl extends SuperServiceImpl<TaskLineMapper, TaskLineEntity> implements TaskLineService {
    
    private final RevokeMapper revokeMapper;
    
    @Override
    public List<TaskLineEntity> getList(String taskId) {
        return this.baseMapper.getList(taskId);
    }
    
    @Override
    public void create(String taskId, Map<String, Boolean> conditionResMap) {
        this.baseMapper.create(taskId, conditionResMap);
    }
    
    @Override
    public List<String> getLineKeyList(String taskId) {
        RevokeEntity revokeEntity = revokeMapper.getRevokeTask(taskId);
        if (null != revokeEntity) {
            taskId = revokeEntity.getTaskId();
        }
        return this.baseMapper.getLineKeyList(taskId);
    }
}
