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
import com.google.common.collect.ImmutableList;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.model.systemconfig.SysConfigModel;
import com.kingcmaioa.constant.MsgSysParam;
import com.kingcmaioa.flowable.entity.CirculateEntity;
import com.kingcmaioa.flowable.entity.DelegateEntity;
import com.kingcmaioa.flowable.entity.OperatorEntity;
import com.kingcmaioa.flowable.entity.RecordEntity;
import com.kingcmaioa.flowable.entity.TaskEntity;
import com.kingcmaioa.flowable.entity.TemplateNodeEntity;
import com.kingcmaioa.flowable.enums.ConfigEnum;
import com.kingcmaioa.flowable.enums.DelegateEnum;
import com.kingcmaioa.flowable.enums.FieldEnum;
import com.kingcmaioa.flowable.enums.NodeEnum;
import com.kingcmaioa.flowable.enums.OpTypeEnum;
import com.kingcmaioa.flowable.enums.TaskMsgEnum;
import com.kingcmaioa.flowable.model.message.ContModel;
import com.kingcmaioa.flowable.model.message.DelegateModel;
import com.kingcmaioa.flowable.model.message.FlowMsgModel;
import com.kingcmaioa.flowable.model.task.FlowModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.MsgConfig;
import com.kingcmaioa.flowable.model.templatenode.nodejson.NodeModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.SendConfigJson;
import com.kingcmaioa.flowable.model.templatenode.nodejson.TemplateJsonModel;
import com.kingcmaioa.flowable.model.util.FlowConstant;
import com.kingcmaioa.flowable.model.util.FlowNature;
import com.kingcmaioa.message.model.SentMessageForm;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/3/30 11:45
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class MsgUtil {
    
    private final ServiceUtil serviceUtil;
    
    private final FlowUtil flowUtil;
    
    /**
     * 发送消息
     *
     * @param flowMsgModel 参数
     */
    public void message(FlowMsgModel flowMsgModel) {
        List<SentMessageForm> messageListAll = new ArrayList<>();
        TaskEntity task = flowMsgModel.getTaskEntity();
        String taskId = task.getId();
        UserEntity user =
                StringUtil.isNotEmpty(task.getCreatorUserId()) ? serviceUtil.getUserInfo(task.getCreatorUserId())
                        : null;
        flowMsgModel.setCreateUser(user);
        UserEntity delegate =
                StringUtil.isNotEmpty(task.getDelegateUserId()) ? serviceUtil.getUserInfo(task.getDelegateUserId())
                        : null;
        flowMsgModel.setDelegate(delegate);
        Map<String, Map<String, Object>> formData = flowMsgModel.getFormData();
        String nodeCode = flowMsgModel.getNodeCode();
        List<TemplateNodeEntity> nodeList = flowMsgModel.getNodeList();
        List<OperatorEntity> operatorList = flowMsgModel.getOperatorList();
        List<CirculateEntity> circulateList = flowMsgModel.getCirculateList();
        TemplateNodeEntity startNodeEntity = nodeList.stream()
                .filter(t -> NodeEnum.START.getType().equals(t.getNodeType()))
                .findFirst()
                .orElse(null);
        String nodeJson = startNodeEntity != null ? startNodeEntity.getNodeJson() : "{}";
        NodeModel startNode = JsonUtil.getJsonToBean(nodeJson, NodeModel.class);
        //同意
        if (Boolean.TRUE.equals(flowMsgModel.getApprove())) {
            MsgConfig msgConfig = startNode.getApproveMsgConfig();
            TemplateNodeEntity taskNode = nodeList.stream()
                    .filter(t -> t.getNodeCode().equals(nodeCode))
                    .findFirst()
                    .orElse(null);
            NodeModel taskChildNode = JsonUtil.getJsonToBean(taskNode.getNodeJson(), NodeModel.class);
            MsgConfig taskMsgConfig = taskChildNode.getApproveMsgConfig();
            if (Objects.equals(ConfigEnum.START.getType(), taskMsgConfig.getOn())) {
                taskMsgConfig = msgConfig;
            }
            if (Objects.equals(ConfigEnum.DEFAULT.getType(), taskMsgConfig.getOn())) {
                taskMsgConfig.setMsgId(TaskMsgEnum.PROCESS_APPROVED.getCode());
            }
            List<SentMessageForm> messageList = new ArrayList<>();
            flowMsgModel.setOpType(OpTypeEnum.LAUNCH_DETAIL.getType());
            Map<String, Object> data = flowUtil.infoData(startNode.getFormId(), taskId, formData);
            flowMsgModel.setData(data);
            flowMsgModel.setMsgConfig(taskMsgConfig);
            List<OperatorEntity> taskOperatorList = new ArrayList<>();
            OperatorEntity operatorEntity = new OperatorEntity();
            operatorEntity.setTaskId(task.getId());
            operatorEntity.setHandleId(task.getCreatorUserId());
            taskOperatorList.add(operatorEntity);
            FlowMsgModel msgModel = messageModel(taskOperatorList, flowMsgModel);
            setMessageList(messageList, msgModel);
            messageListAll.addAll(messageList);
        }
        // 拒绝
        if (Boolean.TRUE.equals(flowMsgModel.getReject())) {
            MsgConfig msgConfig = startNode.getRejectMsgConfig();
            TemplateNodeEntity taskNode = nodeList.stream()
                    .filter(t -> t.getNodeCode().equals(nodeCode))
                    .findFirst()
                    .orElse(null);
            NodeModel taskChildNode = JsonUtil.getJsonToBean(taskNode.getNodeJson(), NodeModel.class);
            MsgConfig taskMsgConfig = taskChildNode.getRejectMsgConfig();
            if (Objects.equals(ConfigEnum.START.getType(), taskMsgConfig.getOn())) {
                taskMsgConfig = msgConfig;
            }
            if (Objects.equals(ConfigEnum.DEFAULT.getType(), taskMsgConfig.getOn())) {
                taskMsgConfig.setMsgId(TaskMsgEnum.PROCESS_REJECTED.getCode());
            }
            List<SentMessageForm> messageList = new ArrayList<>();
            flowMsgModel.setOpType(OpTypeEnum.LAUNCH_DETAIL.getType());
            Map<String, Object> data = flowUtil.infoData(startNode.getFormId(), taskId, formData);
            flowMsgModel.setData(data);
            flowMsgModel.setMsgConfig(taskMsgConfig);
            List<OperatorEntity> taskOperatorList = new ArrayList<>();
            OperatorEntity operatorEntity = new OperatorEntity();
            operatorEntity.setTaskId(task.getId());
            operatorEntity.setHandleId(task.getCreatorUserId());
            taskOperatorList.add(operatorEntity);
            FlowMsgModel msgModel = messageModel(taskOperatorList, flowMsgModel);
            setMessageList(messageList, msgModel);
            messageListAll.addAll(messageList);
        }
        //等待
        if (Boolean.TRUE.equals(flowMsgModel.getWait())) {
            Map<String, List<OperatorEntity>> operatorMap = operatorList.stream()
                    .collect(Collectors.groupingBy(OperatorEntity::getNodeCode));
            for (Map.Entry<String, List<OperatorEntity>> object : operatorMap.entrySet()) {
                String key = object.getKey();
                List<OperatorEntity> taskOperatorList = object.getValue();
                
                List<SentMessageForm> messageList = new ArrayList<>();
                MsgConfig taskMsgConfig = startNode.getWaitMsgConfig();
                boolean isProcessing = taskOperatorList.stream()
                        .anyMatch(e -> Objects.equals(e.getIsProcessing(), FlowNature.PROCESSING));
                if (isProcessing) {
                    taskMsgConfig.setMsgId(TaskMsgEnum.PROCESS_HANDLE.getCode());
                    Map<String, NodeModel> nodes = nodeList.stream()
                            .collect(Collectors.toMap(TemplateNodeEntity::getNodeCode,
                                    o -> JsonUtil.getJsonToBean(o.getNodeJson(), NodeModel.class)));
                    boolean hasSign = flowUtil.operatorTime(new OperatorEntity(), nodes);
                    if (hasSign) {
                        boolean flowSign = taskOperatorList.stream().anyMatch(e -> e.getSignTime() == null);
                        if (flowSign) {
                            taskMsgConfig.setMsgId(TaskMsgEnum.PENDING_SIGNATURE.getCode());
                        }
                    }
                } else {
                    if (Objects.equals(ConfigEnum.DEFAULT.getType(), taskMsgConfig.getOn())) {
                        taskMsgConfig.setMsgId(TaskMsgEnum.PENDING_TASK.getCode());
                        if (log.isDebugEnabled()) {
                            log.debug("{} 流程消息: {}", nodeList, JsonUtil.getObjectToString(nodeList));
                        }
                        Map<String, NodeModel> nodes = nodeList.stream()
                                .collect(Collectors.toMap(TemplateNodeEntity::getNodeCode,
                                        o -> JsonUtil.getJsonToBean(o.getNodeJson(), NodeModel.class)));
                        boolean hasSign = flowUtil.operatorTime(new OperatorEntity(), nodes);
                        if (hasSign) {
                            boolean flowSign = taskOperatorList.stream().anyMatch(e -> e.getSignTime() == null);
                            if (flowSign) {
                                taskMsgConfig.setMsgId(TaskMsgEnum.PENDING_SIGNATURE.getCode());
                            }
                        }
                    }
                }
                
                flowMsgModel.setOpType(OpTypeEnum.SIGN.getType());
                TemplateNodeEntity taskNode = nodeList.stream()
                        .filter(t -> t.getNodeCode().equals(key))
                        .findFirst()
                        .orElse(null);
                // 获取表单数据
                Map<String, Object> data = flowUtil.infoData(taskNode.getFormId(), taskId, formData);
                flowMsgModel.setData(data);
                flowMsgModel.setMsgConfig(taskMsgConfig);
                if (StringUtil.isEmpty(flowMsgModel.getNodeCode())) {
                    flowMsgModel.setNodeCode(key);
                }
                List<OperatorEntity> list = new ArrayList<>(taskOperatorList);
                for (OperatorEntity operator : taskOperatorList) {
                    list.addAll(delegationMsg(operator, flowMsgModel.getTaskEntity()));
                }
                FlowMsgModel msgModel = messageModel(list, flowMsgModel);
                setMessageList(messageList, msgModel);
                messageListAll.addAll(messageList);
            }
        }
        //结束
        if (Boolean.TRUE.equals(flowMsgModel.getEnd())) {
            MsgConfig taskMsgConfig = startNode.getEndMsgConfig();
            if (Objects.equals(ConfigEnum.DEFAULT.getType(), taskMsgConfig.getOn())) {
                taskMsgConfig.setMsgId(TaskMsgEnum.PROCESS_FINISHED.getCode());
            }
            List<SentMessageForm> messageList = new ArrayList<>();
            flowMsgModel.setOpType(OpTypeEnum.LAUNCH_DETAIL.getType());
            Map<String, Object> data = flowUtil.infoData(startNode.getFormId(), taskId, formData);
            flowMsgModel.setData(data);
            flowMsgModel.setMsgConfig(taskMsgConfig);
            List<OperatorEntity> taskOperatorList = new ArrayList<>();
            OperatorEntity operatorEntity = new OperatorEntity();
            operatorEntity.setTaskId(task.getId());
            operatorEntity.setHandleId(task.getCreatorUserId());
            taskOperatorList.add(operatorEntity);
            FlowMsgModel msgModel = messageModel(taskOperatorList, flowMsgModel);
            setMessageList(messageList, msgModel);
            messageListAll.addAll(messageList);
        }
        //退回
        if (Boolean.TRUE.equals(flowMsgModel.getBack())) {
            MsgConfig msgConfig = startNode.getBackMsgConfig();
            Map<String, List<OperatorEntity>> operatorMap = operatorList.stream()
                    .collect(Collectors.groupingBy(OperatorEntity::getNodeCode));
            for (Map.Entry<String, List<OperatorEntity>> object : operatorMap.entrySet()) {
                List<OperatorEntity> taskOperatorList = object.getValue();
                TemplateNodeEntity taskNode = nodeList.stream()
                        .filter(t -> t.getNodeCode().equals(nodeCode))
                        .findFirst()
                        .orElse(null);
                NodeModel taskChildNode = JsonUtil.getJsonToBean(taskNode.getNodeJson(), NodeModel.class);
                MsgConfig taskMsgConfig = taskChildNode.getBackMsgConfig();
                if (Objects.equals(ConfigEnum.START.getType(), taskMsgConfig.getOn())) {
                    taskMsgConfig = msgConfig;
                }
                if (Objects.equals(ConfigEnum.DEFAULT.getType(), taskMsgConfig.getOn())) {
                    taskMsgConfig.setMsgId(TaskMsgEnum.PROCESS_RETURN.getCode());
                }
                List<SentMessageForm> messageList = new ArrayList<>();
                if (ObjectUtil.equals(flowMsgModel.getWait(), true)) {
                    flowMsgModel.setOpType(OpTypeEnum.SIGN.getType());
                }
                Map<String, Object> data = flowUtil.infoData(taskNode.getFormId(), taskId, formData);
                flowMsgModel.setData(data);
                flowMsgModel.setMsgConfig(taskMsgConfig);
                List<OperatorEntity> list = new ArrayList<>(taskOperatorList);
                for (OperatorEntity operator : taskOperatorList) {
                    list.addAll(delegationMsg(operator, flowMsgModel.getTaskEntity()));
                }
                FlowMsgModel msgModel = messageModel(list, flowMsgModel);
                setMessageList(messageList, msgModel);
                messageListAll.addAll(messageList);
            }
        }
        //抄送
        if (Boolean.TRUE.equals(flowMsgModel.getCopy())) {
            MsgConfig msgConfig = startNode.getCopyMsgConfig();
            Map<String, List<CirculateEntity>> circulateMap = circulateList.stream()
                    .collect(Collectors.groupingBy(CirculateEntity::getNodeCode));
            for (Map.Entry<String, List<CirculateEntity>> object : circulateMap.entrySet()) {
                String key = object.getKey();
                List<CirculateEntity> circulateEntityList = object.getValue();
                TemplateNodeEntity taskNode = nodeList.stream()
                        .filter(t -> t.getNodeCode().equals(key))
                        .findFirst()
                        .orElse(null);
                NodeModel taskChildNode = JsonUtil.getJsonToBean(taskNode.getNodeJson(), NodeModel.class);
                MsgConfig taskMsgConfig = taskChildNode.getCopyMsgConfig();
                if (Objects.equals(ConfigEnum.START.getType(), taskMsgConfig.getOn())) {
                    taskMsgConfig = msgConfig;
                }
                if (Objects.equals(ConfigEnum.DEFAULT.getType(), taskMsgConfig.getOn())) {
                    taskMsgConfig.setMsgId(TaskMsgEnum.CARBON_COPY.getCode());
                }
                List<SentMessageForm> messageList = new ArrayList<>();
                List<OperatorEntity> taskOperatorList = new ArrayList<>();
                for (CirculateEntity circulateEntity : circulateEntityList) {
                    OperatorEntity operatorEntity = JsonUtil.getJsonToBean(circulateEntity, OperatorEntity.class);
                    operatorEntity.setHandleId(circulateEntity.getUserId());
                    taskOperatorList.add(operatorEntity);
                }
                flowMsgModel.setOpType(OpTypeEnum.CIRCULATE.getType());
                Map<String, Object> data = flowUtil.infoData(taskNode.getFormId(), taskId, formData);
                flowMsgModel.setData(data);
                flowMsgModel.setMsgConfig(taskMsgConfig);
                FlowMsgModel msgModel = messageModel(taskOperatorList, flowMsgModel);
                setMessageList(messageList, msgModel);
                messageListAll.addAll(messageList);
            }
        }
        //子流程
        if (Boolean.TRUE.equals(flowMsgModel.getLaunch())) {
            MsgConfig msgConfig = startNode.getLaunchMsgConfig();
            Map<String, List<OperatorEntity>> operatorMap = operatorList.stream()
                    .collect(Collectors.groupingBy(OperatorEntity::getNodeCode));
            for (Map.Entry<String, List<OperatorEntity>> object : operatorMap.entrySet()) {
                String key = object.getKey();
                List<OperatorEntity> taskOperatorList = object.getValue();
                TemplateNodeEntity taskNode = nodeList.stream()
                        .filter(t -> t.getNodeCode().equals(key))
                        .findFirst()
                        .orElse(null);
                NodeModel taskChildNode = JsonUtil.getJsonToBean(taskNode.getNodeJson(), NodeModel.class);
                MsgConfig taskMsgConfig = taskChildNode.getLaunchMsgConfig();
                if (Objects.equals(ConfigEnum.START.getType(), taskMsgConfig.getOn())) {
                    taskMsgConfig = msgConfig;
                }
                if (Objects.equals(ConfigEnum.DEFAULT.getType(), taskMsgConfig.getOn())) {
                    taskMsgConfig.setMsgId(TaskMsgEnum.SUB_PROCESS_START.getCode());
                }
                List<SentMessageForm> messageList = new ArrayList<>();
                Map<String, Object> data = flowUtil.infoData(taskNode.getFormId(), taskId, formData);
                flowMsgModel.setData(data);
                flowMsgModel.setMsgConfig(taskMsgConfig);
                flowMsgModel.setOpType(Objects.equals(taskChildNode.getAutoSubmit(), FlowNature.AUTO_SUBMIT)
                        ? OpTypeEnum.LAUNCH_DETAIL.getType() : OpTypeEnum.LAUNCH_CREATE.getType());
                FlowMsgModel msgModel = messageModel(taskOperatorList, flowMsgModel);
                setMessageList(messageList, msgModel);
                messageListAll.addAll(messageList);
            }
        }
        //超时
        if (Boolean.TRUE.equals(flowMsgModel.getOvertime())) {
            MsgConfig msgConfig = startNode.getOverTimeMsgConfig();
            Map<String, List<OperatorEntity>> operatorMap = operatorList.stream()
                    .collect(Collectors.groupingBy(OperatorEntity::getNodeCode));
            for (Map.Entry<String, List<OperatorEntity>> object : operatorMap.entrySet()) {
                String key = object.getKey();
                List<OperatorEntity> taskOperatorList = object.getValue();
                TemplateNodeEntity taskNode = nodeList.stream()
                        .filter(t -> t.getNodeCode().equals(key))
                        .findFirst()
                        .orElse(null);
                NodeModel taskChildNode = JsonUtil.getJsonToBean(taskNode.getNodeJson(), NodeModel.class);
                MsgConfig taskMsgConfig = taskChildNode.getOverTimeMsgConfig();
                if (Objects.equals(ConfigEnum.START.getType(), taskMsgConfig.getOn())) {
                    taskMsgConfig = msgConfig;
                }
                if (Objects.equals(ConfigEnum.DEFAULT.getType(), taskMsgConfig.getOn())) {
                    taskMsgConfig.setMsgId(TaskMsgEnum.PROCESS_TIMEOUT.getCode());
                }
                List<SentMessageForm> messageList = new ArrayList<>();
                flowMsgModel.setOpType(OpTypeEnum.SIGN.getType());
                Map<String, Object> data = flowUtil.infoData(taskNode.getFormId(), taskId, formData);
                flowMsgModel.setData(data);
                flowMsgModel.setMsgConfig(taskMsgConfig);
                List<OperatorEntity> list = new ArrayList<>(taskOperatorList);
                for (OperatorEntity operator : taskOperatorList) {
                    list.addAll(delegationMsg(operator, flowMsgModel.getTaskEntity()));
                }
                FlowMsgModel msgModel = messageModel(list, flowMsgModel);
                setMessageList(messageList, msgModel);
                messageListAll.addAll(messageList);
            }
        }
        //提醒
        if (Boolean.TRUE.equals(flowMsgModel.getNotice())) {
            MsgConfig msgConfig = startNode.getNoticeMsgConfig();
            Map<String, List<OperatorEntity>> operatorMap = operatorList.stream()
                    .collect(Collectors.groupingBy(OperatorEntity::getNodeCode));
            for (Map.Entry<String, List<OperatorEntity>> object : operatorMap.entrySet()) {
                String key = object.getKey();
                List<OperatorEntity> taskOperatorList = object.getValue();
                TemplateNodeEntity taskNode = nodeList.stream()
                        .filter(t -> t.getNodeCode().equals(key))
                        .findFirst()
                        .orElse(null);
                NodeModel taskChildNode = JsonUtil.getJsonToBean(taskNode.getNodeJson(), NodeModel.class);
                MsgConfig taskMsgConfig = taskChildNode.getNoticeMsgConfig();
                if (Objects.equals(ConfigEnum.START.getType(), taskMsgConfig.getOn())) {
                    taskMsgConfig = msgConfig;
                }
                if (Objects.equals(ConfigEnum.DEFAULT.getType(), taskMsgConfig.getOn())) {
                    taskMsgConfig.setMsgId(TaskMsgEnum.ABOUT_TIMEOUT.getCode());
                }
                List<SentMessageForm> messageList = new ArrayList<>();
                flowMsgModel.setOpType(OpTypeEnum.SIGN.getType());
                Map<String, Object> data = flowUtil.infoData(taskNode.getFormId(), taskId, formData);
                flowMsgModel.setData(data);
                flowMsgModel.setMsgConfig(taskMsgConfig);
                List<OperatorEntity> list = new ArrayList<>(taskOperatorList);
                for (OperatorEntity operator : taskOperatorList) {
                    list.addAll(delegationMsg(operator, flowMsgModel.getTaskEntity()));
                }
                FlowMsgModel msgModel = messageModel(list, flowMsgModel);
                setMessageList(messageList, msgModel);
                messageListAll.addAll(messageList);
            }
        }
        //评论
        if (Boolean.TRUE.equals(flowMsgModel.getComment())) {
            MsgConfig msgConfig = startNode.getCommentMsgConfig();
            if (Objects.equals(ConfigEnum.DEFAULT.getType(), msgConfig.getOn())) {
                msgConfig.setMsgId(TaskMsgEnum.COMMENT_MENTION_REPLY.getCode());
            }
            Map<String, List<OperatorEntity>> operatorMap = operatorList.stream()
                    .collect(Collectors.groupingBy(OperatorEntity::getNodeCode));
            for (Map.Entry<String, List<OperatorEntity>> object : operatorMap.entrySet()) {
                String key = object.getKey();
                List<OperatorEntity> taskOperatorList = object.getValue();
                List<SentMessageForm> messageList = new ArrayList<>();
                flowMsgModel.setOpType(OpTypeEnum.CIRCULATE.getType());
                nodeList.stream().filter(t -> t.getNodeCode().equals(key)).findFirst().ifPresent(taskNode -> {
                    Map<String, Object> data = flowUtil.infoData(taskNode.getFormId(), taskId, formData);
                    flowMsgModel.setData(data);
                });
                flowMsgModel.setMsgConfig(msgConfig);
                flowMsgModel.setNodeCode(key);
                FlowMsgModel msgModel = messageModel(taskOperatorList, flowMsgModel);
                setMessageList(messageList, msgModel);
                for (SentMessageForm sentMessageForm : messageList) {
                    sentMessageForm.setTitle("");
                }
                messageListAll.addAll(messageList);
            }
        }
        //撤销
        if (Boolean.TRUE.equals(flowMsgModel.getRevoke())) {
            MsgConfig taskMsgConfig = new MsgConfig();
            taskMsgConfig.setOn(ConfigEnum.DEFAULT.getType());
            taskMsgConfig.setMsgId(TaskMsgEnum.PROCESS_CANCEL.getCode());
            flowMsgModel.setMsgConfig(taskMsgConfig);
            flowMsgModel.setOpType(OpTypeEnum.SIGN.getType());
            List<SentMessageForm> messageList = new ArrayList<>();
            List<OperatorEntity> list = new ArrayList<>(operatorList);
            for (OperatorEntity operator : operatorList) {
                list.addAll(delegationMsg(operator, flowMsgModel.getTaskEntity()));
            }
            FlowMsgModel msgModel = messageModel(list, flowMsgModel);
            setMessageList(messageList, msgModel);
            messageListAll.addAll(messageList);
        }
        //签收
        if (Boolean.TRUE.equals(flowMsgModel.getSign())) {
            MsgConfig msgConfig = new MsgConfig();
            msgConfig.setOn(ConfigEnum.DEFAULT.getType());
            msgConfig.setMsgId(TaskMsgEnum.SIGNATURE_REMINDER.getCode());
            List<SentMessageForm> messageList = new ArrayList<>();
            flowMsgModel.setOpType(OpTypeEnum.LAUNCH_DETAIL.getType());
            flowMsgModel.setMsgConfig(msgConfig);
            OperatorEntity operatorEntity = new OperatorEntity();
            operatorEntity.setTaskId(task.getId());
            operatorEntity.setHandleId(task.getCreatorUserId());
            List<OperatorEntity> meOperatorList = new ArrayList<>();
            meOperatorList.add(operatorEntity);
            FlowMsgModel msgModel = messageModel(meOperatorList, flowMsgModel);
            setMessageList(messageList, msgModel);
            messageListAll.addAll(messageList);
        }
        //转审
        if (Boolean.TRUE.equals(flowMsgModel.getTransfer())) {
            MsgConfig msgConfig = new MsgConfig();
            msgConfig.setOn(ConfigEnum.DEFAULT.getType());
            msgConfig.setMsgId(TaskMsgEnum.TRANSFER_APPROVAL.getCode());
            List<SentMessageForm> messageList = new ArrayList<>();
            flowMsgModel.setOpType(OpTypeEnum.SIGN.getType());
            flowMsgModel.setMsgConfig(msgConfig);
            FlowMsgModel msgModel = messageModel(operatorList, flowMsgModel);
            setMessageList(messageList, msgModel);
            messageListAll.addAll(messageList);
        }
        //协办
        if (Boolean.TRUE.equals(flowMsgModel.getAssist())) {
            MsgConfig msgConfig = new MsgConfig();
            msgConfig.setOn(ConfigEnum.DEFAULT.getType());
            msgConfig.setMsgId(TaskMsgEnum.ASSIST_HANDLE.getCode());
            List<SentMessageForm> messageList = new ArrayList<>();
            flowMsgModel.setOpType(OpTypeEnum.SIGN.getType());
            flowMsgModel.setMsgConfig(msgConfig);
            FlowMsgModel msgModel = messageModel(operatorList, flowMsgModel);
            setMessageList(messageList, msgModel);
            messageListAll.addAll(messageList);
        }
        //指派
        if (Boolean.TRUE.equals(flowMsgModel.getAssign())) {
            MsgConfig msgConfig = new MsgConfig();
            msgConfig.setOn(ConfigEnum.DEFAULT.getType());
            msgConfig.setMsgId(TaskMsgEnum.TASK_ASSIGN.getCode());
            List<SentMessageForm> messageList = new ArrayList<>();
            flowMsgModel.setOpType(OpTypeEnum.SIGN.getType());
            flowMsgModel.setMsgConfig(msgConfig);
            FlowMsgModel msgModel = messageModel(operatorList, flowMsgModel);
            setMessageList(messageList, msgModel);
            messageListAll.addAll(messageList);
        }
        //催办
        if (Boolean.TRUE.equals(flowMsgModel.getPress())) {
            MsgConfig msgConfig = new MsgConfig();
            msgConfig.setOn(ConfigEnum.DEFAULT.getType());
            msgConfig.setMsgId(TaskMsgEnum.PROCESS_URGE.getCode());
            List<SentMessageForm> messageList = new ArrayList<>();
            flowMsgModel.setOpType(OpTypeEnum.SIGN.getType());
            flowMsgModel.setMsgConfig(msgConfig);
            FlowMsgModel msgModel = messageModel(operatorList, flowMsgModel);
            setMessageList(messageList, msgModel);
            messageListAll.addAll(messageList);
        }
        for (SentMessageForm sentMessageForm : messageListAll) {
            sentMessageForm.setFlowName(task.getFullName());
            sentMessageForm.setUserName(user != null ? user.getRealName() : "");
        }
        serviceUtil.sendMessage(messageListAll);
    }
    
    /**
     * 发送消息
     *
     * @param flowMsgModel 参数
     * @param messageList  消息数据
     */
    private void setMessageList(List<SentMessageForm> messageList, FlowMsgModel flowMsgModel) {
        HashMap<String, Object> data = new HashMap<>(flowMsgModel.getData());
        MsgConfig msgConfig = flowMsgModel.getMsgConfig() != null ? flowMsgModel.getMsgConfig() : new MsgConfig();
        List<String> userList = flowMsgModel.getUserList();
        UserInfo userInfo = flowMsgModel.getUserInfo();
        TaskEntity task = flowMsgModel.getTaskEntity();
        UserEntity createUser = flowMsgModel.getCreateUser();
        UserEntity delegate = flowMsgModel.getDelegate();
        if (!userList.isEmpty()) {
            String templateId = Objects.equals(ConfigEnum.NONE.getType(), msgConfig.getOn()) ? FlowNature.PARENT_ID
                    : msgConfig.getMsgId();
            boolean sysMessage = !Objects.equals(ConfigEnum.NONE.getType(), msgConfig.getOn());
            //解析发送配置json，获取消息模板参数
            List<TemplateJsonModel> templateJson = new ArrayList<>();
            for (SendConfigJson configJson : msgConfig.getTemplateJson()) {
                List<TemplateJsonModel> paramJson = configJson.getParamJson();
                templateJson.addAll(paramJson);
                for (String field : MsgSysParam.SYS_KEY) {
                    TemplateJsonModel jsonModel = new TemplateJsonModel();
                    jsonModel.setMsgTemplateId(configJson.getId());
                    jsonModel.setRelationField(field);
                    jsonModel.setField(field);
                    jsonModel.setSourceType(FieldEnum.SOURCE_SYSTEM.getCode());
                    templateJson.add(jsonModel);
                }
            }
            if (sysMessage) {
                SentMessageForm sentMessageForm = new SentMessageForm();
                sentMessageForm.setTemplateId(templateId);
                sentMessageForm.setToUserIds(userList);
                RecordEntity recordEntity = new RecordEntity();
                recordEntity.setNodeCode(flowMsgModel.getNodeCode());
                FlowModel parameterModel = new FlowModel();
                parameterModel.setFormData(data);
                parameterModel.setRecordEntity(recordEntity);
                parameterModel.setTaskEntity(task);
                Map<String, String> parameterMap = FlowUtil.parameterMap(parameterModel, templateJson, createUser,
                        delegate);
                data.putAll(parameterMap);
                sentMessageForm.setUserInfo(userInfo);
                sentMessageForm.setParameterMap(data);
                sentMessageForm.setContentMsg(flowMsgModel.getContMsg());
                sentMessageForm.setTitle(task.getFullName());
                messageList.add(sentMessageForm);
            }
        }
    }
    
    /**
     * 发送消息
     *
     * @param flowMsgModel     参数
     * @param taskOperatorList 代办数据
     */
    private FlowMsgModel messageModel(List<OperatorEntity> taskOperatorList, FlowMsgModel flowMsgModel) {
        FlowMsgModel msgModel = JsonUtil.getJsonToBean(flowMsgModel, FlowMsgModel.class);
        List<String> userList = new ArrayList<>();
        TaskEntity task = flowMsgModel.getTaskEntity();
        Map<String, String> contMsg = new HashMap<>();
        for (OperatorEntity taskOperator : taskOperatorList) {
            ContModel contModel = new ContModel();
            contModel.setFlowId(task.getFlowId());
            contModel.setOperatorId(taskOperator.getId());
            contModel.setTaskId(task.getId());
            contModel.setOpType(flowMsgModel.getOpType());
            if (Objects.equals(flowMsgModel.getOpType(), OpTypeEnum.SIGN.getType())) {
                if (null == taskOperator.getSignTime() && null == taskOperator.getStartHandleTime()
                        && null == taskOperator.getHandleStatus()) {
                    contModel.setOpType(OpTypeEnum.SIGN.getType());
                } else if (null != taskOperator.getSignTime() && null == taskOperator.getStartHandleTime()
                        && null == taskOperator.getHandleStatus()) {
                    contModel.setOpType(OpTypeEnum.TODO.getType());
                } else if (null != taskOperator.getSignTime() && null != taskOperator.getStartHandleTime()
                        && null == taskOperator.getHandleStatus()) {
                    contModel.setOpType(OpTypeEnum.DOING.getType());
                }
            }
            contMsg.put(taskOperator.getHandleId(), JsonUtil.getObjectToString(contModel));
            userList.add(taskOperator.getHandleId());
        }
        msgModel.setUserList(userList);
        msgModel.setContMsg(contMsg);
        return msgModel;
    }
    
    /**
     * 组装委托消息
     *
     * @param operator 代办数据
     * @param task     参数
     */
    private List<OperatorEntity> delegationMsg(OperatorEntity operator, TaskEntity task) {
        List<OperatorEntity> operatorList = new ArrayList<>();
        if (task != null) {
            // 获取委托人
            List<String> userList = flowUtil.getToUser(operator.getHandleId(), task.getFlowId());
            for (String user : userList) {
                OperatorEntity delegate = JsonUtil.getJsonToBean(operator, OperatorEntity.class);
                delegate.setHandleId(user + "-weituo-" + operator.getHandleId());
                operatorList.add(delegate);
            }
        }
        return operatorList;
    }
    
    //--------------------------------------委托消息------------------------------------------------------
    
    /**
     * 发送委托消息
     *
     * @param flowDelegate 参数
     */
    public void delegateMsg(DelegateModel flowDelegate) {
        SysConfigModel sysConfig = serviceUtil.getSysConfig();
        // 委托/代理确认通知
        boolean delegate = flowDelegate.getDelegate();
        Integer ack = delegate ? sysConfig.getDelegateAck() : sysConfig.getProxyAck();
        List<String> toUserIds = flowDelegate.getToUserIds();
        if (!toUserIds.isEmpty()) {
            UserInfo userInfo = flowDelegate.getUserInfo();
            Map<String, String> contentMsg = new HashMap<>();
            SentMessageForm flowMsgModel = new SentMessageForm();
            flowMsgModel.setToUserIds(toUserIds);
            flowMsgModel.setUserInfo(flowDelegate.getUserInfo());
            Map<String, Object> parameterMap = new HashMap<>();
            parameterMap.put(FlowConstant.MANDATOR, userInfo.getUserName());
            parameterMap.put(FlowConstant.MANDATARY, userInfo.getUserName());
            parameterMap.put(FlowConstant.TITLE, delegate ? "委托" : "代理");
            flowMsgModel.setParameterMap(parameterMap);
            //1.委托设置 2.委托给我
            String enCode = ObjectUtil.equals(ack, 1) ? TaskMsgEnum.DELEGATE_CONFIRM.getCode()
                    : TaskMsgEnum.DELEGATE_AGENT_NOTICE.getCode();
            Integer type = flowDelegate.getType();
            String templateId = FlowNature.END_MSG.equals(type) ? TaskMsgEnum.DELEGATE_TERMINATE.getCode() : enCode;
            flowMsgModel.setTemplateId(templateId);
            int msgType = delegate ? DelegateEnum.DELEGATE_ME.getType() : DelegateEnum.PROXY_ME.getType();
            Integer delegateType = FlowNature.END_MSG.equals(type) ? DelegateEnum.NONE.getType() : msgType;
            contentMsg.put("type", delegateType + "");
            flowMsgModel.setContent(JsonUtil.getObjectToString(contentMsg));
            flowMsgModel.setFlowType(2);
            List<SentMessageForm> messageListAll = new ArrayList<>();
            messageListAll.add(flowMsgModel);
            serviceUtil.sendMessage(messageListAll);
        }
    }
    
    /**
     * 委托结束消息
     *
     * @param entity 实体
     * @param entity 类型
     */
    public void notarizeMsg(DelegateEntity entity, boolean action) {
        UserInfo userInfo = UserProvider.getUser();
        List<String> toUserIds = ImmutableList.of(entity.getUserId());
        SentMessageForm flowMsgModel = new SentMessageForm();
        flowMsgModel.setToUserIds(toUserIds);
        flowMsgModel.setUserInfo(userInfo);
        flowMsgModel.setTemplateId(TaskMsgEnum.DELEGATE_RESULT.getCode());
        Map<String, Object> parameterMap = new HashMap<>();
        parameterMap.put(FlowConstant.MANDATOR, userInfo.getUserName());
        parameterMap.put(FlowConstant.MANDATARY, userInfo.getUserName());
        parameterMap.put(FlowConstant.TITLE,
                ObjectUtil.equals(entity.getType(), FlowNature.INITIATE_DELEGATION) ? "委托" : "代理");
        parameterMap.put(FlowConstant.ACTION, action ? "接受" : "拒绝");
        flowMsgModel.setParameterMap(parameterMap);
        int msgType =
                ObjectUtil.equals(entity.getType(), FlowNature.INITIATE_DELEGATION) ? DelegateEnum.ME_DELEGATE.getType()
                        : DelegateEnum.ME_PROXY.getType();
        Integer delegateType = FlowNature.END_MSG.equals(entity.getType()) ? DelegateEnum.NONE.getType() : msgType;
        Map<String, String> contentMsg = new HashMap<>();
        contentMsg.put("type", delegateType + "");
        flowMsgModel.setContent(JsonUtil.getObjectToString(contentMsg));
        flowMsgModel.setFlowType(2);
        List<SentMessageForm> messageListAll = new ArrayList<>();
        messageListAll.add(flowMsgModel);
        serviceUtil.sendMessage(messageListAll);
    }
    
    /**
     * 委托操作消息
     */
    public void delegateOperateMsg(TaskEntity task, OperatorEntity operator, boolean isSubmit) {
        if (task == null) {
            return;
        }
        if (ObjectUtil.isNotEmpty(task.getDelegateUserId())) {
            UserInfo userInfo = UserProvider.getUser();
            ContModel contModel = new ContModel();
            contModel.setFlowId(task.getFlowId());
            contModel.setTaskId(task.getId());
            contModel.setOpType(!isSubmit ? OpTypeEnum.SIGN.getType() : OpTypeEnum.LAUNCH_DETAIL.getType());
            contModel.setOperatorId(operator.getId());
            SentMessageForm flowMsgModel = new SentMessageForm();
            flowMsgModel.setToUserIds(ImmutableList.of(task.getCreatorUserId()));
            flowMsgModel.setUserInfo(userInfo);
            String enCode = isSubmit ? TaskMsgEnum.DELEGATE_OPERATE_INITIATE.getCode()
                    : TaskMsgEnum.DELEGATE_OPERATE_APPROVAL.getCode();
            flowMsgModel.setTemplateId(enCode);
            Map<String, Object> parameterMap = new HashMap<>();
            parameterMap.put(FlowConstant.MANDATARY, userInfo.getUserName());
            parameterMap.put(FlowConstant.MANDATOR, userInfo.getUserName());
            parameterMap.put(FlowConstant.TITLE, task.getFullName());
            flowMsgModel.setParameterMap(parameterMap);
            flowMsgModel.setContent(JsonUtil.getObjectToString(contModel));
            List<SentMessageForm> messageListAll = new ArrayList<>();
            messageListAll.add(flowMsgModel);
            serviceUtil.sendMessage(messageListAll);
        }
    }
}
