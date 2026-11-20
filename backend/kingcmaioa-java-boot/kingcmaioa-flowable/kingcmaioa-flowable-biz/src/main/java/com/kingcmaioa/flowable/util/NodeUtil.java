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
import com.google.common.collect.ImmutableList;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.EventLogEntity;
import com.kingcmaioa.flowable.entity.OperatorEntity;
import com.kingcmaioa.flowable.entity.RevokeEntity;
import com.kingcmaioa.flowable.entity.TaskEntity;
import com.kingcmaioa.flowable.entity.TemplateNodeEntity;
import com.kingcmaioa.flowable.entity.TriggerRecordEntity;
import com.kingcmaioa.flowable.enums.ConfigEnum;
import com.kingcmaioa.flowable.enums.DivideRuleEnum;
import com.kingcmaioa.flowable.enums.NodeEnum;
import com.kingcmaioa.flowable.enums.NodeTypeEnum;
import com.kingcmaioa.flowable.enums.OperatorStateEnum;
import com.kingcmaioa.flowable.enums.TaskStatusEnum;
import com.kingcmaioa.flowable.enums.TriggerRecordEnum;
import com.kingcmaioa.flowable.mapper.EventLogMapper;
import com.kingcmaioa.flowable.mapper.OperatorMapper;
import com.kingcmaioa.flowable.mapper.RevokeMapper;
import com.kingcmaioa.flowable.mapper.TaskLineMapper;
import com.kingcmaioa.flowable.mapper.TaskMapper;
import com.kingcmaioa.flowable.mapper.TriggerRecordMapper;
import com.kingcmaioa.flowable.model.flowable.FlowAbleUrl;
import com.kingcmaioa.flowable.model.flowable.FlowableHistoricModel;
import com.kingcmaioa.flowable.model.flowable.FlowableNodeModel;
import com.kingcmaioa.flowable.model.flowable.NextOrPrevFo;
import com.kingcmaioa.flowable.model.task.FlowMethod;
import com.kingcmaioa.flowable.model.task.FlowModel;
import com.kingcmaioa.flowable.model.templatenode.TaskNodeModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.AuxiliaryInfo;
import com.kingcmaioa.flowable.model.templatenode.nodejson.AuxiliaryInfoConfig;
import com.kingcmaioa.flowable.model.templatenode.nodejson.NodeModel;
import com.kingcmaioa.flowable.model.util.FlowNature;
import com.kingcmaioa.model.document.FlowFileModel;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/29 10:29
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class NodeUtil {
    
    private final FlowAbleUrl flowAbleUrl;
    
    private final ServiceUtil serviceUtil;
    
    private final FlowUtil flowUtil;
    
    private final TaskMapper taskMapper;
    
    private final RevokeMapper revokeMapper;
    
    private final EventLogMapper eventLogMapper;
    
    private final OperatorMapper operatorMapper;
    
    private final TaskLineMapper taskLineMapper;
    
    private final TriggerRecordMapper triggerRecordMapper;
    
    /**
     * 流程图信息
     *
     * @param model 参数
     */
    public List<TaskNodeModel> getNodeList(FlowModel model) throws WorkFlowException {
        List<TaskNodeModel> nodeList = new ArrayList<>();
        FlowModel flowModel = JsonUtil.getJsonToBean(model, FlowModel.class);
        TaskEntity taskEntity = flowModel.getTaskEntity();
        // 终止后 任务详情的流程图，需全部置灰
        if (ObjectUtil.equals(TaskStatusEnum.CANCEL.getCode(), taskEntity.getStatus())) {
            return nodeList;
        }
        RevokeEntity revokeEntity = revokeMapper.getRevokeTask(taskEntity.getId());
        boolean isRevoke = revokeEntity != null;
        String taskId = isRevoke ? revokeEntity.getTaskId() : taskEntity.getId();
        List<TemplateNodeEntity> nodeEntities = flowModel.getNodeEntityList();
        // 当前节点
        String currentNodeCode =
                StringUtil.isNotEmpty(taskEntity.getCurrentNodeCode()) ? taskEntity.getCurrentNodeCode() : "";
        List<String> currentNodes = new ArrayList<>(Arrays.asList(currentNodeCode.split(",")));
        // 未经过的节点
        List<String> tobePass = flowAbleUrl.getTobePass(taskEntity.getInstanceId());
        if (currentNodeCode.equals(FlowNature.END_CODE)) {
            currentNodes = nodeEntities.stream()
                    .filter(t -> NodeEnum.END.getType().equals(t.getNodeType()))
                    .map(TemplateNodeEntity::getNodeCode)
                    .collect(Collectors.toList());
        }
        // 经过的节点
        FlowMethod flowMethod = new FlowMethod();
        flowMethod.setTobePass(tobePass);
        flowMethod.setCurrentNodes(currentNodes);
        flowMethod.setTaskId(taskEntity.getId());
        flowMethod.setTaskEntity(taskEntity);
        flowMethod.setNodeEntityList(nodeEntities);
        List<String> passed = this.getPassed(flowMethod);
        nodeEntities.stream()
                .filter(e -> e.getNodeType().equals(NodeEnum.START.getType()))
                .findFirst()
                .ifPresent(start -> passed.add(start.getNodeCode()));
        
        List<TriggerRecordEntity> triggerRecordList = triggerRecordMapper.getListByTaskId(taskId);
        
        List<String> typeList = ImmutableList.of(NodeEnum.GLOBAL.getType(), NodeEnum.CONNECT.getType());
        List<String> divideList = Arrays.stream(DivideRuleEnum.values())
                .map(DivideRuleEnum::getType)
                .collect(Collectors.toList());
        divideList.addAll(typeList);
        
        flowMethod.setFlowModel(flowModel);
        flowMethod.setErrorRule(false);
        flowMethod.setExtraRule(true);
        
        Map<String, List<NodeModel>> nodeModelMap = new HashMap<>();
        
        // 节点 (-1没有经过,0.经过 1.当前 2.未经过)
        for (TemplateNodeEntity node : nodeEntities) {
            String nodeCode = node.getNodeCode();
            String nodeType = node.getNodeType();
            // 跳过全局节点、连接线
            if (!divideList.contains(nodeType)) {
                TaskNodeModel taskNodeModel = JsonUtil.getJsonToBean(node, TaskNodeModel.class);
                // 节点名称
                NodeModel nodeModel = JsonUtil.getJsonToBean(node.getNodeJson(), NodeModel.class);
                taskNodeModel.setNodeName(nodeModel.getNodeName());
                if (CollUtil.isNotEmpty(currentNodes) && currentNodes.contains(nodeCode)) {
                    taskNodeModel.setType(NodeTypeEnum.CURRENT.getType());
                    if (NodeEnum.END.getType().equals(nodeType)) {
                        taskNodeModel.setType(NodeTypeEnum.PASS.getType());
                    }
                }
                
                if (CollUtil.isNotEmpty(passed) && passed.contains(nodeCode)) {
                    taskNodeModel.setType(NodeTypeEnum.PASS.getType());
                }
                
                boolean isDecision = NodeEnum.DECISION_PROCESS.contains(nodeModel.getType());
                
                //决策流
                if (isDecision) {
                    String groupId = StringUtils.isNotEmpty(nodeModel.getGroupId()) ? nodeModel.getGroupId() : nodeCode;
                    List<NodeModel> groupIdList =
                            nodeModelMap.get(groupId) != null ? nodeModelMap.get(groupId) : new ArrayList<>();
                    groupIdList.add(nodeModel);
                    nodeModelMap.put(groupId, groupIdList);
                } else {
                    TriggerRecordEntity triggerRecord = triggerRecordList.stream()
                            .filter(e -> ObjectUtil.equals(e.getNodeCode(), nodeModel.getNodeId()))
                            .findFirst()
                            .orElse(null);
                    if (null != triggerRecord && !isRevoke) {
                        String type = NodeTypeEnum.CURRENT.getType();
                        if (ObjectUtil.equals(triggerRecord.getStatus(), TriggerRecordEnum.PASSED.getCode())) {
                            type = NodeTypeEnum.PASS.getType();
                        } else if (ObjectUtil.equals(triggerRecord.getStatus(),
                                TriggerRecordEnum.EXCEPTION.getCode())) {
                            type = NodeTypeEnum.EXCEPTION.getType();
                        }
                        taskNodeModel.setType(type);
                    }
                    
                    List<String> userNameList = new ArrayList<>();
                    
                    if (Objects.equals(NodeEnum.START.getType(), nodeType)) {
                        List<String> userIds = new ArrayList<>();
                        userIds.add(taskEntity.getCreatorUserId());
                        List<UserEntity> users = serviceUtil.getUserName(userIds);
                        UserEntity user = users.get(0);
                        userNameList.add(user.getRealName() + "/" + user.getAccount());
                        if (!TaskStatusEnum.TO_BE_SUBMIT.getCode().equals(taskEntity.getStatus())) {
                            taskNodeModel.setType(NodeTypeEnum.PASS.getType());
                        }
                    } else if (Objects.equals(NodeEnum.SUB_FLOW.getType(), nodeType)) {
                        QueryWrapper<TaskEntity> queryWrapper = new QueryWrapper<>();
                        queryWrapper.lambda()
                                .eq(TaskEntity::getParentId, taskId)
                                .eq(TaskEntity::getSubCode, node.getNodeCode());
                        List<TaskEntity> list = taskMapper.selectList(queryWrapper);
                        List<String> userIds;
                        if (CollUtil.isNotEmpty(list)) {
                            userIds = list.stream().map(TaskEntity::getCreatorUserId).collect(Collectors.toList());
                        } else {
                            flowMethod.setNodeEntity(node);
                            userIds = flowUtil.userListAll(flowMethod);
                        }
                        List<UserEntity> users = serviceUtil.getUserName(userIds);
                        if (CollUtil.isNotEmpty(users)) {
                            for (UserEntity user : users) {
                                userNameList.add(user.getRealName() + "/" + user.getAccount());
                            }
                        }
                    } else if (ImmutableList.of(NodeEnum.APPROVER.getType(), NodeEnum.PROCESSING.getType())
                            .contains(nodeType)) {
                        List<OperatorEntity> operatorList = operatorMapper.getByNodeCode(taskId, node.getNodeCode());
                        
                        Integer counterSign = nodeModel.getCounterSign();
                        
                        // 获取生成经办的人
                        List<Integer> statusList = ImmutableList.of(OperatorStateEnum.REVOKE.getCode(),
                                OperatorStateEnum.ADD_SIGN.getCode(), OperatorStateEnum.ASSIST.getCode());
                        List<OperatorEntity> list = operatorList.stream()
                                .filter(e -> !statusList.contains(e.getStatus()) && ObjectUtil.equals(e.getParentId(),
                                        FlowNature.PARENT_ID))
                                .collect(Collectors.toList());
                        List<String> userIds = list.stream()
                                .map(OperatorEntity::getHandleId)
                                .collect(Collectors.toList());
                        // 依次审批
                        if (counterSign.equals(FlowNature.IMPROPER_APPROVER)) {
                            OperatorEntity last = list.stream()
                                    .filter(e -> e.getCompletion().equals(FlowNature.NORMAL))
                                    .findFirst()
                                    .orElse(null);
                            if (null != last && StringUtils.isNotBlank(last.getHandleAll())) {
                                String[] split = last.getHandleAll().split(",");
                                userIds = Arrays.stream(split).collect(Collectors.toList());
                            }
                        }
                        
                        if (CollUtil.isEmpty(userIds)) {
                            flowMethod.setNodeEntity(node);
                            userIds = flowUtil.userListAll(flowMethod);
                        }
                        
                        // 经办处理人的id为0，为系统自动通过
                        if (userIds.contains(FlowNature.SYSTEM_CODE) || CollUtil.isEmpty(userIds)) {
                            nodeList.add(taskNodeModel);
                            continue;
                        }
                        
                        Set<String> userIdList = new LinkedHashSet<>(userIds);
                        List<UserEntity> users = serviceUtil.getUserName(userIds);
                        
                        if (CollUtil.isNotEmpty(users)) {
                            for (String userId : userIdList) {
                                users.stream()
                                        .filter(e -> e.getId().equals(userId))
                                        .findFirst()
                                        .ifPresent(
                                                user -> userNameList.add(user.getRealName() + "/" + user.getAccount()));
                            }
                        }
                    }
                    taskNodeModel.setUserName(String.join(",", userNameList));
                    nodeList.add(taskNodeModel);
                }
            }
        }
        
        //决策节点
        if (!nodeModelMap.isEmpty()) {
            Map<String, List<String>> groupMap = new HashMap<>();
            for (Map.Entry<String, List<NodeModel>> node : nodeModelMap.entrySet()) {
                String groupId = node.getKey();
                List<NodeModel> value = node.getValue();
                for (NodeModel nodeModel : value) {
                    String nodeType = nodeModel.getType();
                    String nodeCode = nodeModel.getNodeId();
                    TaskNodeModel taskNodeModel = new TaskNodeModel();
                    taskNodeModel.setNodeType(nodeModel.getType());
                    taskNodeModel.setNodeCode(nodeModel.getNodeId());
                    taskNodeModel.setNodeName(nodeModel.getNodeName());
                    List<String> nodeTypeList = ImmutableList.of(NodeEnum.DECISION_START.getType(),
                            NodeEnum.DECISION.getType());
                    NodeModel decisionStart = value.stream()
                            .filter(e -> Objects.equals(groupId, e.getGroupId()) && Objects.equals(
                                    NodeEnum.DECISION_START.getType(), e.getType()))
                            .findFirst()
                            .orElse(null);
                    boolean isStart = !nodeTypeList.contains(nodeType) && decisionStart != null;
                    flowModel.setNodeCode(isStart ? decisionStart.getNodeId() : nodeCode);
                    List<String> groupList = groupMap.get(groupId) != null ? groupMap.get(groupId) : new ArrayList<>();
                    List<String> idList = new ArrayList<>(groupList);
                    if (!groupMap.containsKey(groupId)) {
                        TaskEntity task = new TaskEntity();
                        task.setId(taskId);
                        task.setCurrentNodeCode(taskEntity.getCurrentNodeCode());
                        idList.addAll(nodePrevIdList(flowModel, nodeList, task));
                    }
                    if (!idList.isEmpty()) {
                        if (!nodeTypeList.contains(nodeType)) {
                            if (isStart) {
                                TriggerRecordEntity codeRecord = triggerRecordList.stream()
                                        .filter(e -> ObjectUtil.equals(e.getNodeCode(), nodeCode))
                                        .findFirst()
                                        .orElse(null);
                                
                                TriggerRecordEntity startCodeRecord = triggerRecordList.stream()
                                        .filter(e -> ObjectUtil.equals(e.getNodeCode(), decisionStart.getNodeId()))
                                        .findFirst()
                                        .orElse(null);
                                
                                if (codeRecord != null && startCodeRecord != null
                                        && codeRecord.getStartTime().getTime() >= startCodeRecord.getStartTime()
                                        .getTime()) {
                                    taskNodeModel.setType(NodeTypeEnum.PASS.getType());
                                    if (ObjectUtil.equals(codeRecord.getStatus(),
                                            TriggerRecordEnum.EXCEPTION.getCode())) {
                                        taskNodeModel.setType(NodeTypeEnum.EXCEPTION.getType());
                                    }
                                }
                                if (Objects.equals(NodeEnum.DECISION_END.getType(), nodeType)) {
                                    taskNodeModel.setType(NodeTypeEnum.PASS.getType());
                                }
                            }
                        } else {
                            taskNodeModel.setType(NodeTypeEnum.PASS.getType());
                        }
                    }
                    groupMap.put(groupId, idList);
                    nodeList.add(taskNodeModel);
                }
            }
        }
        return nodeList;
    }
    
    /**
     * 上一个节点节点信息
     *
     * @param flowModel 参数
     * @param nodeList  节点数据
     */
    public List<String> nodePrevIdList(FlowModel flowModel, List<TaskNodeModel> nodeList, TaskEntity taskEntity)
            throws WorkFlowException {
        NextOrPrevFo fo = new NextOrPrevFo();
        fo.setDeploymentId(flowModel.getDeploymentId());
        fo.setTaskKey(flowModel.getNodeCode());
        List<String> prevList = flowAbleUrl.getPrev(fo);
        List<String> currentNodeCode = taskEntity.getCurrentNodeCode() != null ? new ArrayList<>(
                Arrays.asList(taskEntity.getCurrentNodeCode().split(","))) : new ArrayList<>();
        List<String> idList = new ArrayList<>();
        List<String> currentList = new ArrayList<>();
        for (String nodeCode : prevList) {
            TaskNodeModel nodeModel = nodeList.stream()
                    .filter(e -> Objects.equals(e.getNodeCode(), nodeCode))
                    .findFirst()
                    .orElse(new TaskNodeModel());
            if (Objects.equals(NodeTypeEnum.PASS.getType(), nodeModel.getType())) {
                idList.add(nodeCode);
            }
            if (currentNodeCode.contains(nodeCode)) {
                currentList.add(nodeCode);
            }
        }
        //上节点没有通过或者上节点是当前节点
        if (!currentList.isEmpty() || idList.isEmpty()) {
            return new ArrayList<>();
        }
        List<String> lineKeyList = taskLineMapper.getLineKeyList(taskEntity.getId());
        FlowableNodeModel info = flowAbleUrl.getElementInfo(flowModel.getDeploymentId(), flowModel.getNodeCode());
        List<String> incomingList = info.getIncomingList();
        List<String> list = new ArrayList<>();
        for (String code : incomingList) {
            boolean isCode = lineKeyList.contains(code);
            if (isCode) {
                list.add(code);
                break;
            }
        }
        return list;
    }
    
    /**
     * 经过的节点
     *
     * @param flowMethod 参数
     */
    public List<String> getPassed(FlowMethod flowMethod) {
        List<String> tobePass = flowMethod.getTobePass();
        List<String> currentNodes = flowMethod.getCurrentNodes();
        TaskEntity taskEntity = flowMethod.getTaskEntity();
        String taskId = flowMethod.getTaskId();
        List<TemplateNodeEntity> nodeEntityList = flowMethod.getNodeEntityList();
        List<String> resList = new ArrayList<>();
        
        QueryWrapper<OperatorEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda()
                .eq(OperatorEntity::getTaskId, taskId)
                .ne(OperatorEntity::getStatus, OperatorStateEnum.FUTILITY.getCode());
        List<OperatorEntity> operatorList = operatorMapper.selectList(wrapper);
        if (CollUtil.isNotEmpty(operatorList)) {
            List<String> nodeCodes = operatorList.stream()
                    .map(OperatorEntity::getNodeCode)
                    .filter(e -> !currentNodes.contains(e))
                    .collect(Collectors.toList());
            resList.addAll(nodeCodes);
        }
        
        QueryWrapper<EventLogEntity> eventLogWrapper = new QueryWrapper<>();
        eventLogWrapper.lambda().eq(EventLogEntity::getTaskId, taskId);
        eventLogWrapper.lambda().select(EventLogEntity::getId, EventLogEntity::getNodeCode);
        List<EventLogEntity> eventLogList = eventLogMapper.selectList(eventLogWrapper);
        if (CollUtil.isNotEmpty(eventLogList)) {
            List<String> nodeCodes = eventLogList.stream()
                    .map(EventLogEntity::getNodeCode)
                    .filter(e -> !currentNodes.contains(e))
                    .collect(Collectors.toList());
            resList.addAll(nodeCodes);
        }
        
        RevokeEntity revokeEntity = revokeMapper.getRevokeTask(taskEntity.getId());
        if (null != revokeEntity) {
            taskId = revokeEntity.getTaskId();
        }
        if (!ObjectUtil.equals(TaskStatusEnum.BACKED.getCode(), taskEntity.getStatus())) {
            QueryWrapper<TaskEntity> taskWrapper = new QueryWrapper<>();
            taskWrapper.lambda().eq(TaskEntity::getParentId, taskId);
            List<TaskEntity> subFlowList = taskMapper.selectList(taskWrapper);
            List<String> historic = new ArrayList<>();
            try {
                historic = flowAbleUrl.getHistoric(taskEntity.getInstanceId())
                        .stream()
                        .map(FlowableHistoricModel::getCode)
                        .collect(Collectors.toList());
            } catch (Exception e) {
                log.info(e.getMessage());
            }
            if (CollUtil.isNotEmpty(subFlowList)) {
                List<String> subCodes = subFlowList.stream()
                        .map(TaskEntity::getSubCode)
                        .filter(e -> !currentNodes.contains(e) && !tobePass.contains(e))
                        .collect(Collectors.toList());
                if (null != revokeEntity) {
                    subCodes = subCodes.stream().filter(historic::contains).collect(Collectors.toList());
                }
                resList.addAll(subCodes);
            }
            QueryWrapper<EventLogEntity> eventWrapper = new QueryWrapper<>();
            eventWrapper.lambda().eq(EventLogEntity::getTaskId, taskId);
            List<EventLogEntity> eventList = eventLogMapper.selectList(eventWrapper);
            if (CollUtil.isNotEmpty(eventList)) {
                List<String> eventCodes = eventList.stream()
                        .map(EventLogEntity::getNodeCode)
                        .filter(e -> !currentNodes.contains(e) && !tobePass.contains(e))
                        .collect(Collectors.toList());
                if (null != revokeEntity) {
                    eventCodes = eventCodes.stream().filter(historic::contains).collect(Collectors.toList());
                }
                resList.addAll(eventCodes);
            }
            // 撤销会跳过办理节点
            if (null != revokeEntity) {
                List<String> finalHistoric = historic;
                List<String> processingList = nodeEntityList.stream()
                        .filter(e -> ObjectUtil.equals(e.getNodeType(), NodeEnum.PROCESSING.getType())
                                && !currentNodes.contains(e.getNodeCode()) && finalHistoric.contains(e.getNodeCode()))
                        .map(TemplateNodeEntity::getNodeCode)
                        .collect(Collectors.toList());
                if (CollUtil.isNotEmpty(processingList)) {
                    resList.addAll(processingList);
                }
            }
        }
        return resList;
    }
    
    /**
     * 辅助信息 添加归档文件信息
     *
     * @param currentNode    节点
     * @param taskEntity     实例
     * @param nodeProperties 节点属性
     */
    public void setFlowFile(NodeModel currentNode, TaskEntity taskEntity, Map<String, Object> nodeProperties) {
        List<AuxiliaryInfo> auxiliaryList = currentNode.getAuxiliaryInfo();
        if (auxiliaryList.isEmpty()) {
            return;
        }
        AuxiliaryInfo auxiliary = auxiliaryList.stream()
                .filter(e -> ObjectUtil.equals(e.getId(), 3))
                .findFirst()
                .orElse(null);
        if (null == auxiliary) {
            return;
        }
        AuxiliaryInfoConfig auxiliaryConfig = auxiliary.getConfig();
        if (ObjectUtil.equals(ConfigEnum.NONE.getType(), auxiliaryConfig.getOn())) {
            return;
        }
        String templateId = taskEntity.getTemplateId();
        FlowFileModel flowFileModel = new FlowFileModel();
        flowFileModel.setTemplateId(templateId);
        flowFileModel.setUserId(UserProvider.getLoginUserId());
        flowFileModel.setDataRange(auxiliaryConfig.getDataRange());
        List<Map<String, Object>> flowFile = serviceUtil.getFlowFile(flowFileModel);
        if (CollUtil.isEmpty(flowFile)) {
            return;
        }
        auxiliaryConfig.setFileList(flowFile);
        nodeProperties.put("auxiliaryInfo", auxiliaryList);
    }
}
