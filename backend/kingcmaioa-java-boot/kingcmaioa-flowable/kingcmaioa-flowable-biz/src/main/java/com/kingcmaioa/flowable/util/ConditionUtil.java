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
import com.google.common.collect.ImmutableList;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.TaskEntity;
import com.kingcmaioa.flowable.enums.DivideRuleEnum;
import com.kingcmaioa.flowable.enums.NodeEnum;
import com.kingcmaioa.flowable.model.flowable.FlowAbleUrl;
import com.kingcmaioa.flowable.model.flowable.OutgoingFlowsFo;
import com.kingcmaioa.flowable.model.task.FlowMethod;
import com.kingcmaioa.flowable.model.templatenode.nodejson.NodeModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.ProperCond;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/19 15:14
 */
@Component
@RequiredArgsConstructor
public class ConditionUtil {
    
    private final ServiceUtil serviceUtil;
    
    private final FlowJsonUtil flowJsonUtil;
    
    private final FlowAbleUrl flowAbleUrl;
    
    /**
     * 处理选择分支的条件
     *
     * @param flowMethod 参数
     * @param branchList 选择分支
     */
    public Map<String, Boolean> getForBranch(FlowMethod flowMethod, List<String> branchList) throws WorkFlowException {
        Map<String, Boolean> resMap = new HashMap<>();
        
        String deploymentId = flowMethod.getDeploymentId();
        String nodeCode = flowMethod.getNodeCode();
        Map<String, NodeModel> nodes = flowMethod.getNodes();
        NodeModel global = nodes.get(NodeEnum.GLOBAL.getType());
        List<String> connectList = global.getConnectList();
        List<String> typeList = ImmutableList.of(NodeEnum.TRIGGER.getType());
        
        OutgoingFlowsFo flowsFo = new OutgoingFlowsFo();
        flowsFo.setDeploymentId(deploymentId);
        flowsFo.setTaskKey(nodeCode);
        List<String> outgoingFlows = flowAbleUrl.getOutgoingFlows(flowsFo);
        
        for (String flow : outgoingFlows) {
            resMap.put(flow, false);
            if (!connectList.contains(flow)) {
                // 不存在connectList中，说明是隐藏的线，默认给true
                resMap.put(flow, true);
                continue;
            }
            List<String> nodeKey = flowAbleUrl.getTaskKeyAfterFlow(deploymentId, flow);
            if (CollUtil.isNotEmpty(nodeKey)) {
                NodeModel nodeModel = nodes.get(nodeKey.get(0));
                if ((null != nodeModel && typeList.contains(nodeModel.getType())) || branchList.contains(
                        nodeKey.get(0))) {
                    resMap.put(flow, true);
                }
            }
        }
        
        return resMap;
    }
    
    /**
     * 处理条件
     *
     * @param flowMethod 参数
     */
    public Map<String, Boolean> handleCondition(FlowMethod flowMethod) throws WorkFlowException {
        String deploymentId = flowMethod.getDeploymentId();
        String nodeCode = flowMethod.getNodeCode();
        // 获取节点的出线
        OutgoingFlowsFo flowsFo = new OutgoingFlowsFo();
        flowsFo.setDeploymentId(deploymentId);
        flowsFo.setTaskKey(nodeCode);
        List<String> outgoingFlows = flowAbleUrl.getOutgoingFlows(flowsFo);
        
        Map<String, Boolean> resMap = new HashMap<>();
        flowMethod.setResMap(resMap);
        flowMethod.setOutgoingFlows(outgoingFlows);
        // 判断条件
        getConditionResult(flowMethod);
        return resMap;
    }
    
    /**
     * 获取条件结果
     *
     * @param flowMethod 参数
     */
    public void getConditionResult(FlowMethod flowMethod) throws WorkFlowException {
        List<String> outgoingFlows = flowMethod.getOutgoingFlows();
        Map<String, Boolean> resMap = flowMethod.getResMap();
        Map<String, NodeModel> nodes = flowMethod.getNodes();
        String nodeCode = flowMethod.getNodeCode();
        TaskEntity taskEntity = flowMethod.getTaskEntity();
        if (CollUtil.isNotEmpty(outgoingFlows)) {
            
            Set<String> userList = new HashSet<>();
            userList.add(UserProvider.getLoginUserId());
            
            if (taskEntity != null) {
                userList.add(taskEntity.getCreatorUserId());
                if (StringUtil.isNotEmpty(taskEntity.getDelegateUserId())) {
                    userList.add(taskEntity.getDelegateUserId());
                }
            }
            
            List<UserEntity> userName = serviceUtil.getUserName(new ArrayList<>(userList));
            UserEntity createUser = null;
            UserEntity delegate = null;
            if (taskEntity != null) {
                createUser = userName.stream()
                        .filter(e -> Objects.equals(e.getId(), taskEntity.getCreatorUserId()))
                        .findFirst()
                        .orElse(null);
                if (StringUtil.isNotEmpty(taskEntity.getDelegateUserId())) {
                    delegate = userName.stream()
                            .filter(e -> Objects.equals(e.getId(), taskEntity.getDelegateUserId()))
                            .findFirst()
                            .orElse(null);
                }
            }
            
            // 设置条件判断 所需参数
            UserEntity userEntity = userName.stream()
                    .filter(e -> Objects.equals(e.getId(), UserProvider.getLoginUserId()))
                    .findFirst()
                    .orElse(null);
            flowMethod.setUserEntity(userEntity);
            if (flowMethod.getUserInfo() == null) {
                flowMethod.setUserInfo(UserProvider.getUser());
            }
            flowMethod.setCreateUser(createUser);
            flowMethod.setDelegate(delegate);
            
            NodeModel currentNodeModel = nodes.get(nodeCode);
            NodeModel global = nodes.get(NodeEnum.GLOBAL.getType());
            flowMethod.setNodeModel(currentNodeModel);
            if (Objects.equals(currentNodeModel.getDivideRule(), DivideRuleEnum.PARALLEL.getType())) {
                // 并行，全都为true
                for (String key : outgoingFlows) {
                    resMap.put(key, true);
                }
            } else {
                List<Boolean> exclusiveList = new ArrayList<>();
                boolean isExclusive = Objects.equals(currentNodeModel.getDivideRule(),
                        DivideRuleEnum.EXCLUSIVE.getType());
                List<String> connectList = global.getConnectList();
                for (String key : outgoingFlows) {
                    boolean res = true;
                    if (!connectList.contains(key)) {
                        resMap.put(key, res);
                        continue;
                    }
                    // 获取出线节点 判断条件，没有设置条件的默认true
                    NodeModel nodeModel = nodes.get(key) != null ? nodes.get(key) : new NodeModel();
                    List<ProperCond> conditions = nodeModel.getConditions();
                    if (CollUtil.isNotEmpty(conditions)) {
                        flowMethod.setConditions(conditions);
                        flowMethod.setMatchLogic(nodeModel.getMatchLogic());
                        res = flowJsonUtil.nodeConditionDecide(flowMethod);
                    }
                    if (isExclusive) {
                        if (exclusiveList.contains(true)) {
                            res = false;
                        }
                        exclusiveList.add(res);
                    }
                    resMap.put(key, res);
                }
            }
        }
        this.checkCondition(resMap, nodes);
    }
    
    /**
     * 处理条件
     *
     * @param flowMethod 参数
     */
    public boolean hasCondition(FlowMethod flowMethod) {
        TaskEntity taskEntity = flowMethod.getTaskEntity();
        UserEntity createUser = null;
        UserEntity delegate = null;
        if (taskEntity != null) {
            createUser = serviceUtil.getUserInfo(taskEntity.getCreatorUserId());
            delegate = StringUtil.isNotEmpty(taskEntity.getDelegateUserId()) ? serviceUtil.getUserInfo(
                    taskEntity.getDelegateUserId()) : null;
        }
        flowMethod.setCreateUser(createUser);
        flowMethod.setDelegate(delegate);
        UserEntity userEntity = serviceUtil.getUserInfo(UserProvider.getLoginUserId());
        flowMethod.setUserEntity(userEntity);
        flowMethod.setUserInfo(UserProvider.getUser());
        return flowJsonUtil.nodeConditionDecide(flowMethod);
    }
    
    /**
     * 条件验证
     *
     * @param resMap 条件数据
     * @param nodes  节点数据
     */
    public void checkCondition(Map<String, Boolean> resMap, Map<String, NodeModel> nodes) throws WorkFlowException {
        if (CollUtil.isEmpty(nodes)) {
            return;
        }
        NodeModel global = nodes.get(NodeEnum.GLOBAL.getType());
        if (null == global) {
            throw new WorkFlowException(MsgCode.WF076.get());
        }
        List<String> connectList = global.getConnectList();
        long count = resMap.values().stream().filter(t -> Objects.equals(t, true)).count();
        Set<String> set = resMap.keySet();
        
        if (count == resMap.size()) {
            return;
        }
        Map<String, Boolean> defaultResMap = new HashMap<>();
        if (CollUtil.isNotEmpty(connectList)) {
            int c = 0;
            for (String key : set) {
                if (connectList.contains(key)) {
                    if (Boolean.TRUE.equals(resMap.get(key))) {
                        c++;
                    }
                    NodeModel nodeModel = nodes.get(key);
                    if (nodeModel != null) {
                        Boolean isDefault = nodeModel.getIsDefault();
                        defaultResMap.put(key, isDefault);
                    }
                }
            }
            if (c == 0) {
                long defaultCount = defaultResMap.values().stream().filter(t -> Objects.equals(t, true)).count();
                if (defaultCount > 0) {
                    resMap.putAll(defaultResMap);
                    c++;
                }
            }
            if (c < 1) {
                throw new WorkFlowException(MsgCode.WF075.get());
            }
        } else {
            if (count < 1) {
                throw new WorkFlowException(MsgCode.WF075.get());
            }
        }
    }
}
