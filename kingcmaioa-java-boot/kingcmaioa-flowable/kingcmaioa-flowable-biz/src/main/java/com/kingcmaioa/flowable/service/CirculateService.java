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
import com.kingcmaioa.flowable.entity.CirculateEntity;
import com.kingcmaioa.flowable.model.operator.OperatorVo;
import com.kingcmaioa.flowable.model.task.TaskPagination;

import java.util.List;

/**
 * @author ：KINGCMAIOA开发平台组 {@code @version:} V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/4/29 下午5:14
 */
public interface CirculateService extends SuperService<CirculateEntity> {
    
    /**
     * 列表
     *
     * @param taskId 任务主键
     */
    List<CirculateEntity> getList(String taskId);
    
    /**
     * 列表
     *
     * @param taskId 任务主键
     */
    List<CirculateEntity> getList(String taskId, String nodeCode);
    
    /**
     * 分页列表
     *
     * @param pagination 分页
     */
    List<OperatorVo> getList(TaskPagination pagination);
    
    /**
     * 记录列表
     *
     * @param taskId 任务主键
     * @param nodeId 节点id
     */
    List<CirculateEntity> getNodeList(String taskId, String nodeId);
}
