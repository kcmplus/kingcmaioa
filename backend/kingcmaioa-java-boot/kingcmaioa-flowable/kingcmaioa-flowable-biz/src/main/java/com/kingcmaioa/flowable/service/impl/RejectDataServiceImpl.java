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
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.EventLogEntity;
import com.kingcmaioa.flowable.entity.OperatorEntity;
import com.kingcmaioa.flowable.entity.RejectDataEntity;
import com.kingcmaioa.flowable.entity.TaskEntity;
import com.kingcmaioa.flowable.mapper.RejectDataMapper;
import com.kingcmaioa.flowable.service.RejectDataService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/5/8 18:08
 */
@Service
public class RejectDataServiceImpl extends SuperServiceImpl<RejectDataMapper, RejectDataEntity>
        implements RejectDataService {
    
    @Override
    public RejectDataEntity getInfo(String id) throws WorkFlowException {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public RejectDataEntity create(TaskEntity taskEntity, List<OperatorEntity> operatorEntityList,
            List<EventLogEntity> eventLogList, String nodeCode) {
        return this.baseMapper.create(taskEntity, operatorEntityList, eventLogList, nodeCode);
    }
    
}
