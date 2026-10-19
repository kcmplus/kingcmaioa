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
import cn.hutool.json.JSONConfig;
import cn.hutool.json.JSONUtil;
import com.google.common.collect.ImmutableList;
import com.kingcmaioa.base.entity.CommonVariate;
import com.kingcmaioa.emnus.SearchMethodEnum;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.TriggerRecordEntity;
import com.kingcmaioa.flowable.entity.TriggerTaskEntity;
import com.kingcmaioa.flowable.enums.FieldEnum;
import com.kingcmaioa.flowable.enums.NodeEnum;
import com.kingcmaioa.flowable.mapper.TaskLineMapper;
import com.kingcmaioa.flowable.mapper.TriggerRecordMapper;
import com.kingcmaioa.flowable.model.decision.DecisionModel;
import com.kingcmaioa.flowable.model.flowable.FlowAbleUrl;
import com.kingcmaioa.flowable.model.flowable.FlowableTaskModel;
import com.kingcmaioa.flowable.model.flowable.OutgoingFlowsFo;
import com.kingcmaioa.flowable.model.task.FlowMethod;
import com.kingcmaioa.flowable.model.templatejson.FlowParamModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.GroupsModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.NodeModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.ProperCond;
import com.kingcmaioa.flowable.model.trigger.ExecuteModel;
import com.kingcmaioa.flowable.model.util.FlowNature;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class DecisionUtil {
    
    private final FlowUtil flowUtil;
    
    private final FlowAbleUrl flowAbleUrl;
    
    private final ServiceUtil serviceUtil;
    
    private final ConditionUtil conditionUtil;
    
    private final TaskLineMapper taskLineMapper;
    
    private final TriggerRecordMapper triggerRecordMapper;
    
    /**
     * 交叉决策表
     *
     * @param model        参数
     * @param recordEntity 实体
     */
    public void crossTable(ExecuteModel model, TriggerRecordEntity recordEntity) throws WorkFlowException {
        NodeModel nodeModel = model.getNodeModel();
        
        StringJoiner joiner = new StringJoiner("_");
        DecisionModel config = nodeModel.getCrossTableFormConfig();
        
        List<String> leftResult = new ArrayList<>();
        Map<Integer, String> leftField = config.getLeftField();
        List<DecisionModel> leftHeaders = config.getLeftHeaders();
        this.crossRule(model, leftHeaders, leftField, leftResult);
        joiner.add(leftResult.isEmpty() ? "" : leftResult.get(0));
        
        List<String> topResult = new ArrayList<>();
        Map<Integer, String> topField = config.getTopField();
        List<DecisionModel> topHeaders = config.getTopHeaders();
        this.crossRule(model, topHeaders, topField, topResult);
        joiner.add(topResult.isEmpty() ? "" : topResult.get(0));
        
        Object result = "";
        Map<String, Object> decisionData = model.getDecisionData();
        Map<String, GroupsModel> resultMap = config.getResultData();
        GroupsModel resultData = resultMap.get(joiner.toString());
        if (resultData != null) {
            Integer type = resultData.getFieldType();
            Object value = resultData.getFieldValue();
            if (Objects.equals(FieldEnum.CUSTOM.getCode(), type)) {
                result = value;
            } else {
                result = decisionData.get(value + "|" + type);
            }
        }
        String value = String.valueOf(result);
        if (result instanceof List || result instanceof Map) {
            value = JSONUtil.parse(result, JSONConfig.create().setIgnoreNullValue(false)).toStringPretty();
        }
        
        recordEntity.setResultData(value);
        
        errorRule(model, true);
        
        nodeData(model, new HashMap<>(), result);
        
        errorRule(model, false);
    }
    
    /**
     * 解析交叉决策
     *
     * @param model      参数
     * @param ruleList   条件数据
     * @param fieldMap   字段
     * @param resultList 结果id
     */
    private void crossRule(ExecuteModel model, List<DecisionModel> ruleList, Map<Integer, String> fieldMap,
            List<String> resultList) {
        if (resultList.isEmpty()) {
            for (DecisionModel crossTableRule : ruleList) {
                List<ProperCond> conditions = crossTableRule.getConditions();
                Integer level = crossTableRule.getLevel();
                String field = fieldMap.get(level);
                properCond(conditions, field);
                boolean result = true;
                if (CollUtil.isNotEmpty(conditions)) {
                    String matchLogic = crossTableRule.getMatchLogic();
                    FlowMethod flowMethod = new FlowMethod();
                    flowMethod.setConditions(conditions);
                    flowMethod.setMatchLogic(matchLogic);
                    flowMethod.setFormData(model.getDecisionData());
                    result = conditionUtil.hasCondition(flowMethod);
                }
                if (result) {
                    List<DecisionModel> child = crossTableRule.getChildren();
                    boolean isResult = CollUtil.isEmpty(child);
                    if (isResult) {
                        resultList.add(crossTableRule.getId());
                        return;
                    }
                    crossRule(model, child, fieldMap, resultList);
                }
            }
        }
    }
    
    /**
     * 规则集
     *
     * @param model        参数
     * @param recordEntity 实体
     */
    public void rules(ExecuteModel model, TriggerRecordEntity recordEntity) throws WorkFlowException {
        NodeModel nodeModel = model.getNodeModel();
        DecisionModel config = nodeModel.getRulesConfig();
        
        Map<String, Object> decisionData = model.getDecisionData();
        List<ProperCond> conditions = config.getConditions();
        properCond(conditions);
        boolean result = true;
        if (CollUtil.isNotEmpty(conditions)) {
            String matchLogic = config.getMatchLogic();
            FlowMethod flowMethod = new FlowMethod();
            flowMethod.setConditions(conditions);
            flowMethod.setMatchLogic(matchLogic);
            flowMethod.setFormData(decisionData);
            result = conditionUtil.hasCondition(flowMethod);
        }
        Integer resultData = config.getResultType();
        if (!result) {
            resultData = Objects.equals(FlowNature.NOT_PASS, resultData) ? FlowNature.PASS : FlowNature.NOT_PASS;
        }
        
        recordEntity.setResultData(Objects.equals(FlowNature.PASS, resultData) ? "通过" : "不通过");
        
        errorRule(model, true);
        
        nodeData(model, new HashMap<>(), recordEntity.getResultData());
        
        errorRule(model, false);
        
    }
    
    /**
     * 赋值节点
     *
     * @param model        参数
     * @param recordEntity 实体
     */
    public void assignment(ExecuteModel model, TriggerRecordEntity recordEntity) throws WorkFlowException {
        NodeModel nodeModel = model.getNodeModel();
        
        Map<String, String> variableData = new HashMap<>();
        Map<String, Object> decisionData = model.getDecisionData();
        Map<String, Object> dataMap = new LinkedHashMap<>();
        List<String> dataList = new ArrayList<>();
        List<DecisionModel> config = nodeModel.getAssignmentConfig();
        List<String> list = new ArrayList<>();
        if (CollUtil.isNotEmpty(config)) {
            for (DecisionModel assignModel : config) {
                List<ProperCond> conditions = assignModel.getConditions();
                properCond(conditions);
                boolean result = true;
                if (CollUtil.isNotEmpty(conditions)) {
                    String matchLogic = assignModel.getMatchLogic();
                    FlowMethod flowMethod = new FlowMethod();
                    flowMethod.setConditions(conditions);
                    flowMethod.setMatchLogic(matchLogic);
                    flowMethod.setFormData(decisionData);
                    result = conditionUtil.hasCondition(flowMethod);
                }
                if (result) {
                    List<GroupsModel> assignamentList = assignModel.getAssignmentList();
                    if (CollUtil.isNotEmpty(assignamentList)) {
                        for (GroupsModel groupsModel : assignamentList) {
                            String field = groupsModel.getField();
                            Integer fieldValueType = groupsModel.getFieldValueType();
                            Object fieldValue = groupsModel.getFieldValue();
                            String value = fieldValue + "|" + fieldValueType;
                            StringJoiner name = new StringJoiner("=");
                            name.add(field.split("\\|")[0]);
                            if (Objects.equals(FieldEnum.CUSTOM.getCode(), fieldValueType)) {
                                String dataValue = fieldValue != null ? String.valueOf(fieldValue) : "";
                                dataMap.put(field, dataValue);
                                dataList.add(dataValue);
                                name.add(dataValue);
                            } else {
                                Object data = decisionData.get(value);
                                String dataValue = data != null ? String.valueOf(data) : null;
                                if (data instanceof List) {
                                    try {
                                        List<String> dataAll = JsonUtil.getJsonToList(data, String.class);
                                        List<String> valueList = new ArrayList<>(dataAll);
                                        dataValue = String.join(",", valueList);
                                    } catch (Exception e) {
                                        e.getStackTrace();
                                    }
                                }
                                dataMap.put(field, data);
                                dataList.add(dataValue);
                                name.add(dataValue);
                            }
                            //赋值公有变量数据
                            if (StringUtils.isNotEmpty(field) && field.contains("|" + FieldEnum.PUBLIC.getCode())) {
                                Object publicValue = dataMap.get(field);
                                variableData.put(field.replace("|" + FieldEnum.PUBLIC.getCode(), ""),
                                        publicValue != null ? String.valueOf(publicValue) : "");
                            }
                            list.add(name.toString());
                        }
                    }
                }
            }
        }
        
        String result = list.isEmpty() ? null
                : JSONUtil.parse(list, JSONConfig.create().setIgnoreNullValue(false)).toStringPretty();
        
        recordEntity.setResultData(result);
        
        errorRule(model, true);
        
        nodeData(model, dataMap, dataList.isEmpty() ? null : String.join(",", dataList));
        
        errorRule(model, false);
        
        serviceUtil.setVariableData(variableData);
    }
    
    /**
     * 多元计算
     *
     * @param model        参数
     * @param recordEntity 实体
     */
    public void multiCompute(ExecuteModel model, TriggerRecordEntity recordEntity) throws WorkFlowException {
        NodeModel nodeModel = model.getNodeModel();
        
        Map<String, Object> decisionData = model.getDecisionData();
        
        DecisionModel config = nodeModel.getMultiComputeConfig();
        String expression = config.getExpression();
        
        Map<String, Object> data = new HashMap<>(decisionData);
        
        CommonVariate variate = new CommonVariate();
        variate.setField(RandomUtil.uuId());
        variate.setExpression(expression);
        
        Map<String, Object> dataValue = new HashMap<>();
        
        for (Map.Entry<String, Object> object : data.entrySet()) {
            String key = object.getKey();
            Object value = object.getValue();
            dataValue.put(key, value != null ? "'" + value + "'" : "");
        }
        
        Map<String, Object> variableData = serviceUtil.getVariableData(ImmutableList.of(variate), dataValue);
        Object result = variableData.get(variate.getField());
        
        try {
            result = new BigDecimal(String.valueOf(result));
        } catch (Exception e) {
            throw new WorkFlowException("计算结果报错");
        }
        
        recordEntity.setResultData(result.toString());
        
        errorRule(model, true);
        
        nodeData(model, new HashMap<>(), result);
        
        errorRule(model, false);
        
    }
    
    /**
     * 决策开始
     *
     * @param model        参数
     * @param recordEntity 实体
     */
    public void start(ExecuteModel model, TriggerRecordEntity recordEntity) throws WorkFlowException {
        Map<String, Object> decisionData = model.getDecisionData();
        
        Map<String, Object> result = new LinkedHashMap<>();
        for (Map.Entry<String, Object> map : decisionData.entrySet()) {
            String key = map.getKey() != null ? map.getKey() : "";
            if (key.contains("|" + FieldEnum.FIELD.getCode())) {
                result.put(key.replace("|" + FieldEnum.FIELD.getCode(), ""), map.getValue());
            }
        }
        
        recordEntity.setResultData(
                JSONUtil.parse(result, JSONConfig.create().setIgnoreNullValue(false)).toStringPretty());
        
        errorRule(model, true);
        
        nodeData(model, new HashMap<>(), result);
        
        errorRule(model, false);
    }
    
    /**
     * 条件分支
     *
     * @param model        参数
     * @param recordEntity 实体
     */
    public void conditions(ExecuteModel model, TriggerRecordEntity recordEntity) throws WorkFlowException {
        String deploymentId = model.getDeploymentId();
        NodeModel nodeModel = model.getNodeModel();
        String nodeId = nodeModel.getNodeId();
        
        OutgoingFlowsFo flowsFo = new OutgoingFlowsFo();
        flowsFo.setDeploymentId(deploymentId);
        flowsFo.setTaskKey(nodeId);
        List<String> outgoingFlows = flowAbleUrl.getOutgoingFlows(flowsFo);
        
        Map<String, NodeModel> nodes = model.getNodes();
        for (String code : outgoingFlows) {
            NodeModel node = nodes.get(code);
            if (node != null) {
                properCond(node.getConditions());
            }
        }
        
        Map<String, Boolean> variables = decisionVariables(deploymentId, nodeId, model);
        NodeModel global = nodes.get(NodeEnum.GLOBAL.getType());
        List<String> connectList = global.getConnectList();
        List<String> result = new ArrayList<>();
        for (Map.Entry<String, Boolean> object : variables.entrySet()) {
            String code = object.getKey();
            Boolean value = object.getValue();
            if (Boolean.TRUE.equals(value) && connectList.contains(code)) {
                result.add(code);
            }
        }
        
        recordEntity.setResultData(
                JSONUtil.parse(result, JSONConfig.create().setIgnoreNullValue(false)).toStringPretty());
        
        errorRule(model, true);
        
        nodeData(model, new HashMap<>(), result);
        
        errorRule(model, false);
    }
    
    /**
     * 决策结束
     *
     * @param model        参数
     * @param recordEntity 实体
     */
    public void end(ExecuteModel model, TriggerRecordEntity recordEntity) throws WorkFlowException {
        
        NodeModel nodeModel = model.getNodeModel();
        
        Map<String, Object> result = new LinkedHashMap<>();
        Map<String, Object> decisionData = model.getDecisionData();
        List<FlowParamModel> endParameterList =
                nodeModel.getEndParameterList() != null ? nodeModel.getEndParameterList() : new ArrayList<>();
        for (FlowParamModel endModel : endParameterList) {
            String key = endModel.getFieldValue();
            String field = endModel.getField();
            result.put(key, decisionData.get(field));
        }
        recordEntity.setResultData(
                JSONUtil.parse(result, JSONConfig.create().setIgnoreNullValue(false)).toStringPretty());
        
        errorRule(model, true);
        
        nodeData(model, result, result);
        
        errorRule(model, false);
    }
    
    /**
     * 异常规则
     *
     * @param model    参数
     * @param ruleList 异常规则
     */
    public void decisionErrorRule(ExecuteModel model, List<DecisionModel> ruleList) throws WorkFlowException {
        if (CollUtil.isEmpty(ruleList)) {
            return;
        }
        Map<String, Object> decisionData = model.getDecisionData();
        for (DecisionModel ruleModel : ruleList) {
            List<ProperCond> conditions = ruleModel.getConditions();
            String matchLogic = ruleModel.getMatchLogic();
            properCond(conditions);
            if (CollUtil.isNotEmpty(conditions)) {
                FlowMethod flowMethod = new FlowMethod();
                flowMethod.setConditions(conditions);
                flowMethod.setMatchLogic(matchLogic);
                flowMethod.setFormData(decisionData);
                boolean result = conditionUtil.hasCondition(flowMethod);
                if (result) {
                    throw new WorkFlowException(ruleModel.getCode(), ruleModel.getMsg());
                }
            }
        }
    }
    
    /**
     * 简单评分
     *
     * @param model        参数
     * @param recordEntity 实体
     */
    public void rating(ExecuteModel model, TriggerRecordEntity recordEntity) throws WorkFlowException {
        NodeModel nodeModel = model.getNodeModel();
        
        Map<String, Object> decisionData = model.getDecisionData();
        DecisionModel config = nodeModel.getRatingConfig();
        
        try {
            List<BigDecimal> resultList = new ArrayList<>();
            Integer compute = config.getCompute();
            List<DecisionModel> dataList = config.getData() != null ? config.getData() : new ArrayList<>();
            for (DecisionModel decisionModel : dataList) {
                List<BigDecimal> resultData = new ArrayList<>();
                String field = decisionModel.getName();
                Integer weightNum = decisionModel.getWeight();
                List<GroupsModel> settingList = decisionModel.getScorecardsSettings();
                if (CollUtil.isNotEmpty(settingList)) {
                    for (int i = 0; i < settingList.size(); i++) {
                        GroupsModel groups = settingList.get(i);
                        GroupsModel groupsModel = new GroupsModel();
                        groupsModel.setField(field);
                        groupsModel.setSymbol(groups.getSymbol());
                        groupsModel.setFieldType(FieldEnum.FIELD.getCode());
                        groupsModel.setFieldValue(groups.getFieldValue());
                        ProperCond properCond = new ProperCond();
                        properCond.setGroups(ImmutableList.of(groupsModel));
                        List<ProperCond> conditions = new ArrayList<>();
                        conditions.add(properCond);
                        properCond(conditions);
                        FlowMethod flowMethod = new FlowMethod();
                        flowMethod.setConditions(conditions);
                        flowMethod.setMatchLogic(SearchMethodEnum.AND.getSymbol());
                        flowMethod.setFormData(decisionData);
                        boolean result = conditionUtil.hasCondition(flowMethod);
                        if (result || i == settingList.size() - 1) {
                            Integer type = groups.getFieldValueType();
                            String fraction = groups.getFraction();
                            String value = groups.getFraction() + "|" + type;
                            if (Objects.equals(FieldEnum.CUSTOM.getCode(), type)) {
                                resultData.add(new BigDecimal(fraction));
                            } else {
                                resultData.add(new BigDecimal(String.valueOf(decisionData.get(value))));
                            }
                            break;
                        }
                    }
                }
                BigDecimal total = resultData.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
                if (Objects.equals(FlowNature.WEIGHT, compute)) {
                    total = total.multiply(new BigDecimal(weightNum)).divide(new BigDecimal(100));
                }
                resultList.add(total);
            }
            
            BigDecimal sum = resultList.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
            
            recordEntity.setResultData(sum.toString());
            
            errorRule(model, true);
            
            nodeData(model, new HashMap<>(), sum);
            
        } catch (Exception e) {
            throw new WorkFlowException("计算结果报错");
        }
        
        errorRule(model, false);
    }
    
    /**
     * 公共方法
     *
     * @param model 参数
     * @param isWay 验证规则
     */
    public void errorRule(ExecuteModel model, boolean isWay) throws WorkFlowException {
        NodeModel nodeModel = model.getNodeModel();
        List<DecisionModel> dmnErrorRule =
                nodeModel.getDecisionErrorRule() != null ? nodeModel.getDecisionErrorRule() : new ArrayList<>();
        List<DecisionModel> ruleList = new ArrayList<>();
        for (DecisionModel decisionModel : dmnErrorRule) {
            if (Objects.equals(decisionModel.getWay(),
                    isWay ? FlowNature.DECISION_BEFORE : FlowNature.DECISION_AFTER)) {
                ruleList.add(decisionModel);
            }
        }
        decisionErrorRule(model, ruleList);
    }
    
    /**
     * 调整条件数据
     *
     * @param conditions 参数
     */
    public void properCond(List<ProperCond> conditions) {
        properCond(conditions, null);
    }
    
    /**
     * 调整条件数据
     *
     * @param conditions 参数
     * @param field      条件字段
     */
    public void properCond(List<ProperCond> conditions, String field) {
        if (CollUtil.isNotEmpty(conditions)) {
            for (ProperCond cond : conditions) {
                List<GroupsModel> groups = cond.getGroups();
                if (CollUtil.isNotEmpty(groups)) {
                    for (GroupsModel groupsModel : groups) {
                        if (StringUtils.isNotEmpty(field)) {
                            groupsModel.setField(field);
                        }
                        if (!Objects.equals(FieldEnum.CUSTOM.getCode(), groupsModel.getFieldValueType())) {
                            groupsModel.setFieldValue(
                                    groupsModel.getFieldValue() + "|" + groupsModel.getFieldValueType());
                            groupsModel.setFieldValueType(FieldEnum.FIELD.getCode());
                        }
                        groupsModel.setFieldType(FieldEnum.FIELD.getCode());
                    }
                }
            }
        }
    }
    
    /**
     * 添加数据
     *
     * @param model 参数
     * @param value 数据
     */
    public void nodeData(ExecuteModel model, Map<String, Object> data, Object value) {
        NodeModel nodeModel = model.getNodeModel();
        String nodeId = nodeModel.getNodeId();
        data.put(nodeId + "|" + FieldEnum.NODE.getCode(), value);
        Map<String, Object> decisionData = model.getDecisionData();
        decisionData.putAll(data);
        List<String> list = model.getList();
        list.addAll(data.keySet());
    }
    
    /**
     * 决策流调用到结束
     *
     * @param model 参数
     */
    public NodeModel decisionEnd(ExecuteModel model) {
        List<NodeModel> list = getDecisionList(model);
        List<String> decisionList = ImmutableList.of(NodeEnum.DECISION_END.getType(), NodeEnum.END.getType());
        return list.stream().filter(e -> decisionList.contains(e.getType())).findFirst().orElse(null);
    }
    
    /**
     * 决策流调用到结束
     *
     * @param list           节点
     * @param model          参数
     * @param decisionEnd    决策结束
     * @param isDecisionData 添加结束记录
     */
    public void decisionEnd(List<NodeModel> list, ExecuteModel model, NodeModel decisionEnd, boolean isDecisionData)
            throws WorkFlowException {
        String deploymentId = model.getDeploymentId();
        String instanceId = model.getInstanceId();
        List<FlowableTaskModel> taskModelListAll = flowAbleUrl.getCurrentTask(instanceId);
        List<String> nodeCodeList = list.stream().map(NodeModel::getNodeId).collect(Collectors.toList());
        List<FlowableTaskModel> taskModelList = taskModelListAll.stream()
                .filter(e -> nodeCodeList.contains(e.getTaskKey()))
                .collect(Collectors.toList());
        if (taskModelList.isEmpty()) {
            if (isDecisionData) {
                this.decisionData(model);
                TriggerTaskEntity triggerTask = model.getTriggerTask();
                boolean isDecisionEnd =
                        decisionEnd != null && Objects.equals(NodeEnum.DECISION_END.getType(), decisionEnd.getType());
                List<TriggerRecordEntity> recordList = triggerRecordMapper.getList(triggerTask.getId());
                long sortCode = recordList.stream()
                        .map(TriggerRecordEntity::getSortCode)
                        .filter(ObjectUtil::isNotEmpty)
                        .mapToLong(Long::longValue)
                        .max()
                        .orElse(0L) + 1L;
                triggerRecordMapper.createEnd(triggerTask, isDecisionEnd ? decisionEnd : null, model.getResultData(),
                        sortCode);
            }
            return;
        }
        Map<String, NodeModel> nodes = model.getNodes();
        for (FlowableTaskModel taskModel : taskModelList) {
            String taskKey = taskModel.getTaskKey();
            NodeModel nodeModel = nodes.get(taskKey) != null ? nodes.get(taskKey) : new NodeModel();
            Map<String, Object> variables = new HashMap<>();
            if (Objects.equals(NodeEnum.DECISION_END.getType(), nodeModel.getType())) {
                this.decisionData(model);
                variables.putAll(decisionVariables(deploymentId, taskKey, model));
            } else {
                Map<String, Boolean> result = flowUtil.getVariables(deploymentId, taskKey);
                variables.putAll(result);
                TriggerTaskEntity triggerTask = model.getTriggerTask();
                String taskId =
                        StringUtils.isNotEmpty(triggerTask.getTaskId()) ? triggerTask.getTaskId() : triggerTask.getId();
                taskLineMapper.create(taskId, result);
            }
            flowUtil.complete(taskModel.getTaskId(), variables);
        }
        this.decisionEnd(list, model, decisionEnd, isDecisionData);
    }
    
    /**
     * 决策流调用到结束
     *
     * @param model 参数
     */
    public List<NodeModel> getDecisionList(ExecuteModel model) {
        String groupId = model.getGroupId() != null ? model.getGroupId() : "";
        List<NodeModel> list = new ArrayList<>();
        if (StringUtils.isNotEmpty(groupId)) {
            Map<String, List<NodeModel>> groupMap = model.getGroupMap() != null ? model.getGroupMap() : new HashMap<>();
            list.addAll(groupMap.get(groupId) != null ? groupMap.get(groupId) : new ArrayList<>());
        } else {
            model.getNodes()
                    .values()
                    .stream()
                    .filter(e -> Objects.equals(NodeEnum.END.getType(), e.getType()))
                    .findFirst()
                    .ifPresent(list::add);
        }
        return list;
    }
    
    /**
     * 决策流调用到结束
     *
     * @param model 参数
     */
    public void decisionData(ExecuteModel model) {
        NodeModel decisionEnd = decisionEnd(model);
        Map<String, Object> resultData = new LinkedHashMap<>();
        if (decisionEnd != null) {
            Map<String, Object> decisionData = model.getDecisionData();
            List<FlowParamModel> endParameterList =
                    decisionEnd.getEndParameterList() != null ? decisionEnd.getEndParameterList() : new ArrayList<>();
            for (FlowParamModel decisionModel : endParameterList) {
                String field = decisionModel.getField();
                String fieldValue = decisionModel.getFieldValue();
                resultData.put(fieldValue, decisionData.get(field));
            }
        }
        model.setResultData(resultData);
        model.getDecisionData().putAll(resultData);
    }
    
    /**
     * 决策流调用到结束
     *
     * @param model        参数
     * @param nodeCode     节点编码
     * @param deploymentId 部署id
     */
    public Map<String, Boolean> decisionVariables(String deploymentId, String nodeCode, ExecuteModel model)
            throws WorkFlowException {
        FlowMethod flowMethod = new FlowMethod();
        flowMethod.setDeploymentId(deploymentId);
        flowMethod.setNodeCode(nodeCode);
        flowMethod.setNodes(model.getNodes());
        flowMethod.setTaskEntity(model.getTaskEntity());
        flowMethod.setFormData(model.getDecisionData());
        flowMethod.setUserInfo(model.getFlowModel().getUserInfo());
        Map<String, Boolean> variables = conditionUtil.handleCondition(flowMethod);
        
        TriggerTaskEntity triggerTask = model.getTriggerTask();
        String taskId = StringUtils.isNotEmpty(triggerTask.getTaskId()) ? triggerTask.getTaskId() : triggerTask.getId();
        taskLineMapper.create(taskId, variables);
        return variables;
    }
    
    public boolean isEnd(ExecuteModel model) {
        NodeModel nodeModel = model.getNodeModel();
        boolean isEnd = false;
        if (Objects.equals(FlowNature.FUNNEL, model.getDecisionType()) && NodeEnum.DECISION_PROCESS.contains(
                nodeModel.getType())) {
            NodeModel decisionEnd = decisionEnd(model);
            if (decisionEnd != null) {
                List<String> keyList = model.getList();
                List<FlowParamModel> endList =
                        decisionEnd.getEndParameterList() != null ? decisionEnd.getEndParameterList()
                                : new ArrayList<>();
                List<String> fieldList = endList.stream().map(FlowParamModel::getField).collect(Collectors.toList());
                fieldList.removeAll(new ArrayList<>(keyList));
                isEnd = fieldList.isEmpty();
            }
        }
        return isEnd;
    }
}
