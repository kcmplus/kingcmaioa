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
package com.kingcmaioa.workflow.flowable.service;

import cn.hutool.core.collection.CollectionUtil;
import com.kingcmaioa.workflow.common.exception.BizException;
import com.kingcmaioa.workflow.common.exception.ResultCode;
import com.kingcmaioa.workflow.common.model.fo.InstanceDeleteFo;
import com.kingcmaioa.workflow.common.model.fo.InstanceStartFo;
import com.kingcmaioa.workflow.common.model.vo.HistoricInstanceVo;
import com.kingcmaioa.workflow.common.model.vo.InstanceVo;
import com.kingcmaioa.workflow.common.service.IInstanceService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.flowable.engine.HistoryService;
import org.flowable.engine.RepositoryService;
import org.flowable.engine.RuntimeService;
import org.flowable.engine.history.HistoricProcessInstance;
import org.flowable.engine.repository.ProcessDefinition;
import org.flowable.engine.runtime.ProcessInstance;
import org.springframework.stereotype.Service;

import java.time.ZoneId;

/**
 * 流程实例实现层
 *
 * @author KINGCMAIOA FlowableKINGCMAIOA开发组
 * @version 1.0.0
 * @since 2024/4/7 14:34
 */
@Slf4j
@Service
@AllArgsConstructor
public class InstanceServiceImpl implements IInstanceService {
    private final RepositoryService repositoryService;
    private final RuntimeService runtimeService;
    private final HistoryService historyService;

    @Override
    public InstanceVo startById(InstanceStartFo fo) {
        ProcessDefinition definition = repositoryService
                .createProcessDefinitionQuery()
                .deploymentId(fo.getDeploymentId()).singleResult();
        if (null == definition) {
            throw new BizException(ResultCode.DEFINITION_NOT_EXIST);
        }
        InstanceVo vo = new InstanceVo();
        ProcessInstance instance;
        if (CollectionUtil.isNotEmpty(fo.getVariables())) {
            instance = runtimeService.startProcessInstanceById(definition.getId(), fo.getVariables());
        } else {
            instance = runtimeService.startProcessInstanceById(definition.getId());
        }
        if (null != instance) {
            vo.setInstanceId(instance.getId());
        }
        return vo;
    }

    @Override
    public HistoricInstanceVo getHistoricProcessInstance(String processInstanceId) {
        HistoricProcessInstance historicInstance = historyService
                .createHistoricProcessInstanceQuery()
                .processInstanceId(processInstanceId)
                .singleResult();
        if (null == historicInstance) {
            throw new BizException(ResultCode.INSTANCE_NOT_EXIST);
        }
        HistoricInstanceVo vo = new HistoricInstanceVo();
        vo.setInstanceId(historicInstance.getId());
        vo.setStartTime(historicInstance.getStartTime().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime());
        vo.setEndTime(historicInstance.getEndTime() == null ? null : historicInstance.getEndTime().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime());
        vo.setDurationInMillis(historicInstance.getDurationInMillis());
        vo.setDeleteReason(historicInstance.getDeleteReason());
        return vo;
    }

    @Override
    public boolean deleteInstance(InstanceDeleteFo fo) {
        try {
            runtimeService.deleteProcessInstance(fo.getInstanceId(), fo.getDeleteReason());
            return true;
        } catch (Exception e) {
            log.error(ResultCode.DELETE_FAILURE.getMsg(), e);
        }
        return false;
    }
}
