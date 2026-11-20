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
package com.kingcmaioa.flowable.util;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.OperatorEntity;
import com.kingcmaioa.flowable.entity.TaskEntity;
import com.kingcmaioa.flowable.entity.TemplateEntity;
import com.kingcmaioa.flowable.enums.OperatorStateEnum;
import com.kingcmaioa.flowable.enums.TemplateStatueEnum;
import com.kingcmaioa.flowable.mapper.OperatorMapper;
import com.kingcmaioa.flowable.mapper.TaskMapper;
import com.kingcmaioa.flowable.mapper.TemplateMapper;
import com.kingcmaioa.flowable.model.message.FlowMsgModel;
import com.kingcmaioa.flowable.model.time.FlowTimeModel;
import com.kingcmaioa.flowable.model.util.FlowNature;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/5/23 上午10:33
 */
@Component
@RequiredArgsConstructor
public class OverTimeUtil {
    
    private final MsgUtil msgUtil;
    
    private final FlowUtil flowUtil;
    
    private final RedisLock redisLock;
    
    private final TaskMapper taskMapper;
    
    private final OperatorMapper operatorMapper;
    
    private final TemplateMapper templateMapper;
    
    public void overMsg(FlowTimeModel flowTimeModel) throws WorkFlowException {
        TaskEntity task = taskMapper.getInfo(flowTimeModel.getTaskId());
        //暂停，是跳过
        if (task == null) {
            throw new WorkFlowException(MsgCode.FA001.get());
        }
        boolean isSuccess = false;
        try {
            flowUtil.isSuspend(task);
        } catch (Exception e) {
            isSuccess = true;
        }
        if (!isSuccess) {
            // 判断是否下架
            TemplateEntity template = templateMapper.selectById(task.getTemplateId());
            if (null != template && !ObjectUtil.equals(template.getStatus(), TemplateStatueEnum.UP.getCode())) {
                isSuccess = true;
            }
        }
        if (isSuccess) {
            if (Boolean.TRUE.equals(flowTimeModel.getOverTime())) {
                flowTimeModel.setNum(flowTimeModel.getNum() + 1);
                flowTimeModel.setTransferNum(flowTimeModel.getTransferNum() + 1);
            }
            flowTimeModel.setIsPause(true);
            return;
        }
        flowUtil.isCancel(task);
        OperatorEntity operator = operatorMapper.selectById(flowTimeModel.getOperatorId());
        if (operator == null || ObjectUtil.equals(operator.getStatus(), OperatorStateEnum.FUTILITY.getCode())) {
            throw new WorkFlowException(MsgCode.FA001.get());
        }
        if (operator.getHandleStatus() != null) {
            throw new WorkFlowException(MsgCode.WF031.get());
        }
        if (operator.getCompletion().equals(FlowNature.ACTION)) {
            throw new WorkFlowException(MsgCode.FA001.get());
        }
        boolean isOverTime = Boolean.TRUE.equals(flowTimeModel.getOverTime());
        
        if (isOverTime && operator.getDuedate() == null) {
            operator.setDuedate(new Date());
            operatorMapper.updateById(operator);
        }
        
        List<OperatorEntity> list = new ArrayList<>();
        List<String> operatorIdList = new ArrayList<>(flowTimeModel.getOperatorIdList());
        if (CollUtil.isNotEmpty(operatorIdList)) {
            List<OperatorEntity> operatorList = new ArrayList<>();
            QueryWrapper<OperatorEntity> wrapper = new QueryWrapper<>();
            wrapper.lambda().in(OperatorEntity::getId, operatorIdList);
            List<OperatorEntity> operatorEntities = operatorMapper.selectList(wrapper);
            for (OperatorEntity operatorEntity : operatorEntities) {
                boolean isStatus = ObjectUtil.equals(operatorEntity.getStatus(), OperatorStateEnum.FUTILITY.getCode());
                boolean isHandle = operatorEntity.getHandleStatus() != null;
                boolean isCompletion = operatorEntity.getCompletion().equals(FlowNature.ACTION);
                if (isStatus || isHandle || isCompletion) {
                    operatorIdList.remove(operatorEntity.getId());
                    continue;
                }
                operatorList.add(operatorEntity);
            }
            boolean lock = redisLock.lock(task.getId() + String.join(",", flowTimeModel.getOperatorIdList()),
                    flowTimeModel.getOperatorId(), 10, TimeUnit.SECONDS);
            if (lock) {
                list.addAll(operatorList);
            }
            flowTimeModel.setOperatorIdList(operatorIdList);
        }
        
        FlowMsgModel msgModel = new FlowMsgModel();
        msgModel.setUserInfo(flowTimeModel.getFlowModel().getUserInfo());
        msgModel.setTaskEntity(task);
        msgModel.setNodeList(flowTimeModel.getFlowModel().getNodeEntityList());
        msgModel.setNodeCode(operator.getNodeCode());
        msgModel.setOperatorList(list);
        msgModel.setNotice(!flowTimeModel.getOverTime());
        msgModel.setOvertime(flowTimeModel.getOverTime());
        msgModel.setWait(false);
        msgUtil.message(msgModel);
        if (isOverTime) {
            flowTimeModel.setNum(flowTimeModel.getNum() + 1);
            flowTimeModel.setTransferNum(flowTimeModel.getTransferNum() + 1);
        }
    }
    
}
