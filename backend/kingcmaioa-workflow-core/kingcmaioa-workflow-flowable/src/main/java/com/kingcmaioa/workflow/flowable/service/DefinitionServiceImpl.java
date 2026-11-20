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

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.kingcmaioa.workflow.common.exception.BizException;
import com.kingcmaioa.workflow.common.exception.ResultCode;
import com.kingcmaioa.workflow.common.model.fo.DefinitionDeleteFo;
import com.kingcmaioa.workflow.common.model.fo.DefinitionDeployFo;
import com.kingcmaioa.workflow.common.model.vo.DefinitionVo;
import com.kingcmaioa.workflow.common.model.vo.DeploymentVo;
import com.kingcmaioa.workflow.common.model.vo.FlowElementVo;
import com.kingcmaioa.workflow.common.service.IDefinitionService;
import com.kingcmaioa.workflow.flowable.util.FlowableUtil;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.flowable.bpmn.model.Process;
import org.flowable.bpmn.model.*;
import org.flowable.engine.RepositoryService;
import org.flowable.engine.repository.Deployment;
import org.flowable.engine.repository.ProcessDefinition;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 流程定义实现层
 *
 * @author KINGCMAIOA FlowableKINGCMAIOA开发组
 * @version 1.0.0
 * @since 2024/4/3 11:36
 */
@Slf4j
@Service
@AllArgsConstructor
public class DefinitionServiceImpl implements IDefinitionService {
    private final RepositoryService repositoryService;

    @Override
    public DeploymentVo deployDefinition(DefinitionDeployFo fo) {
        Deployment deployment;
        try {
            String resourceName;
            if (StrUtil.isNotBlank(fo.getKey())) {
                resourceName = fo.getKey();
            } else {
                resourceName = IdUtil.getSnowflakeNextIdStr();
            }
            deployment = repositoryService
                    .createDeployment()
                    .name(fo.getName())
                    .key(fo.getKey())
                    .addString(resourceName + ".bpmn20.xml", fo.getBpmnXml())
                    .disableSchemaValidation()
                    .deploy();
        } catch (Exception e) {
            throw new BizException(ResultCode.DEPLOY_ERROR.getMsg(), e);
        }
        DeploymentVo vo = new DeploymentVo();
        vo.setDeploymentId(deployment.getId());
        return vo;
    }

    @Override
    public List<DefinitionVo> listDefinition() {
        List<ProcessDefinition> definitions = repositoryService.createProcessDefinitionQuery().list();
        List<DefinitionVo> list = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(definitions)) {
            for (ProcessDefinition definition : definitions) {
                DefinitionVo vo = new DefinitionVo();
                vo.setDefinitionId(definition.getId());
                vo.setDefinitionName(definition.getName());
                vo.setDefinitionKey(definition.getKey());
                vo.setDefinitionVersion(definition.getVersion());
                vo.setDeploymentId(definition.getDeploymentId());
                list.add(vo);
            }
        }
        return list;
    }

    @Override
    public boolean deleteDefinition(DefinitionDeleteFo fo) {
        if (null == fo.getCascade()) {
            fo.setCascade(true);
        }
        try {
            // 根据部署ID删除，并级联删除当前流程定义下的所有流程实例、job
            repositoryService.deleteDeployment(fo.getDeploymentId(), fo.getCascade());
            return true;
        } catch (Exception e) {
            log.error(ResultCode.DELETE_FAILURE.getMsg(), e);
        }
        return false;
    }

    @Override
    public List<FlowElementVo> getStructure(String deploymentId) {
        List<FlowElementVo> vos = new ArrayList<>();

        ProcessDefinition definition = repositoryService.createProcessDefinitionQuery().deploymentId(deploymentId).singleResult();
        if (null != definition) {
            Process process = repositoryService.getBpmnModel(definition.getId()).getProcesses().get(0);
            Collection<FlowElement> elements = FlowableUtil.getAllElements(process.getFlowElements(), null);
            for (FlowElement element : elements) {
                FlowElementVo vo = BeanUtil.copyProperties(element, FlowElementVo.class);
                if (element instanceof Event) {
                    Event el = (Event) element;
                    vo.setIncomingList(el.getIncomingFlows().stream().map(SequenceFlow::getId).collect(Collectors.toList()));
                    vo.setOutgoingList(el.getOutgoingFlows().stream().map(SequenceFlow::getId).collect(Collectors.toList()));
                }
                if (element instanceof Activity) {
                    Activity el = (Activity) element;
                    vo.setIncomingList(el.getIncomingFlows().stream().map(SequenceFlow::getId).collect(Collectors.toList()));
                    vo.setOutgoingList(el.getOutgoingFlows().stream().map(SequenceFlow::getId).collect(Collectors.toList()));
                }
                if (element instanceof Gateway) {
                    Gateway el = (Gateway) element;
                    vo.setIncomingList(el.getIncomingFlows().stream().map(SequenceFlow::getId).collect(Collectors.toList()));
                    vo.setOutgoingList(el.getOutgoingFlows().stream().map(SequenceFlow::getId).collect(Collectors.toList()));
                }
                vos.add(vo);
            }
        }

        return vos;
    }
}
