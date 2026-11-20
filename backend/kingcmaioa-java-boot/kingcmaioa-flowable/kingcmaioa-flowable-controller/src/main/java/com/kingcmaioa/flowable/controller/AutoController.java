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
package com.kingcmaioa.flowable.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.flowable.entity.OperatorEntity;
import com.kingcmaioa.flowable.entity.RecordEntity;
import com.kingcmaioa.flowable.entity.TaskEntity;
import com.kingcmaioa.flowable.enums.OperatorEnum;
import com.kingcmaioa.flowable.enums.OperatorStateEnum;
import com.kingcmaioa.flowable.job.FlowJobUtil;
import com.kingcmaioa.flowable.model.task.FlowMethod;
import com.kingcmaioa.flowable.model.task.FlowModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.NodeModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.TemplateJsonModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.TimeConfig;
import com.kingcmaioa.flowable.model.time.FlowTimeModel;
import com.kingcmaioa.flowable.model.util.FlowNature;
import com.kingcmaioa.flowable.service.OperatorService;
import com.kingcmaioa.flowable.service.TaskService;
import com.kingcmaioa.flowable.util.ConditionUtil;
import com.kingcmaioa.flowable.util.FlowUtil;
import com.kingcmaioa.flowable.util.OperatorUtil;
import com.kingcmaioa.flowable.util.OverTimeUtil;
import com.kingcmaioa.flowable.util.RedisLock;
import com.kingcmaioa.flowable.util.ServiceUtil;
import com.kingcmaioa.flowable.util.TimeUtil;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.util.AuthUtil;
import com.kingcmaioa.util.Constants;
import com.kingcmaioa.util.RedisUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Slf4j
@Tag(name = "流程超时", description = "Auto")
@RestController
@RequestMapping("/api/workflow/Auto")
@RequiredArgsConstructor
public class AutoController {
    
    private final RedisUtil redisUtil;
    
    private final OverTimeUtil overTimeUtil;
    
    private final OperatorService operatorService;
    
    private final TaskService taskService;
    
    private final ServiceUtil serviceUtil;
    
    private final FlowUtil flowUtil;
    
    private final RedisLock redisLock;
    
    private final OperatorUtil operatorUtil;
    
    private final ConditionUtil conditionUtil;
    
    /**
     * 超时提醒
     *
     * @param timeModel 参数
     */
    @PostMapping("/FlowTime")
    public void flowTime(@RequestBody FlowTimeModel timeModel) {
        try {
            overTimeUtil.overMsg(timeModel);
            Boolean isPause = timeModel.getIsPause();
            timeModel.setIsPause(false);
            boolean overTime = timeModel.getOverTime();
            FlowJobUtil.insertModel(timeModel, redisUtil);
            if (overTime) {
                if (Boolean.TRUE.equals(isPause)) {
                    return;
                }
                NodeModel nodeModel = timeModel.getChildNode();
                TimeConfig timeConfig = nodeModel.getOverTimeConfig();
                //超时自动审批
                Boolean overAutoApprove = timeConfig.getOverAutoApprove();
                if (Boolean.TRUE.equals(overAutoApprove)) {
                    Integer autoNum = timeConfig.getOverAutoApproveTime();
                    if (ObjectUtil.equals(timeModel.getNum(), autoNum)) {
                        // 放在另一个redis的key(用于自动审批)
                        FlowJobUtil.insertOperator(timeModel, redisUtil);
                    }
                } else {
                    Integer transferNum = timeConfig.getOverAutoTransferTime();
                    if (ObjectUtil.equals(timeModel.getTransferNum(), transferNum)) {
                        FlowJobUtil.insertTransfer(timeModel, redisUtil);
                    }
                }
            }
        } catch (Exception e) {
            e.getStackTrace();
        }
    }
    
    /**
     * 超时转审
     *
     * @param timeModel 参数
     */
    @PostMapping("/AutoTransfer")
    public void autoTransfer(@RequestBody FlowTimeModel timeModel) {
        FlowModel flowModel = timeModel.getFlowModel();
        
        UserInfo info = flowModel.getUserInfo();
        
        String operatorId = timeModel.getOperatorId();
        
        boolean lock = redisLock.lock("transfer-" + operatorId, operatorId, 5, TimeUnit.SECONDS);
        if (lock) {
            String nodeCode = flowModel.getNodeCode();
            
            Map<String, Object> formData = flowModel.getFormData();
            Map<String, NodeModel> nodes = flowModel.getNodes();
            
            NodeModel nodeModel = nodes.get(nodeCode);
            TimeConfig config = nodeModel.getOverTimeConfig();
            OperatorEntity operator = operatorService.getById(operatorId);
            if (null == operator || operator.getHandleStatus() != null) {
                TimeUtil.deleteJob(timeModel.getId());
                FlowJobUtil.remove(timeModel, redisUtil);
                return;
            }
            boolean next = true;
            
            if (ObjectUtil.equals(operator.getStatus(), OperatorStateEnum.TRANSFER.getCode())) {
                log.info("转审状态的经办，不执行: {}", operator.getId());
                FlowJobUtil.removeTransfer(timeModel, redisUtil);
                next = false;
            }
            // 指派类型的转审，判断整个节点 是否存在转审类型的经办
            if (ObjectUtil.equals(config.getOverTimeType(), OperatorEnum.NOMINATOR.getCode()) || ObjectUtil.equals(
                    config.getOverTimeType(), OperatorEnum.SERVE.getCode())) {
                QueryWrapper<OperatorEntity> queryWrapper = new QueryWrapper<>();
                queryWrapper.lambda()
                        .eq(OperatorEntity::getTaskId, operator.getTaskId())
                        .eq(OperatorEntity::getNodeId, operator.getNodeId())
                        .eq(OperatorEntity::getStatus, OperatorStateEnum.TRANSFER.getCode());
                long count = operatorService.count(queryWrapper);
                if (count > 0) {
                    log.info("节点存在转审状态的经办，不执行: {} {}", operator.getId(), operator.getNodeId());
                    FlowJobUtil.removeTransfer(timeModel, redisUtil);
                    next = false;
                }
            }
            
            String userId = operator.getHandleId();
            String token = AuthUtil.loginTempUser(userId, info.getTenantId());
            UserInfo userInfo = UserProvider.getUser(token);
            UserProvider.setLoginUser(userInfo);
            UserProvider.setLocalLoginUser(userInfo);
            
            try {
                if (next) {
                    TaskEntity taskEntity = taskService.getById(operator.getTaskId());
                    if (null == taskEntity) {
                        taskEntity = flowModel.getTaskEntity();
                    }
                    String handleIds = null;
                    if (ObjectUtil.equals(config.getOverTimeType(), OperatorEnum.NOMINATOR.getCode())) {
                        // 指定人员
                        // 349057407209541--user
                        if (CollUtil.isNotEmpty(config.getReApprovers())) {
                            String handleId = config.getReApprovers().get(0).split("--")[0];
                            UserEntity userEntity = serviceUtil.getUserInfo(handleId);
                            if (!ObjectUtil.equals(userId, handleId) && null != userEntity && ObjectUtil.equals(
                                    userEntity.getEnabledMark(), 1)) {
                                handleIds = handleId;
                            }
                        }
                        if (StringUtil.isNotEmpty(handleIds)) {
                            flowModel.setHandleIds(handleIds);
                            flowModel.setAutoTransferFlag(true);
                            taskService.assign(operator.getTaskId(), flowModel);
                            this.delete(timeModel);
                        }
                    } else if (ObjectUtil.equals(config.getOverTimeType(), OperatorEnum.SERVE.getCode())) {
                        // 接口
                        String interfaceId = config.getInterfaceId();
                        List<TemplateJsonModel> templateJson = config.getTemplateJson();
                        if (StringUtil.isNotEmpty(interfaceId)) {
                            RecordEntity recordEntity = new RecordEntity();
                            recordEntity.setTaskId(taskEntity.getId());
                            recordEntity.setNodeCode(operator.getNodeCode());
                            recordEntity.setHandleId(operator.getHandleId());
                            FlowModel parameterModel = new FlowModel();
                            parameterModel.setFormData(formData);
                            parameterModel.setRecordEntity(recordEntity);
                            parameterModel.setTaskEntity(taskEntity);
                            Map<String, String> parameterMap = flowUtil.parameterMap(parameterModel, templateJson);
                            ActionResult<Object> result = serviceUtil.infoToId(interfaceId, parameterMap);
                            if (Objects.equals(Constants.SUCCESS, result.getCode())) {
                                Object data = result.getData();
                                if (data instanceof Map) {
                                    JSONObject map = new JSONObject((Map) data);
                                    List<String> handleId =
                                            StringUtil.isNotEmpty(map.getString("handleId")) ? Arrays.asList(
                                                    map.getString("handleId").split(",")) : new ArrayList<>();
                                    handleId = serviceUtil.getUserName(handleId, true)
                                            .stream()
                                            .map(UserEntity::getId)
                                            .filter(e -> !ObjectUtil.equals(userId, e))
                                            .sorted()
                                            .collect(Collectors.toList());
                                    handleIds = CollUtil.isNotEmpty(handleId) ? handleId.get(0) : null;
                                }
                            }
                            if (StringUtil.isNotEmpty(handleIds)) {
                                flowModel.setHandleIds(handleIds);
                                flowModel.setAutoTransferFlag(true);
                                taskService.assign(operator.getTaskId(), flowModel);
                                this.delete(timeModel);
                            }
                        }
                    } else {
                        // 超时审批人，2.同一部门 7.同一角色 3.同一岗位 8.同一分组
                        UserEntity userEntity = serviceUtil.getUserInfo(userId);
                        if (null != userEntity) {
                            Integer overTimeExtraRule = config.getOverTimeExtraRule();
                            List<String> userIds = new ArrayList<>();
                            operatorUtil.getByRule(userIds, userEntity, overTimeExtraRule);
                            userIds = serviceUtil.getUserName(userIds, true)
                                    .stream()
                                    .map(UserEntity::getId)
                                    .filter(e -> !ObjectUtil.equals(userId, e))
                                    .sorted()
                                    .collect(Collectors.toList());
                            if (CollUtil.isNotEmpty(userIds)) {
                                handleIds = userIds.get(0);
                            }
                        }
                        if (StringUtil.isNotEmpty(handleIds)) {
                            flowModel.setHandleIds(handleIds);
                            if (operator.getSignTime() == null) {
                                operator.setSignTime(new Date());
                            }
                            if (operator.getStartHandleTime() == null) {
                                operator.setStartHandleTime(new Date());
                            }
                            operatorService.updateById(operator);
                            flowModel.setAutoTransferFlag(true);
                            operatorService.transfer(operatorId, flowModel);
                            this.delete(timeModel);
                            operatorUtil.handleOperator();
                            operatorUtil.launchTrigger(flowModel);
                        }
                    }
                }
            } catch (Exception e) {
                log.error("超时自动转审异常", e);
                this.delete(timeModel);
            } finally {
                FlowJobUtil.removeTransfer(timeModel, redisUtil);
            }
        }
    }
    
    private void delete(FlowTimeModel timeModel) {
        TimeUtil.deleteJob(timeModel.getId());
        FlowJobUtil.remove(timeModel, redisUtil);
    }
    
    /**
     * 超时审批
     *
     * @param timeModel 参数
     */
    @PostMapping("/AutoAudit")
    public void autoAudit(@RequestBody FlowTimeModel timeModel) {
        FlowModel flowModel = timeModel.getFlowModel();
        Map<String, Object> formData = flowModel.getFormData();
        String deploymentId = flowModel.getDeploymentId();
        Map<String, NodeModel> nodes = flowModel.getNodes();
        
        UserInfo info = flowModel.getUserInfo();
        
        String operatorId = timeModel.getOperatorId();
        
        boolean lock = redisLock.lock("autoAudit-" + operatorId, operatorId, 5, TimeUnit.SECONDS);
        if (lock) {
            TaskEntity taskEntity = taskService.getById(timeModel.getTaskId());
            if (null == taskEntity) {
                taskEntity = flowModel.getTaskEntity();
            }
            
            try {
                OperatorEntity operator = operatorService.getInfo(operatorId);
                if (null != operator) {
                    if (ObjectUtil.equals(operator.getCompletion(), FlowNature.ACTION) || ObjectUtil.equals(
                            operator.getStatus(), OperatorStateEnum.WAITING.getCode())) {
                        return;
                    }
                    flowModel.setTaskEntity(taskEntity);
                    if (operator.getSignTime() == null) {
                        operator.setSignTime(new Date());
                    }
                    if (operator.getStartHandleTime() == null) {
                        operator.setStartHandleTime(new Date());
                    }
                    FlowMethod flowMethod = new FlowMethod();
                    flowMethod.setTaskEntity(taskEntity);
                    flowMethod.setFormData(formData == null ? new HashMap<>() : formData);
                    flowMethod.setDeploymentId(deploymentId);
                    flowMethod.setNodeCode(operator.getNodeCode());
                    flowMethod.setNodes(nodes);
                    // 判断节点的线的条件
                    conditionUtil.handleCondition(flowMethod);
                    List<NodeModel> nextApprover = new ArrayList<>(operatorUtil.getNextApprover(flowMethod));
                    NodeModel nodeModel = nodes.get(operator.getNodeCode());
                    boolean isBranch = flowUtil.checkBranch(nodeModel);
                    boolean isFree = flowUtil.checkFree(nodeModel);
                    if (!isBranch && !isFree && flowUtil.checkNextCandidates(nextApprover)
                            && flowUtil.checkNextError(flowModel, nextApprover, false, false) == 0) {
                        String userId = operator.getHandleId();
                        String token = AuthUtil.loginTempUser(userId, info.getTenantId());
                        UserInfo userInfo = UserProvider.getUser(token);
                        UserProvider.setLoginUser(userInfo);
                        UserProvider.setLocalLoginUser(userInfo);
                        flowModel.setUserInfo(userInfo);
                        String username = userInfo.getUserAccount() + "(" + userInfo.getUserName() + ")";
                        String str = ObjectUtil.equals(operator.getIsProcessing(), FlowNature.NOT_PROCESSING) ? "自动审批通过"
                                : "自动办理通过";
                        flowModel.setHandleOpinion(username + str);
                        flowModel.setFreeFlowConfig(null);
                        //自动审批，处理签收、办理时间
                        operatorService.updateById(operator);
                        operatorService.auditWithCheck(operator.getId(), flowModel);
                        operatorUtil.handleEvent();
                        operatorUtil.handleTaskStatus();
                        operatorUtil.handleOperator();
                    }
                }
            } catch (Exception e) {
                log.error("超时自动审批异常", e);
                try {
                    operatorUtil.compensate(taskEntity);
                } catch (Exception ex) {
                    log.error("超时自动审批补偿异常", ex);
                }
            } finally {
                FlowJobUtil.remove(timeModel, redisUtil);
            }
        }
    }
    
}
