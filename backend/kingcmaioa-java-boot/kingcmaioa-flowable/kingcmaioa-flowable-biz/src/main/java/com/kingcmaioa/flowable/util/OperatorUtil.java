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

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONConfig;
import cn.hutool.json.JSONUtil;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.ActionResultCode;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.VisualdevEntity;
import com.kingcmaioa.base.model.ColumnDataModel;
import com.kingcmaioa.base.model.VisualDevJsonModel;
import com.kingcmaioa.base.model.VisualWebTypeEnum;
import com.kingcmaioa.base.model.flow.FlowFormDataModel;
import com.kingcmaioa.base.model.flow.FlowStateModel;
import com.kingcmaioa.base.model.schedule.ScheduleNewCrForm;
import com.kingcmaioa.constant.DataInterfaceVarConst;
import com.kingcmaioa.constant.KingcmaioaConst;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.constant.PermissionConst;
import com.kingcmaioa.database.model.query.SuperJsonModel;
import com.kingcmaioa.database.model.query.SuperQueryJsonModel;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.CandidatesEntity;
import com.kingcmaioa.flowable.entity.CirculateEntity;
import com.kingcmaioa.flowable.entity.EventLogEntity;
import com.kingcmaioa.flowable.entity.LaunchUserEntity;
import com.kingcmaioa.flowable.entity.NodeRecordEntity;
import com.kingcmaioa.flowable.entity.OperatorEntity;
import com.kingcmaioa.flowable.entity.RecordEntity;
import com.kingcmaioa.flowable.entity.RejectDataEntity;
import com.kingcmaioa.flowable.entity.RevokeEntity;
import com.kingcmaioa.flowable.entity.SubtaskDataEntity;
import com.kingcmaioa.flowable.entity.TaskEntity;
import com.kingcmaioa.flowable.entity.TaskLineEntity;
import com.kingcmaioa.flowable.entity.TemplateEntity;
import com.kingcmaioa.flowable.entity.TemplateJsonEntity;
import com.kingcmaioa.flowable.entity.TemplateNodeEntity;
import com.kingcmaioa.flowable.entity.TriggerLaunchflowEntity;
import com.kingcmaioa.flowable.entity.TriggerRecordEntity;
import com.kingcmaioa.flowable.entity.TriggerTaskEntity;
import com.kingcmaioa.flowable.enums.ActionEnum;
import com.kingcmaioa.flowable.enums.BatchEnum;
import com.kingcmaioa.flowable.enums.CandidateEnum;
import com.kingcmaioa.flowable.enums.EventEnum;
import com.kingcmaioa.flowable.enums.ExtraRuleEnum;
import com.kingcmaioa.flowable.enums.FieldEnum;
import com.kingcmaioa.flowable.enums.NodeEnum;
import com.kingcmaioa.flowable.enums.NodeStateEnum;
import com.kingcmaioa.flowable.enums.OperatorEnum;
import com.kingcmaioa.flowable.enums.OperatorStateEnum;
import com.kingcmaioa.flowable.enums.RecordEnum;
import com.kingcmaioa.flowable.enums.TaskMsgEnum;
import com.kingcmaioa.flowable.enums.TaskStatusEnum;
import com.kingcmaioa.flowable.enums.TemplateJsonStatueEnum;
import com.kingcmaioa.flowable.enums.TemplateStatueEnum;
import com.kingcmaioa.flowable.enums.TriggerFormEnum;
import com.kingcmaioa.flowable.enums.TriggerRecordEnum;
import com.kingcmaioa.flowable.job.FlowJobUtil;
import com.kingcmaioa.flowable.mapper.CandidatesMapper;
import com.kingcmaioa.flowable.mapper.CirculateMapper;
import com.kingcmaioa.flowable.mapper.EventLogMapper;
import com.kingcmaioa.flowable.mapper.LaunchUserMapper;
import com.kingcmaioa.flowable.mapper.NodeRecordMapper;
import com.kingcmaioa.flowable.mapper.OperatorMapper;
import com.kingcmaioa.flowable.mapper.RecordMapper;
import com.kingcmaioa.flowable.mapper.RejectDataMapper;
import com.kingcmaioa.flowable.mapper.RevokeMapper;
import com.kingcmaioa.flowable.mapper.SubtaskDataMapper;
import com.kingcmaioa.flowable.mapper.TaskLineMapper;
import com.kingcmaioa.flowable.mapper.TaskMapper;
import com.kingcmaioa.flowable.mapper.TemplateJsonMapper;
import com.kingcmaioa.flowable.mapper.TemplateMapper;
import com.kingcmaioa.flowable.mapper.TemplateNodeMapper;
import com.kingcmaioa.flowable.mapper.TriggerLaunchflowMapper;
import com.kingcmaioa.flowable.mapper.TriggerRecordMapper;
import com.kingcmaioa.flowable.mapper.TriggerTaskMapper;
import com.kingcmaioa.flowable.model.candidates.CandidateCheckFo;
import com.kingcmaioa.flowable.model.candidates.CandidateCheckVo;
import com.kingcmaioa.flowable.model.candidates.CandidateListModel;
import com.kingcmaioa.flowable.model.candidates.CandidateUserVo;
import com.kingcmaioa.flowable.model.flowable.AfterFo;
import com.kingcmaioa.flowable.model.flowable.BackFo;
import com.kingcmaioa.flowable.model.flowable.CompensateFo;
import com.kingcmaioa.flowable.model.flowable.CompleteFo;
import com.kingcmaioa.flowable.model.flowable.FlowAbleUrl;
import com.kingcmaioa.flowable.model.flowable.FlowableInstanceModel;
import com.kingcmaioa.flowable.model.flowable.FlowableNodeModel;
import com.kingcmaioa.flowable.model.flowable.FlowableTaskModel;
import com.kingcmaioa.flowable.model.flowable.JumpFo;
import com.kingcmaioa.flowable.model.flowable.NextOrPrevFo;
import com.kingcmaioa.flowable.model.flowable.OutgoingFlowsFo;
import com.kingcmaioa.flowable.model.free.FreeModel;
import com.kingcmaioa.flowable.model.message.FlowMsgModel;
import com.kingcmaioa.flowable.model.operator.AddSignModel;
import com.kingcmaioa.flowable.model.record.NodeRecordModel;
import com.kingcmaioa.flowable.model.task.AuditModel;
import com.kingcmaioa.flowable.model.task.FlowMethod;
import com.kingcmaioa.flowable.model.task.FlowModel;
import com.kingcmaioa.flowable.model.task.RevokeFormDataModel;
import com.kingcmaioa.flowable.model.task.SubParameterModel;
import com.kingcmaioa.flowable.model.templatejson.FlowFormModel;
import com.kingcmaioa.flowable.model.templatejson.FlowParamModel;
import com.kingcmaioa.flowable.model.templatenode.FlowErrorModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.ApproversConfig;
import com.kingcmaioa.flowable.model.templatenode.nodejson.Assign;
import com.kingcmaioa.flowable.model.templatenode.nodejson.AutoSubmitConfig;
import com.kingcmaioa.flowable.model.templatenode.nodejson.CounterSignConfig;
import com.kingcmaioa.flowable.model.templatenode.nodejson.FileConfig;
import com.kingcmaioa.flowable.model.templatenode.nodejson.GroupsModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.IntegrateParamModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.IntegrateTplModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.MsgConfig;
import com.kingcmaioa.flowable.model.templatenode.nodejson.NodeModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.ProperCond;
import com.kingcmaioa.flowable.model.templatenode.nodejson.RuleModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.SendConfigJson;
import com.kingcmaioa.flowable.model.templatenode.nodejson.SortModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.TemplateJsonModel;
import com.kingcmaioa.flowable.model.trigger.ExecuteModel;
import com.kingcmaioa.flowable.model.trigger.ExtraData;
import com.kingcmaioa.flowable.model.trigger.TriggerDataFo;
import com.kingcmaioa.flowable.model.trigger.TriggerDataModel;
import com.kingcmaioa.flowable.model.trigger.TriggerEventModel;
import com.kingcmaioa.flowable.model.trigger.TriggerModel;
import com.kingcmaioa.flowable.model.util.EventModel;
import com.kingcmaioa.flowable.model.util.FlowConstant;
import com.kingcmaioa.flowable.model.util.FlowContextHolder;
import com.kingcmaioa.flowable.model.util.FlowEventHolder;
import com.kingcmaioa.flowable.model.util.FlowNature;
import com.kingcmaioa.flowable.model.util.FlowOperatorHolder;
import com.kingcmaioa.flowable.model.util.FlowOperatorModel;
import com.kingcmaioa.flowable.model.util.FlowStatusHolder;
import com.kingcmaioa.flowable.model.util.SystemAuditHolder;
import com.kingcmaioa.flowable.model.util.SystemAuditModel;
import com.kingcmaioa.model.OnlineDevData;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.model.visualjson.FormDataModel;
import com.kingcmaioa.model.visualjson.TableFields;
import com.kingcmaioa.model.visualjson.TableModel;
import com.kingcmaioa.model.visualjson.config.ConfigModel;
import com.kingcmaioa.onlinedev.model.PaginationModel;
import com.kingcmaioa.permission.entity.OrganizeEntity;
import com.kingcmaioa.permission.entity.PositionEntity;
import com.kingcmaioa.permission.entity.RoleRelationEntity;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.entity.UserRelationEntity;
import com.kingcmaioa.util.AuthUtil;
import com.kingcmaioa.util.Constants;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.FlowFormConstant;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.RedisUtil;
import com.kingcmaioa.util.TableFeildsEnum;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.visiual.KingcmaioaKeyConsts;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.StringJoiner;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
public class OperatorUtil {
    
    private final ServiceUtil serviceUtil;
    
    private final MsgUtil msgUtil;
    
    private final FlowAbleUrl flowAbleUrl;
    
    private final RedisUtil redisUtil;
    
    private final ConditionUtil conditionUtil;
    
    private final FlowUtil flowUtil;
    
    private final DecisionUtil decisionUtil;
    
    private final CandidatesMapper candidatesMapper;
    
    private final LaunchUserMapper launchUserMapper;
    
    private final RecordMapper recordMapper;
    
    private final TaskMapper taskMapper;
    
    private final OperatorMapper operatorMapper;
    
    private final TemplateMapper templateMapper;
    
    private final TemplateJsonMapper templateJsonMapper;
    
    private final TemplateNodeMapper templateNodeMapper;
    
    private final TaskLineMapper taskLineMapper;
    
    private final RevokeMapper revokeMapper;
    
    private final NodeRecordMapper nodeRecordMapper;
    
    private final SubtaskDataMapper subtaskDataMapper;
    
    private final CirculateMapper circulateMapper;
    
    private final RejectDataMapper rejectDataMapper;
    
    private final EventLogMapper eventLogMapper;
    
    private final TriggerTaskMapper triggerTaskMapper;
    
    private final TriggerRecordMapper triggerRecordMapper;
    
    private final TriggerLaunchflowMapper triggerLaunchflowMapper;
    
    //-------------------------------operatorUtil------------------------------------------------------------
    
    /**
     * 处理撤销的经办
     *
     * @param flowMethod 参数
     */
    public void handleRevokeOperator(FlowMethod flowMethod, boolean isSubmit) throws WorkFlowException {
        FlowModel flowModel = flowMethod.getFlowModel();
        String taskId = flowMethod.getTaskId();
        TaskEntity taskEntity = flowMethod.getTaskEntity();
        String instanceId = taskEntity.getInstanceId();
        List<TemplateNodeEntity> nodeEntityList = flowModel.getNodeEntityList();
        Map<String, NodeModel> nodes = flowModel.getNodes();
        NodeModel global = nodes.get(NodeEnum.GLOBAL.getType());
        List<OperatorEntity> operatorEntities = new ArrayList<>();
        // 生成经办，获取之前同意的经办，再次生成经办
        List<OperatorEntity> operatorList = operatorMapper.getList(taskId)
                .stream()
                .filter(e -> ObjectUtil.equals(e.getHandleStatus(), FlowNature.AUDIT_COMPLETION) && !ObjectUtil.equals(
                        e.getStatus(), OperatorStateEnum.FUTILITY.getCode()))
                .collect(Collectors.toList());
        List<FlowableTaskModel> taskModelList = flowAbleUrl.getCurrentTask(instanceId);
        
        // 原来的当前节点
        List<String> srcCurrentList = StringUtils.isNotEmpty(taskEntity.getCurrentNodeCode()) ? Arrays.stream(
                taskEntity.getCurrentNodeCode().split(",")).collect(Collectors.toList()) : new ArrayList<>();
        
        updateCurrentNode(taskModelList, nodes, taskEntity);
        
        List<NodeRecordEntity> nodeRecordList = nodeRecordMapper.getList(taskId, false);
        
        for (FlowableTaskModel taskModel : taskModelList) {
            TemplateNodeEntity nodeEntity = nodeEntityList.stream()
                    .filter(e -> ObjectUtil.equals(e.getNodeCode(), taskModel.getTaskKey()))
                    .findFirst()
                    .orElse(null);
            
            String nodeType = null == nodeEntity ? "" : nodeEntity.getNodeType();
            // 当前节点已存在，跳过
            boolean isNotApprover = srcCurrentList.contains(taskModel.getTaskKey()) || StringUtils.isEmpty(nodeType);
            // 不是审批节点,排除任务流程
            List<String> typeList = ImmutableList.of(NodeEnum.APPROVER.getType());
            boolean isRevoke = !isNotApprover && !typeList.contains(nodeType);
            
            if (isNotApprover || isRevoke) {
                if (isRevoke && !NodeEnum.QUEST_PROCESS.contains(nodeType)) {
                    CompleteFo completeFo = new CompleteFo();
                    completeFo.setTaskId(taskModel.getTaskId());
                    flowAbleUrl.complete(completeFo);
                    this.handleRevokeOperator(flowMethod, isSubmit);
                }
                continue;
            }
            
            boolean mark = true;
            
            String nodeCode = taskModel.getTaskKey();
            String nodeId = taskModel.getTaskId();
            flowMethod.setFlowableTaskId(taskModel.getTaskId());
            flowMethod.setNodes(nodes);
            flowMethod.setNodeCode(nodeCode);
            // 判断拒绝
            NodeRecordEntity nodeRecord = nodeRecordList.stream()
                    .filter(e -> ObjectUtil.equals(e.getNodeCode(), taskModel.getTaskKey()))
                    .findFirst()
                    .orElse(new NodeRecordEntity());
            
            List<OperatorEntity> list = operatorList.stream()
                    .filter(e -> ObjectUtil.equals(e.getNodeCode(), nodeCode))
                    .collect(Collectors.toList());
            List<String> userIdList = list.stream()
                    .map(OperatorEntity::getHandleId)
                    .distinct()
                    .collect(Collectors.toList());
            if (ObjectUtil.equals(nodeRecord.getNodeStatus(), NodeStateEnum.REJECT.getCode()) || ObjectUtil.equals(
                    FlowNature.SYSTEM_CODE, String.join(",", userIdList))) {
                // 系统通过
                FlowMethod method = flowUtil.getFlowMethod(flowMethod);
                this.autoAudit(method);
                mark = false;
            }
            
            if (mark && CollUtil.isNotEmpty(userIdList)) {
                for (String userId : userIdList) {
                    OperatorEntity operator = list.stream()
                            .filter(e -> Objects.equals(e.getHandleId(), userId))
                            .findFirst()
                            .orElse(null);
                    if (operator != null) {
                        OperatorEntity operatorEntity = flowUtil.createOperator(operator,
                                OperatorStateEnum.REVOKE.getCode(), operator.getHandleId(), global);
                        operatorEntity.setTaskId(taskEntity.getId());
                        operatorEntity.setNodeId(nodeId);
                        operatorEntity.setParentId(FlowNature.PARENT_ID);
                        operatorEntities.add(operatorEntity);
                    }
                }
            }
        }
        if (CollUtil.isNotEmpty(operatorEntities)) {
            operatorMapper.insert(operatorEntities);
            addOperatorList(operatorEntities, flowModel);
            // 消息
            FlowMsgModel flowMsgModel = new FlowMsgModel();
            TaskEntity task = JsonUtil.getJsonToBean(taskEntity, TaskEntity.class);
            if (isSubmit) {
                flowMsgModel.setRevoke(true);
                flowMsgModel.setWait(false);
                task.setFullName(task.getFullName().replace("的撤销申请", ""));
            }
            flowMsgModel.setNodeList(nodeEntityList);
            flowMsgModel.setTaskEntity(task);
            flowMsgModel.setUserInfo(flowModel.getUserInfo());
            flowMsgModel.setOperatorList(operatorEntities);
            flowMsgModel.setFormData(FlowContextHolder.getAllData());
            msgUtil.message(flowMsgModel);
        }
    }
    
    /**
     * 判断节点的审批结果
     *
     * @param flowMethod 参数
     */
    public boolean checkAudit(FlowMethod flowMethod) {
        OperatorEntity operator = flowMethod.getOperatorEntity();
        NodeModel nodeModel = flowMethod.getNodeModel();
        NodeModel global = flowMethod.getNodes().get(NodeEnum.GLOBAL.getType());
        Integer handleStatus = flowMethod.getHandleStatus();
        boolean result = false;
        
        QueryWrapper<OperatorEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(OperatorEntity::getTaskId, operator.getTaskId())
                .eq(OperatorEntity::getNodeCode, operator.getNodeCode())
                .eq(OperatorEntity::getParentId, FlowNature.PARENT_ID)
                .ne(OperatorEntity::getStatus, OperatorStateEnum.FUTILITY.getCode());
        List<OperatorEntity> list = operatorMapper.selectList(queryWrapper);
        
        Boolean auditFlag = flowMethod.getAuditFlag();
        if (Boolean.TRUE.equals(auditFlag)) {
            for (OperatorEntity entity : list) {
                if (ObjectUtil.equals(entity.getId(), operator.getId())) {
                    entity.setHandleStatus(operator.getHandleStatus());
                    break;
                }
            }
        }
        List<LaunchUserEntity> stepUserList = launchUserMapper.getTaskList(operator.getTaskId());
        LaunchUserEntity launchUser = stepUserList.stream()
                .filter(e -> e.getNodeCode().equals(operator.getNodeCode()))
                .findFirst()
                .orElse(null);
        
        boolean isStep = Objects.equals(OperatorEnum.STEP.getCode(), nodeModel.getAssigneeType());
        Integer counterSign = isStep ? FlowNature.FIXED_APPROVER : nodeModel.getCounterSign();
        if (FlowNature.FIXED_APPROVER.equals(counterSign)) {
            // 或签，一人同意或拒绝
            if (Boolean.TRUE.equals(auditFlag)) {
                result = checkStep(list, nodeModel, launchUser);
            } else {
                result = operator.getHandleStatus().equals(handleStatus);
            }
        } else if (FlowNature.FIXED_JOINTLY_APPROVER.equals(counterSign)) {
            // 会签
            long numAudit;
            long numReject;
            if (Boolean.TRUE.equals(auditFlag)) {
                numAudit = list.stream().filter(e -> FlowNature.AUDIT_COMPLETION.equals(e.getHandleStatus())).count();
                numReject = list.stream().filter(e -> FlowNature.REJECT_COMPLETION.equals(e.getHandleStatus())).count();
            } else {
                numAudit = list.stream()
                        .filter(e -> FlowNature.AUDIT_COMPLETION.equals(e.getHandleStatus())
                                && null != e.getHandleTime())
                        .count();
                numReject = list.stream()
                        .filter(e -> FlowNature.REJECT_COMPLETION.equals(e.getHandleStatus())
                                && null != e.getHandleTime())
                        .count();
            }
            CounterSignConfig config = nodeModel.getCounterSignConfig();
            
            // 判断计算方式，延后计算（在所有审批人审批完成后进行规则判断）
            int type = config.getCalculateType();
            if (ObjectUtil.equals(type, FlowNature.DELAY)) {
                int auditCount = (int) list.stream().filter(e -> null != e.getHandleStatus()).count();
                if (list.size() != auditCount) {
                    return false;
                }
            }
            
            int auditNum = config.getAuditNum();
            int auditRatio = config.getAuditRatio();
            int rejectNum = config.getRejectNum();
            int rejectRatio = config.getRejectRatio();
            
            if (config.getAuditType().equals(FlowNature.PERCENT)) {
                // 百分比
                int res = (int) (numAudit * 100 / list.size());
                result = res >= auditRatio;
            } else if (config.getAuditType().equals(FlowNature.NUMBER)) {
                // 人数
                result = numAudit >= auditNum;
            }
            // 同意比例没通过，再计算拒绝的比例
            if (!result) {
                if (config.getRejectType().equals(FlowNature.PERCENT)) {
                    // 百分比
                    int res = (int) (numReject * 100 / list.size());
                    result = res >= rejectRatio;
                } else if (config.getRejectType().equals(FlowNature.NUMBER)) {
                    // 人数
                    result = numReject >= rejectNum;
                } else {
                    // 同意取反
                    if (numReject > 0) {
                        if (config.getAuditType().equals(FlowNature.PERCENT)) {
                            int res = (int) (numReject * 100 / list.size());
                            result = res >= (100 - auditRatio);
                        } else if (config.getAuditType().equals(FlowNature.NUMBER)) {
                            result = numReject >= (list.size() - auditNum);
                        }
                    }
                }
                if (result && ObjectUtil.equals(type, FlowNature.DELAY)) {
                    flowMethod.setHandleStatus(FlowNature.REJECT_COMPLETION);
                }
            } else {
                if (ObjectUtil.equals(type, FlowNature.DELAY)) {
                    flowMethod.setHandleStatus(FlowNature.AUDIT_COMPLETION);
                }
            }
        } else if (FlowNature.IMPROPER_APPROVER.equals(counterSign)) {
            // 依次审批
            if (ObjectUtil.equals(handleStatus, FlowNature.REJECT_COMPLETION)) {
                // 拒绝直接返回true，根据拒绝是否继续流转，直接结束 或 流转一下节点
                return true;
            }
            List<String> allList =
                    StringUtils.isNotEmpty(operator.getHandleAll()) ? Arrays.stream(operator.getHandleAll().split(","))
                                                                      .collect(Collectors.toList()) : new ArrayList<>();
            
            String userId = operator.getHandleId();
            // 转审的经办，通过记录获取之前的审批人
            if (ObjectUtil.equals(operator.getStatus(), OperatorStateEnum.TRANSFER.getCode())) {
                RecordEntity transferRecord = recordMapper.getTransferRecord(operator.getId());
                String handleId = transferRecord.getHandleId();
                if (StringUtils.isNotBlank(handleId)) {
                    userId = handleId;
                }
            }
            int index = allList.indexOf(userId);
            // 最后一人直接返回
            if (index == allList.size() - 1) {
                return true;
            }
            if (Boolean.TRUE.equals(auditFlag)) {
                return false;
            }
            String handleId = "";
            if (index != -1) {
                handleId = allList.get(index + 1);
            }
            OperatorEntity entity = flowUtil.createOperator(operator, OperatorStateEnum.RUNNING.getCode(), handleId,
                    global);
            operatorMapper.insert(entity);
            
            this.improperApproverMessage(flowMethod, entity);
        }
        if (Boolean.FALSE.equals(auditFlag)) {
            flowMethod.setTaskId(operator.getTaskId());
            flowMethod.setNodeCode(operator.getNodeCode());
            if (result) {
                // 结束该节点的其他经办
                flowUtil.endOperator(flowMethod);
            } else {
                //当前审批完，结束协办数据
                endAssist(flowMethod);
            }
        }
        return result;
    }
    
    /**
     * 判断逐级
     *
     * @param list       代办数据
     * @param nodeModel  节点
     * @param launchUser 发起用户
     */
    public boolean checkStep(List<OperatorEntity> list, NodeModel nodeModel, LaunchUserEntity launchUser) {
        if (null != launchUser) {
            String positionId = launchUser.getPositionId();
            List<String> positionList = Arrays.asList(positionId.split(","));
            String organizeId = launchUser.getOrganizeId();
            List<String> organizeList = Arrays.asList(organizeId.split(","));
            //判断结束层级
            ApproversConfig approversConfig = nodeModel.getApproversConfig();
            Integer end = approversConfig.getEnd();
            boolean isOrganize = Objects.equals(end, FlowNature.ORGANIZATION);
            int endLevel = isOrganize ? approversConfig.getOriginLevel() : approversConfig.getLevel();
            int totalLevel = positionList.size() + organizeList.size() - 1;
            int level = totalLevel - list.size();
            //判断逐级是否结束
            int i = positionList.size() == 1 ? 1 : 0;
            boolean result = isOrganize ? level > endLevel : list.size() < Math.min(totalLevel - (i), endLevel);
            return !result;
        }
        return true;
    }
    
    /**
     * 依次审批消息
     *
     * @param flowMethod 参数
     * @param entity     代办
     */
    public void improperApproverMessage(FlowMethod flowMethod, OperatorEntity entity) {
        FlowModel flowModel = flowMethod.getFlowModel();
        List<CirculateEntity> circulateList = flowMethod.getCirculateList();
        TemplateNodeEntity nodeEntity = flowMethod.getNodeEntity();
        TaskEntity taskEntity = flowMethod.getTaskEntity();
        List<TemplateNodeEntity> nodeEntityList = flowMethod.getNodeEntityList();
        
        List<OperatorEntity> entityList = new ArrayList<>();
        entityList.add(entity);
        // 消息
        FlowMsgModel flowMsgModel = new FlowMsgModel();
        flowMsgModel.setNodeList(nodeEntityList);
        flowMsgModel.setCirculateList(circulateList);
        flowMsgModel.setUserInfo(flowModel.getUserInfo());
        flowMsgModel.setTaskEntity(taskEntity);
        flowMsgModel.setNodeCode(nodeEntity.getNodeCode());
        flowMsgModel.setOperatorList(entityList);
        flowMsgModel.setCopy(true);
        flowMsgModel.setApprove(true);
        flowMsgModel.setFormData(FlowContextHolder.getAllData());
        msgUtil.message(flowMsgModel);
    }
    
    /**
     * 结束协办
     *
     * @param flowMethod 参数
     */
    public void endAssist(FlowMethod flowMethod) {
        OperatorEntity operator = flowMethod.getOperatorEntity();
        String taskId = flowMethod.getTaskId();
        QueryWrapper<OperatorEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(OperatorEntity::getTaskId, taskId)
                .eq(OperatorEntity::getParentId, operator.getId())
                .eq(OperatorEntity::getStatus, OperatorStateEnum.ASSIST.getCode());
        List<OperatorEntity> list = operatorMapper.selectList(queryWrapper);
        if (CollUtil.isNotEmpty(list)) {
            for (OperatorEntity entity : list) {
                entity.setCompletion(FlowNature.ACTION);
            }
            operatorMapper.updateById(list);
        }
    }
    
    /**
     * 撤回复原
     *
     * @param operator 代办
     * @param nodeId   节点主键
     * @param userIds  用户
     */
    public void recallRestore(OperatorEntity operator, String nodeId, List<String> userIds) {
        QueryWrapper<OperatorEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(OperatorEntity::getTaskId, operator.getTaskId())
                .eq(OperatorEntity::getNodeCode, operator.getNodeCode())
                .eq(OperatorEntity::getNodeId, nodeId)
                .eq(OperatorEntity::getCompletion, FlowNature.ACTION)
                .ne(OperatorEntity::getStatus, OperatorStateEnum.FUTILITY.getCode())
                .isNull(OperatorEntity::getHandleTime);
        List<OperatorEntity> list = operatorMapper.selectList(queryWrapper);
        if (CollUtil.isEmpty(list)) {
            return;
        }
        
        List<OperatorEntity> updateList = new ArrayList<>();
        for (OperatorEntity operatorEntity : list) {
            if (ObjectUtil.equals(operatorEntity.getParentId(), operator.getParentId())) {
                updateList.add(operatorEntity);
                if (null != userIds) {
                    userIds.add(operatorEntity.getHandleId());
                }
            }
        }
        
        if (CollUtil.isNotEmpty(updateList)) {
            Date date = new Date();
            UpdateWrapper<OperatorEntity> wrapper = new UpdateWrapper<>();
            List<String> ids = updateList.stream().map(OperatorEntity::getId).collect(Collectors.toList());
            wrapper.lambda()
                    .in(OperatorEntity::getId, ids)
                    .set(OperatorEntity::getCreatorTime, date)
                    .set(OperatorEntity::getStatus, OperatorStateEnum.RUNNING.getCode())
                    .set(OperatorEntity::getCompletion, FlowNature.NORMAL)
                    .set(OperatorEntity::getHandleStatus, null);
            operatorMapper.update(wrapper);
            // 作废记录
            recordMapper.invalid(updateList);
        }
        
        List<OperatorEntity> deleteList = new ArrayList<>();
        if (CollUtil.isNotEmpty(updateList)) {
            for (OperatorEntity op : updateList) {
                flowUtil.getAddSignChildren(op.getId(), deleteList);
            }
            if (CollUtil.isNotEmpty(deleteList)) {
                deleteList.forEach(e -> e.setStatus(OperatorStateEnum.FUTILITY.getCode()));
                operatorMapper.updateById(deleteList);
                // 作废记录
                recordMapper.invalid(deleteList);
            }
        }
    }
    
    /**
     * 判断自动审批
     *
     * @param flowMethod 参数
     */
    public int checkAuto(FlowMethod flowMethod) {
        NodeModel nodeModel = flowMethod.getNodeModel();
        if (Boolean.TRUE.equals(nodeModel.getHasAutoApprover())) {
            RuleModel autoAuditRule = nodeModel.getAutoAuditRule();
            if (null != autoAuditRule) {
                List<ProperCond> conditions = autoAuditRule.getConditions();
                flowMethod.setConditions(conditions);
                flowMethod.setMatchLogic(autoAuditRule.getMatchLogic());
                if (conditionUtil.hasCondition(flowMethod)) {
                    return 1;
                }
            }
            RuleModel autoRejectRule = nodeModel.getAutoRejectRule();
            if (null != autoRejectRule) {
                List<ProperCond> conditions = autoRejectRule.getConditions();
                flowMethod.setConditions(conditions);
                flowMethod.setMatchLogic(autoRejectRule.getMatchLogic());
                if (conditionUtil.hasCondition(flowMethod)) {
                    return 2;
                }
            }
        }
        return 3;
    }
    
    /**
     * 节点的自动审批
     *
     * @param flowMethod 参数
     */
    public void autoAudit(FlowMethod flowMethod) throws WorkFlowException {
        FlowModel flowModel = flowMethod.getFlowModel();
        OperatorEntity entity = this.saveSystemOperator(flowMethod);
        if (null == entity) {
            return;
        }
        audit(entity, flowModel);
    }
    
    /**
     * 节点的自动审批
     *
     * @param entity    代办实体
     * @param flowModel 参数
     */
    public void autoAudit(OperatorEntity entity, FlowModel flowModel) throws WorkFlowException {
        if (null == entity || null == flowModel) {
            return;
        }
        audit(entity, flowModel);
    }
    
    /**
     * 节点的自动审批
     *
     * @param flowModel 参数
     */
    @DSTransactional
    public void autoAudit(FlowModel flowModel) throws WorkFlowException {
        flowModel.setAutoAudit(true);
        this.autoAudit(flowModel, true);
    }
    
    /**
     * 节点的自动审批
     *
     * @param flowModel 参数
     * @param flag      需要排除未激活的经办
     */
    public void autoAudit(FlowModel flowModel, boolean flag) throws WorkFlowException {
        TaskEntity taskEntity = flowModel.getTaskEntity();
        if (null == taskEntity) {
            return;
        }
        flowModel.setBranchList(new ArrayList<>());
        flowModel.setFreeFlowConfig(null);
        flowModel.setCopyIds(null);
        String taskId = taskEntity.getId();
        List<OperatorEntity> operatorList = operatorMapper.getList(taskId);
        operatorList = operatorList.stream()
                .filter(e -> !ObjectUtil.equals(e.getStatus(), OperatorStateEnum.BACK.getCode()) && !ObjectUtil.equals(
                        e.getCompletion(), FlowNature.ACTION))
                .collect(Collectors.toList());
        this.autoAudit(flowModel, operatorList, flag);
    }
    
    /**
     * 节点的自动审批
     *
     * @param flowModel    参数
     * @param operatorList 代办list
     * @param flag         需要排除未激活的经办
     */
    @DSTransactional
    public void autoAudit(FlowModel flowModel, List<OperatorEntity> operatorList, boolean flag)
            throws WorkFlowException {
        // flag标识为true时 需要排除未激活的经办
        if (flag) {
            operatorList = operatorList.stream()
                    .filter(e -> !ObjectUtil.equals(e.getStatus(), OperatorStateEnum.WAITING.getCode()))
                    .collect(Collectors.toList());
        }
        if (CollUtil.isEmpty(operatorList)) {
            return;
        }
        String deploymentId = flowModel.getDeploymentId();
        TaskEntity taskEntity = flowModel.getTaskEntity();
        Map<String, NodeModel> nodes = flowModel.getNodes();
        NodeModel global = nodes.get(NodeEnum.GLOBAL.getType());
        List<TemplateNodeEntity> nodeEntityList = flowModel.getNodeEntityList();
        TemplateNodeEntity globalEntity = nodeEntityList.stream()
                .filter(e -> Objects.equals(NodeEnum.GLOBAL.getType(), e.getNodeType()))
                .findFirst()
                .orElse(new TemplateNodeEntity());
        
        flowModel.setSignImg(null);
        flowModel.setFileList(null);
        Map<String, List<OperatorEntity>> map = operatorList.stream()
                .collect(Collectors.groupingBy(OperatorEntity::getNodeCode));
        List<String> handleIds = operatorList.stream()
                .map(OperatorEntity::getHandleId)
                .distinct()
                .collect(Collectors.toList());
        List<UserEntity> users = serviceUtil.getUserName(handleIds);
        for (Map.Entry<String, List<OperatorEntity>> entry : map.entrySet()) {
            String key = entry.getKey();
            
            NodeModel model = nodes.get(key);
            String modelFormId = model.getFormId();
            modelFormId = StringUtils.isNotBlank(modelFormId) ? modelFormId : globalEntity.getFormId();
            Map<String, Object> formData = serviceUtil.infoData(modelFormId, taskEntity.getId());
            // 获取流程参数
            flowUtil.getGlobalParam(taskEntity, model, global, formData);
            flowModel.setTaskEntity(taskEntity);
            FlowMethod flowMethod = new FlowMethod();
            flowMethod.setTaskEntity(taskEntity);
            flowMethod.setFormData(formData);
            flowMethod.setDeploymentId(deploymentId);
            flowMethod.setNodeCode(key);
            flowMethod.setNodes(nodes);
            flowMethod.setNodeEntityList(nodeEntityList);
            RevokeEntity revokeEntity = revokeMapper.getRevokeTask(taskEntity.getId());
            boolean isRevoke = revokeEntity != null;
            // 判断节点的线的条件
            List<NodeModel> nextApprover = new ArrayList<>();
            try {
                conditionUtil.handleCondition(flowMethod);
                nextApprover.addAll(getNextApprover(flowMethod));
            } catch (WorkFlowException e) {
                if (!isRevoke) {
                    continue;
                }
            }
            List<OperatorEntity> list = map.get(key);
            if (CollUtil.isNotEmpty(list)) {
                flowModel.setOperatorEntity(list.get(0));
            }
            boolean isBranch = flowUtil.checkBranch(model);
            boolean isFree = flowUtil.checkFree(model);
            boolean nextCandidates = flowUtil.checkNextCandidates(nextApprover);
            int nextError = flowUtil.checkNextError(flowModel, nextApprover, false, false);
            boolean isAutoAudit = !isBranch && !isFree && nextCandidates && nextError == 0;
            if (isAutoAudit || isRevoke) {
                for (OperatorEntity operator : list) {
                    operator = operatorMapper.selectById(operator.getId());
                    if (null == operator || ObjectUtil.equals(operator.getCompletion(), FlowNature.ACTION)) {
                        continue;
                    }
                    String handleId = operator.getHandleId();
                    String opinion = "";
                    String userId = "";
                    String userName = "";
                    String userAccount = "";
                    UserEntity user = users.stream()
                            .filter(e -> ObjectUtil.equals(e.getId(), handleId))
                            .findFirst()
                            .orElse(null);
                    if (user != null) {
                        opinion = user.getAccount() + "(" + user.getRealName() + ")";
                        userId = user.getId();
                        userName = user.getRealName();
                        userAccount = user.getAccount();
                    }
                    String str = ObjectUtil.equals(operator.getIsProcessing(), FlowNature.NOT_PROCESSING) ? "自动审批通过"
                            : "自动办理通过";
                    flowModel.setHandleOpinion(opinion + str);
                    FlowMethod method = new FlowMethod();
                    method.setOperatorEntity(operator);
                    method.setNodeModel(global);
                    method.setFlowModel(flowModel);
                    if (this.handleGlobalAuto(method)) {
                        if (taskEntity.getEndTime() != null) {
                            return;
                        }
                        UserInfo userInfo = flowModel.getUserInfo();
                        UserInfo info = JsonUtil.getJsonToBean(userInfo, UserInfo.class);
                        info.setUserId(userId);
                        info.setUserAccount(userAccount);
                        info.setUserName(userName);
                        UserProvider.setLocalLoginUser(info);
                        
                        flowModel.setUserInfo(info);
                        flowModel.setHandleStatus(FlowNature.AUDIT_COMPLETION);
                        audit(operator, flowModel);
                        UserProvider.setLocalLoginUser(userInfo);
                        if (taskEntity.getRejectDataId() == null) {
                            this.autoAudit(flowModel);
                        }
                    }
                }
            }
        }
    }
    
    /**
     * 节点审批
     *
     * @param flowModel 参数
     * @param operator  代办
     */
    public void audit(OperatorEntity operator, FlowModel flowModel) throws WorkFlowException {
        TaskEntity taskEntity = flowModel.getTaskEntity();
        //判断是否审批过
        if (null != operator.getHandleStatus()) {
            return;
        }
        flowUtil.isSuspend(taskEntity);
        flowUtil.isCancel(taskEntity);
        flowUtil.isTrigger(taskEntity, ImmutableList.of(operator.getNodeCode()));
        
        if (null == flowModel.getUserInfo()) {
            flowModel.setUserInfo(UserProvider.getUser());
        }
        RevokeEntity revokeEntity = revokeMapper.getRevokeTask(taskEntity.getId());
        if (null != revokeEntity) {
            // 处理撤销的经办
            addTask(ImmutableList.of(revokeEntity.getTaskId()));
            handleRevoke(flowModel, operator, revokeEntity);
            return;
        }
        
        String nodeCode = operator.getNodeCode();
        addTask(ImmutableList.of(taskEntity.getId()));
        
        List<TemplateNodeEntity> nodeEntityList = flowModel.getNodeEntityList();
        TemplateNodeEntity nodeEntity = nodeEntityList.stream()
                .filter(e -> Objects.equals(e.getNodeCode(), nodeCode))
                .findFirst()
                .orElse(null);
        if (nodeEntity == null) {
            throw new WorkFlowException(MsgCode.WF076.get());
        }
        
        TemplateNodeEntity startEntity = nodeEntityList.stream()
                .filter(e -> Objects.equals(e.getNodeType(), NodeEnum.START.getType()))
                .findFirst()
                .orElse(null);
        if (startEntity == null) {
            throw new WorkFlowException(MsgCode.WF076.get());
        }
        
        flowModel.setNodeEntity(nodeEntity);
        String deploymentId = flowModel.getDeploymentId();
        Map<String, NodeModel> nodes = flowModel.getNodes();
        NodeModel nodeModel = nodes.get(operator.getNodeCode());
        // 全局节点
        TemplateNodeEntity globalEntity = nodeEntityList.stream()
                .filter(e -> Objects.equals(NodeEnum.GLOBAL.getType(), e.getNodeType()))
                .findFirst()
                .orElse(new TemplateNodeEntity());
        NodeModel global = JsonUtil.getJsonToBean(globalEntity.getNodeJson(), NodeModel.class);
        // 表单
        Map<String, Object> formData = flowModel.getFormData();
        
        if (CollUtil.isNotEmpty(flowModel.getCandidateList()) && ObjectUtil.equals(nodeModel.getCounterSign(),
                FlowNature.FIXED_APPROVER)) {
            NextOrPrevFo nextOrPrevFo = new NextOrPrevFo();
            nextOrPrevFo.setDeploymentId(flowModel.getDeploymentId());
            nextOrPrevFo.setTaskKey(operator.getNodeCode());
            List<FlowableNodeModel> nextModels = flowAbleUrl.getNext(nextOrPrevFo);
            List<String> nextCodes = nextModels.stream().map(FlowableNodeModel::getId).collect(Collectors.toList());
            if (CollUtil.isNotEmpty(nextCodes)) {
                candidatesMapper.deleteByCodes(operator.getTaskId(), nextCodes);
            }
        }
        FreeModel freeConfig = flowModel.getFreeFlowConfig() != null ? flowModel.getFreeFlowConfig() : new FreeModel();
        boolean isFree = Boolean.FALSE.equals(freeConfig.getIsEnd()) && CollUtil.isNotEmpty(freeConfig.getApprovers());
        
        if (isFree) {
            //新增自由节点，删除候选人、异常人等数据
            flowModel.setCandidateList(new HashMap<>());
            flowModel.setErrorRuleUserList(new HashMap<>());
            flowModel.setBranchList(new ArrayList<>());
            flowModel.setCopyMsgFlag(false);
        }
        
        // 保存候选人、异常人
        flowUtil.create(flowModel, operator.getTaskId(), nodeEntityList, operator);
        
        // 流程参数
        flowUtil.updateGlobalParam(taskEntity, nodeModel, global, flowModel.getFormData());
        flowModel.setTaskEntity(taskEntity);
        
        FlowMethod flowMethod = new FlowMethod();
        Integer handleStatus = flowModel.getHandleStatus();
        boolean isAudit = handleStatus.equals(FlowNature.AUDIT_COMPLETION);
        if (isAudit) {
            operator.setHandleStatus(FlowNature.AUDIT_COMPLETION);
            flowMethod.setType(RecordEnum.AUDIT.getCode());
            flowModel.setEventStatus(EventEnum.APPROVE.getStatus());
        } else {
            operator.setHandleStatus(FlowNature.REJECT_COMPLETION);
            flowMethod.setType(RecordEnum.REJECT.getCode());
            flowModel.setEventStatus(EventEnum.REJECT.getStatus());
        }
        
        // 同意、拒绝
        operator.setHandleTime(new Date());
        operator.setCompletion(FlowNature.ACTION);
        operatorMapper.updateById(operator);
        if (StringUtils.isNotBlank(operator.getDraftData())) {
            // 清除草稿数据
            UpdateWrapper<OperatorEntity> updateWrapper = new UpdateWrapper<>();
            updateWrapper.lambda().eq(OperatorEntity::getId, operator.getId()).set(OperatorEntity::getDraftData, null);
            operatorMapper.update(updateWrapper);
        }
        // 记录
        flowMethod.setFlowModel(flowModel);
        flowMethod.setOperatorEntity(operator);
        recordMapper.createRecord(flowMethod);
        
        flowMethod.setTaskEntity(taskEntity);
        flowMethod.setNodeEntity(nodeEntity);
        flowMethod.setNodeEntityList(nodeEntityList);
        flowMethod.setDeploymentId(deploymentId);
        flowMethod.setFormData(formData);
        flowMethod.setNodes(nodes);
        flowMethod.setNodeCode(operator.getNodeCode());
        flowMethod.setNodeModel(nodeModel);
        flowMethod.setHandleStatus(handleStatus);
        // 抄送
        List<CirculateEntity> circulateList = new ArrayList<>();
        if (Boolean.TRUE.equals(flowModel.getCopyMsgFlag())) {
            circulateList = circulateList(flowMethod, null);
        }
        flowMethod.setCirculateList(circulateList);
        
        //消息数据
        FlowMsgModel flowMsgModel = new FlowMsgModel();
        flowMsgModel.setNodeList(nodeEntityList);
        flowMsgModel.setCirculateList(circulateList);
        flowMsgModel.setUserInfo(flowModel.getUserInfo());
        flowMsgModel.setTaskEntity(taskEntity);
        flowMsgModel.setNodeCode(nodeEntity.getNodeCode());
        flowMsgModel.setCopy(true);
        flowMsgModel.setFormData(FlowContextHolder.getAllData());
        
        // 判断加签比例
        if (!Objects.equals(operator.getParentId(), FlowNature.PARENT_ID)) {
            handleAddCounterSign(operator, flowModel);
            msgUtil.message(flowMsgModel);
            return;
        }
        // 选择分支
        candidatesMapper.createBranch(flowModel.getBranchList(), operator);
        
        // 指派的经办无需计算比例，或系统审批
        if (!ObjectUtil.equals(operator.getStatus(), OperatorStateEnum.ASSIGNED.getCode()) || ObjectUtil.equals(
                operator.getHandleId(), FlowNature.SYSTEM_CODE)) {
            // 判断比例
            boolean auditRes = checkAudit(flowMethod);
            if (!auditRes) {
                msgUtil.message(flowMsgModel);
                return;
            }
            //逐级审批过
            List<LaunchUserEntity> launchUserList = launchUserMapper.getTaskList(operator.getTaskId());
            LaunchUserEntity launchUser = launchUserList.stream()
                    .filter(e -> Objects.equals(e.getNodeCode(), nodeCode))
                    .findFirst()
                    .orElse(null);
            if ((launchUser != null) && (isAudit || Boolean.TRUE.equals(global.getHasContinueAfterReject()))) {
                QueryWrapper<OperatorEntity> queryWrapper = new QueryWrapper<>();
                queryWrapper.lambda()
                        .eq(OperatorEntity::getTaskId, operator.getTaskId())
                        .eq(OperatorEntity::getNodeCode, operator.getNodeCode())
                        .eq(OperatorEntity::getParentId, FlowNature.PARENT_ID)
                        .ne(OperatorEntity::getStatus, OperatorStateEnum.FUTILITY.getCode());
                List<OperatorEntity> list = operatorMapper.selectList(queryWrapper);
                boolean result = checkStep(list, nodeModel, launchUser);
                if (!result) {
                    String positionId = launchUser.getPositionId() != null ? launchUser.getPositionId() : "";
                    List<String> positionList = Arrays.asList(positionId.split(","));
                    String organizeId = launchUser.getOrganizeId() != null ? launchUser.getOrganizeId() : "";
                    List<String> organizeList = Arrays.asList(organizeId.split(","));
                    //获取逐级下个审批人
                    FlowMethod jsonToBean = new FlowMethod();
                    flowModel.setFlowableTaskId(operator.getNodeId());
                    jsonToBean.setTaskEntity(flowMethod.getTaskEntity());
                    jsonToBean.setFlowModel(flowModel);
                    jsonToBean.setNodeEntityList(flowMethod.getNodeEntityList());
                    jsonToBean.setNodeEntity(flowMethod.getNodeEntity());
                    jsonToBean.setSubFormData(flowMethod.getSubFormData());
                    jsonToBean.setExtraRule(true);
                    jsonToBean.setNodeModel(nodeModel);
                    jsonToBean.setOperatorEntity(operator);
                    UserEntity userEntity = new UserEntity();
                    userEntity.setPositionId(positionList.get(positionList.size() - 1));
                    userEntity.setOrganizeId(organizeList.get(organizeList.size() - 1));
                    String managerByLevel = flowUtil.getManagerByLevel(userEntity, list.size() + 1);
                    UserEntity userInfo = serviceUtil.getUserInfo(managerByLevel);
                    if (userInfo == null) {
                        throw new WorkFlowException(MsgCode.WF153.get());
                    }
                    jsonToBean.setUserIds(ImmutableList.of(managerByLevel));
                    jsonToBean.setNodes(nodes);
                    List<OperatorEntity> entityList = flowUtil.createOperator(jsonToBean);
                    for (OperatorEntity entity : entityList) {
                        entity.setHandleAll(operator.getId());
                    }
                    operatorMapper.updateById(entityList);
                    addOperatorList(entityList, flowModel);
                    
                    // 消息
                    flowMsgModel.setOperatorList(entityList);
                    if (isAudit) {
                        flowMsgModel.setApprove(true);
                    } else {
                        flowMsgModel.setReject(true);
                    }
                    msgUtil.message(flowMsgModel);
                    return;
                }
            }
        }
        
        //审批事件
        addEvent(flowModel);
        Integer tempStatus = flowMethod.getHandleStatus() != null ? flowMethod.getHandleStatus() : handleStatus;
        // 判断拒绝后是否继续流转
        if (FlowNature.REJECT_COMPLETION.equals(tempStatus) && !Boolean.TRUE.equals(
                global.getHasContinueAfterReject())) {
            flowMethod.setOperatorEntity(operator);
            flowMethod.setFlowModel(flowModel);
            handleEndTask(flowMethod);
            launchUserMapper.deleteStepUser(taskEntity.getId());
            return;
        }
        
        //不是自动审批，并且是自由节点
        if (isFree && Boolean.FALSE.equals(flowModel.getAutoAudit())) {
            flowUtil.freeNode(taskEntity, freeConfig, operator.getNodeCode(), false);
            
            OperatorEntity freeOperator = operatorMapper.getInfo(operator.getId());
            operator.setNodeId(freeOperator.getNodeId());
            
            //获取最新数据
            flowUtil.setFlowModel(operator.getTaskId(), flowModel);
            
            flowMethod.setDeploymentId(flowModel.getDeploymentId());
            flowMethod.setNodes(flowModel.getNodes());
            flowMethod.setTaskEntity(flowModel.getTaskEntity());
        }
        
        flowModel.setOperatorEntity(operator);
        boolean isRejectDataId = taskEntity.getRejectDataId() != null;
        if (isRejectDataId) {
            handleRejectData(flowModel);
        } else {
            List<String> branchList = candidatesMapper.getBranch(operator.getTaskId(), operator.getNodeCode());
            Map<String, Boolean> resMap;
            if (branchList.isEmpty()) {
                resMap = conditionUtil.handleCondition(flowMethod);
            } else {
                resMap = conditionUtil.getForBranch(flowMethod, branchList);
            }
            taskLineMapper.create(taskEntity.getId(), resMap);
            
            // 完成
            CompleteFo fo = new CompleteFo();
            fo.setTaskId(operator.getNodeId());
            fo.setVariables(new HashMap<>(resMap));
            flowAbleUrl.complete(fo);
        }
        // 节点记录
        NodeRecordModel nodeRecordModel = new NodeRecordModel();
        nodeRecordModel.setTaskId(operator.getTaskId());
        nodeRecordModel.setNodeId(operator.getNodeId());
        nodeRecordModel.setNodeCode(operator.getNodeCode());
        nodeRecordModel.setNodeName(operator.getNodeName());
        nodeRecordModel.setNodeStatus(ObjectUtil.equals(flowMethod.getHandleStatus(), FlowNature.AUDIT_COMPLETION)
                ? NodeStateEnum.PASS.getCode() : NodeStateEnum.REJECT.getCode());
        nodeRecordMapper.create(nodeRecordModel);
        
        // 同意、拒绝消息
        flowMsgModel.setNodeList(flowModel.getNodeEntityList());
        if (isAudit) {
            flowMsgModel.setApprove(true);
        } else {
            flowMsgModel.setReject(true);
        }
        msgUtil.message(flowMsgModel);
        
        // 生成下一个节点
        List<OperatorEntity> entityList = this.handleOperator(flowModel);
        // 删除选择分支
        candidatesMapper.deleteBranch(operator.getTaskId(), operator.getNodeCode());
        
        //删除逐级数据
        launchUserMapper.delete(operator.getTaskId(), ImmutableList.of(operator.getNodeCode()));
        
        if (!isRejectDataId) {
            boolean isProcessing = ObjectUtil.equals(nodeEntity.getNodeType(), NodeEnum.PROCESSING.getType());
            int action = isProcessing ? ActionEnum.PROCESSING.getCode() : ActionEnum.AUDIT.getCode();
            flowModel.setAction(
                    ObjectUtil.equals(handleStatus, FlowNature.REJECT_COMPLETION) ? ActionEnum.REJECT.getCode()
                            : action);
            handleTrigger(operator, flowModel);
        }
        
        //代办消息
        flowMsgModel.setOperatorList(entityList);
        flowMsgModel.setCopy(false);
        flowMsgModel.setApprove(false);
        flowMsgModel.setReject(false);
        msgUtil.message(flowMsgModel);
        
        // 判断任务是否结束
        flowModel.setHandleStatus(flowMethod.getHandleStatus() != null ? flowMethod.getHandleStatus() : handleStatus);
        isFinished(flowModel);
        
        // 系统审批
        systemAudit();
    }
    
    /**
     * 退回
     *
     * @param id        代办id
     * @param flowModel 参数
     */
    public void back(String id, FlowModel flowModel) throws WorkFlowException {
        Boolean triggerBack = flowModel.getTriggerBack();
        OperatorEntity operator = flowUtil.checkOperator(id);
        
        flowUtil.setFlowModel(operator.getTaskId(), flowModel);
        TaskEntity taskEntity = flowModel.getTaskEntity();
        checkTemplateHide(taskEntity.getTemplateId());
        flowUtil.isSuspend(taskEntity);
        flowUtil.isCancel(taskEntity);
        flowUtil.isTrigger(taskEntity);
        if (null != taskEntity.getRejectDataId()) {
            throw new WorkFlowException(MsgCode.WF083.get());
        }
        Map<String, NodeModel> nodes = flowModel.getNodes();
        List<TemplateNodeEntity> nodeEntityList = flowModel.getNodeEntityList();
        String deploymentId = flowModel.getDeploymentId();
        
        NodeModel nodeModel = nodes.get(operator.getNodeCode());
        TemplateNodeEntity nodeEntity = nodeEntityList.stream()
                .filter(e -> ObjectUtil.equals(e.getNodeCode(), operator.getNodeCode()))
                .findFirst()
                .orElse(null);
        flowModel.setNodeEntity(nodeEntity);
        
        TemplateNodeEntity start = nodeEntityList.stream()
                .filter(e -> e.getNodeType().equals(NodeEnum.START.getType()))
                .findFirst()
                .orElse(null);
        if (null == start) {
            throw new WorkFlowException(MsgCode.WF076.get());
        }
        
        Integer backType = flowModel.getBackType();
        String backStep = flowModel.getBackNodeCode();
        boolean isPresentType = FlowNature.PRESENT_TYPE.equals(backType);
        List<String> stepList = new ArrayList<>();
        if (FlowNature.START.equals(backStep)) {
            stepList.add(start.getNodeCode());
        } else {
            stepList =
                    StringUtils.isNotEmpty(backStep) ? Arrays.stream(backStep.split(",")).collect(Collectors.toList())
                            : new ArrayList<>();
            // 判断没有经过的节点，不能退回
            List<String> nodeCodeList = operatorMapper.getList(taskEntity.getId())
                    .stream()
                    .filter(e -> !e.getStatus().equals(OperatorStateEnum.FUTILITY.getCode()))
                    .map(OperatorEntity::getNodeCode)
                    .distinct()
                    .collect(Collectors.toList());
            nodeCodeList.add(start.getNodeCode());
            for (String step : stepList) {
                if (!nodeCodeList.contains(step)) {
                    throw new WorkFlowException(MsgCode.WF047.get());
                }
            }
        }
        
        flowModel.setAction(ActionEnum.BACK.getCode());
        flowModel.setOperatorEntity(operator);
        if (null != nodeEntity) {
            Map<String, Object> map = serviceUtil.infoData(nodeEntity.getFormId(), operator.getTaskId());
            FlowContextHolder.addChildData(operator.getTaskId(), nodeEntity.getFormId(), map,
                    nodeModel.getFormOperates(), false);
            flowModel.setFormData(map);
        }
        
        if (!Boolean.TRUE.equals(triggerBack) && !isPresentType) {
            handleTrigger(operator, flowModel);
        }
        
        //获取是否触发数据
        List<TriggerLaunchflowEntity> launchFlowList = getLaunchFlowList(taskEntity.getId());
        
        AfterFo afterFo = new AfterFo();
        afterFo.setDeploymentId(deploymentId);
        afterFo.setTaskKeys(stepList);
        // 获取目标节点之后的所有节点，将这些节点的经办全部保存、更新状态
        List<String> afterListAll = flowAbleUrl.getAfter(afterFo);
        List<String> deleteAfterList = new ArrayList<>(afterListAll);
        Set<String> afterCodeList = new HashSet<>();
        afterCodeList.addAll(stepList);
        afterCodeList.addAll(afterListAll);
        List<String> afterList = new ArrayList<>(afterCodeList);
        
        QueryWrapper<OperatorEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(OperatorEntity::getTaskId, operator.getTaskId()).in(OperatorEntity::getNodeCode, afterList);
        List<OperatorEntity> list = operatorMapper.selectList(wrapper);
        
        // 当前审批时  保存 任务、经办、外部 转json
        QueryWrapper<EventLogEntity> logWrapper = new QueryWrapper<>();
        logWrapper.lambda()
                .eq(EventLogEntity::getTaskId, operator.getTaskId())
                .in(EventLogEntity::getNodeCode, afterList);
        logWrapper.lambda().select(EventLogEntity::getId, EventLogEntity::getNodeCode);
        List<EventLogEntity> logList = eventLogMapper.selectList(logWrapper);
        
        if (Boolean.FALSE.equals(triggerBack)) {
            // 记录
            FlowMethod flowMethod = new FlowMethod();
            flowMethod.setType(RecordEnum.BACK.getCode());
            flowMethod.setFlowModel(flowModel);
            flowMethod.setOperatorEntity(operator);
            recordMapper.createRecord(flowMethod);
        }
        
        if (!isPresentType) {
            // 子流程处理，重新审批：子流程需删除，当前审批：无需终止
            deleteSubflow(taskEntity.getId(), afterList);
            // 记录作废
            recordMapper.updateStatusToInvalid(taskEntity.getId(), afterList);
            // 更改经办的操作
            for (OperatorEntity operatorEntity : list) {
                operatorEntity.setCompletion(FlowNature.ACTION);
                // 删除超时相关
                FlowJobUtil.deleteByOperatorId(operatorEntity.getId(), redisUtil);
            }
            operatorMapper.updateById(list);
        }
        
        if (!launchFlowList.isEmpty()) {
            return;
        }
        
        // 节点记录
        NodeRecordModel nodeRecordModel = new NodeRecordModel();
        nodeRecordModel.setTaskId(operator.getTaskId());
        nodeRecordModel.setNodeId(operator.getNodeId());
        nodeRecordModel.setNodeCode(operator.getNodeCode());
        nodeRecordModel.setNodeName(operator.getNodeName());
        nodeRecordModel.setNodeStatus(NodeStateEnum.BACK.getCode());
        nodeRecordMapper.create(nodeRecordModel);
        
        addTask(ImmutableList.of(taskEntity.getId()));
        
        RejectDataEntity rejectDataEntity = null;
        if (isPresentType) {
            rejectDataEntity = rejectDataMapper.create(taskEntity, list, logList, stepList.get(0));
            //更新外部节点
            UpdateWrapper<EventLogEntity> updateLogWrapper = new UpdateWrapper<>();
            updateLogWrapper.lambda().eq(EventLogEntity::getTaskId, operator.getTaskId());
            updateLogWrapper.lambda().in(EventLogEntity::getNodeCode, afterList);
            updateLogWrapper.lambda().set(EventLogEntity::getNodeCode, null);
            eventLogMapper.update(updateLogWrapper);
        } else {
            // 重新审批，删除候选人、逐级、外部
            if (CollUtil.isNotEmpty(deleteAfterList)) {
                candidatesMapper.deleteByCodes(taskEntity.getId(), deleteAfterList);
                launchUserMapper.delete(taskEntity.getId(), deleteAfterList);
                eventLogMapper.delete(taskEntity.getId(), deleteAfterList);
            }
        }
        
        // 更改状态 state 转 -1
        for (OperatorEntity operatorEntity : list) {
            operatorEntity.setStatus(OperatorStateEnum.FUTILITY.getCode());
            // 删除超时相关
            FlowJobUtil.deleteByOperatorId(operatorEntity.getId(), redisUtil);
        }
        operatorMapper.updateById(list);
        
        UpdateWrapper<TaskEntity> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(TaskEntity::getId, operator.getTaskId());
        if (null != rejectDataEntity) {
            updateWrapper.lambda().set(TaskEntity::getRejectDataId, rejectDataEntity.getId());
        }
        FlowMsgModel flowMsgModel = new FlowMsgModel();
        
        // 开始节点
        if (stepList.size() == 1 && stepList.get(0).equals(start.getNodeCode())) {
            // 更新任务
            updateWrapper.lambda()
                    .set(TaskEntity::getCurrentNodeName, FlowNature.START_NAME)
                    .set(TaskEntity::getCurrentNodeCode, FlowNature.START_CODE)
                    .set(TaskEntity::getStatus, TaskStatusEnum.BACKED.getCode());
            if (rejectDataEntity == null) {
                updateWrapper.lambda().set(TaskEntity::getInstanceId, null);
            }
            taskMapper.update(updateWrapper);
            
            List<OperatorEntity> entityList = new ArrayList<>();
            OperatorEntity operatorEntity = new OperatorEntity();
            operatorEntity.setNodeCode(start.getNodeCode());
            operatorEntity.setHandleId(taskEntity.getCreatorUserId());
            entityList.add(operatorEntity);
            flowMsgModel.setOperatorList(entityList);
            flowMsgModel.setWait(false);
            
            if (!isPresentType) {
                // 删除发起用户
                launchUserMapper.delete(taskEntity.getId());
            }
            // 删除引擎实例
            if (rejectDataEntity == null) {
                String instanceId = taskEntity.getInstanceId();
                flowAbleUrl.deleteInstance(instanceId, "back");
            }
        } else {
            String sourceId = operator.getNodeId();
            BackFo fo = new BackFo();
            fo.setTaskId(sourceId);
            fo.setTargetKey(backStep);
            flowAbleUrl.back(fo);
            List<OperatorEntity> entityList = this.handleOperator(flowModel);
            
            // 更新状态为退回状态
            for (OperatorEntity entity : entityList) {
                entity.setStatus(OperatorStateEnum.BACK.getCode());
            }
            operatorMapper.updateById(entityList);
            
            flowMsgModel.setOperatorList(entityList);
            addOperatorList(entityList, flowModel);
            
            if (null != rejectDataEntity) {
                taskMapper.update(updateWrapper);
            }
        }
        
        // 消息
        flowMsgModel.setNodeList(nodeEntityList);
        flowMsgModel.setUserInfo(flowModel.getUserInfo());
        flowMsgModel.setTaskEntity(taskEntity);
        flowMsgModel.setNodeCode(nodeModel.getNodeId());
        flowMsgModel.setBack(true);
        flowMsgModel.setFormData(FlowContextHolder.getAllData());
        msgUtil.message(flowMsgModel);
        
        //退回事件
        flowModel.setEventStatus(EventEnum.BACK.getStatus());
        addEvent(flowModel);
    }
    
    /**
     * 系统审批
     */
    public void systemAudit() throws WorkFlowException {
        List<SystemAuditModel> systemList = SystemAuditHolder.getAll();
        if (CollUtil.isNotEmpty(systemList)) {
            List<SystemAuditModel> jsonToList = JsonUtil.getJsonToList(systemList, SystemAuditModel.class);
            
            SystemAuditHolder.clear();
            Map<String, TaskEntity> taskMap = new HashMap<>();
            for (SystemAuditModel model : jsonToList) {
                OperatorEntity operator = model.getOperator();
                FlowModel flowModel = model.getFlowModel();
                String taskId = operator.getTaskId();
                TaskEntity task = taskMap.get(taskId) != null ? taskMap.get(taskId) : taskMapper.getInfo(taskId);
                if (Objects.equals(task.getStatus(), TaskStatusEnum.REJECTED.getCode())) {
                    continue;
                }
                flowModel.setTaskEntity(task);
                this.autoAudit(operator, flowModel);
                taskMap.put(taskId, task);
            }
        }
    }
    
    /**
     * 系统用户
     *
     * @param flowMethod 参数
     */
    public OperatorEntity saveSystemOperator(FlowMethod flowMethod) {
        NodeModel nodeModel = flowMethod.getNodeModel();
        FlowModel flowModel = flowMethod.getFlowModel();
        
        TaskEntity taskEntity = flowModel.getTaskEntity();
        String flowableTaskId = flowModel.getFlowableTaskId();
        
        OperatorEntity entity = new OperatorEntity();
        entity.setStatus(OperatorStateEnum.RUNNING.getCode());
        entity.setCompletion(FlowNature.ACTION);
        entity.setParentId(FlowNature.PARENT_ID);
        
        entity.setTaskId(taskEntity.getId());
        entity.setNodeCode(nodeModel.getNodeId());
        entity.setNodeId(flowableTaskId);
        entity.setNodeName(nodeModel.getNodeName());
        entity.setEngineType(taskEntity.getEngineType());
        
        entity.setSignTime(new Date());
        entity.setStartHandleTime(new Date());
        entity.setHandleId(FlowNature.SYSTEM_CODE);
        entity.setHandleTime(new Date());
        entity.setIsProcessing(
                ObjectUtil.equals(nodeModel.getType(), NodeEnum.PROCESSING.getType()) ? FlowNature.PROCESSING
                        : FlowNature.NOT_PROCESSING);
        
        operatorMapper.insert(entity);
        
        return entity;
    }
    
    /**
     * 全局属性的自动审批
     *
     * @param flowMethod 参数
     */
    public boolean handleGlobalAuto(FlowMethod flowMethod) throws WorkFlowException {
        OperatorEntity entity = flowMethod.getOperatorEntity();
        NodeModel global = flowMethod.getNodeModel();
        FlowModel flowModel = flowMethod.getFlowModel();
        TaskEntity taskEntity = flowModel.getTaskEntity();
        List<TemplateNodeEntity> nodeEntityList = flowModel.getNodeEntityList();
        String deploymentId = flowModel.getDeploymentId();
        if (null == entity.getSignTime()) {
            entity.setSignTime(new Date());
        }
        
        // 自动提交规则
        AutoSubmitConfig autoSubmitConfig = global.getAutoSubmitConfig();
        // 相邻节点审批人重复
        if (Boolean.TRUE.equals(autoSubmitConfig.getAdjacentNodeApproverRepeated())) {
            // 获取上一级节点编码
            List<String> nodeCodeList = new ArrayList<>();
            flowUtil.prevNodeList(deploymentId, entity.getNodeCode(), nodeEntityList, nodeCodeList);
            if (CollUtil.isNotEmpty(nodeCodeList)) {
                QueryWrapper<OperatorEntity> queryWrapper = new QueryWrapper<>();
                queryWrapper.lambda()
                        .eq(OperatorEntity::getTaskId, taskEntity.getId())
                        .eq(OperatorEntity::getHandleId, entity.getHandleId())
                        .isNotNull(OperatorEntity::getHandleStatus)
                        .ne(OperatorEntity::getStatus, OperatorStateEnum.FUTILITY.getCode())
                        .in(OperatorEntity::getNodeCode, nodeCodeList);
                long count = operatorMapper.selectCount(queryWrapper);
                if (count > 0) {
                    entity.setStartHandleTime(new Date());
                    return true;
                }
            }
        }
        // 审批人审批过该流程
        if (Boolean.TRUE.equals(autoSubmitConfig.getApproverHasApproval())) {
            QueryWrapper<OperatorEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda()
                    .eq(OperatorEntity::getTaskId, taskEntity.getId())
                    .eq(OperatorEntity::getHandleId, entity.getHandleId())
                    .ne(OperatorEntity::getStatus, OperatorStateEnum.FUTILITY.getCode())
                    .isNotNull(OperatorEntity::getHandleStatus);
            long count = operatorMapper.selectCount(queryWrapper);
            if (count > 0) {
                entity.setStartHandleTime(new Date());
                return true;
            }
        }
        // 发起人与审批人重复
        if (Boolean.TRUE.equals(autoSubmitConfig.getInitiatorApproverRepeated()) && Objects.equals(
                taskEntity.getCreatorUserId(), entity.getHandleId())) {
            entity.setStartHandleTime(new Date());
            return true;
        }
        
        return false;
    }
    
    /**
     * 处理加签审批比例
     *
     * @param operator  代办
     * @param flowModel 参数
     */
    public void handleAddCounterSign(OperatorEntity operator, FlowModel flowModel) throws WorkFlowException {
        if (null == operator.getParentId()) {
            return;
        }
        OperatorEntity parentEntity = operatorMapper.getInfo(operator.getParentId());
        if (null == parentEntity) {
            return;
        }
        String handleParameter = parentEntity.getHandleParameter();
        AddSignModel addSignModel = JsonUtil.getJsonToBean(handleParameter, AddSignModel.class);
        if (null == addSignModel) {
            return;
        }
        TaskEntity taskEntity = flowModel.getTaskEntity();
        List<OperatorEntity> list = flowUtil.getChildList(operator.getParentId());
        
        int total = list.size();
        long countAudit = list.stream()
                .filter(e -> FlowNature.AUDIT_COMPLETION.equals(e.getHandleStatus()) && null != e.getHandleTime())
                .count();
        long countReject = list.stream()
                .filter(e -> FlowNature.REJECT_COMPLETION.equals(e.getHandleStatus()) && null != e.getHandleTime())
                .count();
        
        FlowMethod flowMethod = new FlowMethod();
        flowMethod.setAddSignModel(addSignModel);
        flowMethod.setOperatorEntity(parentEntity);
        flowMethod.setFlowModel(flowModel);
        if (ObjectUtil.equals(addSignModel.getCounterSign(), FlowNature.IMPROPER_APPROVER)) {
            if (ObjectUtil.equals(flowModel.getHandleStatus(), FlowNature.REJECT_COMPLETION)) {
                Map<String, NodeModel> nodes = flowModel.getNodes();
                NodeModel global = nodes.get(NodeEnum.GLOBAL.getType());
                // 101003前加签给10001、10002、10003，不管是否开启拒绝继续流转，10001通过，10002拒绝，应该回到101003那里
                // 后加签逻辑：流程设置继续流转，依次审批中只要有人拒绝，其他审批人不用审批流程就流转下一个节点；流程未设置继续流转，依次审批中只要有人拒绝，就拒绝回发起节点
                if (Boolean.FALSE.equals(global.getHasContinueAfterReject())) {
                    if (ObjectUtil.equals(addSignModel.getAddSignType(), FlowNature.LATER)) {
                        flowMethod.setTaskEntity(taskEntity);
                        handleEndTask(flowMethod);
                    } else {
                        this.handleAddSign(flowMethod);
                    }
                } else {
                    this.handleAddSign(flowMethod);
                }
                return;
            }
            String userId = operator.getHandleId();
            // 转审的经办，通过记录获取之前的审批人
            if (ObjectUtil.equals(operator.getStatus(), OperatorStateEnum.TRANSFER.getCode())) {
                RecordEntity transferRecord = recordMapper.getTransferRecord(operator.getId());
                String handleId = transferRecord.getHandleId();
                if (StringUtils.isNotBlank(handleId)) {
                    userId = handleId;
                }
            }
            List<String> idList = addSignModel.getAddSignUserIdList();
            int index = idList.indexOf(userId);
            if (index == idList.size() - 1) {
                // 依次审批最后一个人
                this.handleAddSign(flowMethod);
            } else {
                NodeModel global = flowModel.getNodes().get(NodeEnum.GLOBAL.getType());
                String handleId = idList.get(index + 1);
                OperatorEntity entity = flowUtil.createOperator(operator, OperatorStateEnum.ADD_SIGN.getCode(),
                        handleId, global);
                operatorMapper.insert(entity);
                flowMethod.setNodeEntity(flowModel.getNodeEntity());
                flowMethod.setTaskEntity(taskEntity);
                flowMethod.setNodeEntityList(flowModel.getNodeEntityList());
                this.improperApproverMessage(flowMethod, entity);
            }
        } else if (ObjectUtil.equals(addSignModel.getCounterSign(), FlowNature.FIXED_JOINTLY_APPROVER)) {
            // 会签
            Integer ratio = addSignModel.getAuditRatio();
            
            int rejectRatio = 100 - ratio;
            int rejectRes = (int) (countReject * 100 / total);
            if (rejectRes != 0 && rejectRes >= rejectRatio) {
                // 直接拒绝
                flowMethod.setHandleStatus(FlowNature.REJECT_COMPLETION);
                this.handleAddSign(flowMethod);
                flowUtil.endAddSign(parentEntity.getId());
                return;
            }
            
            int res = (int) (countAudit * 100 / total);
            if (res >= ratio) {
                flowMethod.setHandleStatus(FlowNature.AUDIT_COMPLETION);
                this.handleAddSign(flowMethod);
                flowUtil.endAddSign(parentEntity.getId());
            }
        } else {
            int auditFlag = FlowNature.AUDIT_COMPLETION;
            // 或签
            if (countReject >= 1) {
                auditFlag = FlowNature.REJECT_COMPLETION;
            }
            flowMethod.setHandleStatus(auditFlag);
            this.handleAddSign(flowMethod);
            flowUtil.endAddSign(parentEntity.getId());
        }
    }
    
    /**
     * 处理加签审批比例
     *
     * @param flowMethod 参数
     */
    public void handleAddSign(FlowMethod flowMethod) throws WorkFlowException {
        AddSignModel addSignModel = flowMethod.getAddSignModel();
        OperatorEntity parentEntity = flowMethod.getOperatorEntity();
        FlowModel flowModel = flowMethod.getFlowModel();
        if (addSignModel.getAddSignType().equals(FlowNature.LATER)) {
            // 后加签需要默认同意
            flowModel.setHandleStatus(FlowNature.AUDIT_COMPLETION);
            UserEntity userEntity = serviceUtil.getUserInfo(parentEntity.getHandleId());
            UserInfo userInfo = JsonUtil.getJsonToBean(UserProvider.getUser(), UserInfo.class);
            userInfo.setUserId(userEntity.getId());
            userInfo.setUserName(userEntity.getRealName());
            flowModel.setUserInfo(userInfo);
            flowModel.setCopyMsgFlag(false);
            parentEntity.setHandleStatus(null);
            audit(parentEntity, flowModel);
            flowModel.setCopyMsgFlag(true);
        } else {
            UpdateWrapper<OperatorEntity> updateWrapper = new UpdateWrapper<>();
            updateWrapper.lambda()
                    .eq(OperatorEntity::getId, parentEntity.getId())
                    .set(OperatorEntity::getCreatorTime, new Date())
                    .set(OperatorEntity::getCompletion, FlowNature.NORMAL);
            NodeModel global = flowModel.getNodes().get(NodeEnum.GLOBAL.getType());
            boolean flowTodo = serviceUtil.getFlowTodo();
            if (!flowTodo) {
                updateWrapper.lambda().set(OperatorEntity::getStartHandleTime, null);
                boolean flowSign = serviceUtil.getFlowSign();
                if (!flowSign && global != null && Boolean.TRUE.equals(global.getHasSignFor())) {
                    updateWrapper.lambda().set(OperatorEntity::getSignTime, null);
                }
                
            }
            operatorMapper.update(updateWrapper);
            parentEntity = operatorMapper.selectById(parentEntity.getId());
            // 超时经办
            List<OperatorEntity> list = new ArrayList<>();
            list.add(parentEntity);
            for (OperatorEntity operatorEntity : list) {
                FlowJobUtil.deleteByOperatorId(operatorEntity.getId(), redisUtil);
            }
            TaskEntity taskEntity = flowModel.getTaskEntity();
            UserEntity userEntity = serviceUtil.getUserInfo(taskEntity.getCreatorUserId());
            if (null != userEntity) {
                FlowModel model = JsonUtil.getJsonToBean(flowModel, FlowModel.class);
                UserInfo userInfo = model.getUserInfo();
                userInfo.setUserName(userEntity.getRealName());
                userInfo.setUserAccount(userEntity.getAccount());
                userInfo.setUserId(userEntity.getId());
                model.setUserInfo(userInfo);
                addOperatorList(list, model);
            }
        }
    }
    
    /**
     * 设置可减签的人员名称
     *
     * @param pagination 参数
     * @param todoList   代办数据
     */
    public List<CandidateUserVo> getReduceUsers(List<OperatorEntity> todoList, Pagination pagination) {
        List<String> ids = todoList.stream().map(OperatorEntity::getHandleId).collect(Collectors.toList());
        return getUserModel(ids, pagination);
    }
    
    /**
     * 处理退回数据，当前的经办通过计算比例后进入该方法，无需变更状态
     *
     * @param flowModel 参数
     */
    public void handleRejectData(FlowModel flowModel) throws WorkFlowException {
        List<TemplateNodeEntity> nodeEntityList = flowModel.getNodeEntityList();
        OperatorEntity operatorEntity = flowModel.getOperatorEntity();
        
        TaskEntity taskEntity = flowModel.getTaskEntity();
        String currentNodeCode = taskEntity.getCurrentNodeCode();
        // 待提交（即未发起）重新发起，需要获取当前节点
        String instanceId = taskEntity.getInstanceId();
        if (instanceId != null) {
            List<FlowableTaskModel> taskModelList = flowAbleUrl.getCurrentTask(instanceId);
            List<String> currentCodes = taskModelList.stream()
                    .map(FlowableTaskModel::getTaskKey)
                    .collect(Collectors.toList());
            currentNodeCode = String.join(",", currentCodes);
        }
        
        String rejectDataId = taskEntity.getRejectDataId();
        
        RejectDataEntity rejectData = rejectDataMapper.getInfo(taskEntity.getRejectDataId());
        if (!ObjectUtil.equals(rejectData.getNodeCode(), operatorEntity.getNodeCode())) {
            throw new WorkFlowException("当前节点无法操作");
        }
        String taskJson = rejectData.getTaskJson();
        String operatorJson = rejectData.getOperatorJson();
        String eventJson = rejectData.getEventLogJson();
        
        List<OperatorEntity> srcOperatorList = JsonUtil.getJsonToList(operatorJson, OperatorEntity.class);
        // 获取被退回的节点编码，用于表单值传递
        List<String> nodeCodes = srcOperatorList.stream()
                .sorted(Comparator.comparing(OperatorEntity::getCreatorTime))
                .map(OperatorEntity::getNodeCode)
                .distinct()
                .collect(Collectors.toList());
        
        List<EventLogEntity> srcEventList = JsonUtil.getJsonToList(eventJson, EventLogEntity.class);
        
        TaskEntity srcTask = JsonUtil.getJsonToBean(taskJson, TaskEntity.class);
        String srcCurrentNodeCode = srcTask.getCurrentNodeCode();
        // 跳转
        JumpFo fo = new JumpFo();
        fo.setInstanceId(instanceId);
        List<String> sourceList = StringUtils.isNotEmpty(currentNodeCode) ? Arrays.stream(currentNodeCode.split(","))
                                                                            .collect(Collectors.toList())
                : new ArrayList<>();
        List<String> targetList =
                StringUtils.isNotEmpty(srcCurrentNodeCode) ? Arrays.stream(srcCurrentNodeCode.split(","))
                                                             .collect(Collectors.toList()) : new ArrayList<>();
        
        List<String> source = sourceList.stream().filter(e -> !targetList.contains(e)).collect(Collectors.toList());
        List<String> target = targetList.stream().filter(e -> !sourceList.contains(e)).collect(Collectors.toList());
        fo.setSource(source);
        fo.setTarget(target);
        flowAbleUrl.jump(fo);
        
        // 跳转后，获取当前的节点信息，更新经办
        List<FlowableTaskModel> taskModelList = flowAbleUrl.getCurrentTask(instanceId);
        if (CollUtil.isNotEmpty(taskModelList)) {
            for (OperatorEntity operator : srcOperatorList) {
                taskModelList.stream()
                        .filter(e -> ObjectUtil.equals(e.getTaskKey(), operator.getNodeCode()))
                        .findFirst()
                        .ifPresent(model -> operator.setNodeId(model.getTaskId()));
                operator.setCreatorTime(new Date());
            }
        }
        // 还原经办
        operatorMapper.updateById(srcOperatorList);
        
        //还原外部节点
        eventLogMapper.updateById(srcEventList);
        
        // 还原任务
        UpdateWrapper<TaskEntity> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(TaskEntity::getId, srcTask.getId())
                .set(TaskEntity::getInstanceId, instanceId)
                .set(TaskEntity::getCurrentNodeCode, srcTask.getCurrentNodeCode())
                .set(TaskEntity::getCurrentNodeName, srcTask.getCurrentNodeName())
                .set(TaskEntity::getStatus, srcTask.getStatus())
                .set(TaskEntity::getStartTime, srcTask.getStartTime())
                .set(TaskEntity::getRejectDataId, null);
        taskMapper.update(updateWrapper);
        
        // 赋值更新后的任务
        flowModel.setTaskEntity(srcTask);
        
        rejectDataMapper.deleteById(rejectDataId);
        
        // 处理表单值传递
        for (TemplateNodeEntity nodeEntity : nodeEntityList) {
            if (nodeCodes.contains(nodeEntity.getNodeCode())) {
                FlowMethod flowMethod = new FlowMethod();
                flowMethod.setTaskEntity(taskEntity);
                flowMethod.setNodeEntity(nodeEntity);
                flowMethod.setNodeEntityList(nodeEntityList);
                flowMethod.setFlowModel(flowModel);
                flowMethod.setIsAssign(true);
                dataTransfer(flowMethod);
            }
        }
        
        // 消息
        List<Integer> statusList = ImmutableList.of(OperatorStateEnum.FUTILITY.getCode(),
                OperatorStateEnum.WAITING.getCode());
        List<OperatorEntity> operatorList = srcOperatorList.stream()
                .filter(e -> Objects.equals(e.getCompletion(), FlowNature.NORMAL) && e.getHandleStatus() == null
                        && !statusList.contains(e.getStatus()))
                .collect(Collectors.toList());
        
        List<Integer> msgStatusList = ImmutableList.of(OperatorStateEnum.RUNNING.getCode(),
                OperatorStateEnum.TRANSFER.getCode());
        List<OperatorEntity> approveList = operatorList.stream()
                .filter(e -> msgStatusList.contains(e.getStatus()))
                .collect(Collectors.toList());
        Set<String> userId = new HashSet<>();
        for (OperatorEntity entity : approveList) {
            String handleId = entity.getHandleId();
            if (userId.contains(entity.getHandleId())) {
                entity.setHandleId(entity.getHandleId() + "-weituo-" + entity.getId());
            }
            userId.add(handleId);
        }
        
        FlowMsgModel flowMsgModel = new FlowMsgModel();
        flowMsgModel.setFormData(FlowContextHolder.getAllData());
        flowMsgModel.setOperatorList(approveList);
        flowMsgModel.setNodeList(nodeEntityList);
        flowMsgModel.setUserInfo(flowModel.getUserInfo());
        flowMsgModel.setTaskEntity(taskEntity);
        flowMsgModel.setNodeCode(rejectData.getNodeCode());
        msgUtil.message(flowMsgModel);
        
        List<OperatorEntity> assistList = operatorList.stream()
                .filter(e -> Objects.equals(e.getStatus(), OperatorStateEnum.ASSIST.getCode()))
                .collect(Collectors.toList());
        flowMsgModel.setOperatorList(assistList);
        flowMsgModel.setWait(false);
        flowMsgModel.setAssist(true);
        msgUtil.message(flowMsgModel);
    }
    
    /**
     * 获取任务 节点下的经办
     *
     * @param taskId   实例主键
     * @param nodeCode 节点编码
     */
    public List<OperatorEntity> getByNodeCode(String taskId, String nodeCode) {
        QueryWrapper<OperatorEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(OperatorEntity::getTaskId, taskId)
                .eq(OperatorEntity::getNodeCode, nodeCode)
                .ne(OperatorEntity::getStatus, OperatorStateEnum.FUTILITY.getCode());
        List<OperatorEntity> list = operatorMapper.selectList(queryWrapper);
        if (CollUtil.isNotEmpty(list)) {
            return list;
        }
        return new ArrayList<>();
    }
    
    /**
     * 处理指派
     *
     * @param flowModel 参数
     */
    public OperatorEntity handleAssign(FlowModel flowModel) throws WorkFlowException {
        TaskEntity taskEntity = flowModel.getTaskEntity();
        NodeModel global = flowModel.getNodes().get(NodeEnum.GLOBAL.getType());
        String nodeCode = flowModel.getNodeCode();
        String assignUserId = flowModel.getHandleIds();
        NodeModel nodeModel = flowModel.getNodes().get(nodeCode);
        Integer transferState = ObjectUtil.equals(nodeModel.getType(), NodeEnum.PROCESSING.getType())
                ? OperatorStateEnum.TRANSFER_PROCESSING.getCode() : OperatorStateEnum.TRANSFER.getCode();
        
        Integer state = Boolean.FALSE.equals(flowModel.getAutoTransferFlag()) ? OperatorStateEnum.ASSIGNED.getCode()
                : transferState;
        
        List<OperatorEntity> operatorList = this.getByNodeCode(taskEntity.getId(), nodeCode);
        if (CollUtil.isNotEmpty(operatorList)) {
            // 作废记录
            recordMapper.invalid(operatorList);
            // 删除原来的经办
            operatorMapper.deleteByIds(operatorList);
            
            OperatorEntity operator = operatorList.get(0);
            operator.setParentId(FlowNature.PARENT_ID);
            // 生成指派经办
            OperatorEntity entity = flowUtil.createOperator(operator, state, assignUserId, global);
            
            operatorMapper.insert(entity);
            return entity;
        } else {
            OperatorEntity entity = new OperatorEntity();
            entity.setId(RandomUtil.uuId());
            NodeModel node = flowModel.getNodes().get(nodeCode);
            entity.setNodeName(node.getNodeName());
            List<FlowableTaskModel> currentTask = flowAbleUrl.getCurrentTask(taskEntity.getInstanceId());
            FlowableTaskModel model = currentTask.stream()
                    .filter(e -> e.getTaskKey().equals(nodeCode))
                    .findFirst()
                    .orElse(null);
            if (null == model) {
                throw new WorkFlowException(MsgCode.FA001.get());
            }
            entity.setNodeId(model.getTaskId());
            entity.setNodeCode(nodeCode);
            entity.setStatus(state);
            entity.setTaskId(taskEntity.getId());
            entity.setEngineType(taskEntity.getEngineType());
            flowUtil.operatorTime(entity, flowModel.getNodes());
            if (node.getCounterSign().equals(FlowNature.IMPROPER_APPROVER)) {
                entity.setHandleAll(assignUserId);
            }
            entity.setHandleId(assignUserId);
            entity.setParentId(FlowNature.PARENT_ID);
            entity.setCompletion(FlowNature.NORMAL);
            operatorMapper.insert(entity);
            return entity;
        }
    }
    
    /**
     * 处理撤销
     *
     * @param flowModel    参数
     * @param operator     代办
     * @param revokeEntity 撤销对象
     */
    public void handleRevoke(FlowModel flowModel, OperatorEntity operator, RevokeEntity revokeEntity)
            throws WorkFlowException {
        TaskEntity taskEntity = flowModel.getTaskEntity();
        Integer handleStatus = flowModel.getHandleStatus();
        List<TemplateNodeEntity> nodeEntityList = flowModel.getNodeEntityList();
        TemplateNodeEntity nodeEntity = nodeEntityList.stream()
                .filter(e -> Objects.equals(e.getNodeCode(), operator.getNodeCode()))
                .findFirst()
                .orElse(null);
        
        FlowMethod flowMethod = new FlowMethod();
        flowMethod.setNodeEntity(nodeEntity);
        flowMethod.setNodeEntityList(nodeEntityList);
        
        FlowMsgModel flowMsgModel = new FlowMsgModel();
        flowMsgModel.setFormData(FlowContextHolder.getAllData());
        flowMsgModel.setNodeList(nodeEntityList);
        flowMsgModel.setUserInfo(flowModel.getUserInfo());
        flowMsgModel.setTaskEntity(taskEntity);
        flowMsgModel.setNodeCode(operator.getNodeCode());
        flowMsgModel.setWait(false);
        List<OperatorEntity> operatorList = new ArrayList<>();
        OperatorEntity entity = new OperatorEntity();
        entity.setNodeCode(operator.getNodeCode());
        entity.setHandleId(taskEntity.getCreatorUserId());
        operatorList.add(entity);
        flowMsgModel.setOperatorList(operatorList);
        
        TaskEntity task = taskMapper.selectById(revokeEntity.getTaskId());
        boolean endFlag = false;
        if (ObjectUtil.equals(handleStatus, FlowNature.AUDIT_COMPLETION)) {
            flowMsgModel.setApprove(true);
            operator.setHandleStatus(FlowNature.AUDIT_COMPLETION);
            flowMethod.setType(RecordEnum.AUDIT.getCode());
        } else {
            operator.setHandleStatus(FlowNature.REJECT_COMPLETION);
            flowMethod.setType(RecordEnum.REJECT.getCode());
            // 结束
            endFlag = true;
        }
        
        // 经办记录
        flowMethod.setFlowModel(flowModel);
        flowMethod.setOperatorEntity(operator);
        recordMapper.createRecord(flowMethod);
        
        operator.setHandleTime(new Date());
        operator.setCompletion(FlowNature.ACTION);
        operatorMapper.updateById(operator);
        
        flowMethod.setTaskEntity(taskEntity);
        List<CirculateEntity> circulateList = circulateList(flowMethod, revokeEntity);
        flowMethod.setCirculateList(circulateList);
        // 消息
        if (ObjectUtil.equals(handleStatus, FlowNature.AUDIT_COMPLETION)) {
            flowMsgModel.setCopy(true);
            flowMsgModel.setCirculateList(circulateList);
            msgUtil.message(flowMsgModel);
        }
        
        if (endFlag) {
            flowMethod.setIsRevoke(true);
            handleEndTask(flowMethod);
            revokeMapper.deleteRevoke(taskEntity.getId());
            return;
        }
        // 判断撤销经办的比例
        QueryWrapper<OperatorEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(OperatorEntity::getTaskId, operator.getTaskId())
                .eq(OperatorEntity::getNodeCode, operator.getNodeCode())
                .ne(OperatorEntity::getStatus, OperatorStateEnum.FUTILITY.getCode());
        List<OperatorEntity> list = operatorMapper.selectList(queryWrapper);
        
        long count = list.stream()
                .filter(e -> ObjectUtil.equals(e.getHandleStatus(), FlowNature.AUDIT_COMPLETION))
                .count();
        if (count == list.size()) {
            // 节点记录
            NodeRecordModel nodeRecordModel = new NodeRecordModel();
            nodeRecordModel.setTaskId(operator.getTaskId());
            nodeRecordModel.setNodeId(operator.getNodeId());
            nodeRecordModel.setNodeCode(operator.getNodeCode());
            nodeRecordModel.setNodeName(operator.getNodeName());
            nodeRecordModel.setNodeStatus(NodeStateEnum.PASS.getCode());
            nodeRecordMapper.create(nodeRecordModel);
            
            // 节点通过
            CompleteFo fo = new CompleteFo();
            fo.setTaskId(operator.getNodeId());
            flowAbleUrl.complete(fo);
            
            flowMethod.setTaskId(revokeEntity.getTaskId());
            flowMethod.setTaskEntity(taskEntity);
            this.handleRevokeOperator(flowMethod, false);
            
            // 判断结束，更新源任务的状态
            if (isFinished(flowModel) && null != task) {
                endRevoke(task);
            }
        }
    }
    
    /**
     * 处理子流程
     *
     * @param flowModel  参数
     * @param nodeEntity 节点
     */
    public void handleSubFlow(TemplateNodeEntity nodeEntity, FlowModel flowModel) throws WorkFlowException {
        if (!nodeEntity.getNodeType().equals(NodeEnum.SUB_FLOW.getType())) {
            return;
        }
        NodeModel nodeModel = JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class);
        List<TemplateNodeEntity> nodeEntityList = flowModel.getNodeEntityList();
        Map<String, List<String>> errorRuleUserList = flowModel.getErrorRuleUserList();
        
        String templateId = nodeModel.getFlowId();
        TemplateEntity template = templateMapper.selectById(templateId);
        if (null == template) {
            return;
        }
        if (!ObjectUtil.equals(template.getStatus(), TemplateStatueEnum.UP.getCode())) {
            throw new WorkFlowException("子流程已下架，流程不往下流转");
        }
        String flowId = template.getFlowId();
        
        TemplateJsonEntity jsonEntity = templateJsonMapper.selectById(flowId);
        if (null == jsonEntity) {
            return;
        }
        List<TemplateNodeEntity> subNodeEntityList = templateNodeMapper.getList(jsonEntity.getId());
        Map<String, NodeModel> subNodes = new HashMap<>();
        for (TemplateNodeEntity node : subNodeEntityList) {
            subNodes.put(node.getNodeCode(), JsonUtil.getJsonToBean(node.getNodeJson(), NodeModel.class));
        }
        FlowMethod method = new FlowMethod();
        method.setDeploymentId(jsonEntity.getFlowableId());
        TemplateNodeEntity subStart = subNodeEntityList.stream()
                .filter(e -> Objects.equals(NodeEnum.START.getType(), e.getNodeType()))
                .findFirst()
                .orElse(new TemplateNodeEntity());
        method.setNodes(subNodes);
        method.setTaskEntity(flowModel.getTaskEntity());
        method.setNodeCode(subStart.getNodeCode());
        method.setNodeEntityList(subNodeEntityList);
        
        List<NodeModel> nextApprover = getNextApprover(method);
        boolean autoSubmit = Objects.equals(nodeModel.getAutoSubmit(), FlowNature.AUTO_SUBMIT);
        if (autoSubmit) {
            if (flowUtil.checkBranch(subStart)) {
                throw new WorkFlowException(MsgCode.WF121.get());
            }
            if (!flowUtil.checkNextCandidates(nextApprover)) {
                throw new WorkFlowException(MsgCode.WF121.get());
            }
        }
        
        String nodeCode = nodeModel.getNodeId();
        TaskEntity taskEntity = flowModel.getTaskEntity();
        String deploymentId = flowModel.getDeploymentId();
        Map<String, NodeModel> nodes = flowModel.getNodes();
        String flowableTaskId = flowModel.getFlowableTaskId();
        
        FlowMethod flowMethod = new FlowMethod();
        flowMethod.setFlowModel(flowModel);
        flowMethod.setTaskEntity(taskEntity);
        flowMethod.setNodeEntity(nodeEntity);
        flowMethod.setNodeEntityList(nodeEntityList);
        flowMethod.setErrorRule(true);
        flowMethod.setExtraRule(true);
        // 获取上一级节点
        List<String> nodeCodeList = new ArrayList<>();
        flowUtil.prevNodeList(deploymentId, nodeCode, nodeEntityList, nodeCodeList);
        nodeCodeList = nodeCodeList.stream().distinct().collect(Collectors.toList());
        String parentCode;
        if (nodeCodeList.size() == 1) {
            parentCode = nodeCodeList.get(0);
        } else if (nodeCodeList.size() > 1) {
            // 如果子流程是合流节点 就存最后一个审批的分流节点
            QueryWrapper<OperatorEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda()
                    .eq(OperatorEntity::getTaskId, taskEntity.getId())
                    .in(OperatorEntity::getNodeCode, nodeCodeList)
                    .isNotNull(OperatorEntity::getHandleStatus)
                    .orderByDesc(OperatorEntity::getHandleTime);
            List<OperatorEntity> list = operatorMapper.selectList(queryWrapper);
            if (CollUtil.isNotEmpty(list)) {
                parentCode = list.get(0).getNodeCode();
            } else {
                parentCode = null;
            }
        } else {
            TemplateNodeEntity startNode = nodeEntityList.stream()
                    .filter(e -> Objects.equals(e.getNodeType(), NodeEnum.START.getType()))
                    .findFirst()
                    .orElse(new TemplateNodeEntity());
            parentCode = startNode.getNodeCode();
        }
        TemplateNodeEntity parentNode = nodeEntityList.stream()
                .filter(e -> Objects.equals(e.getNodeCode(), parentCode))
                .findFirst()
                .orElse(new TemplateNodeEntity());
        String formId = parentNode.getFormId();
        Map<String, Boolean> resMap = new HashMap<>();
        Map<String, Map<String, Object>> allData = FlowContextHolder.getAllData();
        Map<String, Object> formData = allData.get(taskEntity.getId() + KingcmaioaConst.SIDE_MARK + formId);
        if (nodeModel.getIsAsync().equals(FlowNature.CHILD_ASYNC)) {
            flowMethod.setDeploymentId(deploymentId);
            flowMethod.setNodeCode(nodeCode);
            flowMethod.setFormData(formData);
            flowMethod.setNodes(nodes);
            flowMethod.setTaskEntity(taskEntity);
            resMap = conditionUtil.handleCondition(flowMethod);
        }
        // 表单数据传递
        formData = flowUtil.createOrUpdate(flowMethod);
        flowMethod.setSubFormData(formData);
        
        List<String> userIds = flowUtil.userListAll(flowMethod);
        List<UserEntity> userList = serviceUtil.getUserName(userIds, true);
        if (userList.isEmpty()) {
            userIds.add(serviceUtil.getAdmin());
        }
        
        Integer createRule = nodeModel.getCreateRule();
        boolean inTurn = ObjectUtil.equals(createRule, 1);
        int flag = 0;
        List<FlowModel> subTaskData = new ArrayList<>();
        
        UserInfo userInfo = flowModel.getUserInfo();
        
        Map<String, FlowModel> taskMap = new HashMap<>();
        for (UserEntity user : userList) {
            flag++;
            FlowModel model = new FlowModel();
            model.setSubCode(nodeCode);
            model.setParentId(taskEntity.getId());
            model.setDeploymentId(jsonEntity.getFlowableId());
            
            Map<String, Object> map = new HashMap<>();
            if (CollUtil.isNotEmpty(formData)) {
                map = new HashMap<>(formData);
            }
            map.put(FlowFormConstant.FLOWID, flowId);
            model.setFormData(map);
            model.setFlowId(flowId);
            model.setErrorRuleUserList(errorRuleUserList);
            
            // 自动提交 0.否
            if (autoSubmit) {
                model.setStatus(TaskStatusEnum.RUNNING.getCode());
            } else {
                model.setSubFlow(true);
            }
            
            SubParameterModel subParameter = new SubParameterModel();
            subParameter.setParentCode(parentCode);
            subParameter.setNodeId(flowableTaskId);
            model.setSubParameter(subParameter);
            
            UserInfo info = JsonUtil.getJsonToBean(userInfo, UserInfo.class);
            info.setUserName(user.getRealName());
            info.setUserAccount(user.getAccount());
            info.setUserId(user.getId());
            model.setUserInfo(info);
            
            model.setIsAsync(nodeModel.getIsAsync());
            
            TaskEntity subTask = new TaskEntity();
            subTask.setCreatorUserId(user.getId());
            model.setTaskEntity(subTask);
            
            // 依次创建，只创建第一个人的，存储后续的人员参数
            if (inTurn && flag > 1) {
                subTaskData.add(model);
                continue;
            }
            
            if (Objects.equals(nodeModel.getAutoSubmit(), FlowNature.AUTO_SUBMIT)) {
                model.setNodeEntityList(subNodeEntityList);
                if (flowUtil.checkNextError(model, nextApprover, false, false) != 0) {
                    throw new WorkFlowException(MsgCode.WF121.get());
                }
            }
            
            UserProvider.setLocalLoginUser(info);
            // 生成任务，根据是否自动发起进行提交
            saveOrSubmit(model);
            // 组装消息发送的人
            OperatorEntity operator = new OperatorEntity();
            operator.setHandleId(user.getId());
            operator.setNodeCode(nodeEntity.getNodeCode());
            // 子流程任务
            TaskEntity task = model.getTaskEntity();
            operator.setTaskId(task.getId());
            
            List<OperatorEntity> operatorList = new ArrayList<>();
            operatorList.add(operator);
            
            // 消息
            if (Objects.equals(nodeModel.getAutoSubmit(), FlowNature.NOT_AUTO_SUBMIT)) {
                FlowMsgModel flowMsgModel = new FlowMsgModel();
                flowMsgModel.setOperatorList(operatorList);
                flowMsgModel.setNodeList(nodeEntityList);
                flowMsgModel.setUserInfo(flowModel.getUserInfo());
                flowMsgModel.setTaskEntity(task);
                flowMsgModel.setNodeCode(nodeCode);
                flowMsgModel.setWait(false);
                flowMsgModel.setLaunch(true);
                flowMsgModel.setFormData(FlowContextHolder.getAllData());
                msgUtil.message(flowMsgModel);
            }
            
            taskMap.put(task.getId(), model);
        }
        
        // 保存依次创建的子流程数据
        subtaskDataMapper.save(subTaskData);
        for (Map.Entry<String, FlowModel> stringFlowModelEntry : taskMap.entrySet()) {
            String taskId = stringFlowModelEntry.getKey();
            FlowModel model = taskMap.get(taskId);
            if (model == null) {
                continue;
            }
            this.autoAudit(model);
        }
        
        UserProvider.setLocalLoginUser(userInfo);
        
        // 异步，直接通过节点，后续继续递归下一级节点生成经办
        if (nodeModel.getIsAsync().equals(FlowNature.CHILD_ASYNC)) {
            flowMethod.setFlowableTaskId(flowableTaskId);
            flowMethod.setResMap(resMap);
            completeNode(flowMethod);
        }
        
        //子流程自动审批，更新主流程的当前节点
        String instanceId = taskEntity.getInstanceId();
        List<FlowableTaskModel> taskModelList = flowAbleUrl.getCurrentTask(instanceId);
        if (CollUtil.isEmpty(taskModelList)) {
            return;
        }
        updateCurrentNode(taskModelList, nodes, taskEntity);
    }
    
    /**
     * 处理外部节点
     *
     * @param nodeEntity     实体
     * @param nodeId         审批id
     * @param resultNodeCode 上节点编码
     * @param flowModel      参数
     */
    public void handleOutside(TemplateNodeEntity nodeEntity, String nodeId, String resultNodeCode,
            FlowModel flowModel) {
        TaskEntity taskEntity = flowModel.getTaskEntity();
        Map<String, Object> formData = flowModel.getFormData();
        OperatorEntity operatorEntity = flowModel.getOperatorEntity();
        List<TemplateNodeEntity> nodeEntityList = flowModel.getNodeEntityList();
        NodeModel nodeModel = JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class);
        //外部节点
        FlowMethod flowMethod = new FlowMethod();
        flowMethod.setTaskEntity(taskEntity);
        flowMethod.setNodeEntity(nodeEntity);
        flowMethod.setNodeEntityList(nodeEntityList);
        flowMethod.setFlowModel(flowModel);
        EventLogEntity eventLog = new EventLogEntity();
        eventLog.setId(RandomUtil.uuId());
        eventLog.setTaskId(taskEntity.getId());
        eventLog.setNodeId(nodeId);
        eventLog.setNodeName(nodeModel.getNodeName());
        eventLog.setNodeCode(nodeModel.getNodeId());
        eventLog.setType(nodeModel.getType());
        eventLog.setUpNode(resultNodeCode);
        eventLog.setInterfaceId(nodeModel.getFormId());
        eventLog.setData(JsonUtil.getObjectToString(formData));
        eventLog.setStatus(FlowNature.LOSE);
        if (StringUtils.isNotEmpty(operatorEntity.getHandleId())) {
            eventLog.setCreatorUserId(operatorEntity.getHandleId());
        }
        //保存外部节点事件数据
        eventLogMapper.create(eventLog);
        Map<String, List<TemplateJsonModel>> outsideOptions = nodeModel.getOutsideOptions();
        List<TemplateJsonModel> templateJsonModelList =
                outsideOptions.get(resultNodeCode) != null ? outsideOptions.get(resultNodeCode) : new ArrayList<>();
        FlowModel model = JsonUtil.getJsonToBean(flowModel, FlowModel.class);
        model.setNodeCode(nodeModel.getNodeId());
        nodeEntityList.stream()
                .filter(e -> Objects.equals(e.getNodeCode(), resultNodeCode))
                .findFirst()
                .ifPresent(
                        resultNode -> model.setFormData(flowUtil.infoData(resultNode.getFormId(), taskEntity.getId())));
        Map<String, String> parameterData = optionsData(model, templateJsonModelList, FlowContextHolder.getAllData(),
                resultNodeCode, eventLog.getId());
        EventModel event = JsonUtil.getJsonToBean(eventLog, EventModel.class);
        event.setParameterData(parameterData);
        FlowEventHolder.addOutsideEvent(event, FlowContextHolder.getAllData());
    }
    
    /**
     * 处理决策流
     *
     * @param nodeEntity     实体
     * @param nodeId         审批id
     * @param resultNodeCode 上节点编码
     * @param flowModel      参数
     */
    public void handleDecision(TemplateNodeEntity nodeEntity, String nodeId, String resultNodeCode, FlowModel flowModel,
            List<FlowErrorModel> errorList, List<OperatorEntity> list) throws WorkFlowException {
        TaskEntity taskEntity = flowModel.getTaskEntity();
        NodeModel nodeModel = JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class);
        Map<String, List<TemplateJsonModel>> decisionOptions = nodeModel.getDecisionOptions();
        List<TemplateJsonModel> templateJsonModelList =
                decisionOptions.get(resultNodeCode) != null ? decisionOptions.get(resultNodeCode) : new ArrayList<>();
        Map<String, Object> decisionData = new LinkedHashMap<>();
        FlowModel model = JsonUtil.getJsonToBean(flowModel, FlowModel.class);
        model.setNodeCode(nodeModel.getNodeId());
        Map<String, String> parameterData = optionsData(model, templateJsonModelList, FlowContextHolder.getAllData(),
                resultNodeCode, RandomUtil.uuId());
        
        //入参
        for (TemplateJsonModel jsonModel : templateJsonModelList) {
            String field = jsonModel.getField();
            String value = parameterData.get(field);
            decisionData.put(field + "|" + FieldEnum.FIELD.getCode(), value);
        }
        
        //决策流
        ExecuteModel executeModel = new ExecuteModel();
        executeModel.setFlowModel(model);
        executeModel.setNodeCode(nodeModel.getNodeId());
        executeModel.setNodeId(nodeId);
        boolean isDecision = Objects.equals(NodeEnum.DECISION.getType(), nodeModel.getType());
        if (!isDecision) {
            executeModel.setFlowId(taskEntity.getFlowId());
            executeModel.setInstanceId(taskEntity.getInstanceId());
            executeModel.setGroupId(nodeModel.getGroupId());
            executeModel.setTaskId(taskEntity.getId());
            
            //全局变量
            String globalParameter = taskEntity.getGlobalParameter();
            Map<String, Object> globalParameterData =
                    StringUtils.isNotEmpty(globalParameter) ? JsonUtil.stringToMap(globalParameter) : new HashMap<>();
            for (Map.Entry<String, Object> objcet : globalParameterData.entrySet()) {
                decisionData.put(objcet.getKey() + "|" + FieldEnum.GLOBAL.getCode(), objcet.getValue());
            }
        } else {
            String templateId = nodeModel.getFlowId();
            TemplateEntity template = templateMapper.selectById(templateId);
            if (null == template) {
                return;
            }
            if (!ObjectUtil.equals(template.getStatus(), TemplateStatueEnum.UP.getCode())) {
                throw new WorkFlowException("决策流已下架，流程不往下流转");
            }
            executeModel.setTaskEntity(taskEntity);
            
            executeModel.setFlowId(template.getFlowId());
        }
        executeModel.setDecisionData(decisionData);
        this.execute(executeModel);
        Map<String, Object> resultData = executeModel.getResultData();
        // 更改节点记录
        TriggerTaskEntity triggerTask = executeModel.getTriggerTask();
        // 创建节点记录
        NodeRecordModel nodeRecordModel = new NodeRecordModel();
        nodeRecordModel.setTaskId(taskEntity.getId());
        nodeRecordModel.setNodeCode(nodeModel.getNodeId());
        nodeRecordModel.setNodeName(!isDecision ? nodeModel.getDecisionName() : nodeModel.getNodeName());
        nodeRecordModel.setNodeId(triggerTask.getNodeId());
        nodeRecordModel.setNodeStatus(NodeStateEnum.PASS.getCode());
        nodeRecordMapper.create(nodeRecordModel);
        //更新决策流
        UpdateWrapper<TriggerTaskEntity> trigger = new UpdateWrapper<>();
        trigger.lambda().eq(TriggerTaskEntity::getId, triggerTask.getId());
        trigger.lambda().set(TriggerTaskEntity::getTaskId, taskEntity.getId());
        triggerTaskMapper.update(trigger);
        if (isDecision) {
            Map<String, NodeModel> nodes = model.getNodes();
            FlowMethod flowMethod = new FlowMethod();
            flowMethod.setFlowModel(model);
            flowMethod.setTaskEntity(taskEntity);
            flowMethod.setNodeEntity(nodeEntity);
            flowMethod.setNodeEntityList(model.getNodeEntityList());
            flowMethod.setDeploymentId(model.getDeploymentId());
            flowMethod.setNodeCode(nodeModel.getNodeId());
            flowMethod.setFormData(resultData);
            flowMethod.setNodes(nodes);
            
            Map<String, Boolean> resMap = conditionUtil.handleCondition(flowMethod);
            taskLineMapper.create(taskEntity.getId(), resMap);
            
            // 完成
            CompleteFo fo = new CompleteFo();
            fo.setTaskId(nodeId);
            fo.setVariables(new HashMap<>(resMap));
            flowAbleUrl.complete(fo);
        }
        this.handleOperator(flowModel, errorList, list);
    }
    
    /**
     * 完成节点
     *
     * @param flowMethod 参数
     */
    public void completeNode(FlowMethod flowMethod) throws WorkFlowException {
        FlowModel flowModel = flowMethod.getFlowModel();
        String flowableTaskId = flowMethod.getFlowableTaskId();
        Map<String, Boolean> resMap = flowMethod.getResMap();
        TaskEntity taskEntity = flowMethod.getTaskEntity();
        taskLineMapper.create(taskEntity.getId(), resMap);
        CompleteFo completeFo = new CompleteFo();
        completeFo.setTaskId(flowableTaskId);
        completeFo.setVariables(new HashMap<>(resMap));
        flowAbleUrl.complete(completeFo);
        
        this.addTask(ImmutableList.of(taskEntity.getId()));
        if (isFinished(flowModel)) {
            return;
        }
        
        // 生成经办
        List<OperatorEntity> operatorEntities = handleOperator(flowModel);
        
        List<TemplateNodeEntity> nodeEntityList = flowMethod.getNodeEntityList();
        FlowMsgModel flowMsgModel = new FlowMsgModel();
        flowMsgModel.setNodeList(nodeEntityList);
        flowMsgModel.setTaskEntity(taskEntity);
        flowMsgModel.setUserInfo(flowModel.getUserInfo());
        flowMsgModel.setOperatorList(operatorEntities);
        flowMsgModel.setFormData(FlowContextHolder.getAllData());
        msgUtil.message(flowMsgModel);
        
        if (taskEntity.getRejectDataId() == null) {
            this.autoAudit(flowModel);
        }
    }
    
    /**
     * 异常补偿
     *
     * @param taskEntity 实例
     */
    public void compensate(TaskEntity taskEntity) throws WorkFlowException {
        String instanceId = taskEntity.getInstanceId();
        CompensateFo fo = new CompensateFo();
        fo.setInstanceId(instanceId);
        List<String> sourceList = Arrays.stream(taskEntity.getCurrentNodeCode().split(","))
                .collect(Collectors.toList());
        fo.setSource(sourceList);
        List<FlowableTaskModel> models = flowAbleUrl.compensate(fo);
        
        if (CollUtil.isNotEmpty(models)) {
            FlowableTaskModel flowableTaskModel = models.get(0);
            // 实例ID不一样，更新
            String newInstanceId = flowableTaskModel.getInstanceId();
            if (StringUtils.isNotBlank(newInstanceId) && !instanceId.equals(newInstanceId)) {
                taskEntity.setInstanceId(newInstanceId);
                taskMapper.updateById(taskEntity);
            }
            List<NodeRecordEntity> nodeRecords = nodeRecordMapper.getNodeRecord(taskEntity.getId());
            List<String> nodeIds = nodeRecords.stream()
                    .map(NodeRecordEntity::getNodeId)
                    .filter(StringUtils::isNotBlank)
                    .collect(Collectors.toList());
            // 更新经办关联的flowable的任务id
            List<OperatorEntity> operatorList = operatorMapper.getList(taskEntity.getId());
            List<OperatorEntity> updateList = new ArrayList<>();
            // 更新记录关联的flowable的任务id
            List<RecordEntity> recordList = recordMapper.getList(taskEntity.getId());
            List<RecordEntity> updateRecordList = new ArrayList<>();
            //外部节点
            List<EventLogEntity> eventLogList = eventLogMapper.getList(taskEntity.getId());
            List<EventLogEntity> updateEventLogList = new ArrayList<>();
            
            if (CollUtil.isNotEmpty(nodeIds)) {
                // 在节点记录中的存在的nodeId，不需要更新
                operatorList = operatorList.stream()
                        .filter(e -> !nodeIds.contains(e.getNodeId()))
                        .collect(Collectors.toList());
                recordList = recordList.stream()
                        .filter(e -> !nodeIds.contains(e.getNodeId()))
                        .collect(Collectors.toList());
            }
            
            for (FlowableTaskModel model : models) {
                List<OperatorEntity> operator = operatorList.stream()
                        .filter(e -> e.getNodeCode().equals(model.getTaskKey()))
                        .collect(Collectors.toList());
                operator.forEach(e -> e.setNodeId(model.getTaskId()));
                updateList.addAll(operator);
                // 记录修改
                List<RecordEntity> records = recordList.stream()
                        .filter(e -> e.getNodeCode().equals(model.getTaskKey()))
                        .collect(Collectors.toList());
                records.forEach(e -> e.setNodeId(model.getTaskId()));
                updateRecordList.addAll(records);
                //外部节点
                List<EventLogEntity> eventLog = eventLogList.stream()
                        .filter(e -> e.getNodeCode().equals(model.getTaskKey()))
                        .collect(Collectors.toList());
                eventLog.forEach(e -> e.setNodeId(model.getTaskId()));
                updateEventLogList.addAll(eventLog);
            }
            operatorMapper.updateById(updateList);
            recordMapper.updateRecords(updateRecordList);
            eventLogMapper.updateById(updateEventLogList);
        }
        if (!ObjectUtil.equals(taskEntity.getParentId(), FlowNature.PARENT_ID)) {
            TaskEntity parent = taskMapper.selectById(taskEntity.getParentId());
            if (null == parent) {
                return;
            }
            this.compensate(parent);
            List<FlowableTaskModel> currentModel = flowAbleUrl.getCurrentTask(parent.getInstanceId());
            FlowableTaskModel model = currentModel.stream()
                    .filter(e -> ObjectUtil.equals(taskEntity.getSubCode(), e.getTaskKey()))
                    .findFirst()
                    .orElse(null);
            if (null != model) {
                SubParameterModel subParameter = JsonUtil.getJsonToBean(taskEntity.getSubParameter(),
                        SubParameterModel.class);
                subParameter.setNodeId(model.getTaskId());
                taskEntity.setSubParameter(JsonUtil.getObjectToString(subParameter));
                taskMapper.updateById(taskEntity);
            }
        }
    }
    
    /**
     * 校验经办的任务是否暂停
     *
     * @param ids     经办主键集合
     * @param resList 结果经办主键集合
     * @param flag    true则判断退签
     */
    public void checkBatch(List<String> ids, List<String> resList, boolean flag) throws WorkFlowException {
        QueryWrapper<OperatorEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(OperatorEntity::getId, ids);
        List<OperatorEntity> list = operatorMapper.selectList(queryWrapper);
        List<String> taskIds = list.stream().map(OperatorEntity::getTaskId).collect(Collectors.toList());
        List<TaskEntity> taskEntityList = taskIds.isEmpty() ? new ArrayList<>() : taskMapper.selectByIds(taskIds);
        
        for (OperatorEntity operator : list) {
            taskEntityList.stream()
                    .filter(e -> !Objects.equals(e.getStatus(), TaskStatusEnum.PAUSED.getCode()) && e.getId()
                            .equals(operator.getTaskId()))
                    .findFirst()
                    .ifPresent(taskEntity -> resList.add(operator.getId()));
        }
        if (CollUtil.isEmpty(resList)) {
            throw new WorkFlowException(MsgCode.WF112.get());
        }
        
        if (flag) {
            resList.clear();
            List<String> flowIds = taskEntityList.stream().map(TaskEntity::getFlowId).collect(Collectors.toList());
            List<TemplateNodeEntity> globalList = templateNodeMapper.getList(flowIds, NodeEnum.GLOBAL.getType());
            for (OperatorEntity operator : list) {
                TaskEntity taskEntity = taskEntityList.stream()
                        .filter(e -> e.getId().equals(operator.getTaskId()))
                        .findFirst()
                        .orElse(null);
                if (null != taskEntity) {
                    TemplateNodeEntity globalEntity = globalList.stream()
                            .filter(e -> e.getFlowId().equals(taskEntity.getFlowId()))
                            .findFirst()
                            .orElse(null);
                    if (null != globalEntity) {
                        NodeModel global = JsonUtil.getJsonToBean(globalEntity.getNodeJson(), NodeModel.class);
                        // 开启签收，允许退签
                        if (Boolean.TRUE.equals(global.getHasSignFor())) {
                            resList.add(operator.getId());
                        }
                    }
                }
            }
            if (CollUtil.isEmpty(resList)) {
                throw new WorkFlowException(MsgCode.WF080.get());
            }
        }
    }
    
    /**
     * 校验经办的任务是否批量操作数据
     *
     * @param ids       经办主键集合
     * @param resList   结果经办主键集合
     * @param batchType 类型
     */
    public void checkBatchRevoke(List<String> ids, List<String> resList, Integer batchType) throws WorkFlowException {
        QueryWrapper<OperatorEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(OperatorEntity::getId, ids);
        List<OperatorEntity> list = operatorMapper.selectList(queryWrapper);
        List<Integer> status = ImmutableList.of(BatchEnum.TRANSFER.getCode(), BatchEnum.BACK.getCode());
        for (OperatorEntity operator : list) {
            if (status.contains(batchType) && ObjectUtil.equals(operator.getStatus(),
                    OperatorStateEnum.REVOKE.getCode())) {
                continue;
            }
            resList.add(operator.getId());
        }
        if (CollUtil.isEmpty(resList)) {
            if (ObjectUtil.equals(batchType, BatchEnum.TRANSFER.getCode())) {
                throw new WorkFlowException(MsgCode.WF126.get());
            } else if (ObjectUtil.equals(batchType, BatchEnum.BACK.getCode())) {
                throw new WorkFlowException(MsgCode.WF127.get());
            }
        }
    }
    
    /**
     * 判断终止
     *
     * @param ids     经办主键集合
     * @param resList 结果经办主键集合
     */
    public void checkCancel(List<String> ids, List<String> resList) throws WorkFlowException {
        QueryWrapper<OperatorEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(OperatorEntity::getId, ids);
        List<OperatorEntity> list = operatorMapper.selectList(queryWrapper);
        List<String> taskIds = list.stream().map(OperatorEntity::getTaskId).collect(Collectors.toList());
        List<TaskEntity> taskEntityList = taskIds.isEmpty() ? new ArrayList<>() : taskMapper.selectByIds(taskIds);
        
        for (OperatorEntity operator : list) {
            taskEntityList.stream()
                    .filter(e -> !Objects.equals(e.getStatus(), TaskStatusEnum.CANCEL.getCode()) && e.getId()
                            .equals(operator.getTaskId()))
                    .findFirst()
                    .ifPresent(taskEntity -> resList.add(operator.getId()));
        }
        if (CollUtil.isEmpty(resList)) {
            throw new WorkFlowException(MsgCode.WF123.get());
        }
    }
    
    /**
     * 更新经办的接收时间
     *
     * @param flowModel 参数
     */
    public void updateCreateTime(FlowModel flowModel) {
        TaskEntity taskEntity = flowModel.getTaskEntity();
        String taskId = taskEntity.getId();
        QueryWrapper<OperatorEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OperatorEntity::getTaskId, taskId).isNull(OperatorEntity::getHandleStatus);
        List<OperatorEntity> list = operatorMapper.selectList(queryWrapper);
        if (CollUtil.isNotEmpty(list)) {
            list.forEach(e -> e.setCreatorTime(new Date()));
            operatorMapper.updateById(list);
            addOperatorList(list, flowModel);
        }
    }
    
    /**
     * 添加事件到线程变量
     *
     * @param flowModel 参数
     */
    public void addEvent(FlowModel flowModel) {
        Integer status = flowModel.getEventStatus();
        FlowModel model = new FlowModel();
        model.setTaskEntity(flowModel.getTaskEntity());
        model.setNodeEntity(flowModel.getNodeEntity());
        model.setNodes(flowModel.getNodes());
        model.setFormData(flowModel.getFormData());
        if (ObjectUtil.equals(EventEnum.END.getStatus(), status)) {
            List<TemplateNodeEntity> nodeEntityList = flowModel.getNodeEntityList();
            nodeEntityList.stream()
                    .filter(e -> ObjectUtil.equals(e.getNodeType(), NodeEnum.START.getType()))
                    .findFirst()
                    .ifPresent(model::setNodeEntity);
        }
        FlowEventHolder.addEvent(status, model, FlowContextHolder.getAllData());
    }
    
    /**
     * 处理线程变量中的超时
     */
    public void handleOperator() {
        List<FlowOperatorModel> operatorListAll = FlowOperatorHolder.getOperatorList();
        for (FlowOperatorModel model : operatorListAll) {
            List<OperatorEntity> list = model.getList() != null ? model.getList() : new ArrayList<>();
            Map<String, Map<String, Object>> allData = model.getAllData();
            Map<String, List<OperatorEntity>> taskMap = list.stream()
                    .collect(Collectors.groupingBy(OperatorEntity::getTaskId));
            for (Map.Entry<String, List<OperatorEntity>> object : taskMap.entrySet()) {
                String taskId = object.getKey();
                
                List<OperatorEntity> operatorList =
                        taskMap.get(taskId) != null ? taskMap.get(taskId) : new ArrayList<>();
                Map<String, List<OperatorEntity>> operatorMap = operatorList.stream()
                        .collect(Collectors.groupingBy(OperatorEntity::getNodeCode));
                for (Map.Entry<String, List<OperatorEntity>> entry : operatorMap.entrySet()) {
                    String nodeCode = entry.getKey();
                    
                    List<OperatorEntity> operator =
                            operatorMap.get(nodeCode) != null ? operatorMap.get(nodeCode) : new ArrayList<>();
                    if (operator.isEmpty()) {
                        continue;
                    }
                    FlowModel flowModel = JsonUtil.getJsonToBean(model.getFlowModel(), FlowModel.class);
                    Map<String, NodeModel> nodes = flowModel.getNodes();
                    NodeModel global = nodes.get(NodeEnum.GLOBAL.getType());
                    NodeModel nodeModel = nodes.get(nodeCode);
                    String modelFormId = nodeModel.getFormId();
                    modelFormId = StringUtils.isNotBlank(modelFormId) ? modelFormId : global.getFormId();
                    Map<String, Object> formData = allData.get(taskId + KingcmaioaConst.SIDE_MARK + modelFormId);
                    if (formData != null) {
                        flowModel.setFormData(formData);
                    }
                    TimeUtil.timeModel(operator, flowModel, redisUtil);
                }
            }
        }
        FlowOperatorHolder.clear();
    }
    
    /**
     * 创建下一节点代办数据
     *
     * @param flowModel 参数
     */
    public List<OperatorEntity> handleOperator(FlowModel flowModel) throws WorkFlowException {
        List<FlowErrorModel> errorList = new ArrayList<>();
        // 最终要返回一个所有节点下的审批人的集合
        List<OperatorEntity> list = new ArrayList<>();
        handleOperator(flowModel, errorList, list);
        if (!errorList.isEmpty()) {
            AuditModel model = new AuditModel();
            model.setErrorCodeList(new HashSet<>(errorList));
            throw new WorkFlowException(ActionResultCode.SUCCESS.getCode(), JsonUtil.getObjectToString(model));
        }
        addOperatorList(list, flowModel);
        return list;
    }
    
    /**
     * 创建下一节点代办数据
     *
     * @param flowModel 参数
     */
    public void handleOperator(FlowModel flowModel, List<FlowErrorModel> errorList, List<OperatorEntity> list)
            throws WorkFlowException {
        TaskEntity taskEntity = flowModel.getTaskEntity();
        List<TemplateNodeEntity> nodeEntityList = flowModel.getNodeEntityList();
        Map<String, NodeModel> nodes = flowModel.getNodes();
        Map<String, Object> formData = flowModel.getFormData();
        String instanceId = taskEntity.getInstanceId();
        String deploymentId = flowModel.getDeploymentId();
        NodeModel global = nodes.get(NodeEnum.GLOBAL.getType());
        OperatorEntity operatorEntity = flowModel.getOperatorEntity();
        
        // 原来的当前节点
        List<String> srcCurrentList = StringUtils.isNotEmpty(taskEntity.getCurrentNodeCode()) ? Arrays.stream(
                taskEntity.getCurrentNodeCode().split(",")).collect(Collectors.toList()) : new ArrayList<>();
        
        // 获取引擎当前任务
        List<FlowableTaskModel> taskModelList = flowAbleUrl.getCurrentTask(instanceId);
        if (CollUtil.isEmpty(taskModelList)) {
            return;
        }
        updateCurrentNode(taskModelList, nodes, taskEntity);
        List<String> types = ImmutableList.of(NodeEnum.SUB_FLOW.getType(), NodeEnum.APPROVER.getType(),
                NodeEnum.PROCESSING.getType(), NodeEnum.OUTSIDE.getType(), NodeEnum.DECISION_START.getType(),
                NodeEnum.DECISION.getType());
        // 生成经办
        for (FlowableTaskModel model : taskModelList) {
            // 当前节点已存在，跳过
            boolean isCurrent = CollUtil.isNotEmpty(srcCurrentList) && srcCurrentList.contains(model.getTaskKey());
            // 获取对应的节点信息
            TemplateNodeEntity nodeEntity = nodeEntityList.stream()
                    .filter(e -> e.getNodeCode().equals(model.getTaskKey()))
                    .findFirst()
                    .orElse(null);
            NodeModel nodeModel = nodeEntity != null ? JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class)
                    : new NodeModel();
            // 不是审批、子流程、外部、办理节点
            boolean isTypes = !types.contains(nodeModel.getType());
            // 当前节点已存在，跳过
            boolean isNext = !(isCurrent || null == nodeEntity || isTypes);
            
            if (isNext) {
                FlowMethod flowMethod = new FlowMethod();
                flowMethod.setTaskEntity(taskEntity);
                flowMethod.setNodeEntity(nodeEntity);
                flowMethod.setNodeEntityList(nodeEntityList);
                flowMethod.setFlowModel(flowModel);
                // 流程参数
                flowUtil.updateGlobalParam(taskEntity, nodeModel, global, flowModel.getFormData());
                flowModel.setFlowableTaskId(model.getTaskId());
                List<String> typeList = ImmutableList.of(NodeEnum.SUB_FLOW.getType(), NodeEnum.OUTSIDE.getType());
                List<String> decisionList = ImmutableList.of(NodeEnum.DECISION_START.getType(),
                        NodeEnum.DECISION.getType());
                List<String> nodeTypeList = new ArrayList<>();
                nodeTypeList.addAll(typeList);
                nodeTypeList.addAll(decisionList);
                // 处理子流程、外部、决策流
                if (nodeTypeList.contains(nodeModel.getType())) {
                    boolean mark = true;
                    if (StringUtils.isEmpty(taskEntity.getRejectDataId()) && CollUtil.isEmpty(
                            flowModel.getErrorRuleUserList()) && typeList.contains(nodeModel.getType())) {
                        FlowMethod method = new FlowMethod();
                        method.setDeploymentId(flowModel.getDeploymentId());
                        method.setNodeCode(nodeModel.getNodeId());
                        method.setNodes(flowModel.getNodes());
                        method.setFormData(flowModel.getFormData());
                        method.setTaskEntity(flowModel.getTaskEntity());
                        method.setOperatorEntity(flowModel.getOperatorEntity());
                        List<NodeModel> nextApprover = getNextApprover(method);
                        int nextError = flowUtil.checkNextError(flowModel, nextApprover, true, true, true);
                        if (nextError == 3) {
                            errorList.addAll(flowModel.getErrorList());
                            flowModel.setErrorList(new ArrayList<>());
                            mark = false;
                        } else if (nextError == 2) {
                            throw new WorkFlowException(MsgCode.WF061.get());
                        }
                    }
                    if (mark) {
                        String resultNodeCode = flowUtil.resultNodeCode(flowMethod);
                        flowModel.setOperatorEntity(operatorEntity);
                        switch (NodeEnum.getNode(nodeModel.getType())) {
                            case OUTSIDE:
                                handleOutside(nodeEntity, model.getTaskId(), resultNodeCode, flowModel);
                                break;
                            case SUB_FLOW:
                                handleSubFlow(nodeEntity, flowModel);
                                break;
                            default:
                                handleDecision(nodeEntity, model.getTaskId(), resultNodeCode, flowModel, errorList,
                                        list);
                                break;
                        }
                    }
                } else {
                    dataTransfer(flowMethod);
                    flowMethod.setNodeModel(nodeModel);
                    flowMethod.setFormData(formData);
                    flowMethod.setDeploymentId(deploymentId);
                    flowMethod.setNodeCode(nodeEntity.getNodeCode());
                    flowMethod.setNodes(nodes);
                    // 节点自动审批
                    boolean next = true;
                    if (taskEntity.getRejectDataId() == null) {
                        flowMethod.setFormData(flowUtil.createOrUpdate(flowMethod));
                        int flag = checkAuto(flowMethod);
                        if (flag == 1 || flag == 2) {
                            // 判断下一级是否存在候选人，存在候选人返回false
                            boolean mark = true;
                            List<NodeModel> nextApprover = new ArrayList<>();
                            try {
                                conditionUtil.handleCondition(flowMethod);
                                nextApprover.addAll(getNextApprover(flowMethod));
                            } catch (WorkFlowException e) {
                                mark = false;
                            }
                            // 下一个节点的条件判断不满足，不触发系统审批
                            if (mark) {
                                boolean isBranch = flowUtil.checkBranch(nodeModel);
                                boolean isFree = flowUtil.checkFree(nodeModel);
                                int nextError = flowUtil.checkNextError(flowModel, nextApprover, false, false);
                                if (!isBranch && !isFree && flowUtil.checkNextCandidates(nextApprover)
                                        && nextError == 0) {
                                    flowModel.setHandleOpinion("系统审批");
                                    flowModel.setSignImg(null);
                                    flowModel.setFileList(null);
                                    flowModel.setHandleStatus(
                                            flag == 1 ? FlowNature.AUDIT_COMPLETION : FlowNature.REJECT_COMPLETION);
                                    flowMethod.setFlowModel(JsonUtil.getJsonToBean(flowModel, FlowModel.class));
                                    flowMethod.setNodeModel(nodeModel);
                                    OperatorEntity operator = saveSystemOperator(flowMethod);
                                    SystemAuditModel systemAuditModel = new SystemAuditModel();
                                    systemAuditModel.setOperator(operator);
                                    systemAuditModel.setFlowModel(flowMethod.getFlowModel());
                                    SystemAuditHolder.add(systemAuditModel);
                                    next = false;
                                }
                            }
                        }
                    }
                    
                    if (next) {
                        // 获取审批人
                        flowMethod.setErrorRule(true);
                        flowMethod.setExtraRule(true);
                        List<String> userIds = flowUtil.userListAll(flowMethod);
                        // 获取正常的用户
                        List<UserEntity> users = serviceUtil.getUserName(userIds, true);
                        boolean nextUser = true;
                        // 全局异常处理
                        if (users.isEmpty()) {
                            // 自动通过
                            Integer pass = flowMethod.getPass();
                            if (pass > 0) {
                                // 自动审批 要判断候选人等
                                boolean mark = true;
                                List<NodeModel> nextApprover = new ArrayList<>();
                                try {
                                    conditionUtil.handleCondition(flowMethod);
                                    nextApprover.addAll(getNextApprover(flowMethod));
                                } catch (WorkFlowException e) {
                                    mark = false;
                                }
                                boolean isBranch = flowUtil.checkBranch(nodeModel);
                                boolean isFree = flowUtil.checkFree(nodeModel);
                                if (mark && !isBranch && !isFree && flowUtil.checkNextCandidates(nextApprover)) {
                                    flowModel.setHandleOpinion(
                                            ObjectUtil.equals(nodeModel.getType(), NodeEnum.PROCESSING.getType())
                                                    ? "默认办理通过" : "默认审批通过");
                                    flowModel.setSignImg(null);
                                    flowModel.setFileList(null);
                                    flowModel.setHandleStatus(FlowNature.AUDIT_COMPLETION);
                                    flowMethod.setFlowModel(JsonUtil.getJsonToBean(flowModel, FlowModel.class));
                                    flowMethod.setNodeModel(nodeModel);
                                    OperatorEntity operator = saveSystemOperator(flowMethod);
                                    SystemAuditModel systemAuditModel = new SystemAuditModel();
                                    systemAuditModel.setOperator(operator);
                                    systemAuditModel.setFlowModel(flowMethod.getFlowModel());
                                    SystemAuditHolder.add(systemAuditModel);
                                    nextUser = false;
                                } else {
                                    String admin = serviceUtil.getAdmin();
                                    UserEntity userEntity = serviceUtil.getUserInfo(admin);
                                    users.add(userEntity);
                                }
                            }
                            if (nextUser) {
                                // 上一个节点审批人指定处理人
                                Integer node = flowMethod.getNode();
                                if (node > 0) {
                                    flowUtil.handleErrorRule(nodeModel, errorList);
                                }
                                // 无法提交
                                Integer notSubmit = flowMethod.getNotSubmit();
                                if (notSubmit > 0) {
                                    throw new WorkFlowException(MsgCode.WF061.get());
                                }
                            }
                        }
                        if (nextUser) {
                            flowMethod.setNodeModel(nodeModel);
                            flowMethod.setUserIds(users.stream().map(UserEntity::getId).collect(Collectors.toList()));
                            flowMethod.setFlowModel(flowModel);
                            List<OperatorEntity> operator = flowUtil.createOperator(flowMethod);
                            list.addAll(operator);
                            //保存逐级用户数据
                            LaunchUserEntity launchUser = flowMethod.getLaunchUser();
                            if (launchUser != null) {
                                launchUserMapper.insert(launchUser);
                            }
                        }
                    }
                }
            }
        }
    }
    
    /**
     * 添加超时到线程变量
     *
     * @param list      代办数据
     * @param flowModel 参数
     */
    public void addOperatorList(List<OperatorEntity> list, FlowModel flowModel) {
        if (!list.isEmpty()) {
            FlowOperatorModel model = new FlowOperatorModel();
            model.setList(JsonUtil.getJsonToList(list, OperatorEntity.class));
            model.setFlowModel(JsonUtil.getJsonToBean(flowModel, FlowModel.class));
            FlowOperatorHolder.addOperator(model, FlowContextHolder.getAllData());
        }
    }
    
    /**
     * 保存流程id
     *
     * @param taskIdList 实例数据
     */
    public void addTask(List<String> taskIdList) {
        FlowStatusHolder.addTaskIdList(taskIdList);
    }
    
    /**
     * 删除流程id
     *
     * @param taskId 实例主键
     * @param flowId 流程主键
     */
    public void addDelTask(String taskId, String flowId) {
        FlowStatusHolder.addDelTaskIdList(taskId, flowId);
    }
    
    /**
     * 获取代办数据
     *
     * @param taskId    实例主键
     * @param nodeCodes 节点编码
     */
    public List<OperatorEntity> getList(String taskId, List<String> nodeCodes) {
        if (StringUtils.isEmpty(taskId)) {
            return new ArrayList<>();
        }
        QueryWrapper<OperatorEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(OperatorEntity::getTaskId, taskId)
                .ne(OperatorEntity::getStatus, OperatorStateEnum.FUTILITY.getCode());
        if (CollUtil.isNotEmpty(nodeCodes)) {
            queryWrapper.lambda().in(OperatorEntity::getNodeCode, nodeCodes);
        }
        queryWrapper.lambda().orderByDesc(OperatorEntity::getCreatorTime);
        return operatorMapper.selectList(queryWrapper);
    }
    
    /**
     * 处理依次审批
     *
     * @param operator 代办对象
     * @param handleId 用户
     */
    public void deleteInTurnOperator(OperatorEntity operator, String handleId) {
        List<String> handleAll = new ArrayList<>();
        if (operator.getHandleAll() != null) {
            handleAll = Arrays.stream(operator.getHandleAll().split(",")).collect(Collectors.toList());
        } else {
            String handleParameter = operator.getHandleParameter();
            AddSignModel addSignModel = JsonUtil.getJsonToBean(handleParameter, AddSignModel.class);
            if (ObjectUtil.equals(addSignModel.getCounterSign(), FlowNature.IMPROPER_APPROVER)) {
                handleAll = addSignModel.getAddSignUserIdList();
            }
        }
        int index = handleAll.indexOf(handleId);
        if (index != -1 && index < handleAll.size() - 1) {
            String nextHandleId = handleAll.get(index + 1);
            QueryWrapper<OperatorEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda()
                    .eq(OperatorEntity::getNodeId, operator.getNodeId())
                    .eq(OperatorEntity::getHandleId, nextHandleId);
            List<OperatorEntity> deleteList = operatorMapper.selectList(queryWrapper);
            if (CollUtil.isNotEmpty(deleteList)) {
                operatorMapper.deleteByIds(deleteList);
            }
        }
    }
    
    /**
     * 删除逐级数据
     *
     * @param operator 代办对象
     */
    public void deleteStepOperator(OperatorEntity operator) {
        if (operator != null) {
            QueryWrapper<OperatorEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().eq(OperatorEntity::getTaskId, operator.getTaskId());
            List<OperatorEntity> list = operatorMapper.selectList(queryWrapper);
            List<OperatorEntity> deleteList = list.stream()
                    .filter(e -> Objects.equals(e.getHandleAll(), operator.getId()))
                    .collect(Collectors.toList());
            if (CollUtil.isNotEmpty(deleteList)) {
                operatorMapper.deleteByIds(deleteList);
            }
        }
    }
    
    /**
     * 处理嵌入的任务流程
     *
     * @param operatorEntity 代办对象
     * @param flowModel      参数
     */
    public void handleTrigger(OperatorEntity operatorEntity, FlowModel flowModel) throws WorkFlowException {
        String nodeCode = operatorEntity.getNodeCode();
        Map<String, NodeModel> nodes = flowModel.getNodes();
        List<String> nextList = new ArrayList<>();
        nextList = getNextList(flowModel.getDeploymentId(), nodeCode, nodes, nextList);
        if (CollUtil.isEmpty(nextList)) {
            return;
        }
        
        Integer action = flowModel.getAction();
        TaskEntity taskEntity = flowModel.getTaskEntity();
        String flowId = taskEntity.getFlowId();
        Map<String, Object> formData = flowModel.getFormData();
        List<SystemAuditModel> systemList = SystemAuditHolder.getAll();
        
        // 存在同步
        boolean isAsync = false;
        
        List<String> approveNode = new ArrayList<>();
        Map<String, NodeModel> triggers = new HashMap<>();
        for (String next : nextList) {
            NodeModel nodeModel = nodes.get(next);
            if (null != nodeModel) {
                if (ObjectUtil.equals(NodeEnum.TRIGGER.getType(), nodeModel.getType())) {
                    if (ObjectUtil.equals(nodeModel.getIsAsync(), FlowNature.CHILD_SYNC)) {
                        isAsync = true;
                    }
                    triggers.put(next, nodeModel);
                } else {
                    approveNode.add(nodeModel.getNodeId());
                }
            }
        }
        
        if (CollUtil.isEmpty(triggers)) {
            return;
        }
        //清空系统审批
        SystemAuditHolder.clear();
        Boolean rejectTrigger = flowModel.getRejectTrigger();
        boolean isBack = ObjectUtil.equals(action, ActionEnum.BACK.getCode());
        
        String instanceId = "";
        if (isBack || Boolean.TRUE.equals(rejectTrigger)) {
            OutgoingFlowsFo flowsFo = new OutgoingFlowsFo();
            flowsFo.setDeploymentId(flowModel.getDeploymentId());
            flowsFo.setTaskKey(nodeCode);
            List<String> outgoingFlows = flowAbleUrl.getOutgoingFlows(flowsFo);
            Map<String, Boolean> variables = new HashMap<>();
            for (String line : outgoingFlows) {
                variables.put(line, true);
            }
            if (isBack) {
                NodeModel nodeModel = nodes.values()
                        .stream()
                        .filter(e -> Objects.equals(e.getType(), NodeEnum.START.getType()))
                        .findFirst()
                        .orElse(null);
                
                if (nodeModel != null) {
                    
                    OutgoingFlowsFo outgoingFlowsFo = new OutgoingFlowsFo();
                    outgoingFlowsFo.setDeploymentId(flowModel.getDeploymentId());
                    outgoingFlowsFo.setTaskKey(nodeModel.getNodeId());
                    Map<String, Object> resMap = new HashMap<>();
                    List<String> lineKeyList = taskLineMapper.getLineKeyList(taskEntity.getId());
                    List<String> outgoingStartList = flowAbleUrl.getOutgoingFlows(outgoingFlowsFo);
                    for (String linekey : outgoingStartList) {
                        resMap.put(linekey, lineKeyList.contains(linekey));
                    }
                    
                    instanceId = flowAbleUrl.startInstance(flowModel.getDeploymentId(), new HashMap<>(resMap));
                    
                    List<String> sourceList = flowAbleUrl.getCurrentTask(instanceId)
                            .stream()
                            .map(FlowableTaskModel::getTaskKey)
                            .collect(Collectors.toList());
                    
                    JumpFo jumpFo = new JumpFo();
                    jumpFo.setInstanceId(instanceId);
                    jumpFo.setSource(sourceList);
                    jumpFo.setTarget(ImmutableList.of(operatorEntity.getNodeCode()));
                    flowAbleUrl.jump(jumpFo);
                    
                    List<FlowableTaskModel> currentTask = flowAbleUrl.getCurrentTask(instanceId);
                    
                    for (FlowableTaskModel taskModel : currentTask) {
                        flowUtil.complete(taskModel.getTaskId(), new HashMap<>(variables));
                    }
                }
            } else {
                flowUtil.complete(operatorEntity.getNodeId(), new HashMap<>(variables));
            }
            taskLineMapper.create(taskEntity.getId(), variables);
        } else {
            // 异步处理
            if (!isAsync && CollUtil.isNotEmpty(systemList)) {
                for (SystemAuditModel model : systemList) {
                    this.autoAudit(model.getOperator(), model.getFlowModel());
                }
                systemList = new ArrayList<>();
            }
        }
        
        UserInfo userInfo = UserProvider.getUser();
        List<ExecuteModel> list = new ArrayList<>();
        for (String key : triggers.keySet()) {
            NodeModel nodeModel = nodes.get(key);
            if (null == nodeModel || (ObjectUtil.equals(nodeModel.getTriggerEvent(), 2) && !nodeModel.getActionList()
                    .contains(action))) {
                continue;
            }
            
            List<OperatorEntity> operatorList = new ArrayList<>();
            List<TaskEntity> subTaskList = new ArrayList<>();
            boolean sync = ObjectUtil.equals(nodeModel.getIsAsync(), FlowNature.CHILD_SYNC);
            if (sync && CollUtil.isNotEmpty(approveNode)) {
                // 子流程的处理
                List<TaskEntity> childTaskList = new ArrayList<>(
                        taskMapper.getSubTask(taskEntity.getId(), approveNode));
                if (CollUtil.isNotEmpty(childTaskList)) {
                    List<String> idAll = new ArrayList<>();
                    taskMapper.deleTaskAll(childTaskList.stream().map(TaskEntity::getId).collect(Collectors.toList()),
                            idAll);
                    if (!idAll.isEmpty()) {
                        QueryWrapper<TaskEntity> queryWrapper = new QueryWrapper<>();
                        queryWrapper.lambda().in(TaskEntity::getId, idAll);
                        subTaskList.addAll(taskMapper.selectList(queryWrapper));
                        for (TaskEntity subTask : subTaskList) {
                            Integer status = subTask.getStatus();
                            subTask.setHisStatus(status);
                            subTask.setStatus(TaskStatusEnum.WAITING.getCode());
                            operatorList.addAll(operatorMapper.getList(subTask.getId()));
                        }
                        taskMapper.updateById(subTaskList);
                    }
                }
                //审批数据,排除系统用户
                operatorList.addAll(this.getList(taskEntity.getId(), approveNode)
                        .stream()
                        .filter(e -> !Objects.equals(FlowNature.SYSTEM_CODE, e.getHandleId()))
                        .collect(Collectors.toList()));
                if (CollUtil.isNotEmpty(operatorList)) {
                    for (OperatorEntity operator : operatorList) {
                        operator.setStatus(OperatorStateEnum.WAITING.getCode());
                    }
                    operatorMapper.updateById(operatorList);
                }
            }
            List<Map<String, Object>> dataList = new ArrayList<>();
            dataList.add(formData);
            FlowModel model = JsonUtil.getJsonToBean(flowModel, FlowModel.class);
            model.setUserInfo(userInfo);
            ExecuteModel executeModel = new ExecuteModel();
            executeModel.setFlowId(flowId);
            executeModel.setDataList(dataList);
            executeModel.setTaskId(taskEntity.getId());
            executeModel.setInstanceId(taskEntity.getInstanceId());
            executeModel.setGroupId(nodeModel.getGroupId());
            executeModel.setNodeCode(nodeCode);
            executeModel.setNodeId(operatorEntity.getNodeId());
            executeModel.setOperatorId(operatorEntity.getId());
            executeModel.setTriggerKey(key);
            executeModel.setIsAsync(nodeModel.getIsAsync());
            executeModel.setFlowModel(model);
            executeModel.setSync(sync);
            if (isBack || Boolean.TRUE.equals(rejectTrigger)) {
                try {
                    if (StringUtils.isNotEmpty(instanceId)) {
                        executeModel.setInstanceId(instanceId);
                    }
                    operatorExecute(executeModel);
                } catch (Exception e) {
                    e.getStackTrace();
                }
            } else {
                if (sync) {
                    executeModel.setOperatorList(operatorList);
                    executeModel.setSubTaskList(subTaskList);
                    executeModel.setSystemList(systemList);
                }
                list.add(executeModel);
            }
        }
        List<Boolean> resultList = new ArrayList<>();
        try {
            for (ExecuteModel model : list) {
                boolean async = this.operatorExecute(model);
                if (!async) {
                    resultList.add(async);
                }
            }
        } catch (Exception e) {
            e.getStackTrace();
        }
        if (resultList.isEmpty()) {
            List<TriggerLaunchflowEntity> launchFlowList = getLaunchFlowList(taskEntity.getId());
            if (launchFlowList.isEmpty()) {
                executeAudit(list, flowModel);
            }
        }
    }
    
    /**
     * 任务流程触发
     *
     * @param dataModel 参数
     * @param userInfo  参数
     */
    public void handleTrigger(TriggerDataModel dataModel, UserInfo userInfo) throws WorkFlowException {
        List<Map<String, Object>> dataList = JsonUtil.getJsonToListMap(dataModel.getData());
        ExecuteModel model = new ExecuteModel();
        model.setFlowId(dataModel.getFlowId());
        model.setDataList(dataList);
        FlowModel flowModel = new FlowModel();
        flowModel.setUserInfo(userInfo);
        model.setFlowModel(flowModel);
        this.execute(model);
    }
    
    /**
     * 获取同步流程数据
     *
     * @param taskId 实例主键
     */
    public List<TriggerLaunchflowEntity> getLaunchFlowList(String taskId) {
        List<TriggerTaskEntity> triggerList = triggerTaskMapper.getListByTaskId(taskId, null);
        List<String> triggerIdList = triggerList.stream().map(TriggerTaskEntity::getId).collect(Collectors.toList());
        return triggerLaunchflowMapper.getTriggerList(triggerIdList);
    }
    
    /**
     * 获取同步流程数据
     *
     * @param taskId 实例主键
     */
    public List<TriggerLaunchflowEntity> getTaskList(String taskId) {
        return getTaskList(taskId, null);
    }
    
    /**
     * 获取同步流程数据
     *
     * @param taskId   实例主键
     * @param nodeCode 节点编码
     */
    public List<TriggerLaunchflowEntity> getTaskList(String taskId, List<String> nodeCode) {
        return triggerLaunchflowMapper.getTaskList(ImmutableList.of(taskId), nodeCode);
    }
    
    /**
     * 处理任务流程
     *
     * @param model 参数
     */
    public boolean operatorExecute(ExecuteModel model) throws WorkFlowException {
        boolean result = true;
        Boolean isAsync = model.getSync();
        FlowModel flowModel = model.getFlowModel();
        try {
            this.execute(model);
            TriggerTaskEntity triggerTask = model.getTriggerTask();
            if (ObjectUtil.equals(TaskStatusEnum.EXCEPTION.getCode(), triggerTask.getStatus())) {
                throw new WorkFlowException("异常");
            }
        } catch (Exception e) {
            e.getStackTrace();
            // 终止流程
            if (Boolean.TRUE.equals(isAsync)) {
                TaskEntity taskEntity = flowModel.getTaskEntity();
                cancel(taskEntity.getId(), flowModel, true);
                result = false;
            }
        }
        return result;
    }
    
    /**
     * 任务流程结束，处理等待中数据
     *
     * @param list      处理数据
     * @param flowModel 参数
     */
    public void executeAudit(List<ExecuteModel> list, FlowModel flowModel) throws WorkFlowException {
        for (ExecuteModel model : list) {
            List<OperatorEntity> operatorList = model.getOperatorList();
            if (CollUtil.isNotEmpty(operatorList)) {
                for (OperatorEntity operator : operatorList) {
                    operator.setStatus(OperatorStateEnum.RUNNING.getCode());
                }
                operatorMapper.updateById(operatorList);
            }
            List<TaskEntity> subTaskList = model.getSubTaskList();
            if (CollUtil.isNotEmpty(subTaskList)) {
                for (TaskEntity taskEntity : subTaskList) {
                    Integer hisStatus = taskEntity.getHisStatus();
                    taskEntity.setStatus(hisStatus);
                }
                taskMapper.updateById(subTaskList);
            }
            List<SystemAuditModel> systemList = model.getSystemList();
            if (CollUtil.isNotEmpty(systemList)) {
                for (SystemAuditModel systemAuditModel : systemList) {
                    autoAudit(systemAuditModel.getOperator(), systemAuditModel.getFlowModel());
                }
            }
            autoAudit(flowModel, true);
        }
    }
    
    /**
     * 更改状态
     */
    public void handleTaskStatus() {
        Map<String, String> delTaskMap = FlowStatusHolder.getDelTaskMap();
        for (Map.Entry<String, String> stringStringEntry : delTaskMap.entrySet()) {
            String taskId = stringStringEntry.getKey();
            String flowId = delTaskMap.get(taskId);
            if (StringUtils.isEmpty(flowId)) {
                continue;
            }
            List<String> flowIdList = ImmutableList.of(flowId);
            List<TemplateNodeEntity> list = templateNodeMapper.getList(flowIdList, null);
            Set<String> formIds = list.stream().map(TemplateNodeEntity::getFormId).collect(Collectors.toSet());
            FlowStateModel model = new FlowStateModel(new ArrayList<>(formIds), taskId, 0);
            serviceUtil.saveState(model);
            
        }
        
        List<String> taskIdList = FlowStatusHolder.getTaskList();
        if (!taskIdList.isEmpty()) {
            List<TaskEntity> taskList = taskMapper.getInfosSubmit(taskIdList.toArray(new String[] {}),
                    TaskEntity::getId, TaskEntity::getStatus, TaskEntity::getFlowId);
            List<String> flowIdList = taskList.stream().map(TaskEntity::getFlowId).collect(Collectors.toList());
            List<TemplateNodeEntity> list = templateNodeMapper.getList(flowIdList, null);
            for (TaskEntity task : taskList) {
                String id = task.getId();
                String flowId = task.getFlowId();
                Integer status = task.getStatus();
                Set<String> formIds = list.stream()
                        .filter(e -> e.getFlowId().equals(flowId))
                        .map(TemplateNodeEntity::getFormId)
                        .collect(Collectors.toSet());
                FlowStateModel model = new FlowStateModel(new ArrayList<>(formIds), id, status);
                serviceUtil.saveState(model);
            }
        }
        FlowStatusHolder.clear();
    }
    
    /**
     * 处理线程变量中的事件
     */
    public void handleEvent() {
        List<EventModel> allEvent = FlowEventHolder.getAllEvent();
        for (EventModel eventModel : allEvent) {
            String type = eventModel.getType();
            if (Objects.equals(NodeEnum.APPROVER.getType(), type)) {
                flowUtil.event(eventModel.getFlowModel(), eventModel.getStatus(), eventModel.getAllData());
            } else if (Objects.equals(NodeEnum.OUTSIDE.getType(), type)) {
                String interId = eventModel.getInterfaceId();
                Map<String, String> parameterMap = eventModel.getParameterData();
                String id = eventModel.getId();
                ActionResult<Object> result = serviceUtil.infoToId(interId, parameterMap);
                EventLogEntity eventLog = eventLogMapper.selectById(id);
                if (eventLog != null) {
                    eventLog.setResult(JsonUtil.getObjectToString(result));
                    boolean retryResult = Objects.equals(Constants.SUCCESS, result.getCode());
                    eventLog.setStatus(retryResult ? FlowNature.SUCCESS : FlowNature.LOSE);
                    eventLogMapper.updateById(eventLog);
                }
            }
        }
        FlowEventHolder.clear();
    }
    
    /**
     * 节点参数
     *
     * @param jsonModelList  传递数据
     * @param flowModel      参数
     * @param allData        所有数据
     * @param resultNodeCode 上节点编码
     * @param eventId        外部id
     */
    public Map<String, String> optionsData(FlowModel flowModel, List<TemplateJsonModel> jsonModelList,
            Map<String, Map<String, Object>> allData, String resultNodeCode, String eventId) {
        TaskEntity taskEntity = flowModel.getTaskEntity();
        List<NodeModel> nodeList = new ArrayList<>(flowModel.getNodes().values());
        NodeModel startNode = nodeList.stream()
                .filter(e -> Objects.equals(NodeEnum.START.getType(), e.getType()))
                .findFirst()
                .orElse(new NodeModel());
        String startNodeFormId = startNode.getFormId();
        String taskId = taskEntity.getId();
        Map<String, Object> formData = flowModel.getFormData();
        Map<String, Object> startMap = serviceUtil.infoData(startNodeFormId, taskId);
        formData.put(FlowConstant.START_NODE_FORM_ID, startMap.get(FlowFormConstant.ID));
        NodeModel prevNode = nodeList.stream()
                .filter(e -> Objects.equals(resultNodeCode, e.getNodeId()))
                .findFirst()
                .orElse(new NodeModel());
        Map<String, Object> prevMap = serviceUtil.infoData(
                StringUtils.isNotEmpty(prevNode.getFormId()) ? prevNode.getFormId() : startNodeFormId, taskId);
        formData.put(FlowConstant.PREV_NODE_FORM_ID, prevMap.get(FlowFormConstant.ID));
        String nodeCode = flowModel.getNodeCode();
        RecordEntity recordEntity = new RecordEntity();
        recordEntity.setNodeCode(nodeCode);
        recordEntity.setNodeId(eventId);
        Map<String, Object> parameterData = new HashMap<>();
        for (TemplateJsonModel templateJsonModel : jsonModelList) {
            if (Objects.equals(FieldEnum.FIELD.getCode(), templateJsonModel.getSourceType())) {
                String relationField = templateJsonModel.getRelationField();
                String[] split = relationField.split("\\|");
                if (split.length > 1) {
                    String formId = split[split.length - 1];
                    String fieldTable = split[0];
                    String[] fieldList = fieldTable.split("-");
                    Map<String, Object> dataMap =
                            allData.get(taskId + KingcmaioaConst.SIDE_MARK + formId) != null ? allData.get(
                                    taskId + KingcmaioaConst.SIDE_MARK + formId) : serviceUtil.infoData(formId, taskId);
                    if (fieldList.length > 1) {
                        Object object = dataMap.get(fieldList[0]);
                        List<Object> list = new ArrayList<>();
                        if (object instanceof List) {
                            List<Map<String, Object>> maps = this.castListMap(object);
                            for (Map<String, Object> map : maps) {
                                if (map.get(fieldList[1]) != null) {
                                    list.add(map.get(fieldList[1]));
                                }
                            }
                        }
                        String field = fieldList[0] + fieldList[1];
                        parameterData.put(field, list);
                        templateJsonModel.setRelationField(field);
                    } else {
                        parameterData.put(relationField, dataMap.get(fieldTable));
                    }
                } else {
                    String field = split[split.length - 1];
                    parameterData.put(relationField, formData.get(field));
                }
            }
        }
        Map<String, Object> dataMap = new HashMap<>(formData);
        dataMap.putAll(parameterData);
        FlowModel parameterModel = new FlowModel();
        parameterModel.setFormData(dataMap);
        parameterModel.setRecordEntity(recordEntity);
        parameterModel.setTaskEntity(taskEntity);
        return flowUtil.parameterMap(parameterModel, jsonModelList);
    }
    
    /**
     * 处理同步的触发流程
     *
     * @param flowModel 参数
     */
    public void launchTrigger(FlowModel flowModel) throws WorkFlowException {
        TaskEntity taskEntity = flowModel.getTaskEntity();
        if (taskEntity == null) {
            return;
        }
        List<TriggerLaunchflowEntity> triggerList = triggerLaunchflowMapper.getTaskIds(taskEntity.getId());
        if (CollUtil.isEmpty(triggerList)) {
            return;
        }
        for (TriggerLaunchflowEntity entity : triggerList) {
            List<String> taskIdList = JsonUtil.getJsonToList(entity.getTaskIds(), String.class);
            List<TaskEntity> launchTaskList = taskMapper.getInfosSubmit(taskIdList.toArray(new String[] {}),
                    TaskEntity::getId, TaskEntity::getEndTime, TaskEntity::getStatus);
            boolean isFlowEnd = launchTaskList.stream().noneMatch(e -> e.getEndTime() == null);
            if (isFlowEnd) {
                ExtraData extraData = JsonUtil.getJsonToBean(entity.getExtraData(), ExtraData.class);
                ExecuteModel model = getExecuteModel(extraData);
                if (model != null) {
                    triggerLaunchflowMapper.delete(entity);
                    TaskEntity launchTaskEntity = model.getTaskEntity();
                    if (null != launchTaskEntity && ObjectUtil.equals(launchTaskEntity.getStatus(),
                            TaskStatusEnum.CANCEL.getCode())) {
                        return;
                    }
                    FlowModel launchFlowModel = model.getFlowModel();
                    model.setNodeRetry(true);
                    boolean result = true;
                    try {
                        result = this.operatorExecute(model);
                    } catch (Exception e) {
                        log.info(e.getMessage());
                    }
                    if (!result) {
                        return;
                    }
                    if (Objects.equals(FlowNature.CHILD_SYNC, model.getIsAsync())) {
                        List<TriggerRecordEntity> triggerRecordList = triggerRecordMapper.getList(
                                entity.getTriggerId());
                        List<String> nodeCode = triggerRecordList.stream()
                                .map(TriggerRecordEntity::getNodeCode)
                                .collect(Collectors.toList());
                        boolean isExecuteAudit = getTaskList(entity.getTaskId(), nodeCode).isEmpty();
                        if (isExecuteAudit) {
                            List<String> operatorIdList = extraData.getOperatorIdList();
                            if (CollUtil.isNotEmpty(operatorIdList)) {
                                QueryWrapper<OperatorEntity> operatorWrapper = new QueryWrapper<>();
                                operatorWrapper.lambda().in(OperatorEntity::getId, operatorIdList);
                                List<OperatorEntity> operatorList = new ArrayList<>();
                                List<OperatorEntity> list = operatorMapper.selectList(operatorWrapper);
                                for (OperatorEntity operator : list) {
                                    if (Objects.equals(operator.getStatus(), OperatorStateEnum.WAITING.getCode())) {
                                        operatorList.add(operator);
                                    }
                                }
                                model.setOperatorList(operatorList);
                            }
                            List<String> subTaskIdList = extraData.getSubTaskIdList();
                            if (CollUtil.isNotEmpty(subTaskIdList)) {
                                QueryWrapper<TaskEntity> taskWrapper = new QueryWrapper<>();
                                taskWrapper.lambda().in(TaskEntity::getId, subTaskIdList);
                                List<TaskEntity> list = taskMapper.selectList(taskWrapper);
                                List<TaskEntity> taskList = new ArrayList<>(list);
                                model.setSubTaskList(taskList);
                            }
                            Map<String, FlowModel> systemMap = extraData.getSystemMap();
                            if (CollUtil.isNotEmpty(systemMap)) {
                                List<SystemAuditModel> systemList = new ArrayList<>();
                                for (Map.Entry<String, FlowModel> stringFlowModelEntry : systemMap.entrySet()) {
                                    String operatorId = stringFlowModelEntry.getKey();
                                    OperatorEntity operator = operatorMapper.selectById(operatorId);
                                    FlowModel systemFlowModel = systemMap.get(operatorId);
                                    if (operator != null && systemFlowModel != null && Objects.equals(
                                            operator.getStatus(), OperatorStateEnum.RUNNING.getCode())) {
                                        SystemAuditModel systemAuditModel = new SystemAuditModel();
                                        flowUtil.setFlowModel(operator.getTaskId(), systemFlowModel);
                                        systemAuditModel.setFlowModel(systemFlowModel);
                                        systemAuditModel.setOperator(operator);
                                        systemList.add(systemAuditModel);
                                    }
                                }
                                model.setSystemList(systemList);
                            }
                            
                            //同意、拒绝
                            Boolean rejectTrigger = launchFlowModel.getRejectTrigger();
                            Integer action = launchFlowModel.getAction();
                            launchFlowModel.setTriggerBack(true);
                            List<Integer> actionList = ImmutableList.of(ActionEnum.AUDIT.getCode(),
                                    ActionEnum.REJECT.getCode(), ActionEnum.PROCESSING.getCode());
                            if (actionList.contains(action)) {
                                if (Boolean.TRUE.equals(rejectTrigger)) {
                                    launchFlowModel.setHandleStatus(FlowNature.REJECT_COMPLETION);
                                    launchFlowModel.setFinishFlag(false);
                                } else {
                                    executeAudit(ImmutableList.of(model), launchFlowModel);
                                }
                                TaskEntity task = launchFlowModel.getTaskEntity();
                                if (task != null && task.getEndTime() == null) {
                                    isFinished(launchFlowModel);
                                }
                            }
                            
                            //退回
                            if (Objects.equals(ActionEnum.BACK.getCode(), action)) {
                                String operatorId = model.getOperatorId();
                                back(operatorId, launchFlowModel);
                            }
                            handleOperator();
                            handleTaskStatus();
                            handleEvent();
                        }
                    }
                }
            }
        }
    }
    
    /**
     * 获取下一级审批节点
     *
     * @param flowMethod 参数
     */
    public List<NodeModel> getNextApprover(FlowMethod flowMethod) throws WorkFlowException {
        String deploymentId = flowMethod.getDeploymentId();
        String nodeCode = flowMethod.getNodeCode();
        Map<String, NodeModel> nodes = flowMethod.getNodes();
        List<NodeModel> nextNode = flowMethod.getNextNode();
        
        // 获取下一级节点
        NextOrPrevFo fo = new NextOrPrevFo();
        fo.setDeploymentId(deploymentId);
        fo.setTaskKey(nodeCode);
        List<FlowableNodeModel> nextList = flowAbleUrl.getNext(fo);
        
        if (CollUtil.isNotEmpty(nextList)) {
            OutgoingFlowsFo flowsFo = new OutgoingFlowsFo();
            flowsFo.setDeploymentId(deploymentId);
            flowsFo.setTaskKey(nodeCode);
            List<String> outgoingFlows = flowAbleUrl.getOutgoingFlows(flowsFo);
            Map<String, Boolean> res = new HashMap<>();
            
            flowMethod.setOutgoingFlows(outgoingFlows);
            flowMethod.setResMap(res);
            conditionUtil.getConditionResult(flowMethod);
            
            for (FlowableNodeModel next : nextList) {
                // 判断条件，子流程的出线 条件都为false 则跳过
                Map<String, Boolean> resMap = new HashMap<>();
                flowMethod.setOutgoingFlows(next.getIncomingList());
                flowMethod.setResMap(resMap);
                flowMethod.setNodeCode(next.getId());
                try {
                    conditionUtil.getConditionResult(flowMethod);
                } catch (WorkFlowException e) {
                    continue;
                }
                NodeModel nodeModel = nodes.get(next.getId());
                if (null != nodeModel) {
                    // 子流程往下递归
                    List<String> typeList = ImmutableList.of(NodeEnum.SUB_FLOW.getType(), NodeEnum.OUTSIDE.getType());
                    if (typeList.contains(nodeModel.getType())) {
                        if (Boolean.TRUE.equals(flowMethod.getNextSubFlow())) {
                            nextNode.add(nodeModel);
                        }
                        getNextApprover(flowMethod);
                    } else {
                        nextNode.add(nodeModel);
                    }
                }
            }
        }
        return nextNode;
    }
    
    //-------------------------------taskUtil------------------------------------------------------------
    
    /**
     * 终止流程
     *
     * @param flowModel 参数
     * @param isCancel  是否终止任务流程
     */
    public void cancel(String id, FlowModel flowModel, boolean isCancel) throws WorkFlowException {
        if (isCancel) {
            // 任务流程的终止
            TriggerTaskEntity triggerTask = triggerTaskMapper.selectById(id);
            if (null != triggerTask) {
                triggerTask.setStatus(TaskStatusEnum.CANCEL.getCode());
                triggerTaskMapper.updateById(triggerTask);
                return;
            }
        }
        flowUtil.setFlowModel(id, flowModel);
        TaskEntity taskEntity = flowModel.getTaskEntity();
        flowUtil.isSuspend(taskEntity);
        
        // 下架的判断
        if (!isCancel) {
            TemplateEntity template = templateMapper.selectById(taskEntity.getTemplateId());
            if (null != template && !ObjectUtil.equals(template.getStatus(), TemplateStatueEnum.UP.getCode())) {
                throw new WorkFlowException(MsgCode.WF140.get());
            }
        }
        
        List<String> idList = ImmutableList.of(id);
        
        List<TaskEntity> taskList = new ArrayList<>();
        // 递归获取子流程
        for (String taskId : idList) {
            List<String> childAllList = taskMapper.getChildAllList(taskId);
            taskList.addAll(taskMapper.getOrderStaList(childAllList));
        }
        
        List<TemplateNodeEntity> nodeEntityList = flowModel.getNodeEntityList();
        
        for (TaskEntity entity : taskList) {
            flowUtil.isSuspend(entity);
            // 记录
            FlowMethod flowMethod = new FlowMethod();
            flowMethod.setFlowModel(flowModel);
            Integer type = isCancel ? RecordEnum.CANCEL.getCode() : RecordEnum.ACTIVATE.getCode();
            flowMethod.setType(type);
            OperatorEntity operatorEntity = new OperatorEntity();
            String code = StringUtils.isNotEmpty(entity.getCurrentNodeCode()) ? entity.getCurrentNodeCode()
                    : FlowNature.START_CODE;
            operatorEntity.setNodeCode(code);
            String name = StringUtils.isNotEmpty(entity.getCurrentNodeName()) ? entity.getCurrentNodeName()
                    : FlowNature.START_NAME;
            operatorEntity.setNodeName(name);
            operatorEntity.setTaskId(entity.getId());
            operatorEntity.setHandleId(UserProvider.getLoginUserId());
            flowMethod.setOperatorEntity(operatorEntity);
            recordMapper.createRecord(flowMethod);
            
            if (isCancel) {
                // 终止，更新实例
                entity.setHisStatus(entity.getStatus());
                entity.setStatus(TaskStatusEnum.CANCEL.getCode());
                taskMapper.updateById(entity);
                
                // 消息
                FlowMsgModel flowMsgModel = new FlowMsgModel();
                flowMsgModel.setNodeList(nodeEntityList);
                flowMsgModel.setUserInfo(flowModel.getUserInfo());
                flowMsgModel.setTaskEntity(entity);
                flowMsgModel.setEnd(true);
                msgUtil.message(flowMsgModel);
            } else {
                // 复活
                entity.setStatus(entity.getHisStatus());
                taskMapper.updateById(entity);
                updateCreateTime(flowModel);
            }
            addTask(ImmutableList.of(entity.getId()));
        }
    }
    
    /**
     * 提交撤销流程
     *
     * @param flowModel 参数
     */
    public void submitOfRevoke(FlowModel flowModel) throws WorkFlowException {
        TaskEntity task = flowModel.getTaskEntity();
        List<TaskLineEntity> lineList = taskLineMapper.getList(task.getId());
        if (CollUtil.isEmpty(lineList)) {
            throw new WorkFlowException("无法撤销");
        }
        // 委托人的处理
        UserInfo userInfo = flowModel.getUserInfo();
        String creatorUserId = task.getCreatorUserId();
        String delegateUserId = task.getDelegateUserId();
        boolean isDelegate = !ObjectUtil.equals(userInfo.getUserId(), creatorUserId);
        if (isDelegate && StringUtils.isNotEmpty(delegateUserId)) {
            String token = AuthUtil.loginTempUser(task.getCreatorUserId(), UserProvider.getUser().getTenantId());
            userInfo = UserProvider.getUser(token);
            flowModel.setUserInfo(userInfo);
        }
        
        Map<String, Object> variables = new HashMap<>();
        for (TaskLineEntity condition : lineList) {
            variables.put(condition.getLineKey(), Boolean.valueOf(condition.getLineValue()));
        }
        
        TaskEntity entity = new TaskEntity();
        entity.setId(RandomUtil.uuId());
        entity.setType(1);
        entity.setUrgent(task.getUrgent());
        entity.setCreatorUserId(task.getCreatorUserId());
        entity.setStartTime(new Date());
        entity.setCreatorTime(new Date());
        entity.setFullName(task.getFullName() + "的撤销申请");
        entity.setFlowCategory(task.getFlowCategory());
        entity.setFlowCode(task.getFlowCode());
        entity.setFlowName(task.getFlowName());
        entity.setFlowVersion(task.getFlowVersion());
        entity.setFlowId(task.getFlowId());
        entity.setTemplateId(task.getTemplateId());
        entity.setParentId(task.getParentId());
        entity.setFlowType(task.getFlowType());
        entity.setStatus(TaskStatusEnum.RUNNING.getCode());
        entity.setEngineType(task.getEngineType());
        if (isDelegate) {
            entity.setDelegateUserId(delegateUserId);
        }
        
        TemplateJsonEntity jsonEntity = templateJsonMapper.getInfo(task.getFlowId());
        String instanceId = flowAbleUrl.startInstance(jsonEntity.getFlowableId(), variables);
        entity.setInstanceId(instanceId);
        
        if (taskMapper.insert(entity) > 0) {
            List<TemplateNodeEntity> nodeEntityList = flowModel.getNodeEntityList();
            TemplateNodeEntity nodeEntity = nodeEntityList.stream()
                    .filter(e -> Objects.equals(NodeEnum.START.getType(), e.getNodeType()))
                    .findFirst()
                    .orElse(new TemplateNodeEntity());
            NodeModel nodeModel = JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class);
            // 记录
            FlowMethod method = new FlowMethod();
            method.setFlowModel(flowModel);
            method.setType(RecordEnum.SUBMIT.getCode());
            OperatorEntity operatorEntity = new OperatorEntity();
            operatorEntity.setNodeCode(nodeEntity.getNodeCode());
            operatorEntity.setNodeName(nodeModel.getNodeName());
            operatorEntity.setTaskId(entity.getId());
            operatorEntity.setHandleId(entity.getCreatorUserId());
            if (StringUtils.isNotBlank(flowModel.getUserId())) {
                method.setHandId(flowModel.getUserId());
            }
            operatorEntity.setHandleTime(entity.getStartTime());
            method.setOperatorEntity(operatorEntity);
            recordMapper.createRecord(method);
            // 节点记录
            NodeRecordModel nodeRecordModel = new NodeRecordModel();
            nodeRecordModel.setTaskId(entity.getId());
            nodeRecordModel.setNodeCode(nodeEntity.getNodeCode());
            nodeRecordModel.setNodeName(nodeModel.getNodeName());
            nodeRecordModel.setNodeStatus(NodeStateEnum.SUBMIT.getCode());
            nodeRecordMapper.create(nodeRecordModel);
            // 保存到撤销表
            RevokeEntity revokeEntity = new RevokeEntity();
            revokeEntity.setId(RandomUtil.uuId());
            revokeEntity.setTaskId(task.getId());
            revokeEntity.setRevokeTaskId(entity.getId());
            
            RevokeFormDataModel model = new RevokeFormDataModel();
            String billNumber = serviceUtil.getBillNumber();
            model.setBillRule(billNumber);
            model.setHandleOpinion(flowModel.getHandleOpinion());
            Date date = new Date();
            model.setCreatorTime(date.getTime());
            model.setRevokeTaskId(task.getId());
            model.setRevokeTaskName(task.getFullName());
            String str = JsonUtil.getObjectToString(model);
            revokeEntity.setFormData(str);
            revokeMapper.insert(revokeEntity);
            // 处理撤销经办
            FlowMethod flowMethod = new FlowMethod();
            flowMethod.setFlowModel(flowModel);
            flowMethod.setTaskId(task.getId());
            flowMethod.setTaskEntity(entity);
            handleRevokeOperator(flowMethod, true);
            // 自动审批
            FlowModel revokeModel = JsonUtil.getJsonToBean(flowModel, FlowModel.class);
            revokeModel.setTaskEntity(entity);
            autoAudit(revokeModel);
            // 判断结束
            flowModel.setTaskEntity(entity);
            if (this.isFinished(flowModel)) {
                this.endRevoke(task);
            }
        }
    }
    
    /**
     * 撤销成功，修改原流程状态
     *
     * @param task 实例对象
     */
    public void endRevoke(TaskEntity task) {
        QueryWrapper<TaskEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().in(TaskEntity::getParentId, task.getId());
        List<TaskEntity> subTaskList = taskMapper.selectList(wrapper);
        // 变更子流程任务状态
        if (CollUtil.isNotEmpty(subTaskList)) {
            for (TaskEntity subTask : subTaskList) {
                subTask.setStatus(TaskStatusEnum.REVOKED.getCode());
            }
            taskMapper.updateById(subTaskList);
        }
        task.setStatus(TaskStatusEnum.REVOKED.getCode());
        taskMapper.updateById(task);
    }
    
    /**
     * 更新当前节点
     *
     * @param taskModelList 当前节点
     * @param nodes         节点数据
     * @param taskEntity    实例对象
     */
    public void updateCurrentNode(List<FlowableTaskModel> taskModelList, Map<String, NodeModel> nodes,
            TaskEntity taskEntity) {
        List<String> currentNodeList = new ArrayList<>();
        List<String> currentNodeNameList = new ArrayList<>();
        
        List<String> typeList = ImmutableList.of(NodeEnum.APPROVER.getType(), NodeEnum.SUB_FLOW.getType(),
                NodeEnum.PROCESSING.getType(), NodeEnum.OUTSIDE.getType());
        List<String> nodeTypes = new ArrayList<>(NodeEnum.DECISION_PROCESS);
        nodeTypes.addAll(typeList);
        for (FlowableTaskModel model : taskModelList) {
            NodeModel nodeModel = nodes.get(model.getTaskKey());
            if (null != nodeModel && nodeTypes.contains(nodeModel.getType())) {
                currentNodeList.add(nodeModel.getNodeId());
                currentNodeNameList.add(nodeModel.getNodeName());
            }
        }
        if (CollUtil.isNotEmpty(currentNodeList)) {
            // 更新任务的当前节点信息
            taskEntity.setCurrentNodeName(String.join(",", currentNodeNameList));
            taskEntity.setCurrentNodeCode(String.join(",", currentNodeList));
            taskMapper.updateById(taskEntity);
        }
    }
    
    /**
     * 拒绝结束流程
     *
     * @param flowMethod 参数
     */
    public void handleEndTask(FlowMethod flowMethod) throws WorkFlowException {
        OperatorEntity operator = flowMethod.getOperatorEntity();
        List<CirculateEntity> circulateList = flowMethod.getCirculateList();
        FlowModel flowModel = flowMethod.getFlowModel();
        TaskEntity taskEntity = flowModel.getTaskEntity();
        List<TemplateNodeEntity> nodeEntityList = flowModel.getNodeEntityList();
        
        // 触发
        if (Boolean.FALSE.equals(flowMethod.getIsRevoke())) {
            flowModel.setAction(ActionEnum.REJECT.getCode());
            flowModel.setRejectTrigger(true);
            handleTrigger(operator, flowModel);
        }
        
        // 直接结束流程
        flowMethod.setState(TaskStatusEnum.REJECTED.getCode());
        boolean isEnd = getTaskList(operator.getTaskId()).isEmpty();
        flowUtil.endTask(flowMethod, isEnd);
        // 处理当前节点
        flowModel.setFinishFlag(false);
        List<String> codes = Arrays.stream(taskEntity.getCurrentNodeCode().split(",")).collect(Collectors.toList());
        codes.remove(operator.getNodeCode());
        taskEntity.setCurrentNodeCode(String.join(",", codes));
        
        // 节点记录
        NodeRecordModel nodeRecordModel = new NodeRecordModel();
        nodeRecordModel.setTaskId(operator.getTaskId());
        nodeRecordModel.setNodeId(operator.getNodeId());
        nodeRecordModel.setNodeCode(operator.getNodeCode());
        nodeRecordModel.setNodeName(operator.getNodeName());
        nodeRecordModel.setNodeStatus(NodeStateEnum.REJECT.getCode());
        nodeRecordMapper.create(nodeRecordModel);
        
        FlowMsgModel flowMsgModel = new FlowMsgModel();
        flowMsgModel.setNodeList(nodeEntityList);
        flowMsgModel.setUserInfo(flowModel.getUserInfo());
        flowMsgModel.setTaskEntity(taskEntity);
        flowMsgModel.setNodeCode(operator.getNodeCode());
        flowMsgModel.setWait(false);
        flowMsgModel.setReject(true);
        flowMsgModel.setCopy(true);
        List<OperatorEntity> operatorList = new ArrayList<>();
        OperatorEntity entity = new OperatorEntity();
        entity.setNodeCode(operator.getNodeCode());
        entity.setHandleId(taskEntity.getCreatorUserId());
        operatorList.add(entity);
        flowMsgModel.setOperatorList(operatorList);
        flowMsgModel.setCirculateList(circulateList);
        flowMsgModel.setFormData(FlowContextHolder.getAllData());
        msgUtil.message(flowMsgModel);
        
        this.isFinished(flowModel);
    }
    
    /**
     * 判断任务是否结束
     *
     * @param flowModel 参数
     */
    public boolean isFinished(FlowModel flowModel) throws WorkFlowException {
        TaskEntity taskEntity = flowModel.getTaskEntity();
        if (null == taskEntity.getId()) {
            return false;
        }
        TaskEntity task = taskMapper.selectById(taskEntity.getId());
        if (null != task && ObjectUtil.equals(task.getStatus(), TaskStatusEnum.CANCEL.getCode())) {
            return false;
        }
        List<TemplateNodeEntity> nodeEntityList = flowModel.getNodeEntityList();
        String instanceId = taskEntity.getInstanceId();
        boolean flag;
        FlowableInstanceModel instance = flowAbleUrl.getInstance(instanceId);
        if (null != instance && null != instance.getEndTime()) {
            flag = true;
        } else {
            List<String> historicEnd = flowAbleUrl.getHistoricEnd(instanceId);
            flag = CollUtil.isNotEmpty(historicEnd);
        }
        if (flag) {
            TemplateNodeEntity endNodeEntity = nodeEntityList.stream()
                    .filter(e -> Objects.equals(e.getNodeType(), NodeEnum.END.getType()))
                    .findFirst()
                    .orElse(null);
            if (null != endNodeEntity) {
                boolean finishFlag = flowModel.getFinishFlag();
                boolean isEnd = getTaskList(taskEntity.getId()).isEmpty();
                boolean isPass = finishFlag && isEnd;
                if (finishFlag) {
                    taskEntity.setCurrentNodeCode(FlowNature.END_CODE);
                    taskEntity.setCurrentNodeName(FlowNature.END_NAME);
                    if (!isEnd) {
                        taskEntity.setCurrentNodeCode(FlowNature.TRIGGER_CODE);
                        taskEntity.setCurrentNodeName(FlowNature.TRIGGER_NAME);
                    }
                }
                if (isPass) {
                    Integer status = flowModel.getHandleStatus().equals(FlowNature.AUDIT_COMPLETION)
                            ? TaskStatusEnum.PASSED.getCode() : TaskStatusEnum.REJECTED.getCode();
                    taskEntity.setStatus(status);
                    taskEntity.setEndTime(new Date());
                }
                if (taskMapper.updateById(taskEntity) > 0) {
                    if (isPass || !finishFlag) {
                        this.subFlowOfEnd(flowModel);
                        //结束事件
                        flowModel.setEventStatus(EventEnum.END.getStatus());
                        addEvent(flowModel);
                        // 发送结束消息
                        FlowMsgModel flowMsgModel = new FlowMsgModel();
                        flowMsgModel.setNodeList(nodeEntityList);
                        flowMsgModel.setTaskEntity(taskEntity);
                        flowMsgModel.setUserInfo(flowModel.getUserInfo());
                        flowMsgModel.setEnd(true);
                        flowMsgModel.setFormData(FlowContextHolder.getAllData());
                        flowMsgModel.setNodeCode(endNodeEntity.getNodeCode());
                        msgUtil.message(flowMsgModel);
                    }
                    return isEnd;
                }
            }
        }
        return false;
    }
    
    /**
     * 判断能否归档
     *
     * @param taskId    实例主键
     * @param flowModel 参数
     * @param operator  代办
     */
    public AuditModel getAuditModel(String taskId, FlowModel flowModel, OperatorEntity operator) {
        TaskEntity task = taskMapper.selectById(taskId);
        AuditModel model = new AuditModel();
        if (operator != null && ObjectUtil.equals(operator.getStatus(), OperatorStateEnum.REVOKE.getCode())) {
            return model;
        }
        if (task != null) {
            model.setTaskId(taskId);
            if (task.getEndTime() != null) {
                NodeModel global = flowModel.getNodes().get(NodeEnum.GLOBAL.getType());
                FileConfig config = global.getFileConfig();
                if (Boolean.TRUE.equals(config.getOn()) && StringUtils.isNotBlank(config.getTemplateId())) {
                    model.setIsEnd(true);
                }
            }
        }
        return model;
    }
    
    /**
     * 子流程结束 要处理的事情
     *
     * @param flowModel 参数
     */
    public void subFlowOfEnd(FlowModel flowModel) throws WorkFlowException {
        TaskEntity taskEntity = flowModel.getTaskEntity();
        if (Objects.equals(FlowNature.PARENT_ID, taskEntity.getParentId())) {
            return;
        }
        // 获取父级节点集合
        TaskEntity parentTask = taskMapper.getInfo(taskEntity.getParentId());
        if (null == parentTask) {
            throw new WorkFlowException(MsgCode.FA001.get());
        }
        TemplateJsonEntity jsonEntity = templateJsonMapper.selectById(parentTask.getFlowId());
        String deploymentId = jsonEntity.getFlowableId();
        List<TemplateNodeEntity> parentNodeList = templateNodeMapper.getList(parentTask.getFlowId());
        
        String subCode = taskEntity.getSubCode();
        SubParameterModel subParameter = JsonUtil.getJsonToBean(taskEntity.getSubParameter(), SubParameterModel.class);
        String flowableTaskId = subParameter.getNodeId();
        String parentCode = subParameter.getParentCode();
        
        TemplateNodeEntity parentNode = parentNodeList.stream()
                .filter(e -> e.getNodeCode().equals(parentCode))
                .findFirst()
                .orElse(new TemplateNodeEntity());
        TemplateNodeEntity subNode = parentNodeList.stream()
                .filter(e -> e.getNodeCode().equals(subCode))
                .findFirst()
                .orElse(new TemplateNodeEntity());
        NodeModel nodeModel = JsonUtil.getJsonToBean(subNode.getNodeJson(), NodeModel.class);
        if (nodeModel == null) {
            return;
        }
        // 判断是否依次创建，存在依次创建的子流程数据，则发起子流程
        if (!ObjectUtil.equals(nodeModel.getCreateRule(), FlowNature.CHILD_SYNC)) {
            List<SubtaskDataEntity> list = subtaskDataMapper.getList(taskEntity.getParentId(), subCode);
            if (CollUtil.isNotEmpty(list)) {
                SubtaskDataEntity subtaskData = list.get(0);
                FlowModel model = JsonUtil.getJsonToBean(subtaskData.getSubtaskJson(), FlowModel.class);
                batchSaveOrSubmit(model);
                subtaskDataMapper.deleteById(subtaskData);
                autoAudit(model);
                return;
            }
        }
        
        // 判断下一级是否子流程节点，且是否存在候选人
        NextOrPrevFo fo = new NextOrPrevFo();
        fo.setDeploymentId(deploymentId);
        fo.setTaskKey(subCode);
        List<FlowableNodeModel> nextModels = flowAbleUrl.getNext(fo);
        
        for (FlowableNodeModel nextModel : nextModels) {
            TemplateNodeEntity nodeEntity = parentNodeList.stream()
                    .filter(e -> ObjectUtil.equals(e.getNodeCode(), nextModel.getId()))
                    .findFirst()
                    .orElse(new TemplateNodeEntity());
            if (ObjectUtil.equals(nodeEntity.getNodeType(), NodeEnum.SUB_FLOW.getType())) {
                NodeModel subFlow = JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class);
                TemplateEntity template = templateMapper.selectById(subFlow.getFlowId());
                TemplateJsonEntity subJsonEntity = templateJsonMapper.selectById(template.getFlowId());
                List<TemplateNodeEntity> subNodeList = templateNodeMapper.getList(template.getFlowId());
                Map<String, NodeModel> subNodes = new HashMap<>();
                for (TemplateNodeEntity node : subNodeList) {
                    subNodes.put(node.getNodeCode(), JsonUtil.getJsonToBean(node.getNodeJson(), NodeModel.class));
                }
                TemplateNodeEntity subStart = subNodeList.stream()
                        .filter(e -> Objects.equals(NodeEnum.START.getType(), e.getNodeType()))
                        .findFirst()
                        .orElse(new TemplateNodeEntity());
                
                FlowMethod method = new FlowMethod();
                method.setDeploymentId(subJsonEntity.getFlowableId());
                method.setNodes(subNodes);
                method.setNodeEntityList(subNodeList);
                method.setNodeCode(subStart.getNodeCode());
                
                if (flowUtil.checkBranch(subStart)) {
                    throw new WorkFlowException(MsgCode.WF121.get());
                }
                List<NodeModel> nextApprover = getNextApprover(method);
                if (!flowUtil.checkNextCandidates(nextApprover)) {
                    throw new WorkFlowException(MsgCode.WF121.get());
                }
                FlowModel model = new FlowModel();
                model.setDeploymentId(flowModel.getDeploymentId());
                model.setNodeEntityList(subNodeList);
                if (flowUtil.checkNextError(model, nextApprover, false, false) != 0) {
                    throw new WorkFlowException(MsgCode.WF121.get());
                }
            }
        }
        
        if (nodeModel.getIsAsync().equals(FlowNature.CHILD_ASYNC)) {
            // 异步已经完成节点
            return;
        }
        // 父节点下的子流程
        QueryWrapper<TaskEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(TaskEntity::getParentId, taskEntity.getParentId()).eq(TaskEntity::getSubCode, subCode);
        List<TaskEntity> subList = taskMapper.selectList(wrapper);
        // 未审批集合
        List<TaskEntity> unfinishedList = subList.stream()
                .filter(e -> !e.getStatus().equals(TaskStatusEnum.PASSED.getCode()) && !e.getStatus()
                        .equals(TaskStatusEnum.REJECTED.getCode()))
                .collect(Collectors.toList());
        if (unfinishedList.isEmpty()) {
            FlowModel model = JsonUtil.getJsonToBean(flowModel, FlowModel.class);
            model.setFinishFlag(true);
            subList = subList.stream()
                    .filter(e -> null != e.getEndTime())
                    .sorted(Comparator.comparing(TaskEntity::getEndTime).reversed())
                    .collect(Collectors.toList());
            if (CollUtil.isNotEmpty(subList)) {
                TaskEntity finalTask = subList.get(0);
                model.setHandleStatus(ObjectUtil.equals(finalTask.getStatus(), TaskStatusEnum.PASSED.getCode())
                        ? FlowNature.AUDIT_COMPLETION : FlowNature.REJECT_COMPLETION);
            } else {
                model.setHandleStatus(FlowNature.AUDIT_COMPLETION);
            }
            String formId = parentNode.getFormId();
            flowUtil.setFlowModel(parentTask.getId(), model);
            Map<String, NodeModel> nodes = model.getNodes();
            Map<String, Object> formData = serviceUtil.infoData(formId, parentTask.getId());
            model.setFormData(formData);
            FlowMethod flowMethod = new FlowMethod();
            flowMethod.setDeploymentId(model.getDeploymentId());
            flowMethod.setNodeCode(subCode);
            flowMethod.setFormData(formData);
            flowMethod.setNodes(nodes);
            flowMethod.setTaskEntity(parentTask);
            Map<String, Boolean> resMap = conditionUtil.handleCondition(flowMethod);
            flowMethod.setFlowModel(model);
            flowMethod.setFlowableTaskId(flowableTaskId);
            flowMethod.setResMap(resMap);
            flowMethod.setNodeEntityList(parentNodeList);
            // 递归subCode的所有上级节点，获取审批节点的经办
            model.setOperatorEntity(new OperatorEntity());
            List<String> nodeCodeList = new ArrayList<>();
            flowUtil.prevNodeList(flowModel.getDeploymentId(), subCode, parentNodeList, nodeCodeList);
            if (CollUtil.isNotEmpty(nodeCodeList)) {
                List<OperatorEntity> list = getList(parentTask.getId(), nodeCodeList);
                if (CollUtil.isNotEmpty(list)) {
                    model.setOperatorEntity(list.get(0));
                }
            }
            completeNode(flowMethod);
        }
    }
    
    /**
     * 删除子流程（退回时若是重新审批）
     *
     * @param taskId       实例主键
     * @param nodeCodeList 节点编码
     */
    public void deleteSubflow(String taskId, List<String> nodeCodeList) {
        QueryWrapper<TaskEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TaskEntity::getParentId, taskId);
        if (CollUtil.isNotEmpty(nodeCodeList)) {
            queryWrapper.lambda().in(TaskEntity::getSubCode, nodeCodeList);
        }
        List<TaskEntity> list = taskMapper.selectList(queryWrapper);
        if (CollUtil.isNotEmpty(list)) {
            List<String> idList = list.stream().map(TaskEntity::getId).distinct().collect(Collectors.toList());
            List<String> idAll = new ArrayList<>();
            taskMapper.deleTaskAll(idList, idAll);
            List<TaskEntity> childList = taskMapper.getInfosSubmit(idAll.toArray(new String[] {}), TaskEntity::getId,
                    TaskEntity::getFlowId);
            for (TaskEntity entity : childList) {
                addDelTask(entity.getId(), entity.getFlowId());
            }
            taskMapper.setIgnoreLogicDelete().deleteByIds(idAll);
            taskMapper.clearIgnoreLogicDelete();
        }
    }
    
    /**
     * 处理附加条件
     *
     * @param userIdAll 用户
     * @param flowUser  发起用户
     * @param rule      类型
     */
    public void getByRule(List<String> userIdAll, UserEntity flowUser, int rule) {
        if (flowUser != null) {
            String userId = flowUser.getId();
            //附加条件
            switch (ExtraRuleEnum.getByCode(rule)) {
                case ROLE:
                    List<String> roleId = serviceUtil.getRoleObjectId(ImmutableList.of(userId))
                            .stream()
                            .map(RoleRelationEntity::getRoleId)
                            .collect(Collectors.toList());
                    List<String> userIdList = serviceUtil.getListByRoleId(roleId)
                            .stream()
                            .map(RoleRelationEntity::getObjectId)
                            .collect(Collectors.toList());
                    List<String> roleUserId = userIdList.stream()
                            .filter(e -> !ObjectUtil.equals(e, userId))
                            .collect(Collectors.toList());
                    userIdAll.addAll(roleUserId);
                    break;
                case ORGANIZE:
                case GROUP:
                case POSITION:
                    String type = Objects.equals(ExtraRuleEnum.GROUP.getCode(), rule) ? PermissionConst.GROUP
                            : PermissionConst.POSITION;
                    List<UserRelationEntity> userRelationList = serviceUtil.getListByUserIdAll(
                            ImmutableList.of(userId));
                    List<String> objectIdList = new ArrayList<>();
                    List<String> idList = userRelationList.stream()
                            .filter(e -> ObjectUtil.equals(e.getObjectType(), type))
                            .map(UserRelationEntity::getObjectId)
                            .collect(Collectors.toList());
                    if (Objects.equals(ExtraRuleEnum.ORGANIZE.getCode(), rule)) {
                        List<PositionEntity> positionList = serviceUtil.getPosList(idList);
                        List<String> organizeList = positionList.stream()
                                .map(PositionEntity::getOrganizeId)
                                .collect(Collectors.toList());
                        List<String> orgList = serviceUtil.getOrganizeList(organizeList)
                                .stream()
                                .filter(e -> Objects.equals(e.getCategory(), PermissionConst.DEPARTMENT))
                                .map(OrganizeEntity::getId)
                                .collect(Collectors.toList());
                        objectIdList.addAll(orgList);
                    } else {
                        objectIdList.addAll(idList);
                    }
                    List<String> userIds = serviceUtil.getListByObjectIdAll(objectIdList)
                            .stream()
                            .map(UserRelationEntity::getUserId)
                            .filter(e -> !ObjectUtil.equals(e, userId))
                            .collect(Collectors.toList());
                    userIdAll.addAll(userIds);
                    break;
                default:
                    break;
            }
        }
    }
    
    /**
     * 封装用户对象
     *
     * @param ids        用户
     * @param pagination 参数
     */
    public List<CandidateUserVo> getUserModel(List<String> ids, Pagination pagination) {
        List<String> userIds = serviceUtil.getUserListAll(ids);
        List<UserEntity> userList = serviceUtil.getUserName(userIds, pagination);
        pagination.setTotal(pagination.getTotal());
        List<String> userIdList = userList.stream().map(UserEntity::getId).collect(Collectors.toList());
        List<UserRelationEntity> userRelationList = serviceUtil.getListByUserIdAll(userIdList);
        Map<String, List<UserRelationEntity>> userMap = userRelationList.stream()
                .filter(t -> PermissionConst.POSITION.equals(t.getObjectType()))
                .collect(Collectors.groupingBy(UserRelationEntity::getUserId));
        List<CandidateUserVo> list = new ArrayList<>();
        for (UserEntity user : userList) {
            CandidateUserVo vo = JsonUtil.getJsonToBean(user, CandidateUserVo.class);
            vo.setFullName(user.getRealName() + "/" + user.getAccount());
            vo.setHeadIcon(user.getHeadIcon());
            List<UserRelationEntity> listByUserId =
                    userMap.get(user.getId()) != null ? userMap.get(user.getId()) : new ArrayList<>();
            StringJoiner joiner = new StringJoiner(",");
            for (UserRelationEntity relation : listByUserId) {
                StringJoiner name = new StringJoiner("/");
                PositionEntity position = serviceUtil.getPositionInfo(relation.getObjectId());
                if (position != null) {
                    OrganizeEntity organize = serviceUtil.getOrganizeInfo(position.getOrganizeId());
                    if (organize != null) {
                        List<String> organizeIdTree = new ArrayList<>(
                                Arrays.asList(organize.getOrganizeIdTree().split(",")));
                        List<OrganizeEntity> organizeList = serviceUtil.getOrganizeList(organizeIdTree);
                        for (String organizeId : organizeIdTree) {
                            organizeList.stream()
                                    .filter(e -> Objects.equals(e.getId(), organizeId))
                                    .findFirst()
                                    .ifPresent(entity -> name.add(entity.getFullName()));
                        }
                    }
                    List<String> positionIdTree = new ArrayList<>(
                            Arrays.asList(position.getPositionIdTree().split(",")));
                    List<PositionEntity> positionList = serviceUtil.getPosList(positionIdTree);
                    for (String positionId : positionIdTree) {
                        positionList.stream()
                                .filter(e -> Objects.equals(e.getId(), positionId))
                                .findFirst()
                                .ifPresent(entity -> name.add(entity.getFullName()));
                    }
                }
                joiner.add(name.toString());
            }
            vo.setOrganize(joiner.toString());
            list.add(vo);
        }
        return list;
    }
    
    /**
     * 处理数据传递，并存储在线程，后续保存数据库
     *
     * @param flowMethod 参数
     */
    public Map<String, Object> dataTransfer(FlowMethod flowMethod) throws WorkFlowException {
        List<TemplateNodeEntity> nodeEntityList = flowMethod.getNodeEntityList();
        FlowModel flowModel = flowMethod.getFlowModel();
        Map<String, Object> formData = flowModel.getFormData();
        TemplateNodeEntity globalEntity = nodeEntityList.stream()
                .filter(e -> ObjectUtil.equals(e.getNodeType(), NodeEnum.GLOBAL.getType()))
                .findFirst()
                .orElse(null);
        // 判断是否能数据传递
        if (null != globalEntity) {
            NodeModel global = JsonUtil.getJsonToBean(globalEntity.getNodeJson(), NodeModel.class);
            if (Boolean.FALSE.equals(global.getHasAloneConfigureForms())) {
                return formData;
            }
        }
        TemplateNodeEntity nodeEntity = flowMethod.getNodeEntity();
        NodeModel nodeModel = JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class);
        if (CollUtil.isEmpty(nodeModel.getAssignList())) {
            return formData;
        }
        TaskEntity taskEntity = flowMethod.getTaskEntity();
        String rejectDataId = taskEntity.getRejectDataId();
        //保存数据的表单
        String formId = nodeEntity.getFormId();
        String taskId = taskEntity.getId();
        boolean isAssign = flowMethod.getIsAssign();
        Map<String, Object> data = flowUtil.createOrUpdate(flowMethod);
        String resultNodeCode = flowMethod.getResultNodeCode();
        //判断是否是外部节点最后一个审批
        TemplateNodeEntity resultNode = nodeEntityList.stream()
                .filter(e -> Objects.equals(e.getNodeCode(), resultNodeCode))
                .findFirst()
                .orElse(null);
        if (resultNode != null && Objects.equals(resultNode.getNodeType(), NodeEnum.OUTSIDE.getType())
                && StringUtils.isNotEmpty(rejectDataId)) {
            return formData;
        }
        
        List<String> typeList = ImmutableList.of(NodeEnum.END.getType(), NodeEnum.SUB_FLOW.getType());
        if (isAssign) {
            boolean isWrite = !typeList.contains(nodeModel.getType());
            FlowContextHolder.addChildData(taskId, formId, data, new ArrayList<>(), isWrite);
        }
        return data;
    }
    
    /**
     * 删除表单数据
     *
     * @param taskList 实例主键
     */
    public void deleteFormData(List<TaskEntity> taskList) {
        if (taskList.isEmpty()) {
            return;
        }
        List<TemplateNodeEntity> nodeEntityList = new ArrayList<>();
        List<String> flowIds = taskList.stream().map(TaskEntity::getFlowId).collect(Collectors.toList());
        if (!flowIds.isEmpty()) {
            nodeEntityList = templateNodeMapper.getList(flowIds, null);
        }
        
        for (TaskEntity taskEntity : taskList) {
            List<String> formIds = nodeEntityList.stream()
                    .filter(e -> e.getFlowId().equals(taskEntity.getFlowId()) && StringUtils.isNotBlank(e.getFormId()))
                    .map(TemplateNodeEntity::getFormId)
                    .distinct()
                    .collect(Collectors.toList());
            for (String formId : formIds) {
                serviceUtil.deleteFormData(formId, taskEntity.getId());
            }
        }
    }
    
    /**
     * 获取下个节点
     *
     * @param deploymentId 部署id
     * @param nodeCode     节点编码
     * @param nodes        节点
     * @param nextList     返回数据
     */
    public List<String> getNextList(String deploymentId, String nodeCode, Map<String, NodeModel> nodes,
            List<String> nextList) throws WorkFlowException {
        NextOrPrevFo fo = new NextOrPrevFo();
        fo.setDeploymentId(deploymentId);
        fo.setTaskKey(nodeCode);
        List<FlowableNodeModel> nextModels = flowAbleUrl.getNext(fo);
        for (FlowableNodeModel next : nextModels) {
            
            NodeModel nodeModel = nodes.get(next.getId());
            if (null != nodeModel) {
                // 子流程、决策流往下递归
                List<String> typeList = new ArrayList<>();
                typeList.add(NodeEnum.SUB_FLOW.getType());
                typeList.addAll(NodeEnum.DECISION_PROCESS);
                if (typeList.contains(nodeModel.getType())) {
                    String nextCode = next.getId();
                    String groupId = nodeModel.getGroupId();
                    //嵌入决策流
                    if (StringUtils.isNotEmpty(groupId)) {
                        NodeModel decisonModel = nodes.values()
                                .stream()
                                .filter(e -> Objects.equals(groupId, e.getGroupId()) && Objects.equals(
                                        NodeEnum.DECISION_END.getType(), e.getType()))
                                .findFirst()
                                .orElse(null);
                        if (decisonModel != null) {
                            nextCode = decisonModel.getNodeId();
                        }
                    }
                    nextList.add(nextCode);
                    getNextList(deploymentId, nextCode, nodes, nextList);
                } else {
                    nextList.add(next.getId());
                }
            }
        }
        return nextList;
    }
    
    /**
     * 判断流程是否下架
     *
     * @param templateId 实例主键
     */
    public void checkTemplateHide(String templateId) throws WorkFlowException {
        TemplateEntity template = templateMapper.selectById(templateId);
        if (null != template) {
            List<Integer> templateStatus = ImmutableList.of(TemplateStatueEnum.UP.getCode(),
                    TemplateStatueEnum.DOWN_CONTINUE.getCode());
            if (!templateStatus.contains(template.getStatus())) {
                throw new WorkFlowException(MsgCode.WF140.get());
            }
        }
    }
    
    /**
     * 流程提交
     *
     * @param flowModel 参数
     */
    public void batchSaveOrSubmit(FlowModel flowModel) throws WorkFlowException {
        UserInfo userInfo = flowModel.getUserInfo();
        if (null == userInfo) {
            userInfo = UserProvider.getUser();
            flowModel.setUserInfo(userInfo);
        }
        
        String delegateUser = flowModel.getDelegateUser();
        if (StringUtils.isBlank(delegateUser)) {
            this.saveOrSubmit(flowModel);
        } else {
            FlowModel model = JsonUtil.getJsonToBean(flowModel, FlowModel.class);
            model.setDelegateUser(userInfo.getUserId());
            model.setUserId(delegateUser);
            UserEntity userEntity = serviceUtil.getUserInfo(delegateUser);
            if (null != userEntity) {
                UserInfo info = model.getUserInfo();
                info.setUserName(userEntity.getRealName());
                info.setUserAccount(userEntity.getAccount());
                info.setUserId(userEntity.getId());
                model.setUserInfo(info);
            }
            this.saveOrSubmit(model);
            // 赋值给原来的FlowModel
            BeanUtil.copyProperties(model, flowModel);
        }
        // 保存表单数据
        FlowContextHolder.deleteFormOperator();
        Map<String, Map<String, Object>> allData = FlowContextHolder.getAllData();
        Map<String, List<Map<String, Object>>> formOperates = FlowContextHolder.getFormOperates();
        List<String> writeIdList = FlowContextHolder.getWriteIdList();
        for (String idAll : writeIdList) {
            String[] idList = idAll.split(KingcmaioaConst.SIDE_MARK);
            List<Map<String, Object>> operates = formOperates.get(idAll);
            Map<String, Object> formData = allData.get(idAll);
            formData = formData == null ? new HashMap<>() : formData;
            String flowId = (String) formData.get(FlowFormConstant.FLOWID);
            FlowFormDataModel dataModel = new FlowFormDataModel();
            dataModel.setFormId(idList[1]);
            dataModel.setId(idList[0]);
            dataModel.setMap(formData);
            dataModel.setFormOperates(operates);
            dataModel.setFlowId(flowId);
            dataModel.setIsTransfer(true);
            serviceUtil.saveOrUpdateFormData(dataModel);
        }
        FlowContextHolder.clear();
    }
    
    /**
     * 提交或暂存
     *
     * @param flowModel 参数
     */
    public void saveOrSubmit(FlowModel flowModel) throws WorkFlowException {
        TemplateEntity templateEntity = null;
        
        //如果有实例用旧的流程版本
        if (StringUtils.isNotEmpty(flowModel.getId())) {
            TaskEntity task = taskMapper.selectById(flowModel.getId());
            if (task != null) {
                flowModel.setFlowId(task.getFlowId());
            }
        }
        
        TemplateJsonEntity jsonEntity = templateJsonMapper.selectById(flowModel.getFlowId());
        if (null == jsonEntity) {
            templateEntity = templateMapper.getInfo(flowModel.getFlowId());
            jsonEntity = templateJsonMapper.getInfo(templateEntity.getFlowId());
        } else {
            templateEntity = templateMapper.getInfo(jsonEntity.getTemplateId());
        }
        
        UserInfo userInfo = flowModel.getUserInfo();
        List<String> branchList = flowModel.getBranchList();
        
        // 获取节点
        List<TemplateNodeEntity> nodeEntityList = templateNodeMapper.getList(jsonEntity.getId());
        if (CollUtil.isEmpty(nodeEntityList)) {
            throw new WorkFlowException(MsgCode.WF076.get());
        }
        Map<String, NodeModel> nodes = new HashMap<>();
        for (TemplateNodeEntity nodeEntity : nodeEntityList) {
            nodes.put(nodeEntity.getNodeCode(), JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class));
        }
        
        flowModel.setJsonEntity(jsonEntity);
        TaskEntity entity = flowUtil.createEntity(flowModel, templateEntity, nodes);
        // 开始节点
        TemplateNodeEntity nodeEntity = nodeEntityList.stream()
                .filter(e -> Objects.equals(NodeEnum.START.getType(), e.getNodeType()))
                .findFirst()
                .orElse(null);
        if (null == nodeEntity) {
            throw new WorkFlowException(MsgCode.WF076.get());
        }
        String nodeCode = nodeEntity.getNodeCode();
        // 传递部署id、节点集合
        String deploymentId = jsonEntity.getFlowableId();
        flowModel.setDeploymentId(deploymentId);
        flowModel.setNodeEntityList(nodeEntityList);
        flowModel.setNodes(nodes);
        flowModel.setNodeEntity(nodeEntity);
        
        NodeModel nodeModel = JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class);
        // 表单主键
        String formId = nodeEntity.getFormId();
        
        Map<String, Object> data = flowModel.getFormData();
        data.put(FlowFormConstant.FLOWID, jsonEntity.getId());
        FlowMethod flowMethod = new FlowMethod();
        flowMethod.setDeploymentId(deploymentId);
        flowMethod.setNodeCode(nodeCode);
        flowMethod.setFormData(data);
        flowMethod.setNodes(nodes);
        flowMethod.setTaskEntity(entity);
        
        addTask(ImmutableList.of(entity.getId()));
        FlowFormDataModel model = new FlowFormDataModel();
        model.setFormId(formId);
        model.setId(entity.getId());
        model.setFormOperates(nodeModel.getFormOperates());
        model.setMap(flowModel.getFormData());
        model.setFlowId(jsonEntity.getId());
        
        if (ObjectUtil.equals(TaskStatusEnum.TO_BE_SUBMIT.getCode(), flowModel.getStatus())) {
            // 生成任务，保存表单数据
            if (Boolean.TRUE.equals(flowModel.getSubFlow())) {
                model.setIsTransfer(true);
            }
            // 菜单入口、编辑
            if (Objects.equals(FlowNature.MENU_FLOW, flowModel.getIsFlow())) {
                serviceUtil.saveOrUpdateFormData(model);
                entity.setLastModifyTime(new Date());
                entity.setLastModifyUserId(null != userInfo ? userInfo.getUserId() : UserProvider.getLoginUserId());
                taskMapper.updateById(entity);
                flowModel.setTaskEntity(entity);
                return;
            }
            
            if (StringUtils.isEmpty(flowModel.getId())) {
                entity.setStatus(TaskStatusEnum.TO_BE_SUBMIT.getCode());
                if (taskMapper.insert(entity) > 0) {
                    // 保存表单数据
                    serviceUtil.saveOrUpdateFormData(model);
                }
            } else {
                // 我发起的暂存 直接修改表单数据
                serviceUtil.saveOrUpdateFormData(model);
            }
            flowModel.setTaskEntity(entity);
        } else if (ObjectUtil.equals(TaskStatusEnum.RUNNING.getCode(), flowModel.getStatus())) {
            // 退回到发起
            if (null != entity.getRejectDataId()) {
                serviceUtil.saveOrUpdateFormData(model);
                RejectDataEntity rejectData = rejectDataMapper.getInfo(entity.getRejectDataId());
                String taskJson = rejectData.getTaskJson();
                
                TaskEntity srcTask = JsonUtil.getJsonToBean(taskJson, TaskEntity.class);
                srcTask.setRejectDataId(rejectData.getId());
                
                OperatorEntity operator = new OperatorEntity();
                operator.setNodeCode(rejectData.getNodeCode());
                
                flowModel.setOperatorEntity(operator);
                flowModel.setTaskEntity(srcTask);
                handleRejectData(flowModel);
                
                // 记录
                flowMethod.setFlowModel(flowModel);
                flowMethod.setType(RecordEnum.SUBMIT.getCode());
                OperatorEntity operatorEntity = new OperatorEntity();
                operatorEntity.setNodeCode(nodeEntity.getNodeCode());
                operatorEntity.setNodeName(nodeModel.getNodeName());
                operatorEntity.setTaskId(entity.getId());
                if (StringUtils.isNotBlank(flowModel.getUserId())) {
                    flowMethod.setHandId(flowModel.getUserId());
                }
                flowMethod.setOperatorEntity(operatorEntity);
                recordMapper.createRecord(flowMethod);
                
                return;
            }
            
            boolean isFreeNode = nodes.values().stream().anyMatch(e -> Boolean.TRUE.equals(e.getFreeNode()));
            if ((ObjectUtil.isEmpty(entity.getStatus()) || Objects.equals(entity.getStatus(),
                    TaskStatusEnum.TO_BE_SUBMIT.getCode())) && isFreeNode) {
                boolean isParameter = flowModel.getFreeFlowConfig() != null;
                FreeModel freeParameter = isParameter ? flowModel.getFreeFlowConfig() : new FreeModel();
                String nodeCodeName = nodes.values()
                        .stream()
                        .filter(e -> Objects.equals(NodeEnum.APPROVER.getType(), e.getType()))
                        .map(NodeModel::getNodeId)
                        .collect(Collectors.joining(","));
                
                TemplateJsonEntity freedJsonEntity = flowUtil.freeNode(entity, freeParameter, nodeCodeName, true);
                
                String freeDeploymentId = freedJsonEntity.getFlowableId();
                String flowId = freedJsonEntity.getId();
                
                List<TemplateNodeEntity> freedNodeList = templateNodeMapper.getList(flowId);
                
                for (TemplateNodeEntity node : freedNodeList) {
                    nodes.put(node.getNodeCode(), JsonUtil.getJsonToBean(node.getNodeJson(), NodeModel.class));
                }
                
                model.setFlowId(flowId);
                
                flowModel.setJsonEntity(freedJsonEntity);
                flowModel.setDeploymentId(freeDeploymentId);
                flowModel.setNodeEntityList(freedNodeList);
                flowModel.setNodes(nodes);
                
                flowMethod.setDeploymentId(freeDeploymentId);
                flowMethod.setNodes(nodes);
            }
            
            // 判断条件
            flowUtil.getGlobalParam(entity, nodes.get(nodeCode), nodes.get(NodeEnum.GLOBAL.getType()),
                    flowModel.getFormData());
            Map<String, Boolean> resMap = new HashMap<>();
            if (branchList.isEmpty()) {
                // 全是false，说明没有分支可走
                resMap.putAll(conditionUtil.handleCondition(flowMethod));
            } else {
                // 选择分支的处理
                resMap.putAll(conditionUtil.getForBranch(flowMethod, branchList));
            }
            
            // 引擎启动的变量
            Map<String, Object> variables = new HashMap<>(resMap);
            // 生成引擎实例
            String instanceId = entity.getInstanceId();
            if (entity.getInstanceId() == null) {
                taskLineMapper.create(entity.getId(), resMap);
                instanceId = flowAbleUrl.startInstance(flowModel.getDeploymentId(), variables);
                entity.setInstanceId(instanceId);
            }
            entity.setEngineType(1);
            entity.setStatus(TaskStatusEnum.RUNNING.getCode());
            entity.setStartTime(new Date());
            if (isFreeNode) {
                entity.setFreeCode(flowAbleUrl.getCurrentTask(instanceId)
                        .stream()
                        .map(FlowableTaskModel::getTaskKey)
                        .collect(Collectors.joining(",")));
            }
            // 生成任务
            try {
                TaskEntity task = taskMapper.selectById(entity.getId());
                taskMapper.insertOrUpdate(entity);
                flowModel.setTaskEntity(entity);
                serviceUtil.saveOrUpdateFormData(model);
                data = serviceUtil.infoData(formId, entity.getId());
                // 表单数据存储
                data.put(FlowFormConstant.FLOWID, model.getId());
                FlowContextHolder.addChildData(entity.getId(), nodeEntity.getFormId(), data,
                        nodeModel.getFormOperates(), false);
                flowModel.setFormData(data);
                // 流程参数
                NodeModel global = nodes.get(NodeEnum.GLOBAL.getType());
                flowUtil.updateGlobalParam(entity, nodeModel, global, flowModel.getFormData());
                flowModel.setEventStatus(EventEnum.INIT.getStatus());
                addEvent(flowModel);
                //委托消息
                if (task == null) {
                    msgUtil.delegateOperateMsg(entity, new OperatorEntity(), true);
                }
                // 记录
                flowMethod.setFlowModel(flowModel);
                flowMethod.setType(RecordEnum.SUBMIT.getCode());
                OperatorEntity operatorEntity = new OperatorEntity();
                operatorEntity.setNodeCode(nodeEntity.getNodeCode());
                operatorEntity.setNodeName(nodeModel.getNodeName());
                operatorEntity.setTaskId(entity.getId());
                if (StringUtils.isNotBlank(flowModel.getUserId())) {
                    flowMethod.setHandId(flowModel.getUserId());
                }
                operatorEntity.setHandleTime(entity.getStartTime());
                flowMethod.setOperatorEntity(operatorEntity);
                recordMapper.createRecord(flowMethod);
                // 节点记录
                NodeRecordModel nodeRecordModel = new NodeRecordModel();
                nodeRecordModel.setTaskId(entity.getId());
                nodeRecordModel.setNodeCode(nodeEntity.getNodeCode());
                nodeRecordModel.setNodeName(nodeModel.getNodeName());
                nodeRecordModel.setNodeStatus(NodeStateEnum.SUBMIT.getCode());
                nodeRecordMapper.create(nodeRecordModel);
                
                // 保存候选人、异常人
                flowUtil.create(flowModel, entity.getId(), flowModel.getNodeEntityList(), null);
                // 保存发起用户信息
                flowUtil.createLaunchUser(entity.getId(), entity.getCreatorUserId());
                
                // 生成经办
                List<OperatorEntity> operatorEntities = handleOperator(flowModel);
                
                // 系统审批
                systemAudit();
                // 消息
                FlowMsgModel flowMsgModel = new FlowMsgModel();
                flowMsgModel.setNodeList(flowModel.getNodeEntityList());
                flowMsgModel.setTaskEntity(entity);
                flowMsgModel.setUserInfo(flowModel.getUserInfo());
                flowMsgModel.setOperatorList(operatorEntities);
                flowMsgModel.setFormData(FlowContextHolder.getAllData());
                msgUtil.message(flowMsgModel);
                
            } catch (WorkFlowException e) {
                // 异常，手动删除实例
                flowAbleUrl.deleteInstance(instanceId, "submitException");
                throw e;
            }
        }
    }
    
    /**
     * 验证候选人
     *
     * @param id 代办id
     * @param fo 参数
     */
    public CandidateCheckVo checkCandidates(String id, CandidateCheckFo fo) throws WorkFlowException {
        CandidateCheckVo vo = new CandidateCheckVo();
        
        String flowId = fo.getFlowId();
        String nodeCode = null;
        Map<String, Object> formData = fo.getFormData();
        String taskId = fo.getId();
        
        TemplateEntity template;
        TemplateJsonEntity jsonEntity = templateJsonMapper.selectById(flowId);
        if (null == jsonEntity) {
            template = templateMapper.getInfo(flowId);
            jsonEntity = templateJsonMapper.getInfo(template.getFlowId());
        } else {
            template = templateMapper.getInfo(jsonEntity.getTemplateId());
        }
        if (ObjectUtil.equals(id, FlowNature.PARENT_ID)) {
            if (!ObjectUtil.equals(template.getStatus(), TemplateStatueEnum.UP.getCode())) {
                throw new WorkFlowException(MsgCode.WF140.get());
            }
        } else {
            List<Integer> templateStatus = ImmutableList.of(TemplateStatueEnum.UP.getCode(),
                    TemplateStatueEnum.DOWN_CONTINUE.getCode());
            if (!templateStatus.contains(template.getStatus())) {
                throw new WorkFlowException(MsgCode.WF140.get());
            }
        }
        if (StringUtils.isNotBlank(fo.getDelegateUser())) {
            List<String> launchPermission = serviceUtil.getPermission(fo.getDelegateUser());
            if (ObjectUtil.equals(template.getVisibleType(), FlowNature.AUTHORITY) && !launchPermission.contains(
                    template.getId())) {
                throw new WorkFlowException(MsgCode.WF129.get());
            }
        }
        
        List<TemplateNodeEntity> nodeEntities = templateNodeMapper.getList(jsonEntity.getId());
        
        Map<String, NodeModel> nodes = new HashMap<>();
        for (TemplateNodeEntity nodeEntity : nodeEntities) {
            nodes.put(nodeEntity.getNodeCode(), JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class));
        }
        NodeModel global = nodes.get(NodeEnum.GLOBAL.getType());
        
        TemplateNodeEntity currentNode;
        OperatorEntity operatorEntity = new OperatorEntity();
        // 默认获取开始节点编码
        if (Objects.equals(id, FlowNature.PARENT_ID)) {
            List<String> prevList = new ArrayList<>();
            if (StringUtils.isNotEmpty(fo.getNodeCode())) {
                NextOrPrevFo prev = new NextOrPrevFo();
                prev.setDeploymentId(jsonEntity.getFlowableId());
                prev.setTaskKey(fo.getNodeCode());
                prevList.addAll(flowAbleUrl.getPrev(prev));
            } else {
                nodeEntities.stream()
                        .filter(e -> Objects.equals(NodeEnum.START.getType(), e.getNodeType()))
                        .findFirst()
                        .ifPresent(t -> prevList.add(t.getNodeCode()));
            }
            currentNode = nodeEntities.stream()
                    .filter(e -> prevList.contains(e.getNodeCode()))
                    .findFirst()
                    .orElse(null);
        } else {
            operatorEntity = operatorMapper.getInfo(id);
            if (operatorEntity == null) {
                throw new WorkFlowException(MsgCode.FA001.get());
            }
            // 加签的经办无需选择候选人
            if (!ObjectUtil.equals(operatorEntity.getParentId(), FlowNature.PARENT_ID)) {
                return vo;
            }
            String finalNodeCode = operatorEntity.getNodeCode();
            currentNode = nodeEntities.stream()
                    .filter(e -> Objects.equals(finalNodeCode, e.getNodeCode()))
                    .findFirst()
                    .orElse(null);
            taskId = operatorEntity.getTaskId();
        }
        RevokeEntity revokeEntity = revokeMapper.getRevokeTask(taskId);
        if (null != revokeEntity) {
            return vo;
        }
        if (null == currentNode) {
            throw new WorkFlowException(MsgCode.WF076.get());
        }
        nodeCode = currentNode.getNodeCode();
        NodeModel currentNodeModel = nodes.get(nodeCode);
        
        UserInfo userInfo = UserProvider.getUser();
        // 判断条件
        TaskEntity taskEntity = taskMapper.selectById(taskId);
        if (taskEntity == null) {
            FlowModel flowModel = new FlowModel();
            flowModel.setFlowId(flowId);
            flowModel.setFormData(formData);
            flowModel.setDelegateUser(fo.getDelegateUser());
            flowModel.setUserInfo(userInfo);
            flowModel.setJsonEntity(jsonEntity);
            taskEntity = flowUtil.createEntity(flowModel, template, nodes);
            taskEntity.setStatus(TaskStatusEnum.TO_BE_SUBMIT.getCode());
        }
        if (ObjectUtil.isNotEmpty(taskEntity.getRejectDataId())) {
            return vo;
        }
        flowUtil.getGlobalParam(taskEntity, nodes.get(nodeCode), nodes.get(NodeEnum.GLOBAL.getType()), formData);
        FlowMethod flowMethod = new FlowMethod();
        flowMethod.setDeploymentId(jsonEntity.getFlowableId());
        flowMethod.setNodeCode(nodeCode);
        flowMethod.setFormData(formData);
        flowMethod.setNodes(nodes);
        flowMethod.setTaskEntity(taskEntity);
        flowMethod.setUserInfo(userInfo);
        flowMethod.setAuditFlag(true);
        
        boolean isBranch = flowUtil.checkBranch(currentNodeModel);
        boolean isFree = flowUtil.checkFree(currentNodeModel);
        
        //下一个节点
        NextOrPrevFo nextOrPrevFo = new NextOrPrevFo();
        nextOrPrevFo.setDeploymentId(jsonEntity.getFlowableId());
        nextOrPrevFo.setTaskKey(currentNode.getNodeCode());
        List<FlowableNodeModel> nextModels = flowAbleUrl.getNext(nextOrPrevFo);
        List<String> nextCodes = nextModels.stream().map(FlowableNodeModel::getId).collect(Collectors.toList());
        //赋值
        operatorEntity.setHandleStatus(fo.getHandleStatus());
        flowMethod.setOperatorEntity(operatorEntity);
        flowMethod.setNodeModel(currentNodeModel);
        flowMethod.setHandleStatus(fo.getHandleStatus());
        // 判断比例
        boolean auditRes = checkAudit(flowMethod);
        // 拒绝 且 配置拒绝不允许继续流转 直接返回
        if (Boolean.FALSE.equals(global.getHasContinueAfterReject()) && ObjectUtil.equals(flowMethod.getHandleStatus(),
                FlowNature.REJECT_COMPLETION)) {
            return vo;
        }
        
        if (!auditRes) {
            if (isBranch && CollUtil.isNotEmpty(nextCodes)) {
                candidatesMapper.deleteByCodes(taskId, nextCodes);
            }
            
            //自由节点、选择分支不是最后一个
            if (isBranch || (isFree && currentNodeModel.getApprovalNumber() > 1)) {
                return vo;
            }
        }
        
        Map<String, Boolean> resMap = new HashMap<>();
        try {
            //自由节点排除
            resMap.putAll(conditionUtil.handleCondition(flowMethod));
        } catch (WorkFlowException e) {
            if (!isFree) {
                throw e;
            }
        }
        List<CandidateListModel> list = new ArrayList<>();
        List<String> typeList = ImmutableList.of(NodeEnum.EVENT_TRIGGER.getType(), NodeEnum.TIME_TRIGGER.getType(),
                NodeEnum.NOTICE_TRIGGER.getType(), NodeEnum.WEBHOOK_TRIGGER.getType(), NodeEnum.TRIGGER.getType());
        List<String> connectList = global.getConnectList();
        List<String> flows = flowMethod.getOutgoingFlows();
        // 根据true的分支获取节点
        for (String key : flows) {
            boolean isConnect = !connectList.contains(key) || !Boolean.TRUE.equals(resMap.get(key));
            // 获取连接线的目标节点
            List<String> nodeKey = flowAbleUrl.getTaskKeyAfterFlow(jsonEntity.getFlowableId(), key);
            String code = CollUtil.isNotEmpty(nodeKey) ? nodeKey.get(0) : "";
            NodeModel nodeModel = nodes.get(code);
            String nodeType = nodeModel != null ? nodeModel.getType() : "";
            boolean isType = StringUtils.isEmpty(code) || nodeModel == null || typeList.contains(nodeType);
            if (isConnect || isType) {
                continue;
            }
            
            //处理全局的数据传递
            Map<String, Object> dataMap = new HashMap<>();
            for (Map.Entry<String, Object> object : formData.entrySet()) {
                String dataKey = object.getKey();
                dataMap.put(dataKey, formData.get(dataKey));
                dataMap.put(dataKey + FlowNature.FORM_FIELD_SUFFIX, formData.get(dataKey));
            }
            FlowMethod jsonToBean = JsonUtil.getJsonToBean(flowMethod, FlowMethod.class);
            jsonToBean.setNodeModel(nodeModel);
            jsonToBean.setNodeEntityList(nodeEntities);
            jsonToBean.setDeploymentId(jsonEntity.getFlowableId());
            List<Assign> assignList = nodeModel.getAssignList()
                    .stream()
                    .filter(t -> t.getNodeId().equals(currentNode.getNodeCode()))
                    .collect(Collectors.toList());
            Map<String, Object> nodeDataAll = flowUtil.formData(dataMap, assignList, taskEntity, jsonToBean);
            flowUtil.getGlobalParam(taskEntity, nodeModel, nodes.get(NodeEnum.GLOBAL.getType()), nodeDataAll);
            operatorEntity.setHandleId(StringUtils.isEmpty(operatorEntity.getHandleId()) ? taskEntity.getCreatorUserId()
                    : operatorEntity.getHandleId());
            jsonToBean.setNodeEntityList(nodeEntities);
            jsonToBean.setNodeEntity(nodeEntities.stream()
                    .filter(t -> t.getNodeCode().equals(nodeKey.get(0)))
                    .findFirst()
                    .orElse(new TemplateNodeEntity()));
            FlowModel flowModel = new FlowModel();
            flowModel.setOperatorEntity(operatorEntity);
            flowModel.setDeploymentId(jsonEntity.getFlowableId());
            flowModel.setFormData(nodeDataAll);
            jsonToBean.setFlowModel(flowModel);
            getCandidateListModel(jsonToBean, list);
            List<String> nextTypeList = ImmutableList.of(NodeEnum.SUB_FLOW.getType());
            if (nextTypeList.contains(nodeModel.getType())) {
                // 判断子流程，获取审批节点
                jsonToBean.setNodeCode(nodeModel.getNodeId());
                jsonToBean.setNextSubFlow(true);
                List<NodeModel> nextApprover = getNextApprover(jsonToBean);
                for (NodeModel node : nextApprover) {
                    List<Assign> nodeAssignList = node.getAssignList()
                            .stream()
                            .filter(t -> t.getNodeId().equals(currentNode.getNodeCode()))
                            .collect(Collectors.toList());
                    flowModel.setFormData(flowUtil.formData(dataMap, nodeAssignList, taskEntity, jsonToBean));
                    flowUtil.getGlobalParam(taskEntity, node, nodes.get(NodeEnum.GLOBAL.getType()), nodeDataAll);
                    jsonToBean.setNodeModel(node);
                    jsonToBean.setNodeEntity(nodeEntities.stream()
                            .filter(t -> t.getNodeCode().equals(node.getNodeId()))
                            .findFirst()
                            .orElse(new TemplateNodeEntity()));
                    getCandidateListModel(jsonToBean, list);
                }
            }
        }
        // 获取已选择的候选人
        Integer counterSign = currentNodeModel.getCounterSign();
        if (StringUtils.isNotBlank(taskId) && !ObjectUtil.equals(counterSign, FlowNature.FIXED_APPROVER)) {
            for (CandidateListModel model : list) {
                List<CandidatesEntity> candidates = candidatesMapper.getList(taskId, model.getNodeCode());
                String candidateStr = candidates.stream()
                        .map(CandidatesEntity::getCandidates)
                        .collect(Collectors.joining(","));
                if (StringUtils.isNotEmpty(candidateStr)) {
                    List<String> selected = new ArrayList<>();
                    List<String> userIds = Arrays.stream(candidateStr.split(","))
                            .distinct()
                            .collect(Collectors.toList());
                    List<UserEntity> userList = serviceUtil.getUserName(userIds);
                    for (UserEntity user : userList) {
                        selected.add(user.getRealName() + "/" + user.getAccount());
                    }
                    model.setSelected(String.join(";", selected));
                }
            }
        }
        if (isBranch) {
            vo.setType(CandidateEnum.BRANCH.getType());
            for (CandidateListModel model : list) {
                model.setIsBranchFlow(true);
            }
        } else {
            list.stream()
                    .filter(e -> ObjectUtil.equals(e.getIsCandidates(), true))
                    .findFirst()
                    .ifPresent(listModel -> vo.setType(CandidateEnum.CANDIDATE.getType()));
        }
        
        //自由节点
        boolean isFreeCode = isFree && currentNodeModel.getApprovalNumber() > 1;
        vo.setIsFreeCode(isFreeCode);
        if (isFreeCode) {
            vo.setOneSelfEndApproval(currentNodeModel.getOneSelfEndApproval());
        }
        vo.setList(list);
        return vo;
    }
    
    /**
     * 候选人用户
     *
     * @param list       节点数据
     * @param flowMethod 参数
     */
    public void getCandidateListModel(FlowMethod flowMethod, List<CandidateListModel> list) throws WorkFlowException {
        NodeModel nodeModel = flowMethod.getNodeModel();
        CandidateListModel listModel = list.stream()
                .filter(e -> ObjectUtil.equals(nodeModel.getNodeId(), e.getNodeCode()))
                .findFirst()
                .orElse(null);
        if (null != listModel) {
            return;
        }
        CandidateListModel model = new CandidateListModel();
        model.setNodeCode(nodeModel.getNodeId());
        model.setNodeName(nodeModel.getNodeName());
        boolean isCandidate = nodeModel.getIsCandidates();
        model.setIsCandidates(isCandidate);
        if (isCandidate) {
            List<String> userIds = flowUtil.userListAll(flowMethod);
            List<UserEntity> users = serviceUtil.getUserName(userIds, true);
            model.setHasCandidates(!users.isEmpty());
            model.setSelectIdList(users.stream().map(UserEntity::getId).collect(Collectors.toList()));
        }
        list.add(model);
    }
    
    //-------------------------------circulateUtil------------------------------------------------------------
    
    /**
     * 抄送用户
     *
     * @param flowMethod 参数
     */
    public List<CirculateEntity> circulateList(FlowMethod flowMethod, RevokeEntity revokeEntity)
            throws WorkFlowException {
        FlowModel flowModel = flowMethod.getFlowModel();
        List<CirculateEntity> circulateList = new ArrayList<>();
        TaskEntity task = flowMethod.getTaskEntity();
        OperatorEntity operator = flowMethod.getOperatorEntity();
        TemplateNodeEntity nodeEntity = flowMethod.getNodeEntity();
        NodeModel nodeModel = JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class);
        List<String> userIdAll = new ArrayList<>();
        //附加规则
        if (!ObjectUtil.equals(flowMethod.getType(), RecordEnum.REJECT.getCode())) {
            userIdAll = serviceUtil.getUserListAll(nodeModel.getCirculateUser());
            flowUtil.rule(userIdAll, revokeEntity != null ? revokeEntity.getTaskId() : task.getId(),
                    nodeModel.getExtraCopyRule());
            //抄送自己
            if (Boolean.TRUE.equals(nodeModel.getIsInitiatorCopy())) {
                userIdAll.add(task.getCreatorUserId());
            }
            //抄送表单变量
            if (Boolean.TRUE.equals(nodeModel.getIsFormFieldCopy())) {
                flowMethod.setIsAssign(false);
                Map<String, Object> dataAll = flowUtil.createOrUpdate(flowMethod);
                Object data = dataAll.get(nodeModel.getCopyFormField() + FlowNature.FORM_FIELD_SUFFIX);
                if (data != null) {
                    List<String> list = new ArrayList<>();
                    try {
                        list.addAll(JsonUtil.getJsonToList(String.valueOf(data), String.class));
                    } catch (Exception e) {
                        e.getStackTrace();
                    }
                    if (data instanceof List) {
                        list.addAll((List) data);
                    } else {
                        list.addAll(Arrays.asList(String.valueOf(data).split(",")));
                    }
                    List<String> id = new ArrayList<>();
                    for (String s : list) {
                        id.add(s.split("--")[0]);
                    }
                    List<UserRelationEntity> listByObjectIdAll = serviceUtil.getListByObjectIdAll(id);
                    List<String> userList = serviceUtil.getUserListAll(list);
                    List<String> userPosition = listByObjectIdAll.stream()
                            .map(UserRelationEntity::getUserId)
                            .collect(Collectors.toList());
                    List<String> handleIdAll = new ArrayList<>();
                    handleIdAll.addAll(userPosition);
                    handleIdAll.addAll(id);
                    handleIdAll.addAll(userList);
                    userIdAll.addAll(handleIdAll);
                }
            }
        }
        //指定传阅人
        userIdAll.addAll(Arrays.asList(
                StringUtils.isNotEmpty(flowModel.getCopyIds()) ? flowModel.getCopyIds().split(",") : new String[] {}));
        //获取最新用户
        List<UserEntity> userList = serviceUtil.getUserName(userIdAll, true);
        List<String> userIdList = circulateMapper.getNodeList(operator.getTaskId(), operator.getNodeId())
                .stream()
                .map(CirculateEntity::getUserId)
                .collect(Collectors.toList());
        for (UserEntity userEntity : userList) {
            if (userIdList.contains(userEntity.getId())) {
                continue;
            }
            CirculateEntity circulate = new CirculateEntity();
            circulate.setId(RandomUtil.uuId());
            circulate.setUserId(userEntity.getId());
            circulate.setNodeCode(nodeModel.getNodeId());
            circulate.setNodeName(nodeModel.getNodeName());
            circulate.setTaskId(task.getId());
            circulate.setCirculateRead(FlowNature.UNREAD);
            circulate.setOperatorId(operator.getId());
            circulate.setNodeId(operator.getNodeId());
            circulate.setCreatorTime(new Date());
            circulateList.add(circulate);
        }
        circulateMapper.insert(circulateList);
        return circulateList;
    }
    
    //-------------------------------triggerUtil------------------------------------------------------------
    
    /**
     * 获取任务流程数据
     *
     * @param fo 参数
     */
    public List<TriggerDataModel> getTriggerDataModel(TriggerDataFo fo) {
        String modelId = fo.getModelId();
        Integer trigger = fo.getTrigger();
        List<String> dataId = fo.getDataId();
        List<Map<String, Object>> dataMap = fo.getDataMap();
        List<String> updateFields = fo.getUpdateFields();
        List<TriggerDataModel> res = new ArrayList<>();
        Map<String, NodeModel> triggerMap = this.getTriggerNode(modelId, trigger);
        if (CollUtil.isNotEmpty(triggerMap)) {
            for (Map.Entry<String, NodeModel> stringNodeModelEntry : triggerMap.entrySet()) {
                String key = stringNodeModelEntry.getKey();
                
                NodeModel nodeModel = triggerMap.get(key);
                
                // 判断指定字段修改
                boolean isCheckUpdateField = this.checkUpdateField(trigger, nodeModel, updateFields);
                //是否有数据
                boolean isData = CollUtil.isNotEmpty(dataMap);
                if (isData || isCheckUpdateField) {
                    if (isData) {
                        TriggerDataModel model = new TriggerDataModel();
                        model.setData(JsonUtil.getObjectToString(dataMap));
                        model.setFlowId(key);
                        res.add(model);
                    }
                    continue;
                }
                ExecuteModel model = new ExecuteModel();
                model.setNodeModel(nodeModel);
                List<Map<String, Object>> dataList = this.getDataList(model, new HashMap<>(), dataId);
                if (!dataList.isEmpty()) {
                    TriggerDataModel dataModel = new TriggerDataModel();
                    dataModel.setData(JsonUtil.getObjectToString(dataList));
                    dataModel.setFlowId(key);
                    res.add(dataModel);
                }
                
            }
        }
        return res;
    }
    
    /**
     * true表示 指定字段没有发生修改
     *
     * @param trigger      类型
     * @param nodeModel    节点
     * @param updateFields 更新字段
     */
    public boolean checkUpdateField(Integer trigger, NodeModel nodeModel, List<String> updateFields) {
        List<String> updateFieldList = nodeModel.getUpdateFieldList();
        if (CollUtil.isEmpty(updateFieldList)) {
            return false;
        }
        if (ObjectUtil.equals(nodeModel.getType(), NodeEnum.EVENT_TRIGGER.getType()) && ObjectUtil.equals(trigger, 2)) {
            // 任意字段发生修改，结果集合为空 说明指定字段（updateFieldList）不存在发生修改的字段（updateFields）中
            List<String> list = updateFieldList.stream().filter(updateFields::contains).collect(Collectors.toList());
            return CollUtil.isEmpty(list);
        }
        return false;
    }
    
    /**
     * 返回触发类型相同的流程数据
     *
     * @param trigger 类型
     * @param formId  表单id
     */
    public Map<String, NodeModel> getTriggerNode(String formId, Integer trigger) {
        QueryWrapper<TemplateNodeEntity> queryWrapper = new QueryWrapper<>();
        List<String> typeList = ImmutableList.of(NodeEnum.EVENT_TRIGGER.getType());
        queryWrapper.lambda().in(TemplateNodeEntity::getNodeType, typeList).eq(TemplateNodeEntity::getFormId, formId);
        List<TemplateNodeEntity> nodeEntityList = templateNodeMapper.selectList(queryWrapper);
        
        List<String> flowIds = new ArrayList<>();
        for (TemplateNodeEntity nodeEntity : nodeEntityList) {
            NodeModel nodeModel = JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class);
            if (ObjectUtil.equals(nodeModel.getTriggerFormEvent(), trigger)) {
                flowIds.add(nodeEntity.getFlowId());
            }
        }
        flowIds = flowIds.stream().distinct().collect(Collectors.toList());
        
        // 获取启用的任务流程id，用于过滤节点
        List<String> filterFlowIds = new ArrayList<>();
        if (CollUtil.isNotEmpty(flowIds)) {
            QueryWrapper<TemplateEntity> wrapper = new QueryWrapper<>();
            wrapper.lambda().in(TemplateEntity::getFlowId, flowIds).eq(TemplateEntity::getType, FlowNature.QUEST);
            List<TemplateEntity> templateList = templateMapper.selectList(wrapper);
            filterFlowIds = templateList.stream().map(TemplateEntity::getFlowId).collect(Collectors.toList());
        }
        
        // Map<flowId, 触发节点>
        Map<String, NodeModel> map = new HashMap<>();
        for (String flowId : filterFlowIds) {
            nodeEntityList.stream()
                    .filter(e -> ObjectUtil.equals(e.getFlowId(), flowId))
                    .findFirst()
                    .ifPresent(nodeEntity -> map.put(flowId,
                            JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class)));
        }
        return map;
    }
    
    /**
     * 定时触发
     *
     * @param triggerModel 参数
     */
    public void handleTimeTrigger(TriggerModel triggerModel) throws WorkFlowException {
        String flowId = triggerModel.getId();
        UserInfo userInfo = triggerModel.getUserInfo();
        
        List<TemplateNodeEntity> nodeEntityList = templateNodeMapper.getList(flowId);
        TemplateNodeEntity timeTrigger = nodeEntityList.stream()
                .filter(e -> ObjectUtil.equals(e.getNodeType(), NodeEnum.TIME_TRIGGER.getType()))
                .findFirst()
                .orElse(null);
        if (null == timeTrigger) {
            return;
        }
        
        ExecuteModel model = new ExecuteModel();
        model.setFlowId(flowId);
        FlowModel flowModel = new FlowModel();
        flowModel.setUserInfo(userInfo);
        model.setFlowModel(flowModel);
        this.execute(model);
    }
    
    /**
     * 执行
     *
     * @param model 参数
     */
    public void execute(ExecuteModel model) throws WorkFlowException {
        Boolean nodeRetry = model.getNodeRetry();
        String flowId = model.getFlowId();
        List<Map<String, Object>> dataList = model.getDataList();
        String parentId = model.getParentId();
        TemplateJsonEntity jsonEntity = templateJsonMapper.selectById(flowId);
        if (null != jsonEntity) {
            TemplateEntity template = templateMapper.selectById(jsonEntity.getTemplateId());
            if (template == null) {
                return;
            }
            if (model.getTaskId() == null && !ObjectUtil.equals(template.getStatus(),
                    TemplateStatueEnum.UP.getCode())) {
                return;
            }
            TaskEntity taskEntity =
                    StringUtils.isNotEmpty(model.getTaskId()) ? taskMapper.selectById(model.getTaskId()) : null;
            if (taskEntity != null) {
                model.setTaskEntity(taskEntity);
            }
            model.setDeploymentId(jsonEntity.getFlowableId());
            // 重试判断
            TriggerTaskEntity parentTask = triggerTaskMapper.selectById(parentId);
            boolean isParentId = parentTask != null;
            
            Map<String, NodeModel> nodes = new HashMap<>();
            List<TemplateNodeEntity> nodeEntityList = templateNodeMapper.getList(flowId);
            for (TemplateNodeEntity nodeEntity : nodeEntityList) {
                nodes.put(nodeEntity.getNodeCode(), JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class));
            }
            model.setNodes(nodes);
            if (Boolean.FALSE.equals(nodeRetry)) {
                // 保存触发任务
                TriggerTaskEntity entity = new TriggerTaskEntity();
                entity.setId(RandomUtil.uuId());
                entity.setFullName(template.getFullName());
                entity.setParentId(isParentId ? parentTask.getId() : parentId);
                entity.setParentTime(isParentId ? parentTask.getStartTime() : null);
                entity.setFlowId(flowId);
                entity.setStartTime(new Date());
                entity.setData(
                        JSONUtil.parse(dataList, JSONConfig.create().setIgnoreNullValue(false)).toStringPretty());
                entity.setStatus(TaskStatusEnum.RUNNING.getCode());
                entity.setTaskId(StringUtils.isNotEmpty(model.getTaskId()) ? model.getTaskId() : null);
                entity.setNodeCode(StringUtils.isNotEmpty(model.getNodeCode()) ? model.getNodeCode() : null);
                entity.setNodeId(StringUtils.isNotEmpty(model.getNodeId()) ? model.getNodeId() : null);
                
                model.setTriggerTask(entity);
                
                String deploymentId = jsonEntity.getFlowableId();
                String instanceId = model.getInstanceId();
                //公有变量
                NodeModel global = nodes.get(NodeEnum.GLOBAL.getType());
                Map<String, Object> decisionData = model.getDecisionData();
                //决策流入参数据
                Map<String, Object> startData = new LinkedHashMap<>();
                for (Map.Entry<String, Object> object : decisionData.entrySet()) {
                    String key = object.getKey();
                    Object value = object.getValue();
                    if (key.contains("|" + FieldEnum.FIELD.getCode())) {
                        startData.put(key.replace("|" + FieldEnum.FIELD.getCode(), ""), value);
                    }
                }
                TemplateNodeEntity start = nodeEntityList.stream()
                        .filter(e -> ObjectUtil.equals(e.getNodeType(), NodeEnum.START.getType()))
                        .findFirst()
                        .orElse(new TemplateNodeEntity());
                
                if (global != null) {
                    TaskEntity task = model.getTaskEntity() != null ? model.getTaskEntity() : new TaskEntity();
                    RecordEntity recordEntity = new RecordEntity();
                    recordEntity.setNodeCode(start.getNodeCode());
                    if (StringUtils.isNotEmpty(model.getTriggerKey())) {
                        recordEntity.setNodeCode(model.getTriggerKey());
                    }
                    
                    Map<String, Object> data = new HashMap<>(
                            flowUtil.variableData(task, recordEntity, start.getFormId()));
                    
                    List<String> idList = global.getPublicParameterList()
                            .stream()
                            .map(FlowParamModel::getId)
                            .filter(StringUtils::isNotEmpty)
                            .collect(Collectors.toList());
                    
                    Map<String, Object> variableList = serviceUtil.getVariableList(idList, data);
                    for (Map.Entry<String, Object> object : variableList.entrySet()) {
                        decisionData.put(object.getKey() + "|" + FieldEnum.PUBLIC.getCode(), object.getValue());
                    }
                    
                    Map<String, Object> dataMap = new HashMap<>(decisionData);
                    dataMap.putAll(data);
                    //调用决策流
                    if (Objects.equals(FlowNature.DECISION, template.getType())) {
                        List<FlowParamModel> parameterList = global.getGlobalParameterList();
                        Map<String, Object> variableData = flowUtil.getVariableData(parameterList, dataMap);
                        for (Map.Entry<String, Object> objcet : variableData.entrySet()) {
                            decisionData.put(objcet.getKey() + "|" + FieldEnum.GLOBAL.getCode(), objcet.getValue());
                        }
                    }
                }
                
                if (StringUtils.isEmpty(instanceId)) {
                    Map<String, Object> variables = this.getVariables(deploymentId, start.getNodeCode(), model);
                    instanceId = flowAbleUrl.startInstance(deploymentId, new HashMap<>(variables));
                }
                
                entity.setInstanceId(instanceId);
                model.setInstanceId(instanceId);
                if (null != model.getIsAsync()) {
                    entity.setIsAsync(model.getIsAsync());
                }
                entity.setEngineType(1);
                
                FlowModel flowModel = model.getFlowModel();
                UserInfo userInfo = flowModel.getUserInfo();
                if (null != userInfo) {
                    entity.setCreatorUserId(userInfo.getUserId());
                }
                
                triggerTaskMapper.saveTriggerTask(entity);
                if (StringUtils.isEmpty(entity.getTaskId())) {
                    triggerRecordMapper.createStart(entity.getId(), startData);
                }
                
                this.globalMsg(model, 1);
            }
            // 触发节点
            List<String> taskProcess = ImmutableList.of(NodeEnum.EVENT_TRIGGER.getType(),
                    NodeEnum.TIME_TRIGGER.getType(), NodeEnum.NOTICE_TRIGGER.getType(),
                    NodeEnum.WEBHOOK_TRIGGER.getType(), NodeEnum.TRIGGER.getType());
            
            List<String> typeList = new ArrayList<>();
            typeList.addAll(taskProcess);
            typeList.addAll(NodeEnum.DECISION_PROCESS);
            
            String triggerKey = model.getTriggerKey();
            
            List<String> nodeCodeList = new ArrayList<>();
            if (StringUtils.isNotEmpty(triggerKey)) {
                nodeCodeList.add(triggerKey);
            }
            TemplateNodeEntity triggerNode = nodeEntityList.stream()
                    .filter(e -> typeList.contains(e.getNodeType()) || nodeCodeList.contains(e.getNodeCode()))
                    .findFirst()
                    .orElse(null);
            if (null != triggerNode) {
                for (Map<String, Object> map : dataList) {
                    map.put(DataInterfaceVarConst.FORM_ID, map.get(FlowFormConstant.ID));
                }
                if (ObjectUtil.isNotEmpty(template.getDecisionType())) {
                    model.setDecisionType(template.getDecisionType());
                }
                
                String groupId = model.getGroupId() != null ? model.getGroupId() : "";
                List<NodeModel> nodeList = new ArrayList<>(nodes.values());
                if (StringUtils.isNotEmpty(groupId)) {
                    nodeList.stream()
                            .filter(e -> Objects.equals(groupId, e.getGroupId()) && Objects.equals(
                                    NodeEnum.DECISION_START.getType(), e.getType()))
                            .findFirst()
                            .ifPresent(e -> model.setDecisionType(e.getDecisionType()));
                }
                executeNode(model);
            }
        }
    }
    
    /**
     * 返回条件数据
     *
     * @param deploymentId 部署id
     * @param nodeCode     编码
     * @param model        参数
     */
    public Map<String, Object> getVariables(String deploymentId, String nodeCode, ExecuteModel model)
            throws WorkFlowException {
        TaskEntity taskEntity = model.getTaskEntity();
        FlowModel flowModel = model.getFlowModel();
        Map<String, NodeModel> nodes = model.getNodes();
        TriggerTaskEntity triggerTask = model.getTriggerTask();
        FlowMethod flowMethod = new FlowMethod();
        flowMethod.setFlowModel(flowModel);
        flowMethod.setTaskEntity(taskEntity);
        flowMethod.setDeploymentId(deploymentId);
        flowMethod.setNodeCode(nodeCode);
        flowMethod.setNodes(nodes);
        
        Map<String, List<Map<String, Object>>> nodeDataMap = model.getNodeDataMap();
        Map<String, Boolean> result = flowUtil.getVariables(deploymentId, nodeCode);
        Map<String, Boolean> variables = new HashMap<>();
        for (String line : result.keySet()) {
            NodeModel nodeModel = nodes.get(line);
            boolean lineValue = true;
            if (nodeModel != null) {
                UserEntity user = new UserEntity();
                TaskEntity task = new TaskEntity();
                Map<String, Object> formData = new HashMap<>();
                List<ProperCond> conditions = nodeModel.getConditions();
                if (CollUtil.isNotEmpty(conditions)) {
                    for (ProperCond cond : conditions) {
                        List<GroupsModel> groups = cond.getGroups();
                        for (GroupsModel groupsModel : groups) {
                            String field = groupsModel.getField();
                            String kingcmaioaKey = groupsModel.getKingcmaioaKey();
                            String[] fieldSplit = field.split("\\|");
                            if (fieldSplit.length > 1) {
                                List<Map<String, Object>> maps = nodeDataMap.get(fieldSplit[1]);
                                if (CollUtil.isNotEmpty(maps)) {
                                    Map<String, Object> map = maps.get(0);
                                    Object oneData = this.getData(map, fieldSplit[0]);
                                    formData.put(field, oneData);
                                }
                            }
                            if (Objects.equals(FieldEnum.FIELD.getCode(), groupsModel.getFieldValueType())) {
                                Object fieldValue = groupsModel.getFieldValue();
                                String[] fieldValueSplit = String.valueOf(fieldValue).split("\\|");
                                if (fieldValueSplit.length > 1) {
                                    List<Map<String, Object>> maps = nodeDataMap.get(fieldValueSplit[1]);
                                    if (CollUtil.isNotEmpty(maps)) {
                                        Map<String, Object> map = maps.get(0);
                                        Object oneData = this.getData(map, fieldValueSplit[0]);
                                        formData.put(String.valueOf(fieldValue), oneData);
                                    }
                                }
                            }
                            
                            Object object = formData.get(field) != null ? formData.get(field) : "";
                            List<String> keyList = ImmutableList.of(KingcmaioaKeyConsts.CURRORGANIZE,
                                    KingcmaioaKeyConsts.CURRPOSITION);
                            if (keyList.contains(kingcmaioaKey)) {
                                groupsModel.setKingcmaioaKey(KingcmaioaKeyConsts.COM_INPUT);
                            }
                            if (KingcmaioaKeyConsts.CREATETIME.equals(kingcmaioaKey)) {
                                if (object instanceof Long) {
                                    task.setCreatorTime(new Date((Long) object));
                                }
                            } else if (KingcmaioaKeyConsts.CREATEUSER.equals(kingcmaioaKey)) {
                                task.setCreatorUserId(object != null ? object.toString() : "");
                            } else if (KingcmaioaKeyConsts.MODIFYTIME.equals(kingcmaioaKey)) {
                                if (object instanceof Long) {
                                    task.setLastModifyTime(new Date((Long) object));
                                }
                            } else if (KingcmaioaKeyConsts.MODIFYUSER.equals(kingcmaioaKey)) {
                                task.setLastModifyUserId(object != null ? object.toString() : "");
                            }
                        }
                    }
                    flowMethod.setUserEntity(user);
                    flowMethod.setTaskEntity(task);
                    flowMethod.setFormData(formData);
                    flowMethod.setMatchLogic(nodeModel.getMatchLogic());
                    flowMethod.setConditions(conditions);
                    lineValue = conditionUtil.hasCondition(flowMethod);
                }
            }
            variables.put(line, lineValue);
        }
        // 判断节点的线的条件
        conditionUtil.checkCondition(variables, nodes);
        String taskId = StringUtils.isNotEmpty(triggerTask.getTaskId()) ? triggerTask.getTaskId() : triggerTask.getId();
        taskLineMapper.create(taskId, variables);
        return new HashMap<>(variables);
    }
    
    /**
     * 执行
     *
     * @param model 参数
     */
    public void executeNode(ExecuteModel model) throws WorkFlowException {
        String deploymentId = model.getDeploymentId();
        String instanceId = model.getInstanceId();
        Map<String, NodeModel> nodes = model.getNodes();
        TriggerTaskEntity triggerTask = model.getTriggerTask();
        
        String groupId = model.getGroupId() != null ? model.getGroupId() : "";
        String taskId = model.getTaskId();
        
        FlowableInstanceModel instance = flowAbleUrl.getInstance(instanceId);
        if (null != instance && null != instance.getEndTime()) {
            decisionUtil.decisionData(model);
            List<TriggerRecordEntity> recordList = triggerRecordMapper.getList(triggerTask.getId());
            long sortCode = recordList.stream()
                    .map(TriggerRecordEntity::getSortCode)
                    .filter(ObjectUtil::isNotEmpty)
                    .mapToLong(Long::longValue)
                    .max()
                    .orElse(0L) + 1L;
            triggerRecordMapper.createEnd(triggerTask, null, model.getResultData(), sortCode);
            triggerTask.setStatus(TaskStatusEnum.PASSED.getCode());
            triggerTaskMapper.updateTriggerTask(triggerTask);
            return;
        }
        
        // 任务流程的状态为终止，则结束
        TriggerTaskEntity entity = triggerTaskMapper.selectById(triggerTask.getId());
        if (null != entity && ObjectUtil.equals(entity.getStatus(), TaskStatusEnum.CANCEL.getCode())) {
            return;
        }
        
        List<String> nodeTypes = new ArrayList<>();
        nodeTypes.addAll(NodeEnum.QUEST_PROCESS);
        nodeTypes.addAll(NodeEnum.DECISION_PROCESS);
        
        Map<String, List<NodeModel>> groupMap = model.getGroupMap();
        
        if (groupMap.isEmpty()) {
            List<NodeModel> nodeList = new ArrayList<>(model.getNodes().values()).stream()
                    .filter(e -> nodeTypes.contains(e.getType()))
                    .collect(Collectors.toList());
            for (NodeModel nodeModel : nodeList) {
                String nodeGroupId = nodeModel.getGroupId() != null ? nodeModel.getGroupId() : "";
                List<NodeModel> list =
                        groupMap.get(nodeGroupId) != null ? groupMap.get(nodeGroupId) : new ArrayList<>();
                list.add(nodeModel);
                groupMap.put(nodeGroupId, list);
            }
        }
        
        List<FlowableTaskModel> taskModelListAll = flowAbleUrl.getCurrentTask(instanceId);
        List<NodeModel> list = groupMap.get(groupId) != null ? groupMap.get(groupId) : new ArrayList<>();
        if (list.isEmpty()) {
            return;
        }
        
        List<String> nodeCodeList = list.stream().map(NodeModel::getNodeId).collect(Collectors.toList());
        List<FlowableTaskModel> taskModelList = taskModelListAll.stream()
                .filter(e -> nodeCodeList.contains(e.getTaskKey()))
                .collect(Collectors.toList());
        
        if (CollUtil.isNotEmpty(taskModelList)) {
            for (FlowableTaskModel taskModel : taskModelList) {
                
                String taskKey = taskModel.getTaskKey();
                List<TriggerRecordEntity> recordList = triggerRecordMapper.getList(triggerTask.getId());
                long sortCode = recordList.stream()
                        .map(TriggerRecordEntity::getSortCode)
                        .filter(ObjectUtil::isNotEmpty)
                        .mapToLong(Long::longValue)
                        .max()
                        .orElse(0L) + 1L;
                TriggerRecordEntity triggerRecord = recordList.stream()
                        .filter(e -> Objects.equals(e.getNodeCode(), taskModel.getTaskKey()))
                        .findFirst()
                        .orElse(null);
                boolean isRecord = triggerRecord == null;
                NodeModel nodeModel = nodes.get(taskKey);
                TriggerRecordEntity triggerRecordEntity = !isRecord ? triggerRecord : new TriggerRecordEntity();
                
                //任务流程、决策流异常，不执行其他节点
                if (ObjectUtil.equals(TaskStatusEnum.EXCEPTION.getCode(), triggerTask.getStatus())) {
                    return;
                }
                
                boolean isEnd = decisionUtil.isEnd(model);
                if (isEnd) {
                    return;
                }
                
                //防止重复调用
                if (triggerRecordEntity.getEndTime() == null) {
                    
                    if (isRecord) {
                        triggerRecordEntity.setId(RandomUtil.uuId());
                        triggerRecordEntity.setStartTime(new Date());
                        triggerRecordEntity.setStatus(TriggerRecordEnum.WAIT.getCode());
                        triggerRecordEntity.setNodeId(taskModel.getTaskId());
                        triggerRecordEntity.setNodeCode(nodeModel.getNodeId());
                        triggerRecordEntity.setNodeName(nodeModel.getNodeName());
                        triggerRecordEntity.setTriggerId(triggerTask.getId());
                        triggerRecordEntity.setSortCode(sortCode);
                        if (StringUtils.isNotEmpty(triggerTask.getTaskId())) {
                            triggerRecordEntity.setTaskId(triggerTask.getTaskId());
                        }
                        triggerRecordMapper.create(triggerRecordEntity);
                    }
                    
                    model.setNodeModel(nodeModel);
                    model.setCurrentNodeId(taskModel.getTaskId());
                    model.setRecordId(triggerRecordEntity.getId());
                    
                    NodeEnum node = NodeEnum.getNode(nodeModel.getType());
                    try {
                        if (isRecord) {
                            switch (node) {
                                case TRIGGER:
                                case EVENT_TRIGGER:
                                case TIME_TRIGGER:
                                case NOTICE_TRIGGER:
                                case WEBHOOK_TRIGGER:
                                    List<Map<String, Object>> dataList = model.getDataList();
                                    model.getNodeDataMap().put(taskKey, dataList);
                                    break;
                                case GET_DATA:
                                    model.getNodeDataMap().put(taskKey, this.getData(model));
                                    break;
                                case ADD_DATA:
                                    this.addData(model);
                                    break;
                                case UPDATE_DATA:
                                    this.updateData(model);
                                    break;
                                case DELETE_DATA:
                                    this.deleteData(model);
                                    break;
                                case MESSAGE:
                                    this.message(model);
                                    break;
                                case LAUNCH_FLOW:
                                    this.launchFlow(model);
                                    break;
                                case DATA_INTERFACE:
                                    this.dataInterface(model);
                                    break;
                                case SCHEDULE:
                                    this.createSchedule(model);
                                    break;
                                case DECISION_START:
                                    decisionUtil.start(model, triggerRecordEntity);
                                    break;
                                case DECISION_CONDITIONS:
                                    decisionUtil.conditions(model, triggerRecordEntity);
                                    break;
                                case RULES:
                                    decisionUtil.rules(model, triggerRecordEntity);
                                    break;
                                case ASSIGNMENT:
                                    decisionUtil.assignment(model, triggerRecordEntity);
                                    break;
                                case MULTI_COMPUTE:
                                    decisionUtil.multiCompute(model, triggerRecordEntity);
                                    break;
                                case RATING:
                                    decisionUtil.rating(model, triggerRecordEntity);
                                    break;
                                case CROSS_TABLE:
                                    decisionUtil.crossTable(model, triggerRecordEntity);
                                    break;
                                case DECISION_END:
                                    decisionUtil.end(model, triggerRecordEntity);
                                    break;
                                default:
                                    break;
                            }
                        }
                        triggerRecordEntity.setStatus(TriggerRecordEnum.PASSED.getCode());
                        if (Objects.equals(NodeEnum.LAUNCH_FLOW.getType(), node.getType())) {
                            List<TriggerLaunchflowEntity> triggerList = triggerLaunchflowMapper.getTriggerList(
                                    ImmutableList.of(triggerTask.getId()));
                            List<String> launchFlow = triggerList.stream()
                                    .map(TriggerLaunchflowEntity::getNodeCode)
                                    .collect(Collectors.toList());
                            if (launchFlow.contains(taskModel.getTaskKey())) {
                                continue;
                            }
                        }
                    } catch (Exception e) {
                        String msg = flowUtil.getErrMsg(e);
                        String errorMsg = msg;
                        if (e instanceof WorkFlowException) {
                            WorkFlowException workException = (WorkFlowException) e;
                            errorMsg = workException.getDataMsg() != null ? workException.getDataMsg() : errorMsg;
                        }
                        triggerRecordEntity.setErrorTip(msg);
                        triggerRecordEntity.setErrorData(errorMsg);
                        triggerRecordEntity.setStatus(TriggerRecordEnum.EXCEPTION.getCode());
                    }
                    triggerRecordEntity.setEndTime(new Date());
                    boolean isException = ObjectUtil.equals(triggerRecordEntity.getStatus(),
                            TriggerRecordEnum.EXCEPTION.getCode());
                    if (!isException) {
                        if (StringUtils.isBlank(taskId)) {
                            try {
                                Map<String, Object> variables = new HashMap<>();
                                if (NodeEnum.DECISION_PROCESS.contains(node.getType())) {
                                    variables.putAll(
                                            decisionUtil.decisionVariables(deploymentId, taskModel.getTaskKey(),
                                                    model));
                                } else {
                                    variables.putAll(getVariables(deploymentId, taskModel.getTaskKey(), model));
                                }
                                flowUtil.complete(taskModel.getTaskId(), variables);
                            } catch (WorkFlowException e) {
                                String msg = flowUtil.getErrMsg(new WorkFlowException(MsgCode.WF159.get()));
                                String errorMsg = e.getDataMsg() != null ? e.getDataMsg() : msg;
                                triggerRecordEntity.setErrorTip(msg);
                                triggerRecordEntity.setErrorData(errorMsg);
                                triggerRecordEntity.setStatus(TriggerRecordEnum.EXCEPTION.getCode());
                            }
                        } else {
                            // 嵌入的任务流程，最后的执行节点不能通过，否则退回会有问题
                            NextOrPrevFo fo = new NextOrPrevFo();
                            fo.setDeploymentId(deploymentId);
                            fo.setTaskKey(taskModel.getTaskKey());
                            List<FlowableNodeModel> next = flowAbleUrl.getNext(fo);
                            if (CollUtil.isNotEmpty(next)) {
                                try {
                                    Map<String, Object> variables = new HashMap<>();
                                    if (NodeEnum.DECISION_PROCESS.contains(node.getType())) {
                                        variables.putAll(
                                                decisionUtil.decisionVariables(deploymentId, taskModel.getTaskKey(),
                                                        model));
                                    } else {
                                        variables.putAll(getVariables(deploymentId, taskModel.getTaskKey(), model));
                                    }
                                    flowUtil.complete(taskModel.getTaskId(), variables);
                                } catch (WorkFlowException e) {
                                    String msg = flowUtil.getErrMsg(new WorkFlowException(MsgCode.WF159.get()));
                                    String errorMsg = e.getDataMsg() != null ? e.getDataMsg() : msg;
                                    triggerRecordEntity.setErrorTip(msg);
                                    triggerRecordEntity.setErrorData(errorMsg);
                                    triggerRecordEntity.setStatus(TriggerRecordEnum.EXCEPTION.getCode());
                                }
                            }
                        }
                    }
                    triggerRecordMapper.updateById(triggerRecordEntity);
                    if (ObjectUtil.equals(triggerRecordEntity.getStatus(), TriggerRecordEnum.EXCEPTION.getCode())) {
                        this.globalMsg(model, 2);
                        if (!ObjectUtil.equals(TaskStatusEnum.EXCEPTION.getCode(), triggerTask.getStatus())) {
                            triggerTask.setStatus(TaskStatusEnum.EXCEPTION.getCode());
                            triggerTaskMapper.updateTriggerTask(triggerTask);
                            model.setTriggerTask(triggerTask);
                        }
                        if (NodeEnum.DECISION_PROCESS.contains(node.getType())) {
                            NodeModel decisionEnd = decisionUtil.decisionEnd(model);
                            decisionUtil.decisionEnd(list, model, decisionEnd, false);
                        }
                        return;
                    }
                    
                    if (decisionUtil.isEnd(model)) {
                        NodeModel decisionEnd = decisionUtil.decisionEnd(model);
                        decisionUtil.decisionEnd(list, model, decisionEnd, true);
                        triggerTask.setStatus(TaskStatusEnum.PASSED.getCode());
                        triggerTaskMapper.updateTriggerTask(triggerTask);
                        return;
                    } else {
                        this.executeNode(model);
                    }
                }
            }
        }
    }
    
    /**
     * 获取数据
     *
     * @param map 数据
     * @param key 字段
     */
    public Object getData(Map<String, Object> map, String key) {
        return flowUtil.getOneData(map, key);
    }
    
    /**
     * 获取数据
     *
     * @param model 参数
     */
    public List<Map<String, Object>> getData(ExecuteModel model) throws WorkFlowException {
        List<Map<String, Object>> dataList = new ArrayList<>();
        
        NodeModel nodeModel = model.getNodeModel();
        Integer formType = nodeModel.getFormType();
        
        switch (TriggerFormEnum.getByCode(formType)) {
            case FORM:
            case FLOW:
                List<Map<String, Object>> list = this.getDataList(model, new HashMap<>(), new ArrayList<>());
                dataList.addAll(list);
                break;
            case INTERFACE:
                List<Map<String, Object>> resultList = this.interfaceTemplateJson(model, new HashMap<>());
                dataList.addAll(resultList);
                break;
            case SUBLIST:
                List<Map<String, Object>> data = this.getDataList(model, new HashMap<>(), new ArrayList<>(), true);
                String subTable = nodeModel.getSubTable();
                for (Map<String, Object> map : data) {
                    Object obj = map.get(subTable);
                    if (null != obj) {
                        List<Map<String, Object>> mapList = this.castListMap(obj);
                        List<Map<String, Object>> resList = new ArrayList<>();
                        for (Map<String, Object> objectMap : mapList) {
                            Map<String, Object> resMap = new HashMap<>();
                            for (Map.Entry<String, Object> stringObjectEntry : objectMap.entrySet()) {
                                String key = stringObjectEntry.getKey();
                                if (ObjectUtil.equals(key, FlowFormConstant.ID)) {
                                    resMap.put(key, objectMap.get(key));
                                } else {
                                    resMap.put(subTable + "-" + key, objectMap.get(key));
                                }
                            }
                            
                            resMap.put(FlowNature.SUB_TABLE, subTable);
                            resList.add(resMap);
                        }
                        dataList.addAll(resList);
                    }
                }
                break;
            default:
                break;
        }
        
        for (Map<String, Object> map : dataList) {
            map.put(DataInterfaceVarConst.FORM_ID, map.get(FlowFormConstant.ID));
        }
        return dataList;
    }
    
    /**
     * 数据
     *
     * @param obj 数据
     */
    public List<Map<String, Object>> castListMap(Object obj) {
        return this.castListMap(obj, String.class, Object.class);
    }
    
    /**
     * 对象转Map类型的List
     *
     * @param obj 数据
     */
    public <K, V> List<Map<K, V>> castListMap(Object obj, Class<K> kClazz, Class<V> vClazz) {
        List<Map<K, V>> result = new ArrayList<>();
        if (obj instanceof List<?>) {
            for (Object o : (List<?>) obj) {
                if (o instanceof Map<?, ?>) {
                    Map<K, V> map = new HashMap<>(16);
                    for (Map.Entry<?, ?> entry : ((Map<?, ?>) o).entrySet()) {
                        map.put(kClazz.cast(entry.getKey()), vClazz.cast(entry.getValue()));
                    }
                    result.add(map);
                }
            }
        }
        return result;
    }
    
    /**
     * 接口获取数据
     *
     * @param model 参数
     * @param data  数据
     */
    public List<Map<String, Object>> interfaceTemplateJson(ExecuteModel model, Map<String, Object> data)
            throws WorkFlowException {
        NodeModel nodeModel = model.getNodeModel();
        TaskEntity taskEntity = model.getTaskEntity();
        String globalParameter = taskEntity.getGlobalParameter();
        Map<String, Object> parameterData =
                StringUtils.isNotEmpty(globalParameter) ? JsonUtil.stringToMap(globalParameter) : new HashMap<>();
        String interId = nodeModel.getFormId();
        List<IntegrateTplModel> templateJson = nodeModel.getTemplateJson();
        boolean isGetData = ObjectUtil.equals(nodeModel.getType(), NodeEnum.GET_DATA.getType());
        if (isGetData) {
            templateJson = nodeModel.getInterfaceTemplateJson();
        }
        Map<String, String> parameterMap = new HashMap<>();
        Set<String> msg = new HashSet<>();
        Map<String, List<Map<String, Object>>> nodeDataMap = model.getNodeDataMap();
        String dataSourceForm = nodeModel.getDataSourceForm();
        List<Map<String, Object>> maps = nodeDataMap.get(dataSourceForm);
        List<Map<String, Object>> resultList = new ArrayList<>();
        if (StringUtils.isBlank(dataSourceForm)) {
            maps = new ArrayList<>();
            maps.add(new HashMap<>());
        }
        if (CollUtil.isNotEmpty(maps)) {
            List<String> paramList = ImmutableList.of(DataInterfaceVarConst.USER, DataInterfaceVarConst.USERANDSUB,
                    DataInterfaceVarConst.USERANDPROGENY, DataInterfaceVarConst.ORG, DataInterfaceVarConst.ORGANDSUB,
                    DataInterfaceVarConst.ORGANIZEANDPROGENY, DataInterfaceVarConst.POSITIONID,
                    DataInterfaceVarConst.POSITIONANDSUB, DataInterfaceVarConst.POSITIONANDPROGENY);
            Map<String, String> paramDataMap = serviceUtil.getSystemFieldValue();
            for (Map<String, Object> map : maps) {
                Map<String, Object> tempMap = new HashMap<>(data);
                tempMap.putAll(map);
                for (IntegrateTplModel tpl : templateJson) {
                    String fieldId = tpl.getField();
                    Boolean required = tpl.getRequired();
                    Integer sourceType = tpl.getSourceType();
                    String relationField = tpl.getRelationField();
                    Map<String, Object> dataMap = new HashMap<>(tempMap);
                    String[] split = relationField.split("\\|");
                    String dataValue;
                    if (isGetData) {
                        dataValue = this.getFieldValue(relationField, FieldEnum.FIELD.getCode(), nodeDataMap);
                    } else {
                        dataValue = this.getStrData(dataMap, split[0]);
                    }
                    if (DataInterfaceVarConst.FORM_ID.equals(relationField)) {
                        dataValue = String.valueOf(dataMap.get(FlowFormConstant.ID));
                    } else if (paramList.contains(relationField)) {
                        List<String> dataList = new ArrayList<>();
                        String value = paramDataMap.get(relationField);
                        if (StringUtils.isNotEmpty(value)) {
                            try {
                                List<String> list = JsonUtil.getJsonToList(value, String.class);
                                dataList.addAll(list);
                            } catch (Exception e) {
                                dataList.add(value);
                            }
                        }
                        dataValue = String.join(",", dataList);
                    }
                    String dataFieldValue = split[0];
                    String parameterValue =
                            parameterData.get(relationField) != null ? String.valueOf(parameterData.get(relationField))
                                    : null;
                    String value =
                            Objects.equals(FieldEnum.SOURCE_GLOBAL.getCode(), sourceType) ? parameterValue : dataValue;
                    String dataJson = !ObjectUtil.equals(tpl.getSourceType(), FieldEnum.CUSTOM.getCode()) ? value
                            : dataFieldValue;
                    String[] fieldModel = StringUtils.isNotEmpty(split[0]) ? split[0].split("-") : new String[] {};
                    if (fieldModel.length > 1) {
                        Object dataList = dataMap.get(fieldModel[0]);
                        if (dataList instanceof List) {
                            List<Map<String, Object>> listAll = (List<Map<String, Object>>) dataList;
                            List<Object> dataListAll = new ArrayList<>();
                            for (Map<String, Object> objectMap : listAll) {
                                dataListAll.add(objectMap.get(fieldModel[1] + FlowNature.FORM_FIELD_SUFFIX));
                            }
                            if (Boolean.TRUE.equals(required) && ObjectUtil.isEmpty(dataListAll)) {
                                msg.add(fieldId);
                            }
                            dataJson = String.valueOf(dataListAll);
                        } else {
                            // 子表数据的处理
                            dataJson = this.getStrData(dataMap, split[0]);
                        }
                    }
                    if (Boolean.TRUE.equals(required) && ObjectUtil.isEmpty(dataJson)) {
                        msg.add(fieldId);
                    }
                    parameterMap.put(fieldId, dataJson);
                }
                flowUtil.errRequiredMsg(msg);
                ActionResult<Object> result = serviceUtil.infoToId(interId, parameterMap);
                if (!ObjectUtil.equals(Constants.SUCCESS, result.getCode())) {
                    throw new WorkFlowException(result.getMsg());
                }
                resultList.addAll(result.getMapList());
            }
        }
        return resultList;
    }
    
    /**
     * 获取数据
     *
     * @param model  参数
     * @param data   数据
     * @param dataId 数据id
     */
    public List<Map<String, Object>> getDataList(ExecuteModel model, Map<String, Object> data, List<String> dataId) {
        return this.getDataList(model, data, dataId, false);
    }
    
    /**
     * 获取数据
     *
     * @param model  参数
     * @param data   数据
     * @param dataId 数据id
     * @param isSub  是否子流程
     */
    private List<Map<String, Object>> getDataList(ExecuteModel model, Map<String, Object> data, List<String> dataId,
            Boolean isSub) {
        NodeModel nodeModel = model.getNodeModel();
        boolean idDelete = Objects.equals(nodeModel.getType(), NodeEnum.DELETE_DATA.getType());
        String formId = nodeModel.getFormId();
        List<SuperQueryJsonModel> ruleList = nodeModel.getRuleList();
        String ruleMatchLogic = nodeModel.getRuleMatchLogic();
        String flowId = "";
        boolean isFlow = false;
        if (ObjectUtil.equals(TriggerFormEnum.FLOW.getCode(), nodeModel.getFormType())) {
            isFlow = true;
            flowId = formId;
            TemplateEntity template = templateMapper.selectById(flowId);
            if (null != template) {
                List<TemplateNodeEntity> nodeEntityList = templateNodeMapper.getList(template.getFlowId());
                TemplateNodeEntity startNode = nodeEntityList.stream()
                        .filter(e -> ObjectUtil.equals(e.getNodeType(), NodeEnum.START.getType()))
                        .findFirst()
                        .orElse(null);
                if (null != startNode) {
                    formId = startNode.getFormId();
                }
            }
        }
        VisualdevEntity visualdevEntity = serviceUtil.getReleaseInfo(formId);
        if (Objects.equals(OnlineDevData.FORM_TYPE_SYS, visualdevEntity.getType())) {
            return new ArrayList<>();
        }
        
        // 条件选择
        for (SuperQueryJsonModel superQueryJsonModel : ruleList) {
            List<FieLdsModel> groups = superQueryJsonModel.getGroups();
            for (FieLdsModel fieLdsModel : groups) {
                if (ObjectUtil.equals(fieLdsModel.getFieldValueType(), String.valueOf(FieldEnum.FIELD.getCode()))
                        && null != fieLdsModel.getFieldValue()) {
                    // 字段名 | 节点编码
                    
                    String[] split = fieLdsModel.getFieldValue().split("\\|");
                    if (split.length > 1) {
                        if (CollUtil.isNotEmpty(data)) {
                            String obj = this.getStrData(data, split[0]);
                            if (null != obj) {
                                fieLdsModel.setFieldValue(obj);
                            }
                        } else {
                            Map<String, List<Map<String, Object>>> nodeDataMap = model.getNodeDataMap();
                            List<Map<String, Object>> maps = nodeDataMap.get(split[1]);
                            if (CollUtil.isNotEmpty(maps)) {
                                Map<String, Object> map = maps.get(0);
                                String oneData = this.getStrData(map, split[0]);
                                fieLdsModel.setFieldValue(oneData);
                            }
                        }
                    }
                    
                }
                
                //表单id
                if (Objects.equals(DataInterfaceVarConst.FORM_ID, fieLdsModel.getField())) {
                    List<TableModel> tableModelList = JsonUtil.getJsonToList(visualdevEntity.getVisualTables(),
                            TableModel.class);
                    TableModel mainTable = tableModelList.stream()
                            .filter(t -> "1".equals(t.getTypeId()))
                            .findFirst()
                            .orElse(null);
                    if (mainTable != null) {
                        TableFields tableFields = mainTable.getFields()
                                .stream()
                                .filter(t -> Objects.equals(t.getPrimaryKey(), 1) && !t.getField()
                                        .toLowerCase()
                                        .contains(TableFeildsEnum.TENANTID.getField()))
                                .findFirst()
                                .orElse(null);
                        if (tableFields != null) {
                            String field = tableFields.getField();
                            String table = mainTable.getTable();
                            ConfigModel config = new ConfigModel();
                            config.setTableName(table);
                            fieLdsModel.setVModel(field);
                            fieLdsModel.setConfig(config);
                        }
                    }
                }
            }
        }
        
        SuperJsonModel superJsonModel = new SuperJsonModel();
        superJsonModel.setConditionList(ruleList);
        superJsonModel.setMatchLogic(
                StringUtils.isNotEmpty(ruleMatchLogic) ? ruleMatchLogic : superJsonModel.getMatchLogic());
        PaginationModel paginationModel = new PaginationModel();
        paginationModel.setDataType("1");
        paginationModel.setSuperQueryJson(!ruleList.isEmpty() ? JsonUtil.getObjectToString(superJsonModel) : "");
        String sidx = this.handleSort(nodeModel.getSortList());
        paginationModel.setSidx(sidx);
        
        VisualDevJsonModel visualJsonModel = this.getVisualJsonModel(visualdevEntity);
        List<String> idAll = new ArrayList<>();
        List<String> idList = new ArrayList<>();
        List<Map<String, Object>> dataList = new ArrayList<>();
        try {
            if (!ruleList.isEmpty()) {
                visualJsonModel.setSuperQuery(superJsonModel);
            }
            if (isFlow) {
                List<String> flowVersionIds = templateJsonMapper.getListByTemplateIds(ImmutableList.of(flowId))
                        .stream()
                        .map(TemplateJsonEntity::getId)
                        .collect(Collectors.toList());
                visualJsonModel.setFlowVersionIds(flowVersionIds);
                visualJsonModel.setEnableFlow(!flowVersionIds.isEmpty());
            }
            dataList.addAll(serviceUtil.getListWithTableList(visualJsonModel, paginationModel, UserProvider.getUser()));
            if (Boolean.TRUE.equals(isSub)) {
                return dataList;
            }
            idList.addAll(dataList.stream()
                    .map(t -> String.valueOf(t.get(FlowFormConstant.ID)))
                    .collect(Collectors.toList()));
        } catch (Exception e) {
            e.getStackTrace();
        }
        List<String> intersection = idList.stream().filter(dataId::contains).collect(Collectors.toList());
        if (!dataId.isEmpty()) {
            idAll.addAll(intersection);
        } else {
            idAll.addAll(idList);
        }
        List<Map<String, Object>> result = new ArrayList<>();
        for (String id : idAll) {
            List<Map<String, Object>> collect = dataList.stream()
                    .filter(t -> Objects.equals(String.valueOf(t.get(FlowFormConstant.ID)), id))
                    .collect(Collectors.toList());
            for (Map<String, Object> map : collect) {
                boolean isAdd = true;
                if (isFlow && !idDelete) {
                    TaskEntity infoSubmit = taskMapper.getInfoSubmit(
                            String.valueOf(map.get(FlowFormConstant.FLOWTASKID)), TaskEntity::getEndTime);
                    isAdd = infoSubmit != null && infoSubmit.getEndTime() != null;
                }
                if (isAdd) {
                    result.add(map);
                }
            }
        }
        return result;
    }
    
    /**
     * 组装表单对象
     *
     * @param entity 对象
     */
    public VisualDevJsonModel getVisualJsonModel(VisualdevEntity entity) {
        VisualDevJsonModel jsonModel = new VisualDevJsonModel();
        if (entity == null) {
            return jsonModel;
        }
        if (entity.getColumnData() != null) {
            jsonModel.setColumnData(JsonUtil.getJsonToBean(entity.getColumnData(), ColumnDataModel.class));
        }
        if (entity.getAppColumnData() != null) {
            jsonModel.setAppColumnData(JsonUtil.getJsonToBean(entity.getAppColumnData(), ColumnDataModel.class));
        }
        FormDataModel formDataModel = JsonUtil.getJsonToBean(entity.getFormData(), FormDataModel.class);
        jsonModel.setFormData(formDataModel);
        if (!VisualWebTypeEnum.DATA_VIEW.getType().equals(entity.getWebType())) {
            jsonModel.setFormListModels(JsonUtil.getJsonToList(formDataModel.getFields(), FieLdsModel.class));
        }
        jsonModel.setVisualTables(JsonUtil.getJsonToList(entity.getVisualTables(), TableModel.class));
        jsonModel.setId(entity.getId());
        jsonModel.setDbLinkId(entity.getDbLinkId());
        jsonModel.setFullName(entity.getFullName());
        jsonModel.setType(entity.getType());
        jsonModel.setWebType(entity.getWebType());
        return jsonModel;
    }
    
    /**
     * 数据排序
     *
     * @param sortList 排序
     */
    private String handleSort(List<SortModel> sortList) {
        List<String> list = new ArrayList<>();
        for (SortModel sortModel : sortList) {
            String field = sortModel.getField();
            String sortType = sortModel.getSortType();
            if (!ObjectUtil.equals(sortType, "asc")) {
                field = "-" + field;
            }
            list.add(field);
        }
        return String.join(",", list);
    }
    
    /**
     * 获取数据
     *
     * @param map 数据
     * @param key 字段
     */
    public String getStrData(Map<String, Object> map, String key) {
        Object oneData = getData(map, key);
        if (null != oneData) {
            if (oneData instanceof String) {
                return oneData.toString();
            } else {
                return JsonUtil.getObjectToString(oneData);
            }
        }
        return null;
    }
    
    /**
     * 数据接口
     *
     * @param model 参数
     */
    public List<Map<String, Object>> dataInterface(ExecuteModel model) throws WorkFlowException {
        return this.interfaceTemplateJson(model, new HashMap<>());
    }
    
    /**
     * 消息
     *
     * @param model 参数
     */
    public void message(ExecuteModel model) throws WorkFlowException {
        NodeModel nodeModel = model.getNodeModel();
        if (null != nodeModel) {
            String msgId = nodeModel.getMsgId();
            List<IntegrateTplModel> templateJson = nodeModel.getMsgTemplateJson();
            FlowModel flowModel = model.getFlowModel();
            UserInfo userInfo = flowModel.getUserInfo();
            Map<String, List<Map<String, Object>>> nodeDataMap = model.getNodeDataMap();
            Map<String, Object> parameterMap = this.templateJson(templateJson, nodeDataMap, userInfo);
            
            List<String> userIds = this.getUserList(nodeModel.getMsgUserIds(), nodeModel.getMsgUserIdsSourceType(),
                    nodeDataMap);
            flowUtil.message(msgId, userIds, parameterMap, userInfo);
        }
    }
    
    /**
     * 组装数据
     *
     * @param templateJson 传递数据
     * @param data         数据
     * @param userInfo     用户
     */
    private Map<String, Object> templateJson(List<IntegrateTplModel> templateJson,
            Map<String, List<Map<String, Object>>> data, UserInfo userInfo) throws WorkFlowException {
        Map<String, Object> parameterMap = new HashMap<>();
        Set<String> msg = new HashSet<>();
        
        for (IntegrateTplModel tplModel : templateJson) {
            List<IntegrateParamModel> paramJson = tplModel.getParamJson();
            for (IntegrateParamModel paramModel : paramJson) {
                String field = paramModel.getField();
                String relationField = paramModel.getRelationField() == null ? "" : paramModel.getRelationField();
                boolean isCustom = ObjectUtil.equals(paramModel.getSourceType(), FieldEnum.CUSTOM.getCode());
                Boolean required = paramModel.getRequired();
                String[] split = relationField.split("\\|");
                boolean isLength = split.length < 2;
                if (isCustom || isLength) {
                    if (isCustom) {
                        // 参数来源为自定义
                        parameterMap.put(paramModel.getMsgTemplateId() + field, relationField);
                    }
                    continue;
                }
                List<Map<String, Object>> mapList = data.get(split[1]);
                Map<String, Object> map = CollUtil.isNotEmpty(mapList) ? mapList.get(0) : new HashMap<>();
                if (map == null) {
                    map = new HashMap<>();
                }
                String dataValue = "";
                if (DataInterfaceVarConst.FORM_ID.equals(split[0])) {
                    dataValue =
                            map.get(FlowFormConstant.ID) != null ? String.valueOf(map.get(FlowFormConstant.ID)) : "";
                } else {
                    if (map.get(split[0]) != null) {
                        dataValue = String.valueOf(map.get(split[0]));
                    }
                }
                if (Boolean.TRUE.equals(required) && ObjectUtil.isEmpty(dataValue)) {
                    msg.add(field);
                }
                parameterMap.put(paramModel.getMsgTemplateId() + field, dataValue);
            }
            Map<String, String> paramMap = ImmutableMap.of(FlowConstant.CREATORUSERNAME, userInfo.getUserName(),
                    FlowConstant.SENDTIME, DateUtil.getNow().substring(11));
            for (Map.Entry<String, String> stringStringEntry : paramMap.entrySet()) {
                String key = stringStringEntry.getKey();
                parameterMap.put(tplModel.getId() + key, paramMap.get(key));
            }
        }
        flowUtil.errRequiredMsg(msg);
        return parameterMap;
    }
    
    /**
     * 新增数据
     *
     * @param model 参数
     */
    public void addData(ExecuteModel model) throws WorkFlowException {
        NodeModel nodeModel = model.getNodeModel();
        if (null == nodeModel) {
            return;
        }
        String formId = nodeModel.getFormId();
        List<TemplateJsonModel> transferList = nodeModel.getTransferList();
        String dataSourceForm = nodeModel.getDataSourceForm();
        List<SuperQueryJsonModel> ruleList = nodeModel.getRuleList();
        
        VisualdevEntity visualdevEntity = serviceUtil.getReleaseInfo(formId);
        if (StringUtils.isBlank(dataSourceForm)) {
            // 数据源没有数据时，将字段设置中的自定义添加到数据中
            transferList = transferList.stream()
                    .filter(e -> ObjectUtil.equals(e.getSourceType(), 2))
                    .collect(Collectors.toList());
            Map<String, Object> data = new HashMap<>();
            for (TemplateJsonModel templateJsonModel : transferList) {
                data.put(templateJsonModel.getTargetField(), templateJsonModel.getSourceValue());
            }
            if (CollUtil.isNotEmpty(data)) {
                serviceUtil.visualCreate(visualdevEntity, data);
            }
            return;
        }
        
        // 数据源的数据
        Map<String, List<Map<String, Object>>> nodeDataMap = model.getNodeDataMap();
        List<Map<String, Object>> maps =
                nodeDataMap.get(dataSourceForm) != null ? nodeDataMap.get(dataSourceForm) : new ArrayList<>();
        
        for (Map<String, Object> map : maps) {
            List<Map<String, Object>> dataList = new ArrayList<>();
            if (CollUtil.isNotEmpty(ruleList)) {
                dataList = this.getDataList(model, map, new ArrayList<>());
            }
            if (dataList.isEmpty()) {
                List<Map<String, Object>> list = this.handleAddData(map, transferList);
                if (CollUtil.isNotEmpty(list)) {
                    for (Map<String, Object> saveData : list) {
                        serviceUtil.visualCreate(visualdevEntity, saveData);
                    }
                }
            }
        }
    }
    
    /**
     * 新增数据
     *
     * @param data         数据
     * @param transferList 赋值数据
     */
    public List<Map<String, Object>> handleAddData(Map<String, Object> data, List<TemplateJsonModel> transferList) {
        return this.handleData(data, new ArrayList<>(), transferList);
    }
    
    /**
     * 将后缀为_kingcmaioaId的值赋给原字段
     *
     * @param data 数据
     */
    public Map<String, Object> setData(Map<String, Object> data) {
        data = CollUtil.isNotEmpty(data) ? data : new HashMap<>();
        for (Map.Entry<String, Object> stringObjectEntry : data.entrySet()) {
            String key = stringObjectEntry.getKey();
            
            Object o = data.get(key);
            Object o1 = data.get(key + FlowNature.FORM_FIELD_SUFFIX);
            if (o != null && o1 != null) {
                data.put(key, o1);
            }
            if (o != null && key.toLowerCase().startsWith(KingcmaioaKeyConsts.CHILD_TABLE_PREFIX) && o instanceof List) {
                List<Map<String, Object>> subList = (List<Map<String, Object>>) o;
                for (Map<String, Object> map : subList) {
                    this.setData(map);
                }
            }
        }
        return data;
    }
    
    /**
     * 字段设置
     *
     * @param data         数据源
     * @param dataList     目标数据
     * @param transferList 传递规则
     */
    public List<Map<String, Object>> handleData(Map<String, Object> data, List<Map<String, Object>> dataList,
            List<TemplateJsonModel> transferList) {
        boolean isAdd = CollUtil.isEmpty(dataList);
        List<Map<String, Object>> list = new ArrayList<>(dataList);
        Map<String, Object> oldData = new HashMap<>(data != null ? data : new HashMap<>());
        
        int max = 1;
        for (TemplateJsonModel templateJsonModel : transferList) {
            Integer sourceType = templateJsonModel.getSourceType();
            String sourceValue = templateJsonModel.getSourceValue();
            String targetField = templateJsonModel.getTargetField();
            if (ObjectUtil.equals(sourceType, FieldEnum.FIELD.getCode())) {
                String[] sourceFieldList = sourceValue.split("-");
                String[] targetFieldList = targetField.split("-");
                if (sourceFieldList.length > 1 && targetFieldList.length == 1 && oldData.get(
                        sourceFieldList[0]) instanceof List) {
                    List<Map<String, Object>> parentList = (List<Map<String, Object>>) oldData.get(sourceFieldList[0]);
                    if (parentList.size() > max) {
                        max = parentList.size();
                    }
                }
                
            }
        }
        
        // 更新或新增的数据条数 小于 结果的最大数
        int size = dataList.size();
        if (size < max) {
            for (int i = 0; i < max - size; i++) {
                list.add(new HashMap<>());
            }
        }
        
        if (isAdd) {
            for (TemplateJsonModel templateJsonModel : transferList) {
                Integer sourceType = templateJsonModel.getSourceType();
                String sourceValue = templateJsonModel.getSourceValue();
                String targetField = templateJsonModel.getTargetField();
                if (ObjectUtil.equals(sourceType, FieldEnum.FIELD.getCode())) {
                    String[] sourceFieldList = sourceValue.split("-");
                    String[] targetFieldList = targetField.split("-");
                    if (sourceFieldList.length > 1 && targetFieldList.length > 1) {
                        int diff = 0;
                        // 源数据
                        if (oldData.get(sourceFieldList[0]) instanceof List) {
                            List<Map<String, Object>> sourceList = (List<Map<String, Object>>) oldData.get(
                                    sourceFieldList[0]);
                            diff = sourceList.size();
                        }
                        for (Map<String, Object> map : list) {
                            if (map.get(targetFieldList[0]) instanceof List) {
                                List<Map<String, Object>> targetList = (List<Map<String, Object>>) map.get(
                                        targetFieldList[0]);
                                int max1 = targetList.size() - diff;
                                for (int i = 0; i < max1; i++) {
                                    targetList.add(new HashMap<>());
                                }
                            } else {
                                List<Map<String, Object>> childList = new ArrayList<>();
                                for (int i = 0; i < diff; i++) {
                                    childList.add(new HashMap<>());
                                }
                                map.put(targetFieldList[0], childList);
                            }
                        }
                    }
                    
                }
            }
        }
        
        for (TemplateJsonModel templateJsonModel : transferList) {
            Integer sourceType = templateJsonModel.getSourceType();
            String[] split = templateJsonModel.getSourceValue().split("\\|");
            String sourceValue = split.length > 0 ? split[0] : templateJsonModel.getSourceValue();
            
            boolean isData = ObjectUtil.equals(sourceType, FieldEnum.CUSTOM.getCode());
            String[] sourceFieldList = isData ? new String[] {sourceValue} : sourceValue.split("-");
            
            Object o = flowUtil.getOneData(data, sourceValue);
            String targetField = templateJsonModel.getTargetField();
            String[] targetFieldList = targetField.split("-");
            Object object = DataInterfaceVarConst.FORM_ID.equals(sourceValue) ? data.get(FlowFormConstant.ID) : o;
            Object childData = isData ? sourceValue : object;
            
            // 目标字段为子表
            if (targetFieldList.length > 1) {
                if (sourceFieldList.length > 1) {
                    // 来源是子表、目标是子表
                    if (oldData.get(sourceFieldList[0]) instanceof List) {
                        // 源数据
                        List<Map<String, Object>> parentList = (List<Map<String, Object>>) oldData.get(
                                sourceFieldList[0]);
                        
                        for (Map<String, Object> targetMap : list) {
                            List<Map<String, Object>> childList = (List<Map<String, Object>>) targetMap.get(
                                    targetFieldList[0]);
                            if (CollUtil.isNotEmpty(childList)) {
                                for (int j = 0; j < parentList.size(); j++) {
                                    Map<String, Object> sourceMap = parentList.get(j);
                                    if (childList.size() > j) {
                                        Map<String, Object> map = childList.get(j);
                                        Object oneData = flowUtil.getOneData(sourceMap, sourceFieldList[1]);
                                        map.put(targetFieldList[1], oneData);
                                    }
                                }
                                targetMap.put(targetFieldList[0], childList);
                            }
                        }
                    } else if (oldData.get(FlowNature.SUB_TABLE) != null) {
                        for (Map<String, Object> map : list) {
                            Object obj = flowUtil.getOneData(oldData, split[0]);
                            if (map.get(targetFieldList[0]) instanceof List) {
                                List<Map<String, Object>> childList = (List<Map<String, Object>>) map.get(
                                        targetFieldList[0]);
                                if (CollUtil.isEmpty(childList)) {
                                    childList.add(new HashMap<>());
                                }
                                for (Map<String, Object> objectMap : childList) {
                                    objectMap.put(targetFieldList[1], obj);
                                }
                                map.put(targetFieldList[0], childList);
                            }
                        }
                    }
                } else {
                    // 来源不是子表、目标是子表
                    for (Map<String, Object> map : list) {
                        if (null == map.get(targetFieldList[0])) {
                            List<Map<String, Object>> childList = new ArrayList<>();
                            Map<String, Object> child = new HashMap<>();
                            child.put(targetFieldList[1], childData);
                            childList.add(child);
                            map.put(targetFieldList[0], childList);
                            continue;
                        }
                        if (map.get(targetFieldList[0]) instanceof List) {
                            // 目标子表数据进行赋值
                            List<Map<String, Object>> childList = (List<Map<String, Object>>) map.get(
                                    targetFieldList[0]);
                            for (Map<String, Object> childMap : childList) {
                                childMap.put(targetFieldList[1], childData);
                            }
                        }
                    }
                }
            } else {
                if (sourceFieldList.length > 1) {
                    // 来源是子表、目标不是子表
                    if (oldData.get(sourceFieldList[0]) instanceof List) {
                        List<Map<String, Object>> parentList = (List<Map<String, Object>>) oldData.get(
                                sourceFieldList[0]);
                        // 新增时，一一对应；更新时，取子表第一条数据
                        if (isAdd) {
                            for (int i = 0; i < parentList.size(); i++) {
                                if (list.size() > i) {
                                    Map<String, Object> parentMap = parentList.get(i);
                                    Map<String, Object> map = list.get(i);
                                    Object oneData = flowUtil.getOneData(parentMap, sourceFieldList[1]);
                                    map.put(targetField, oneData);
                                }
                            }
                        } else {
                            if (CollUtil.isNotEmpty(parentList)) {
                                Map<String, Object> parentMap = parentList.get(0);
                                for (Map<String, Object> map : list) {
                                    Object oneData = flowUtil.getOneData(parentMap, sourceFieldList[1]);
                                    map.put(targetField, oneData);
                                }
                            }
                        }
                    } else if (oldData.get(FlowNature.SUB_TABLE) != null) {
                        for (Map<String, Object> map : list) {
                            Object obj = flowUtil.getOneData(oldData, split[0]);
                            map.put(targetFieldList[0], obj);
                        }
                    }
                } else {
                    // 来源不是子表、目标不是子表
                    for (Map<String, Object> map : list) {
                        map.put(targetField, childData);
                    }
                }
            }
        }
        return list;
    }
    
    /**
     * 更新数据
     *
     * @param model 参数
     */
    public void updateData(ExecuteModel model) throws WorkFlowException {
        NodeModel nodeModel = model.getNodeModel();
        String formId = nodeModel.getFormId();
        VisualdevEntity visualdevEntity = serviceUtil.getReleaseInfo(formId);
        String dataSourceForm = nodeModel.getDataSourceForm();
        List<TemplateJsonModel> transferList = nodeModel.getTransferList();
        
        // 没有可修改的数据时，向对应表单中新增一条数据
        boolean unFoundRule = nodeModel.getUnFoundRule();
        
        Map<String, List<Map<String, Object>>> nodeDataMap = model.getNodeDataMap();
        List<Map<String, Object>> maps = nodeDataMap.get(dataSourceForm);
        
        // 数据源可以不选，不选则直接更新目标表单的某些数据
        if (StringUtils.isBlank(dataSourceForm)) {
            transferList = transferList.stream()
                    .filter(e -> ObjectUtil.equals(e.getSourceType(), 2))
                    .collect(Collectors.toList());
            Map<String, Object> map = new HashMap<>();
            for (TemplateJsonModel templateJsonModel : transferList) {
                map.put(templateJsonModel.getTargetField(), templateJsonModel.getSourceValue());
            }
            maps = new ArrayList<>();
            maps.add(map);
        }
        
        // 更新数据
        if (CollUtil.isNotEmpty(maps)) {
            for (Map<String, Object> map : maps) {
                List<Map<String, Object>> tempList = this.getDataList(model, map, new ArrayList<>());
                for (Map<String, Object> tempMap : tempList) {
                    this.setData(tempMap);
                }
                List<Map<String, Object>> list = this.handleData(map, tempList, transferList);
                if (CollUtil.isNotEmpty(list)) {
                    for (Map<String, Object> data : list) {
                        if (null != data.get(FlowFormConstant.ID)) {
                            String id = data.get(FlowFormConstant.ID).toString();
                            serviceUtil.visualUpdate(visualdevEntity, data, id);
                        } else {
                            if (unFoundRule) {
                                serviceUtil.visualCreate(visualdevEntity, data);
                            }
                        }
                    }
                }
            }
        }
    }
    
    /**
     * 删除数据
     *
     * @param model 参数
     */
    public void deleteData(ExecuteModel model) throws WorkFlowException, SQLException {
        NodeModel nodeModel = model.getNodeModel();
        Integer deleteType = nodeModel.getDeleteType();
        
        String formId = nodeModel.getFormId();
        VisualdevEntity visualdevEntity = serviceUtil.getReleaseInfo(formId);
        
        // 直接删除表
        if (ObjectUtil.equals(deleteType, 0)) {
            Integer tableType = nodeModel.getTableType();
            if (ObjectUtil.equals(tableType, 0)) {
                // 删除主表
                List<Map<String, Object>> dataList = this.getDataList(model, new HashMap<>(), new ArrayList<>());
                if (CollUtil.isNotEmpty(dataList)) {
                    serviceUtil.visualDelete(visualdevEntity, dataList);
                }
            } else {
                // 删除子表
                FlowFormDataModel dataModel = new FlowFormDataModel();
                dataModel.setTableName(nodeModel.getSubTable());
                dataModel.setFormId(nodeModel.getFormId());
                dataModel.setRuleMatchLogic(nodeModel.getRuleMatchLogic());
                List<SuperQueryJsonModel> ruleList = nodeModel.getRuleList();
                List<Map<String, Object>> list = JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(ruleList));
                dataModel.setRuleList(list);
                serviceUtil.deleteSubTable(dataModel);
            }
        } else {
            // 按节点删除
            Integer condition = nodeModel.getDeleteCondition();
            String dataSourceForm = nodeModel.getDataSourceForm();
            
            Map<String, List<Map<String, Object>>> nodeDataMap = model.getNodeDataMap();
            List<Map<String, Object>> maps =
                    nodeDataMap.get(dataSourceForm) != null ? nodeDataMap.get(dataSourceForm) : new ArrayList<>();
            
            // 获取条件过滤的目标数据
            List<Map<String, Object>> dataList = new ArrayList<>();
            for (Map<String, Object> map : maps) {
                List<Map<String, Object>> data = this.getDataList(model, map, new ArrayList<>());
                dataList.addAll(data);
            }
            
            // 全部目标数据
            nodeModel.setRuleList(new ArrayList<>());
            List<Map<String, Object>> targetData = this.getDataList(model, new HashMap<>(), new ArrayList<>());
            
            List<Map<String, Object>> intersection;
            List<Map<String, Object>> differentSet = new ArrayList<>();
            
            if (ObjectUtil.equals(condition, 1)) {
                // 存在，删除交集
                intersection = dataList;
                if (CollUtil.isNotEmpty(intersection)) {
                    serviceUtil.visualDelete(visualdevEntity, intersection);
                }
            } else {
                // 不存在，删除差集
                for (Map<String, Object> map : targetData) {
                    String sourceId = map.get(FlowFormConstant.ID).toString();
                    for (Map<String, Object> data : dataList) {
                        String targetId = data.get(FlowFormConstant.ID).toString();
                        if (!ObjectUtil.equals(sourceId, targetId)) {
                            differentSet.add(map);
                        }
                    }
                }
                if (CollUtil.isNotEmpty(differentSet)) {
                    serviceUtil.visualDelete(visualdevEntity, differentSet);
                }
            }
        }
    }
    
    /**
     * 发起审批
     *
     * @param model 参数
     */
    public void launchFlow(ExecuteModel model) throws WorkFlowException {
        NodeModel nodeModel = model.getNodeModel();
        TriggerTaskEntity triggerTask = model.getTriggerTask();
        String flowId = nodeModel.getFlowId();
        List<TemplateJsonModel> transferList = nodeModel.getTransferList();
        
        TemplateEntity template = templateMapper.selectById(flowId);
        if (null == template) {
            return;
        }
        
        // 数据源数据
        String dataSourceForm = nodeModel.getDataSourceForm();
        Map<String, List<Map<String, Object>>> nodeDataMap = model.getNodeDataMap();
        List<Map<String, Object>> maps =
                nodeDataMap.get(dataSourceForm) != null ? nodeDataMap.get(dataSourceForm) : new ArrayList<>();
        
        List<Map<String, Object>> mapList = new ArrayList<>();
        
        for (Map<String, Object> map : maps) {
            List<Map<String, Object>> list = this.handleAddData(map, transferList);
            mapList.addAll(list);
        }
        // 不选数据源的处理
        if (StringUtils.isEmpty(dataSourceForm)) {
            transferList = transferList.stream()
                    .filter(e -> ObjectUtil.equals(e.getSourceType(), FieldEnum.CUSTOM.getCode()))
                    .collect(Collectors.toList());
            Map<String, Object> map = new HashMap<>();
            for (TemplateJsonModel templateJsonModel : transferList) {
                map.put(templateJsonModel.getTargetField(), templateJsonModel.getSourceValue());
            }
            mapList = new ArrayList<>();
            mapList.add(map);
        }
        if (CollUtil.isEmpty(mapList)) {
            return;
        }
        Set<String> userListAll = new HashSet<>();
        if (OperatorEnum.NOMINATOR.getCode().equals(nodeModel.getAssigneeType())) {
            userListAll.addAll(serviceUtil.getUserListAll(nodeModel.getInitiator()));
        } else {
            //表单数据用户
            for (Map<String, Object> map : maps) {
                Object data = flowUtil.getOneData(map, nodeModel.getFormField());
                userListAll.addAll(flowUtil.getUserId(data));
            }
        }
        
        FlowModel flowModel = new FlowModel();
        flowModel.setTemplateId(flowId);
        flowModel.setUserIds(new ArrayList<>(userListAll));
        flowModel.setFormDataList(mapList);
        flowModel.setHasPermission(nodeModel.getHasPermission());
        flowModel.setTaskEntity(model.getTaskEntity());
        
        List<String> taskId = launchFlow(flowModel);
        
        Integer isAsync = nodeModel.getIsAsync();
        if (Objects.equals(FlowNature.CHILD_SYNC, isAsync)) {
            List<TaskEntity> taskList = taskMapper.getInfosSubmit(taskId.toArray(new String[0]), TaskEntity::getId,
                    TaskEntity::getEndTime, TaskEntity::getStatus);
            boolean isFlowEnd = taskList.stream().anyMatch(e -> e.getEndTime() == null);
            if (isFlowEnd) {
                TriggerLaunchflowEntity launchflow = new TriggerLaunchflowEntity();
                launchflow.setId(RandomUtil.uuId());
                launchflow.setTriggerId(triggerTask.getId());
                launchflow.setTaskId(triggerTask.getTaskId());
                launchflow.setNodeId(model.getCurrentNodeId());
                launchflow.setRecordId(model.getRecordId());
                launchflow.setNodeCode(nodeModel.getNodeId());
                launchflow.setNodeName(nodeModel.getNodeName());
                model.setId(launchflow.getId());
                ExtraData extraData = getExtraData(model);
                launchflow.setExtraData(JsonUtil.getObjectToString(extraData));
                launchflow.setTaskIds(JsonUtil.getObjectToString(taskId));
                launchflow.setGroupId(nodeModel.getGroupId());
                launchflow.setRatio(nodeModel.getCompleteRatio());
                
                //存事件和消息
                TriggerEventModel eventModel = new TriggerEventModel();
                launchflow.setEventModel(JsonUtil.getObjectToString(eventModel));
                triggerLaunchflowMapper.insert(launchflow);
            }
        }
    }
    
    /**
     * 发起审批
     *
     * @param flowModel 参数
     */
    public List<String> launchFlow(FlowModel flowModel) throws WorkFlowException {
        String templateId = flowModel.getTemplateId();
        List<String> userIds = flowModel.getUserIds();
        List<Map<String, Object>> formDataList = flowModel.getFormDataList();
        if (CollUtil.isEmpty(formDataList)) {
            throw new WorkFlowException("未选择记录，发起失败");
        }
        TemplateEntity template = templateMapper.selectById(templateId);
        if (null == template) {
            throw new WorkFlowException(MsgCode.WF122.get());
        }
        
        // 判断流程权限
        List<String> userListAll = serviceUtil.getUserListAll(userIds);
        FlowFormModel formIdAndFlowId = flowUtil.getFormIdAndFlowId(userListAll, templateId);
        List<UserEntity> userList = serviceUtil.getUserName(
                Boolean.TRUE.equals(flowModel.getHasPermission()) ? formIdAndFlowId.getUserId()
                        : formIdAndFlowId.getUserIdAll(), true);
        
        return launchFlow(template, flowModel.getTaskEntity(), userList, formDataList);
    }
    
    /**
     * 发起审批
     *
     * @param template     流程
     * @param task         实例
     * @param userList     用户
     * @param formDataList 数据
     */
    public List<String> launchFlow(TemplateEntity template, TaskEntity task, List<UserEntity> userList,
            List<Map<String, Object>> formDataList) throws WorkFlowException {
        if (!ObjectUtil.equals(template.getStatus(), TemplateStatueEnum.UP.getCode())) {
            throw new WorkFlowException(MsgCode.WF140.get());
        }
        if (CollUtil.isEmpty(userList)) {
            throw new WorkFlowException(MsgCode.WF136.get());
        }
        
        TemplateJsonEntity jsonEntity = templateJsonMapper.selectById(template.getFlowId());
        List<TemplateNodeEntity> nodeEntityList = templateNodeMapper.getList(jsonEntity.getId());
        Map<String, NodeModel> nodes = new HashMap<>();
        for (TemplateNodeEntity node : nodeEntityList) {
            nodes.put(node.getNodeCode(), JsonUtil.getJsonToBean(node.getNodeJson(), NodeModel.class));
        }
        
        FlowMethod method = new FlowMethod();
        method.setDeploymentId(jsonEntity.getFlowableId());
        TemplateNodeEntity startNode = nodeEntityList.stream()
                .filter(e -> Objects.equals(NodeEnum.START.getType(), e.getNodeType()))
                .findFirst()
                .orElse(new TemplateNodeEntity());
        if (flowUtil.checkBranch(startNode)) {
            throw new WorkFlowException(MsgCode.WF147.get());
        }
        
        method.setNodeCode(startNode.getNodeCode());
        method.setNodes(nodes);
        method.setNodeEntityList(nodeEntityList);
        method.setTaskEntity(task != null ? task : new TaskEntity());
        // 判断条件、候选人
        try {
            conditionUtil.handleCondition(method);
        } catch (WorkFlowException e) {
            throw new WorkFlowException(MsgCode.WF133.get());
        }
        method.setNextSubFlow(true);
        List<NodeModel> nextApprover = getNextApprover(method);
        if (!flowUtil.checkNextCandidates(nextApprover)) {
            throw new WorkFlowException(MsgCode.WF134.get());
        }
        List<String> taskId = new ArrayList<>();
        UserInfo info = UserProvider.getUser();
        for (UserEntity user : userList) {
            UserInfo userInfo = new UserInfo();
            userInfo.setUserId(user.getId());
            userInfo.setUserName(user.getRealName());
            userInfo.setTenantId(info.getTenantId());
            
            FlowModel model = new FlowModel();
            model.setUserInfo(userInfo);
            model.setFlowId(jsonEntity.getId());
            model.setStatus(TaskStatusEnum.RUNNING.getCode());
            model.setDeploymentId(jsonEntity.getFlowableId());
            model.setNodeEntityList(nodeEntityList);
            for (Map<String, Object> formData : formDataList) {
                model.setFormData(formData);
                if (flowUtil.checkNextError(model, nextApprover, false, false) != 0) {
                    throw new WorkFlowException(MsgCode.WF135.get());
                }
                batchSaveOrSubmit(model);
                TaskEntity taskEntity = model.getTaskEntity();
                if (taskEntity.getRejectDataId() == null) {
                    autoAudit(model);
                }
                handleEvent();
                handleOperator();
                handleTaskStatus();
                taskId.add(taskEntity.getId());
            }
        }
        return taskId;
    }
    
    /**
     * 组装同步流程
     *
     * @param model 参数
     */
    public ExtraData getExtraData(ExecuteModel model) {
        FlowModel flowModel = JsonUtil.getJsonToBean(model.getFlowModel(), FlowModel.class);
        flowModel.setRecordEntity(null);
        flowModel.setTaskEntity(null);
        flowModel.setOperatorEntity(null);
        flowModel.setNodeEntity(null);
        flowModel.setNodeEntityList(null);
        flowModel.setNodes(null);
        flowModel.setJsonEntity(null);
        flowModel.setTemplateEntity(null);
        flowModel.setFileList(null);
        flowModel.setBranchList(new ArrayList<>());
        flowModel.setCandidateList(new HashMap<>());
        flowModel.setErrorRuleUserList(new HashMap<>());
        flowModel.setFormDataList(new ArrayList<>());
        ExtraData extraData = JsonUtil.getJsonToBean(model, ExtraData.class);
        TriggerTaskEntity triggerTask = model.getTriggerTask();
        extraData.setTriggerId(triggerTask.getId());
        extraData.setNodeDataMap(model.getNodeDataMap());
        Map<String, FlowModel> systemMap = new HashMap<>();
        for (SystemAuditModel auditModel : model.getSystemList()) {
            OperatorEntity operator = auditModel.getOperator();
            FlowModel systemModel = JsonUtil.getJsonToBean(auditModel.getFlowModel(), FlowModel.class);
            if (operator != null) {
                systemModel.setRecordEntity(null);
                systemModel.setTaskEntity(null);
                systemModel.setOperatorEntity(null);
                systemModel.setNodeEntity(null);
                systemModel.setNodeEntityList(null);
                systemModel.setNodes(null);
                systemModel.setJsonEntity(null);
                systemModel.setTemplateEntity(null);
                systemMap.put(operator.getId(), systemModel);
            }
        }
        extraData.setSystemMap(systemMap);
        List<String> operatorIdList = model.getOperatorList()
                .stream()
                .map(OperatorEntity::getId)
                .collect(Collectors.toList());
        extraData.setOperatorIdList(operatorIdList);
        List<String> subTaskIdList = model.getSubTaskList()
                .stream()
                .map(TaskEntity::getId)
                .collect(Collectors.toList());
        extraData.setSubTaskIdList(subTaskIdList);
        extraData.setFlowModel(flowModel);
        return extraData;
    }
    
    /**
     * 组装同步流程
     *
     * @param extraData 参数
     */
    public ExecuteModel getExecuteModel(ExtraData extraData) throws WorkFlowException {
        String flowId = extraData.getFlowId();
        String triggerId = extraData.getTriggerId();
        TemplateJsonEntity jsonEntity = templateJsonMapper.selectById(flowId);
        if (jsonEntity != null) {
            ExecuteModel executeModel = JsonUtil.getJsonToBean(extraData, ExecuteModel.class);
            FlowModel flowModel = executeModel.getFlowModel();
            String taskId = extraData.getTaskId();
            Map<String, NodeModel> nodes = new HashMap<>();
            if (StringUtils.isNotEmpty(taskId)) {
                flowUtil.setFlowModel(taskId, flowModel);
                nodes = flowModel.getNodes();
            } else {
                List<TemplateNodeEntity> nodeEntityList = templateNodeMapper.getList(flowId);
                for (TemplateNodeEntity nodeEntity : nodeEntityList) {
                    nodes.put(nodeEntity.getNodeCode(),
                            JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class));
                }
            }
            executeModel.setTaskEntity(flowModel.getTaskEntity());
            executeModel.setNodes(nodes);
            TriggerTaskEntity triggerTask = triggerTaskMapper.selectById(triggerId);
            executeModel.setTriggerTask(triggerTask);
            return executeModel;
        }
        return null;
    }
    
    /**
     * 创建日程
     *
     * @param model 参数
     */
    public void createSchedule(ExecuteModel model) throws WorkFlowException {
        ScheduleNewCrForm fo = new ScheduleNewCrForm();
        NodeModel nodeModel = model.getNodeModel();
        
        Map<String, List<Map<String, Object>>> nodeDataMap = model.getNodeDataMap();
        
        List<String> list = ImmutableList.of(nodeModel.getCreatorUserId());
        List<String> creatorUserIds = this.getUserList(list, nodeModel.getCreatorUserIdSourceType(), nodeDataMap);
        if (CollUtil.isEmpty(creatorUserIds)) {
            throw new WorkFlowException("找不到创建人");
        }
        
        Integer titleSourceType = nodeModel.getTitleSourceType();
        String title = this.getFieldValue(nodeModel.getTitle(), titleSourceType, nodeDataMap);
        fo.setTitle(title);
        
        String contents = this.getFieldValue(nodeModel.getContents(), nodeModel.getContentsSourceType(), nodeDataMap);
        fo.setContent(contents);
        
        String startDay = this.getFieldValue(nodeModel.getStartDay(), nodeModel.getStartDaySourceType(), nodeDataMap);
        if (StringUtils.isBlank(startDay)) {
            throw new WorkFlowException("开始时间不能为空");
        }
        fo.setStartDay(Long.valueOf(StringUtils.isBlank(startDay) ? new Date().getTime() + "" : startDay));
        fo.setStartTime(nodeModel.getStartTime());
        
        String endDay = this.getFieldValue(nodeModel.getEndDay(), nodeModel.getEndDaySourceType(), nodeDataMap);
        
        if ((ObjectUtil.equals(nodeModel.getDuration(), -1) || ObjectUtil.equals(nodeModel.getAllDay(), 1))
                && StringUtils.isBlank(endDay)) {
            throw new WorkFlowException("结束时间不能为空");
        }
        
        fo.setEndDay(Long.valueOf(StringUtils.isBlank(endDay) ? new Date().getTime() + "" : endDay));
        fo.setEndTime(nodeModel.getEndTime());
        String category = nodeModel.getCategory();
        fo.setCategory(StringUtils.isNotEmpty(category) ? category : "391233231405462789");
        
        fo.setDuration(nodeModel.getDuration());
        fo.setAllDay(nodeModel.getAllDay());
        fo.setFiles(nodeModel.getFiles());
        
        List<String> value = this.getUserList(nodeModel.getToUserIds(), nodeModel.getToUserIdsSourceType(),
                nodeDataMap);
        fo.setToUserIds(value);
        fo.setColor(nodeModel.getColor());
        fo.setReminderType(nodeModel.getReminderType());
        fo.setReminderTime(nodeModel.getReminderTime());
        fo.setSend(nodeModel.getSend());
        fo.setSendName(nodeModel.getSendName());
        fo.setRepetition(nodeModel.getRepetition());
        fo.setRepeatTime(nodeModel.getRepeatTime());
        
        for (String creatorUserId : creatorUserIds) {
            ScheduleNewCrForm jsonToBean = JsonUtil.getJsonToBean(fo, ScheduleNewCrForm.class);
            jsonToBean.setCreatorUserId(creatorUserId);
            serviceUtil.createSchedule(jsonToBean);
        }
    }
    
    /**
     * 获取数据
     *
     * @param value       数据
     * @param sourceType  类型
     * @param nodeDataMap 数据
     */
    public String getFieldValue(String value, Integer sourceType, Map<String, List<Map<String, Object>>> nodeDataMap) {
        if (ObjectUtil.equals(sourceType, FieldEnum.FIELD.getCode())) {
            String[] split = value.split("\\|");
            if (split.length > 1) {
                List<Map<String, Object>> data = nodeDataMap.get(split[1]);
                if (CollUtil.isNotEmpty(data)) {
                    Map<String, Object> map = data.get(0);
                    if (ObjectUtil.equals(split[0], DataInterfaceVarConst.FORM_ID)) {
                        value = map.get(FlowFormConstant.ID) + "";
                    } else {
                        value = this.getStrData(map, split[0]);
                    }
                    return value;
                }
            }
            return null;
        }
        return value;
    }
    
    /**
     * 获取用户
     *
     * @param value       用户
     * @param sourceType  类型
     * @param nodeDataMap 数据
     */
    public List<String> getUserList(List<String> value, Integer sourceType,
            Map<String, List<Map<String, Object>>> nodeDataMap) {
        if (ObjectUtil.equals(sourceType, FieldEnum.FIELD.getCode()) && CollUtil.isNotEmpty(value)) {
            List<String> userIdList = new ArrayList<>();
            String str = value.get(0);
            String[] split = str.split("\\|");
            if (split.length > 1) {
                List<Map<String, Object>> dataList = nodeDataMap.get(split[1]);
                if (ObjectUtil.isNotEmpty(dataList)) {
                    Object obj = flowUtil.getOneData(dataList.get(0), split[0]);
                    userIdList.addAll(flowUtil.getUserId(obj));
                }
            }
            return serviceUtil.getUserName(userIdList, true)
                    .stream()
                    .map(UserEntity::getId)
                    .collect(Collectors.toList());
        }
        return value == null ? new ArrayList<>() : serviceUtil.getUserListAll(value);
    }
    
    /**
     * webhook触发
     *
     * @param id       流程id
     * @param tenantId 租户
     * @param body     数据
     */
    public void handleWebhookTrigger(String id, String tenantId, Map<String, Object> body) throws WorkFlowException {
        TemplateJsonEntity jsonEntity = templateJsonMapper.selectById(id);
        if (null == jsonEntity) {
            throw new WorkFlowException(MsgCode.VS016.get());
        }
        if (!ObjectUtil.equals(jsonEntity.getState(), TemplateJsonStatueEnum.START.getCode())) {
            throw new WorkFlowException("版本未启用");
        }
        List<TemplateNodeEntity> nodeEntityList = templateNodeMapper.getList(jsonEntity.getId());
        TemplateNodeEntity nodeEntity = nodeEntityList.stream()
                .filter(e -> ObjectUtil.equals(e.getNodeType(), NodeEnum.WEBHOOK_TRIGGER.getType()))
                .findFirst()
                .orElse(null);
        if (null != nodeEntity) {
            NodeModel nodeModel = JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class);
            List<Map<String, Object>> dataList = new ArrayList<>();
            Map<String, Object> map = new HashMap<>();
            List<FieLdsModel> formFieldList = nodeModel.getFormFieldList();
            for (FieLdsModel fieLdsModel : formFieldList) {
                map.put(fieLdsModel.getId(), body.get(fieLdsModel.getId()));
            }
            dataList.add(map);
            String token = AuthUtil.loginTempUser(jsonEntity.getCreatorUserId(), tenantId);
            UserInfo userInfo = UserProvider.getUser(token);
            UserProvider.setLoginUser(userInfo);
            UserProvider.setLocalLoginUser(userInfo);
            ExecuteModel model = new ExecuteModel();
            model.setFlowId(jsonEntity.getId());
            model.setDataList(dataList);
            FlowModel flowModel = new FlowModel();
            flowModel.setUserInfo(userInfo);
            model.setFlowModel(flowModel);
            this.execute(model);
        }
    }
    
    /**
     * 通知触发
     *
     * @param triggerNode 参数
     * @param userInfo    用户
     */
    public void msgTrigger(TemplateNodeEntity triggerNode, UserInfo userInfo) throws WorkFlowException {
        String flowId = triggerNode.getFlowId();
        ExecuteModel model = new ExecuteModel();
        model.setFlowId(flowId);
        FlowModel flowModel = new FlowModel();
        flowModel.setUserInfo(userInfo);
        model.setFlowModel(flowModel);
        this.execute(model);
    }
    
    /**
     * 全局属性配置的消息通知
     *
     * @param model 参数
     * @param mark  类型 1.开始执行 2.执行失败
     */
    public void globalMsg(ExecuteModel model, Integer mark) throws WorkFlowException {
        TriggerTaskEntity triggerTask = model.getTriggerTask();
        FlowModel flowModel = model.getFlowModel();
        UserInfo userInfo = flowModel.getUserInfo();
        Map<String, NodeModel> nodes = model.getNodes();
        
        NodeModel global = nodes.get(NodeEnum.GLOBAL.getType());
        if (null == global) {
            return;
        }
        int templateType = FlowNature.QUEST;
        String flowId = model.getFlowId();
        TemplateJsonEntity jsonEntity = templateJsonMapper.selectById(flowId);
        if (null != jsonEntity) {
            TemplateEntity template = templateMapper.selectById(jsonEntity.getTemplateId());
            if (template != null) {
                templateType = template.getType();
            }
        }
        
        List<String> code = new ArrayList<>();
        if (Objects.equals(mark, 1)) {
            if (Objects.equals(FlowNature.DECISION, templateType)) {
                code.add(TaskMsgEnum.DECISION_STREAM_START.getCode());
            } else {
                code.add(TaskMsgEnum.TASK_STREAM_START.getCode());
            }
        } else {
            if (Objects.equals(FlowNature.DECISION, templateType)) {
                code.add(TaskMsgEnum.DECISION_STREAM_EXECUTE_FAILED.getCode());
            } else {
                code.add(TaskMsgEnum.TASK_STREAM_EXECUTE_FAILED.getCode());
            }
        }
        MsgConfig msgConfig;
        if (ObjectUtil.equals(mark, 1)) {
            msgConfig = global.getStartMsgConfig();
        } else {
            msgConfig = global.getFailMsgConfig();
        }
        Integer on = msgConfig.getOn();
        boolean acquiesce = ObjectUtil.equals(on, 3);
        String msg = acquiesce ? String.join("", code) : msgConfig.getMsgId();
        String msgId = ObjectUtil.equals(on, 0) ? "" : msg;
        
        List<String> msgUserType = global.getMsgUserType();
        List<String> msgUserIds = global.getMsgUserIds();
        
        Set<String> userIdList = new HashSet<>();
        for (String type : msgUserType) {
            switch (type) {
                case "1":
                    userIdList.add(triggerTask.getCreatorUserId());
                    break;
                case "2":
                    userIdList.add(serviceUtil.getAdmin());
                    break;
                case "3":
                    List<String> userList = serviceUtil.getUserListAll(msgUserIds);
                    userIdList.addAll(userList);
                    break;
                default:
                    break;
            }
        }
        
        Map<String, Object> dataMap = new HashMap<>(
                ImmutableMap.of(FlowConstant.TITLE, triggerTask.getFullName(), FlowConstant.CREATORUSERNAME, ""));
        
        List<SendConfigJson> templateJson = msgConfig.getTemplateJson();
        List<IntegrateTplModel> jsonToList = JsonUtil.getJsonToList(templateJson, IntegrateTplModel.class);
        
        if (StringUtils.isNotEmpty(msgId) && CollUtil.isNotEmpty(userIdList)) {
            Map<String, Object> map = acquiesce ? dataMap : this.templateJson(jsonToList, new HashMap<>(), userInfo);
            if (!acquiesce) {
                for (IntegrateTplModel tplModel : jsonToList) {
                    map.put(tplModel.getId() + FlowConstant.TITLE, triggerTask.getFullName());
                }
            }
            try {
                flowUtil.message(msgId, new ArrayList<>(userIdList), map, userInfo);
            } catch (WorkFlowException e) {
                log.error(e.getMessage(), e);
            }
        }
    }
    
}
