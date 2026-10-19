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

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.EventLogEntity;
import com.kingcmaioa.flowable.entity.OperatorEntity;
import com.kingcmaioa.flowable.entity.TaskEntity;
import com.kingcmaioa.flowable.entity.TemplateNodeEntity;
import com.kingcmaioa.flowable.enums.EventEnum;
import com.kingcmaioa.flowable.enums.NodeStateEnum;
import com.kingcmaioa.flowable.enums.RecordEnum;
import com.kingcmaioa.flowable.mapper.CandidatesMapper;
import com.kingcmaioa.flowable.mapper.EventLogMapper;
import com.kingcmaioa.flowable.mapper.NodeRecordMapper;
import com.kingcmaioa.flowable.mapper.RecordMapper;
import com.kingcmaioa.flowable.mapper.TaskLineMapper;
import com.kingcmaioa.flowable.model.flowable.CompleteFo;
import com.kingcmaioa.flowable.model.flowable.FlowAbleUrl;
import com.kingcmaioa.flowable.model.message.FlowMsgModel;
import com.kingcmaioa.flowable.model.record.NodeRecordModel;
import com.kingcmaioa.flowable.model.task.FlowMethod;
import com.kingcmaioa.flowable.model.task.FlowModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.NodeModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.TemplateJsonModel;
import com.kingcmaioa.flowable.model.util.FlowContextHolder;
import com.kingcmaioa.flowable.model.util.FlowNature;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.util.Constants;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2025/1/9 14:19
 */
@Component
@RequiredArgsConstructor
public class OutsideUtil {
    
    private final MsgUtil msgUtil;
    
    private final OperatorUtil operatorUtil;
    
    private final ServiceUtil serviceUtil;
    
    private final ConditionUtil conditionUtil;
    
    private final FlowUtil flowUtil;
    
    private final FlowAbleUrl flowAbleUrl;
    
    private final RecordMapper recordMapper;
    
    private final TaskLineMapper taskLineMapper;
    
    private final EventLogMapper eventLogMapper;
    
    private final CandidatesMapper candidatesMapper;
    
    private final NodeRecordMapper nodeRecordMapper;
    
    /**
     * 外部节点重试
     *
     * @param id 外部节点主键
     */
    public boolean retry(String id) throws WorkFlowException {
        EventLogEntity entity = eventLogMapper.selectById(id);
        if (entity == null) {
            throw new WorkFlowException(MsgCode.FA001.get());
        }
        String eventId = entity.getId();
        String taskId = entity.getTaskId();
        FlowModel flowModel = new FlowModel();
        flowUtil.setFlowModel(taskId, flowModel);
        String upNodeCode = entity.getUpNode();
        String nodeCode = entity.getNodeCode();
        String interfaceId = entity.getInterfaceId();
        Map<String, NodeModel> nodes = flowModel.getNodes();
        NodeModel nodeModel = nodes.get(nodeCode);
        if (nodeModel == null) {
            throw new WorkFlowException(MsgCode.WF076.get());
        }
        Map<String, Object> formData =
                StringUtil.isNotEmpty(entity.getData()) ? JsonUtil.stringToMap(entity.getData()) : new HashMap<>();
        flowModel.setFormData(formData);
        flowModel.setNodeCode(entity.getNodeCode());
        Map<String, List<TemplateJsonModel>> outsideOptions = nodeModel.getOutsideOptions();
        List<TemplateJsonModel> templateJsonModelList =
                outsideOptions.get(upNodeCode) != null ? outsideOptions.get(upNodeCode) : new ArrayList<>();
        Map<String, String> parameterData = operatorUtil.optionsData(flowModel, templateJsonModelList, new HashMap<>(),
                entity.getUpNode(), eventId);
        ActionResult<Object> result = serviceUtil.infoToId(interfaceId, parameterData);
        boolean retryResult = Objects.equals(Constants.SUCCESS, result.getCode());
        entity.setStatus(retryResult ? FlowNature.SUCCESS : FlowNature.LOSE);
        entity.setResult(JsonUtil.getObjectToString(result));
        eventLogMapper.updateById(entity);
        return retryResult;
    }
    
    /**
     * 外部节点审批
     *
     * @param flowModel 参数
     * @param eventLog  对象
     */
    @DSTransactional
    public FlowModel outsideAudit(FlowModel flowModel, EventLogEntity eventLog) throws WorkFlowException {
        if (eventLog == null) {
            throw new WorkFlowException(MsgCode.FA001.get());
        }
        
        String taskId = eventLog.getTaskId();
        //赋值审批对象
        flowUtil.setFlowModel(taskId, flowModel);
        
        List<TemplateNodeEntity> nodeEntityList = flowModel.getNodeEntityList();
        TemplateNodeEntity nodeEntity = nodeEntityList.stream()
                .filter(e -> Objects.equals(e.getNodeCode(), eventLog.getNodeCode()))
                .findFirst()
                .orElse(null);
        if (nodeEntity == null) {
            throw new WorkFlowException(MsgCode.WF076.get());
        }
        String nodeId = eventLog.getNodeId();
        flowModel.setNodeEntity(nodeEntity);
        TaskEntity taskEntity = flowModel.getTaskEntity();
        flowUtil.isSuspend(taskEntity);
        flowUtil.isCancel(taskEntity);
        String deploymentId = flowModel.getDeploymentId();
        flowModel.setFlowableTaskId(nodeId);
        Map<String, NodeModel> nodes = flowModel.getNodes();
        String nodeCode = nodeEntity.getNodeCode();
        FlowMethod flowMethod = new FlowMethod();
        flowMethod.setType(RecordEnum.AUDIT.getCode());
        flowModel.setEventStatus(EventEnum.APPROVE.getStatus());
        flowMethod.setTaskEntity(taskEntity);
        flowMethod.setNodeEntity(nodeEntity);
        NodeModel nodeModel = JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class);
        //接口表单数据
        Map<String, Object> formData = new HashMap<>();
        List<FieLdsModel> formFieldList = nodeModel.getFormFieldList();
        Map<String, Object> dataMap = flowModel.getFormData();
        for (FieLdsModel fieLdsModel : formFieldList) {
            String id = fieLdsModel.getId();
            formData.put(id, dataMap.get(id));
        }
        flowModel.setFormData(formData);
        flowMethod.setNodeModel(nodeModel);
        flowMethod.setFlowableTaskId(nodeId);
        flowMethod.setFormData(formData);
        flowMethod.setFlowModel(flowModel);
        
        OperatorEntity operator = JsonUtil.getJsonToBean(eventLog, OperatorEntity.class);
        operator.setHandleId(eventLog.getCreatorUserId());
        
        Integer handleStatus = FlowNature.AUDIT_COMPLETION;
        flowMethod.setTaskEntity(taskEntity);
        flowMethod.setNodeEntity(nodeEntity);
        flowMethod.setNodeEntityList(nodeEntityList);
        flowMethod.setDeploymentId(deploymentId);
        flowMethod.setNodes(nodes);
        flowMethod.setNodeCode(nodeCode);
        flowMethod.setHandleStatus(handleStatus);
        
        Map<String, Boolean> resMap = conditionUtil.handleCondition(flowMethod);
        taskLineMapper.create(taskEntity.getId(), resMap);
        
        // 完成
        CompleteFo fo = new CompleteFo();
        fo.setTaskId(operator.getNodeId());
        fo.setVariables(new HashMap<>(resMap));
        flowAbleUrl.complete(fo);
        
        // 记录
        FlowMethod method = new FlowMethod();
        method.setFlowModel(flowModel);
        method.setType(RecordEnum.AUDIT.getCode());
        method.setOperatorEntity(operator);
        recordMapper.createRecord(method);
        
        // 节点记录
        NodeRecordModel nodeRecordModel = new NodeRecordModel();
        nodeRecordModel.setTaskId(operator.getTaskId());
        nodeRecordModel.setNodeId(operator.getNodeId());
        nodeRecordModel.setNodeCode(operator.getNodeCode());
        nodeRecordModel.setNodeName(operator.getNodeName());
        nodeRecordModel.setNodeStatus(
                ObjectUtil.equals(handleStatus, FlowNature.AUDIT_COMPLETION) ? NodeStateEnum.PASS.getCode()
                        : NodeStateEnum.REJECT.getCode());
        nodeRecordMapper.create(nodeRecordModel);
        
        // 生成下一个节点
        List<OperatorEntity> entityList = operatorUtil.handleOperator(flowModel);
        // 删除选择分支
        candidatesMapper.deleteBranch(operator.getTaskId(), operator.getNodeCode());
        
        // 判断任务是否结束
        operatorUtil.isFinished(flowModel);
        
        // 消息
        FlowMsgModel flowMsgModel = new FlowMsgModel();
        flowMsgModel.setNodeList(nodeEntityList);
        flowMsgModel.setCirculateList(new ArrayList<>());
        flowMsgModel.setUserInfo(flowModel.getUserInfo());
        flowMsgModel.setTaskEntity(taskEntity);
        flowMsgModel.setNodeCode(nodeEntity.getNodeCode());
        flowMsgModel.setOperatorList(entityList);
        if (Boolean.TRUE.equals(flowModel.getCopyMsgFlag())) {
            flowMsgModel.setCopy(true);
        }
        
        flowMsgModel.setApprove(true);
        
        flowMsgModel.setFormData(FlowContextHolder.getAllData());
        msgUtil.message(flowMsgModel);
        
        // 系统审批
        operatorUtil.systemAudit();
        
        FlowContextHolder.deleteFormOperator();
        serviceUtil.handleFormData(taskEntity.getFlowId(), true);
        
        return flowModel;
    }
    
}
