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
import com.kingcmaioa.flowable.entity.CirculateEntity;
import com.kingcmaioa.flowable.mapper.CirculateMapper;
import com.kingcmaioa.flowable.model.operator.OperatorVo;
import com.kingcmaioa.flowable.model.task.TaskPagination;
import com.kingcmaioa.flowable.service.CirculateService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author ：KINGCMAIOA开发平台组 {@code @version:} V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/4/29 下午5:21
 */
@Service
public class CirculateServiceImpl extends SuperServiceImpl<CirculateMapper, CirculateEntity>
        implements CirculateService {
    
    @Override
    public List<CirculateEntity> getList(String taskId) {
        return this.baseMapper.getList(taskId);
    }
    
    @Override
    public List<CirculateEntity> getList(String taskId, String nodeCode) {
        return this.baseMapper.getList(taskId, nodeCode);
    }
    
    @Override
    public List<OperatorVo> getList(TaskPagination pagination) {
        return this.baseMapper.getList(pagination);
    }
    
    @Override
    public List<CirculateEntity> getNodeList(String taskId, String nodeId) {
        return this.baseMapper.getNodeList(taskId, nodeId);
    }
}
