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
import com.kingcmaioa.flowable.entity.LaunchUserEntity;
import com.kingcmaioa.flowable.mapper.LaunchUserMapper;
import com.kingcmaioa.flowable.service.LaunchUserService;
import com.kingcmaioa.flowable.util.FlowUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/18 9:46
 */
@Service
@RequiredArgsConstructor
public class LaunchUserServiceImpl extends SuperServiceImpl<LaunchUserMapper, LaunchUserEntity>
        implements LaunchUserService {
    
    private final FlowUtil flowUtil;
    
    @Override
    public LaunchUserEntity getInfoByTask(String taskId) {
        return this.baseMapper.getInfoByTask(taskId);
    }
    
    @Override
    public List<LaunchUserEntity> getTaskList(String taskId) {
        return this.baseMapper.getTaskList(taskId);
    }
    
    @Override
    public void createLaunchUser(String taskId, String userId) {
        flowUtil.createLaunchUser(taskId, userId);
    }
    
    @Override
    public void delete(String taskId) {
        this.baseMapper.delete(taskId);
    }
    
    @Override
    public void delete(String taskId, List<String> nodeCode) {
        this.baseMapper.delete(taskId, nodeCode);
    }
    
    @Override
    public void deleteStepUser(String taskId) {
        this.baseMapper.deleteStepUser(taskId);
    }
}
