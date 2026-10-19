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
package com.kingcmaioa.flowable.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.flowable.entity.LaunchUserEntity;

import java.util.List;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/18 9:45
 */
public interface LaunchUserService extends SuperService<LaunchUserEntity> {
    
    /**
     * 根据任务id获取发起用户
     *
     * @param taskId 任务主键
     */
    LaunchUserEntity getInfoByTask(String taskId);
    
    /**
     * 根据任务id获取发起用户
     *
     * @param taskId 任务主键
     */
    List<LaunchUserEntity> getTaskList(String taskId);
    
    /**
     * 创建发起用户
     *
     * @param taskId 任务主键
     * @param userId 用户主键
     */
    void createLaunchUser(String taskId, String userId);
    
    /**
     * 删除发起用户
     *
     * @param taskId 任务主键
     */
    void delete(String taskId);
    
    /**
     * 删除逐渐用户
     *
     * @param taskId 任务主键
     */
    void delete(String taskId, List<String> nodeCode);
    
    /**
     * 删除逐渐用户
     *
     * @param taskId 任务主键
     */
    void deleteStepUser(String taskId);
}
