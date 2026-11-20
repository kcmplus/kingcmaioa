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
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.google.common.collect.ImmutableList;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.ActionResultCode;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.CommonVariate;
import com.kingcmaioa.base.model.systemconfig.SysConfigModel;
import com.kingcmaioa.constant.KingcmaioaConst;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.constant.MsgSysParam;
import com.kingcmaioa.constant.PermissionConst;
import com.kingcmaioa.emnus.OrgTypeEnum;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.CandidatesEntity;
import com.kingcmaioa.flowable.entity.CirculateEntity;
import com.kingcmaioa.flowable.entity.CommentEntity;
import com.kingcmaioa.flowable.entity.DelegateEntity;
import com.kingcmaioa.flowable.entity.DelegateInfoEntity;
import com.kingcmaioa.flowable.entity.EventLogEntity;
import com.kingcmaioa.flowable.entity.LaunchUserEntity;
import com.kingcmaioa.flowable.entity.OperatorEntity;
import com.kingcmaioa.flowable.entity.RecordEntity;
import com.kingcmaioa.flowable.entity.TaskEntity;
import com.kingcmaioa.flowable.entity.TemplateEntity;
import com.kingcmaioa.flowable.entity.TemplateJsonEntity;
import com.kingcmaioa.flowable.entity.TemplateNodeEntity;
import com.kingcmaioa.flowable.entity.TriggerLaunchflowEntity;
import com.kingcmaioa.flowable.enums.ConfigEnum;
import com.kingcmaioa.flowable.enums.DivideRuleEnum;
import com.kingcmaioa.flowable.enums.ErrorRuleEnum;
import com.kingcmaioa.flowable.enums.EventEnum;
import com.kingcmaioa.flowable.enums.ExtraRuleEnum;
import com.kingcmaioa.flowable.enums.FieldEnum;
import com.kingcmaioa.flowable.enums.NodeEnum;
import com.kingcmaioa.flowable.enums.OperatorEnum;
import com.kingcmaioa.flowable.enums.OperatorStateEnum;
import com.kingcmaioa.flowable.enums.RecordEnum;
import com.kingcmaioa.flowable.enums.TaskStatusEnum;
import com.kingcmaioa.flowable.enums.TemplateJsonStatueEnum;
import com.kingcmaioa.flowable.enums.TemplateStatueEnum;
import com.kingcmaioa.flowable.mapper.CandidatesMapper;
import com.kingcmaioa.flowable.mapper.CirculateMapper;
import com.kingcmaioa.flowable.mapper.CommentMapper;
import com.kingcmaioa.flowable.mapper.DelegateInfoMapper;
import com.kingcmaioa.flowable.mapper.DelegateMapper;
import com.kingcmaioa.flowable.mapper.EventLogMapper;
import com.kingcmaioa.flowable.mapper.LaunchUserMapper;
import com.kingcmaioa.flowable.mapper.OperatorMapper;
import com.kingcmaioa.flowable.mapper.RecordMapper;
import com.kingcmaioa.flowable.mapper.TaskLineMapper;
import com.kingcmaioa.flowable.mapper.TaskMapper;
import com.kingcmaioa.flowable.mapper.TemplateJsonMapper;
import com.kingcmaioa.flowable.mapper.TemplateMapper;
import com.kingcmaioa.flowable.mapper.TemplateNodeMapper;
import com.kingcmaioa.flowable.mapper.TriggerLaunchflowMapper;
import com.kingcmaioa.flowable.model.flowable.CompleteFo;
import com.kingcmaioa.flowable.model.flowable.FlowAbleUrl;
import com.kingcmaioa.flowable.model.flowable.FlowableTaskModel;
import com.kingcmaioa.flowable.model.flowable.JumpFo;
import com.kingcmaioa.flowable.model.flowable.NextOrPrevFo;
import com.kingcmaioa.flowable.model.flowable.OutgoingFlowsFo;
import com.kingcmaioa.flowable.model.free.FreeModel;
import com.kingcmaioa.flowable.model.message.DelegateModel;
import com.kingcmaioa.flowable.model.message.FlowEventModel;
import com.kingcmaioa.flowable.model.message.FlowMsgModel;
import com.kingcmaioa.flowable.model.operator.OperatorVo;
import com.kingcmaioa.flowable.model.record.RecordVo;
import com.kingcmaioa.flowable.model.task.AuditModel;
import com.kingcmaioa.flowable.model.task.FlowMethod;
import com.kingcmaioa.flowable.model.task.FlowModel;
import com.kingcmaioa.flowable.model.task.SubParameterModel;
import com.kingcmaioa.flowable.model.task.TaskPagination;
import com.kingcmaioa.flowable.model.task.TaskUserListModel;
import com.kingcmaioa.flowable.model.templatejson.FlowFormModel;
import com.kingcmaioa.flowable.model.templatejson.FlowParamModel;
import com.kingcmaioa.flowable.model.templatejson.TemplateJsonInfoVO;
import com.kingcmaioa.flowable.model.templatenode.FlowErrorModel;
import com.kingcmaioa.flowable.model.templatenode.TemplateNodeUpFrom;
import com.kingcmaioa.flowable.model.templatenode.nodejson.ApproversConfig;
import com.kingcmaioa.flowable.model.templatenode.nodejson.Assign;
import com.kingcmaioa.flowable.model.templatenode.nodejson.AssignRule;
import com.kingcmaioa.flowable.model.templatenode.nodejson.FileConfig;
import com.kingcmaioa.flowable.model.templatenode.nodejson.FuncConfig;
import com.kingcmaioa.flowable.model.templatenode.nodejson.GroupsModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.InterfaceConfig;
import com.kingcmaioa.flowable.model.templatenode.nodejson.MsgConfig;
import com.kingcmaioa.flowable.model.templatenode.nodejson.NodeModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.TemplateJsonModel;
import com.kingcmaioa.flowable.model.util.FlowConstant;
import com.kingcmaioa.flowable.model.util.FlowContextHolder;
import com.kingcmaioa.flowable.model.util.FlowNature;
import com.kingcmaioa.message.model.SentMessageForm;
import com.kingcmaioa.permission.entity.OrganizeEntity;
import com.kingcmaioa.permission.entity.PositionEntity;
import com.kingcmaioa.permission.entity.RoleRelationEntity;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.entity.UserRelationEntity;
import com.kingcmaioa.util.Constants;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.FlowFormConstant;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TableFeildsEnum;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.flow.FlowXmlUtil;
import com.kingcmaioa.util.flow.xml.XmlModel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.StringSubstitutor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
public class FlowUtil {
    
    private final FlowAbleUrl flowAbleUrl;
    
    private final ServiceUtil serviceUtil;
    
    private final CandidatesMapper candidatesMapper;
    
    private final OperatorMapper operatorMapper;
    
    private final LaunchUserMapper launchUserMapper;
    
    private final TemplateMapper templateMapper;
    
    private final RecordMapper recordMapper;
    
    private final EventLogMapper eventLogMapper;
    
    private final DelegateMapper delegateMapper;
    
    private final DelegateInfoMapper delegateInfoMapper;
    
    private final CommentMapper commentMapper;
    
    private final TaskMapper taskMapper;
    
    private final TaskLineMapper taskLineMapper;
    
    private final CirculateMapper circulateMapper;
    
    private final TemplateJsonMapper templateJsonMapper;
    
    private final TemplateNodeMapper templateNodeMapper;
    
    private final TriggerLaunchflowMapper triggerLaunchflowMapper;
    
    //-------------------------------taskUtil------------------------------------------------------------
    
    /**
     * 组装接口数据
     *
     * @param flowModel     参数
     * @param delegate      委托人
     * @param createUser    创建人
     * @param jsonModelList 接口数据
     */
    public static Map<String, String> parameterMap(FlowModel flowModel, List<TemplateJsonModel> jsonModelList,
            UserEntity createUser, UserEntity delegate) {
        Map<String, Object> data = flowModel.getFormData();
        TaskEntity task = flowModel.getTaskEntity();
        RecordEntity recordEntity = flowModel.getRecordEntity();
        Map<String, String> parameterMap = new HashMap<>();
        for (TemplateJsonModel templateJsonModel : jsonModelList) {
            String fieldId = templateJsonModel.getField();
            String msgTemplateId = templateJsonModel.getMsgTemplateId();
            String relationField = templateJsonModel.getRelationField();
            Integer sourceType = templateJsonModel.getSourceType();
            Map<String, Object> parameterData =
                    task.getGlobalParameter() != null ? JsonUtil.stringToMap(task.getGlobalParameter())
                            : new HashMap<>();
            String parameterValue =
                    parameterData.get(relationField) != null ? String.valueOf(parameterData.get(relationField)) : "";
            boolean isList = data.get(relationField) instanceof List;
            String string = isList ? JsonUtil.getObjectToString(data.get(relationField))
                    : String.valueOf(data.get(relationField));
            String dataValue = data.get(relationField) != null ? string : "";
            String value =
                    Objects.equals(FieldEnum.SOURCE_GLOBAL.getCode(), sourceType) ? parameterValue : relationField;
            String dataJson = Objects.equals(FieldEnum.FIELD.getCode(), sourceType) ? dataValue : value;
            FlowEventModel eventModel = new FlowEventModel();
            eventModel.setData(data);
            eventModel.setDataJson(dataJson);
            eventModel.setRecordEntity(recordEntity);
            eventModel.setTemplateJson(templateJsonModel);
            eventModel.setTaskEntity(task);
            eventModel.setCreateUser(createUser);
            eventModel.setDelegate(delegate);
            dataJson = data(eventModel);
            parameterMap.put((StringUtil.isNotEmpty(msgTemplateId) ? msgTemplateId : "") + fieldId, dataJson);
        }
        return parameterMap;
    }
    
    /**
     * 组装接口数据
     *
     * @param eventModel 参数
     */
    public static String data(FlowEventModel eventModel) {
        RecordEntity recordEntity = eventModel.getRecordEntity();
        TemplateJsonModel templateJson = eventModel.getTemplateJson();
        String relationField =
                StringUtil.isNotEmpty(templateJson.getRelationField()) ? templateJson.getRelationField() : "";
        List<Integer> typeList = ImmutableList.of(FieldEnum.FIELD.getCode(), FieldEnum.SOURCE_SYSTEM.getCode());
        boolean isType = typeList.contains(templateJson.getSourceType());
        String dataJson = eventModel.getDataJson();
        Map<String, Object> data = eventModel.getData();
        UserInfo userInfo = UserProvider.getUser();
        String userId = userInfo.getUserId();
        String userName = userInfo.getUserName() != null ? userInfo.getUserName() : "";
        String value = dataJson;
        TaskEntity taskEntity = eventModel.getTaskEntity();
        if (isType) {
            switch (relationField) {
                case FlowConstant.FLOW_ID:
                    value = taskEntity.getFlowId();
                    break;
                case FlowConstant.TASK_ID:
                    value = taskEntity.getId();
                    break;
                case FlowConstant.EVENT_ID:
                    //外部节点才有
                    value = recordEntity.getNodeId();
                    break;
                case FlowConstant.TASK_NODE_ID:
                    value = recordEntity.getNodeCode();
                    break;
                case FlowConstant.FLOW_FULL_NAME:
                    value = taskEntity.getFlowName();
                    break;
                case FlowConstant.TASK_FULL_NAME:
                    value = taskEntity.getFullName();
                    break;
                case FlowConstant.FORMDATA:
                    value = new JSONObject(data).toJSONString();
                    break;
                case FlowConstant.LAUNCH_USER_ID:
                    value = taskEntity.getCreatorUserId();
                    break;
                case FlowConstant.LAUNCH_USER_NAME:
                case FlowConstant.CREATORUSERNAME:
                case FlowConstant.MANDATOR:
                    UserEntity createUser = eventModel.getCreateUser();
                    value = createUser != null ? createUser.getRealName() : "";
                    break;
                case FlowConstant.FLOW_OPERATOR_USER_ID:
                    value = userId;
                    break;
                case FlowConstant.FLOW_OPERATOR_USER_NAME:
                case FlowConstant.APPROVER:
                    value = userName;
                    break;
                case FlowConstant.SENDTIME:
                    value = DateUtil.getNow().substring(11);
                    break;
                case FlowConstant.MANDATARY:
                    UserEntity delegate = eventModel.getDelegate();
                    value = delegate != null ? delegate.getRealName() : "";
                    break;
                default:
                    String[] model = StringUtil.isNotEmpty(relationField) ? relationField.split("-") : new String[] {};
                    if (model.length > 1) {
                        Object dataList = data.get(model[0]);
                        if (dataList instanceof List) {
                            List<Map<String, Object>> listAll = (List<Map<String, Object>>) dataList;
                            List<Object> list = new ArrayList<>();
                            for (Map<String, Object> objectMap : listAll) {
                                if (objectMap.get(model[1]) != null) {
                                    list.add(objectMap.get(model[1]));
                                }
                            }
                            value = JsonUtil.getObjectToString(list);
                        }
                    }
                    break;
            }
        }
        return value;
    }
    
    /**
     * 组装接口数据
     *
     * @param flowModel     参数
     * @param jsonModelList 接口数据
     */
    public Map<String, String> parameterMap(FlowModel flowModel, List<TemplateJsonModel> jsonModelList) {
        TaskEntity task = flowModel.getTaskEntity();
        List<String> creator = ImmutableList.of(FlowConstant.LAUNCH_USER_NAME, FlowConstant.CREATORUSERNAME,
                FlowConstant.MANDATOR);
        List<TemplateJsonModel> templateList = jsonModelList.stream()
                .filter(e -> Objects.equals(e.getSourceType(), FieldEnum.SOURCE_SYSTEM.getCode()))
                .collect(Collectors.toList());
        boolean isCreator = templateList.stream().anyMatch(e -> creator.contains(e.getRelationField()));
        UserEntity createUser = null;
        if (isCreator) {
            createUser = serviceUtil.getUserInfo(task.getCreatorUserId());
        }
        List<String> mandatary = ImmutableList.of(FlowConstant.MANDATARY);
        boolean isMandatary = templateList.stream().anyMatch(e -> mandatary.contains(e.getRelationField()));
        UserEntity delegate = null;
        if (isMandatary) {
            delegate =
                    StringUtil.isNotEmpty(task.getDelegateUserId()) ? serviceUtil.getUserInfo(task.getDelegateUserId())
                            : null;
        }
        return parameterMap(flowModel, jsonModelList, createUser, delegate);
    }
    
    /**
     * 判断任务是否在挂起状态
     *
     * @param taskEntity 任务
     */
    public void isSuspend(TaskEntity taskEntity) throws WorkFlowException {
        Integer status = taskEntity != null ? taskEntity.getStatus() : null;
        if (TaskStatusEnum.PAUSED.getCode().equals(status)) {
            throw new WorkFlowException(MsgCode.WF114.get());
        }
    }
    
    /**
     * 判断任务是否终止状态
     *
     * @param taskEntity 任务
     */
    public void isCancel(TaskEntity taskEntity) throws WorkFlowException {
        Integer status = taskEntity != null ? taskEntity.getStatus() : null;
        if (ObjectUtil.equals(TaskStatusEnum.CANCEL.getCode(), status)) {
            throw new WorkFlowException(MsgCode.WF123.get());
        }
    }
    
    /**
     * 判断任务是否同步任务
     *
     * @param taskEntity 任务
     */
    public void isTrigger(TaskEntity taskEntity) throws WorkFlowException {
        isTrigger(taskEntity, null);
    }
    
    /**
     * 判断任务是否同步任务
     *
     * @param taskEntity 任务
     * @param nodeCode   节点
     */
    public void isTrigger(TaskEntity taskEntity, List<String> nodeCode) throws WorkFlowException {
        String taskId = taskEntity != null ? taskEntity.getId() : "";
        if (StringUtil.isNotEmpty(taskId)) {
            List<TriggerLaunchflowEntity> taskList = triggerLaunchflowMapper.getTaskList(ImmutableList.of(taskId),
                    nodeCode);
            if (!taskList.isEmpty()) {
                throw new WorkFlowException(MsgCode.WF158.get());
            }
        }
    }
    
    /**
     * 判断是否选择分支
     *
     * @param nodeEntity 节点
     */
    public boolean checkBranch(TemplateNodeEntity nodeEntity) {
        NodeModel nodeModel = JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class);
        return this.checkBranch(nodeModel);
    }
    
    /**
     * 判断是否选择分支
     *
     * @param nodeModel 节点
     */
    public boolean checkBranch(NodeModel nodeModel) {
        String divideRule = nodeModel.getDivideRule();
        return ObjectUtil.equals(DivideRuleEnum.CHOOSE.getType(), divideRule);
    }
    
    /**
     * 判断是否自由节点
     *
     * @param nodeModel 节点
     */
    public boolean checkFree(NodeModel nodeModel) {
        Boolean freeNode = nodeModel.getFreeNode();
        return Boolean.TRUE.equals(freeNode);
    }
    
    /**
     * 获取数据
     *
     * @param map 数据
     * @param key 字段
     */
    public Object getOneData(Map<String, Object> map, String key) {
        Object obj = null;
        if (null != map) {
            obj = map.get(key + FlowNature.FORM_FIELD_SUFFIX);
            if (null == obj) {
                obj = map.get(key);
            }
        }
        return obj;
    }
    
    /**
     * 验证是否有候选人
     *
     * @param nodeList 节点数据
     */
    public boolean checkNextCandidates(List<NodeModel> nodeList) {
        if (CollUtil.isNotEmpty(nodeList)) {
            for (NodeModel node : nodeList) {
                if (Boolean.TRUE.equals(node.getIsCandidates())) {
                    return false;
                }
            }
        }
        return true;
    }
    
    /**
     * 字段的值获取用户
     *
     * @param data
     */
    public List<String> getUserId(Object data) {
        List<String> userIdList = new ArrayList<>();
        if (ObjectUtil.isNotEmpty(data)) {
            List<String> list = new ArrayList<>();
            try {
                list.addAll(JsonUtil.getJsonToList(String.valueOf(data), String.class));
            } catch (Exception e) {
                log.info(e.getMessage());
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
            List<UserRelationEntity> userRelationList = serviceUtil.getListByObjectIdAll(id);
            List<RoleRelationEntity> roleRelationList = serviceUtil.getListByRoleId(id);
            List<String> userList = serviceUtil.getUserListAll(list);
            List<String> userRelation = userRelationList.stream()
                    .map(UserRelationEntity::getUserId)
                    .collect(Collectors.toList());
            List<String> roleRelation = roleRelationList.stream()
                    .map(RoleRelationEntity::getObjectId)
                    .collect(Collectors.toList());
            Set<String> handleIdAll = new HashSet<>();
            handleIdAll.addAll(userRelation);
            handleIdAll.addAll(roleRelation);
            handleIdAll.addAll(id);
            handleIdAll.addAll(userList);
            userIdList.addAll(handleIdAll);
        }
        return userIdList;
    }
    
    /**
     * 判断异常处理是否是  上一个节点审批人指定处理人、无法提交
     *
     * @param flowModel     参数
     * @param nextApprover  下个节点
     * @param nodeFlag      是否添加异常
     * @param notSubmitFlag 是否抛异常
     */
    public int checkNextError(FlowModel flowModel, List<NodeModel> nextApprover, boolean nodeFlag,
            boolean notSubmitFlag) throws WorkFlowException {
        return this.checkNextError(flowModel, nextApprover, nodeFlag, notSubmitFlag, false);
    }
    
    /**
     * 判断异常处理是否是  上一个节点审批人指定处理人、无法提交
     *
     * @param flowModel     参数
     * @param nextApprover  下个节点
     * @param nodeFlag      是否添加异常
     * @param notSubmitFlag 是否抛异常
     * @param errorFlag     返回异常数据
     */
    public int checkNextError(FlowModel flowModel, List<NodeModel> nextApprover, boolean nodeFlag,
            boolean notSubmitFlag, boolean errorFlag) throws WorkFlowException {
        List<TemplateNodeEntity> nodeEntityList = flowModel.getNodeEntityList();
        TaskEntity taskEntity = flowModel.getTaskEntity();
        List<FlowErrorModel> errorList = new ArrayList<>();
        for (NodeModel nodeModel : nextApprover) {
            // 候选人节点跳过
            if (Boolean.TRUE.equals(nodeModel.getIsCandidates())) {
                continue;
            }
            TemplateNodeEntity nodeEntity = nodeEntityList.stream()
                    .filter(e -> e.getNodeCode().equals(nodeModel.getNodeId()))
                    .findFirst()
                    .orElse(null);
            // 获取审批人
            FlowMethod flowMethod = new FlowMethod();
            flowMethod.setFlowModel(flowModel);
            flowMethod.setTaskEntity(taskEntity);
            flowMethod.setNodeEntity(nodeEntity);
            flowMethod.setNodeEntityList(nodeEntityList);
            flowMethod.setErrorRule(true);
            flowMethod.setExtraRule(true);
            
            Integer node = flowMethod.getNode();
            Integer notSubmit = flowMethod.getNotSubmit();
            
            if (node > 0) {
                if (nodeFlag) {
                    handleErrorRule(nodeModel, errorList);
                } else {
                    return 1;
                }
            }
            if (notSubmit > 0) {
                if (notSubmitFlag) {
                    throw new WorkFlowException(MsgCode.WF061.get());
                }
                return 2;
            }
        }
        if (errorFlag && CollUtil.isNotEmpty(errorList)) {
            flowModel.setErrorList(errorList);
            return 3;
        }
        if (!errorList.isEmpty()) {
            AuditModel model = new AuditModel();
            model.setErrorCodeList(new HashSet<>(errorList));
            throw new WorkFlowException(ActionResultCode.SUCCESS.getCode(), JsonUtil.getObjectToString(model));
        }
        return 0;
    }
    
    /**
     * 附加条件
     *
     * @param userIdAll 用户
     * @param taskId    实例
     * @param rule      范围
     */
    public void rule(List<String> userIdAll, String taskId, int rule) {
        LaunchUserEntity flowUser = launchUserMapper.getInfoByTask(taskId);
        if (flowUser != null) {
            rule(userIdAll, flowUser, rule);
        }
    }
    
    /**
     * 附加条件
     *
     * @param userIdAll 用户
     * @param flowUser  发起用户
     * @param rule      范围
     */
    public void rule(List<String> userIdAll, LaunchUserEntity flowUser, int rule) {
        List<Integer> ruleList = ImmutableList.of(ExtraRuleEnum.ORGANIZE.getCode(), ExtraRuleEnum.POSITION.getCode(),
                ExtraRuleEnum.MANAGER.getCode(), ExtraRuleEnum.SUBORDINATE.getCode(),
                ExtraRuleEnum.DEPARTMENT.getCode());
        if (ruleList.contains(rule) && flowUser != null) {
            List<String> organizeList =
                    flowUser.getOrganizeId() != null ? Arrays.asList(flowUser.getOrganizeId().split(","))
                            : new ArrayList<>();
            List<String> positionList =
                    flowUser.getPositionId() != null ? Arrays.asList(flowUser.getPositionId().split(","))
                            : new ArrayList<>();
            List<String> managerList =
                    flowUser.getManagerId() != null ? Arrays.asList(flowUser.getManagerId().split(","))
                            : new ArrayList<>();
            List<String> subordinateList =
                    flowUser.getSubordinate() != null ? Arrays.asList(flowUser.getSubordinate().split(","))
                            : new ArrayList<>();
            List<UserEntity> userList = serviceUtil.getUserName(userIdAll, true);
            List<String> userListAll = userList.stream().map(UserEntity::getId).collect(Collectors.toList());
            
            //同一部门、公司的用户
            Map<String, List<String>> userMap = new HashMap<>();
            
            Map<String, List<UserRelationEntity>> relationUserList = serviceUtil.getListByUserIdAll(userListAll)
                    .stream()
                    .filter(t -> StringUtil.isNotEmpty(t.getObjectId()))
                    .collect(Collectors.groupingBy(UserRelationEntity::getObjectId));
            //附加条件
            switch (ExtraRuleEnum.getByCode(rule)) {
                case ORGANIZE:
                    for (String organizeId : organizeList) {
                        OrganizeEntity organizeInfo = serviceUtil.getOrganizeInfo(organizeId);
                        if (null != organizeInfo && Objects.equals(organizeInfo.getCategory(),
                                PermissionConst.DEPARTMENT)) {
                            List<String> userId =
                                    userMap.get(organizeId) != null ? userMap.get(organizeId) : new ArrayList<>();
                            if (relationUserList.get(organizeId) != null) {
                                userId.addAll(relationUserList.get(organizeId)
                                        .stream()
                                        .map(UserRelationEntity::getUserId)
                                        .collect(Collectors.toList()));
                            }
                            userMap.put(organizeId, userId);
                        }
                    }
                    List<String> userIdList = new ArrayList<>();
                    for (Map.Entry<String, List<String>> object : userMap.entrySet()) {
                        String key = object.getKey();
                        List<String> id = userMap.get(key);
                        if (ObjectUtil.isEmpty(id)) {
                            continue;
                        }
                        userIdList.addAll(id);
                    }
                    userIdAll.retainAll(userIdList);
                    break;
                case POSITION:
                    List<String> position = new ArrayList<>();
                    for (String positionId : positionList) {
                        if (relationUserList.get(positionId) != null) {
                            position.addAll(relationUserList.get(positionId)
                                    .stream()
                                    .map(UserRelationEntity::getUserId)
                                    .collect(Collectors.toList()));
                        }
                    }
                    userIdAll.retainAll(position);
                    break;
                case MANAGER:
                    List<String> manager = new ArrayList<>(managerList);
                    userIdAll.retainAll(manager);
                    break;
                case SUBORDINATE:
                    List<String> subordinate = new ArrayList<>();
                    for (String subordinateId : subordinateList) {
                        if (StringUtil.isNotEmpty(subordinateId)) {
                            subordinate.addAll(new ArrayList<>(Arrays.asList(subordinateId.split(","))));
                        }
                    }
                    userIdAll.retainAll(subordinate);
                    break;
                case DEPARTMENT:
                    List<String> categoryList = ImmutableList.of(OrgTypeEnum.AGENCY.getCode(),
                            OrgTypeEnum.OFFICE.getCode());
                    for (String organizeId : organizeList) {
                        OrganizeEntity organizeInfo = serviceUtil.getOrganizeInfo(organizeId);
                        if (organizeInfo == null || categoryList.contains(organizeInfo.getCategory())) {
                            continue;
                        }
                        List<String> orgList = serviceUtil.getDepartmentAll(organizeId)
                                .stream()
                                .map(OrganizeEntity::getId)
                                .collect(Collectors.toList());
                        List<String> departmentAll = serviceUtil.getListByOrgIds(orgList)
                                .stream()
                                .map(PositionEntity::getId)
                                .collect(Collectors.toList());
                        for (String id : departmentAll) {
                            List<String> userId = userMap.get(id) != null ? userMap.get(id) : new ArrayList<>();
                            if (relationUserList.get(id) != null) {
                                userId.addAll(relationUserList.get(id)
                                        .stream()
                                        .map(UserRelationEntity::getUserId)
                                        .collect(Collectors.toList()));
                            }
                            userMap.put(id, userId);
                        }
                    }
                    if (!userMap.isEmpty()) {
                        List<String> userId = new ArrayList<>();
                        for (Map.Entry<String, List<String>> object : userMap.entrySet()) {
                            String key = object.getKey();
                            List<String> id = userMap.get(key);
                            if (ObjectUtil.isEmpty(id)) {
                                continue;
                            }
                            userId.addAll(id);
                        }
                        userIdAll.retainAll(userId);
                    }
                    break;
                default:
                    break;
            }
        }
    }
    
    /**
     * 获取审批人
     *
     * @param flowMethod 参数
     */
    public List<String> userListAll(FlowMethod flowMethod) throws WorkFlowException {
        List<TemplateNodeEntity> nodeEntityList = flowMethod.getNodeEntityList();
        TemplateNodeEntity nodeEntity = flowMethod.getNodeEntity();
        NodeModel nodeModel = JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class);
        Optional<TemplateNodeEntity> first = nodeEntityList.stream()
                .filter(t -> NodeEnum.GLOBAL.getType().equals(t.getNodeType()))
                .findFirst();
        TemplateNodeEntity globalEntity = new TemplateNodeEntity();
        if (first.isPresent()) {
            globalEntity = first.get();
        }
        
        NodeModel global = JsonUtil.getJsonToBean(globalEntity.getNodeJson(), NodeModel.class);
        Integer errRule = global.getErrorRule();
        List<String> errRuleUser = global.getErrorRuleUser();
        // 子流程去获取指定成员、异常处理
        if (Objects.equals(nodeModel.getType(), NodeEnum.SUB_FLOW.getType())) {
            errRule = nodeModel.getErrorRule();
            errRuleUser = nodeModel.getErrorRuleUser();
        }
        
        Boolean errorRule = flowMethod.getErrorRule();
        int pass = 0;
        int notSubmit = 0;
        int node = 0;
        Boolean extraRule = flowMethod.getExtraRule();
        TaskEntity taskEntity = flowMethod.getTaskEntity();
        
        List<String> userIdAll = user(flowMethod, nodeModel.getAssigneeType());
        //附加规则
        if (Boolean.TRUE.equals(extraRule) && !Boolean.TRUE.equals(nodeModel.getIsCandidates())) {
            rule(userIdAll, taskEntity.getId(), nodeModel.getExtraRule());
        }
        //获取最新用户
        List<UserEntity> userList = serviceUtil.getUserName(userIdAll, true);
        
        // 子流程权限
        if (Objects.equals(nodeModel.getType(), NodeEnum.SUB_FLOW.getType())) {
            String flowId = nodeModel.getFlowId();
            TemplateEntity template = templateMapper.selectById(flowId);
            if (template != null && template.getVisibleType().equals(FlowNature.AUTHORITY) && ObjectUtil.equals(
                    template.getStatus(), TemplateStatueEnum.UP.getCode())) {
                List<UserEntity> list = new ArrayList<>(userList);
                if (Boolean.TRUE.equals(nodeModel.getHasPermission())) {
                    for (UserEntity user : list) {
                        if (serviceUtil.isCommonUser(user.getId())) {
                            List<String> flowIds = serviceUtil.getPermission(user.getId());
                            // 权限中不存在 该流程版本
                            if (!flowIds.contains(flowId)) {
                                list.stream()
                                        .filter(e -> e.getId().equals(user.getId()))
                                        .findFirst()
                                        .ifPresent(userEntity -> userList.remove(user));
                            }
                        }
                    }
                }
            }
        }
        userIdAll = userList.stream().map(UserEntity::getId).collect(Collectors.toList());
        
        //异常规则
        if (Boolean.TRUE.equals(errorRule) && userList.isEmpty()) {
            //异常处理规则
            switch (ErrorRuleEnum.getByCode(errRule)) {
                case ADMINISTRATOR:
                    userIdAll.add(serviceUtil.getAdmin());
                    break;
                case INITIATOR:
                    List<UserEntity> errorRuleUser = serviceUtil.getUserName(errRuleUser, true);
                    if (!errorRuleUser.isEmpty()) {
                        userIdAll.addAll(errorRuleUser.stream().map(UserEntity::getId).collect(Collectors.toList()));
                    } else {
                        userIdAll.add(serviceUtil.getAdmin());
                    }
                    break;
                case NODE:
                    String nodeId = nodeEntity.getNodeCode();
                    List<String> userId = new ArrayList<>();
                    List<CandidatesEntity> list = candidatesMapper.getList(taskEntity.getId(), nodeId);
                    for (CandidatesEntity t : list) {
                        List<String> candidates =
                                StringUtil.isNotEmpty(t.getCandidates()) ? Arrays.stream(t.getCandidates().split(","))
                                                                           .collect(Collectors.toList())
                                        : new ArrayList<>();
                        userId.addAll(candidates);
                    }
                    if (!list.isEmpty()) {
                        List<UserEntity> errorRuleUserList = serviceUtil.getUserName(userId, true);
                        if (!errorRuleUserList.isEmpty()) {
                            userIdAll.addAll(
                                    errorRuleUserList.stream().map(UserEntity::getId).collect(Collectors.toList()));
                        } else {
                            userIdAll.add(serviceUtil.getAdmin());
                        }
                    }
                    node++;
                    break;
                case PASS:
                    pass++;
                    break;
                case NOT_SUBMIT:
                    notSubmit++;
                    break;
                case CREATOR_USER_ID:
                    userIdAll.add(taskEntity.getCreatorUserId());
                    break;
                default:
                    break;
            }
        }
        flowMethod.setPass(pass);
        flowMethod.setNotSubmit(notSubmit);
        flowMethod.setNode(node);
        return userIdAll;
    }
    
    /**
     * 抄送用户
     *
     * @param list 抄送用户
     */
    public List<RecordVo> getCirculateList(List<CirculateEntity> list) {
        List<RecordVo> vos = new ArrayList<>();
        if (CollUtil.isNotEmpty(list)) {
            List<UserEntity> userList = serviceUtil.getUserName(
                    list.stream().map(CirculateEntity::getUserId).collect(Collectors.toList()));
            for (CirculateEntity circulate : list) {
                RecordVo vo = JsonUtil.getJsonToBean(circulate, RecordVo.class);
                UserEntity userEntity = userList.stream()
                        .filter(t -> t.getId().equals(circulate.getUserId()))
                        .findFirst()
                        .orElse(null);
                vo.setUserName(userEntity != null ? userEntity.getRealName() + "/" + userEntity.getAccount() : "");
                if (userEntity != null) {
                    vo.setHeadIcon(userEntity.getHeadIcon());
                }
                vos.add(vo);
            }
        }
        return vos;
    }
    
    /**
     * 保存发起用户
     *
     * @param taskId 实例主键
     * @param userId 用户主键
     */
    public void createLaunchUser(String taskId, String userId) {
        LaunchUserEntity launchUserEntity = launchUserMapper.getInfoByTask(taskId);
        if (null != launchUserEntity) {
            return;
        }
        UserEntity user = serviceUtil.getUserInfo(userId);
        if (null != user) {
            LaunchUserEntity entity = new LaunchUserEntity();
            entity.setId(RandomUtil.uuId());
            entity.setTaskId(taskId);
            entity.setType(FlowNature.TASK_INITIATION);
            launchUser(entity, user);
            // Department用到时，再递归获取 serviceUtil.getDepartmentAll
            launchUserMapper.insert(entity);
        }
    }
    
    /**
     * 获取上级节点，不过滤子流程节点
     *
     * @param deploymentId   部署id
     * @param nodeCode       节点编码
     * @param nodeEntityList 节点集合
     * @param nodeCodeList   上一级节点编码集合
     */
    public void prevNode(String deploymentId, String nodeCode, List<TemplateNodeEntity> nodeEntityList,
            List<String> nodeCodeList) throws WorkFlowException {
        NextOrPrevFo fo = new NextOrPrevFo();
        fo.setDeploymentId(deploymentId);
        fo.setTaskKey(nodeCode);
        List<String> prevList = flowAbleUrl.getPrev(fo);
        if (CollUtil.isNotEmpty(prevList)) {
            for (String prev : prevList) {
                nodeEntityList.stream()
                        .filter(e -> e.getNodeCode().equals(prev))
                        .findFirst()
                        .ifPresent(nodeEntity -> nodeCodeList.add(nodeEntity.getNodeCode()));
            }
        }
    }
    
    /**
     * 递归主管
     *
     * @param userEntity 用户
     * @param level      几级
     */
    public String getManagerByLevel(UserEntity userEntity, int level) {
        return getManagerByLevel(userEntity, level, false);
    }
    
    /**
     * 递归主管
     *
     * @param userEntity 用户
     * @param level      几级
     * @param isOrganize 是否从组织开始
     */
    public String getManagerByLevel(UserEntity userEntity, int level, boolean isOrganize) {
        String managerUser = "";
        if (userEntity == null) {
            return managerUser;
        }
        String positionId = "";
        if (isOrganize) {
            PositionEntity positionEntity = serviceUtil.getPositionInfo(userEntity.getPositionId());
            if (positionEntity != null) {
                OrganizeEntity organizeInfo = serviceUtil.getOrganizeInfo(positionEntity.getOrganizeId());
                positionId = getManageOrg(organizeInfo, level);
            }
        } else {
            PositionEntity positionEntity = serviceUtil.getPositionInfo(userEntity.getPositionId());
            positionId = getManagerPos(positionEntity, level);
        }
        PositionEntity position = serviceUtil.getPositionInfo(positionId);
        return position != null && StringUtil.isNotEmpty(position.getDutyUser()) ? position.getDutyUser() : "";
    }
    
    /**
     * 递归岗位
     *
     * @param position 岗位
     * @param level    几级
     */
    public String getManagerPos(PositionEntity position, int level) {
        String positionId = "";
        if (position != null) {
            String[] tree = position.getPositionIdTree().split(",");
            positionId = position.getId();
            for (int i = tree.length - 1; i >= 0; i--) {
                String id = tree[i];
                boolean next = !Objects.equals(id, position.getId());
                if (next) {
                    --level;
                    positionId = id;
                    if (level == 0) {
                        break;
                    }
                }
            }
            if (level > 0) {
                PositionEntity positionInfo = serviceUtil.getPositionInfo(positionId);
                if (positionInfo != null) {
                    OrganizeEntity organizeInfo = serviceUtil.getOrganizeInfo(positionInfo.getOrganizeId());
                    return getManageOrg(organizeInfo, level);
                }
            }
        }
        return positionId;
    }
    
    /**
     * 递归组织
     *
     * @param organize 组织
     * @param level    几级
     */
    private String getManageOrg(OrganizeEntity organize, long level) {
        String positionId = "";
        List<String> organizeList = new ArrayList<>();
        if (organize != null) {
            organizeList.add(organize.getId());
            String[] tree = organize.getOrganizeIdTree().split(",");
            for (int i = tree.length - 1; i >= 0; i--) {
                String id = tree[i];
                boolean next = !Objects.equals(id, organize.getId());
                if (next) {
                    --level;
                    organizeList.add(id);
                    if (level == 0) {
                        break;
                    }
                }
            }
            if (level == 0) {
                OrganizeEntity entity = serviceUtil.getOrganizeInfo(organizeList.get(organizeList.size() - 1));
                if (entity != null) {
                    positionId = entity.getDutyPosition();
                }
            }
        }
        return positionId;
    }
    
    /**
     * 查询表单值
     *
     * @param formId 表单主键
     * @param taskId 实例主键
     */
    public Map<String, Object> infoData(String formId, String taskId) {
        Map<String, Map<String, Object>> allData = FlowContextHolder.getAllData();
        return infoData(formId, taskId, allData);
    }
    
    /**
     * 查询表单值
     *
     * @param formId  表单id
     * @param taskId  实例主键
     * @param allData 数据
     */
    public Map<String, Object> infoData(String formId, String taskId, Map<String, Map<String, Object>> allData) {
        return allData.get(taskId + KingcmaioaConst.SIDE_MARK + formId) != null ? allData.get(
                taskId + KingcmaioaConst.SIDE_MARK + formId) : serviceUtil.infoData(formId, taskId);
    }
    
    /**
     * 根据经办获取上一审批节点的审批人
     *
     * @param taskId    实例主键
     * @param operator  代办
     * @param autoAudit 是否自动审批
     */
    public List<String> getHandleIds(String taskId, OperatorEntity operator, boolean autoAudit) {
        List<String> handleIds = new ArrayList<>();
        List<OperatorEntity> operatorList = operatorMapper.getList(taskId);
        if (CollUtil.isNotEmpty(operatorList)) {
            List<OperatorEntity> list = operatorList.stream()
                    .filter(e -> e.getHandleTime() != null && ObjectUtil.equals(e.getNodeId(), operator.getNodeId()))
                    .sorted(Comparator.comparing(OperatorEntity::getHandleTime).reversed())
                    .collect(Collectors.toList());
            handleIds = list.stream().map(OperatorEntity::getHandleId).collect(Collectors.toList());
        }
        if (CollUtil.isEmpty(handleIds) && autoAudit) {
            handleIds.add(operator.getHandleId());
        }
        return handleIds;
    }
    
    /**
     * 用户的信息
     *
     * @param flowUser   发起用户
     * @param userEntity 用户对象
     */
    public void launchUser(LaunchUserEntity flowUser, UserEntity userEntity) {
        if (userEntity != null) {
            //全部岗位
            List<UserRelationEntity> userPositionList = serviceUtil.getListByUserIdAll(
                            ImmutableList.of(userEntity.getId()))
                    .stream()
                    .filter(t -> PermissionConst.POSITION.equals(t.getObjectType()))
                    .collect(Collectors.toList());
            List<String> pos = new ArrayList<>();
            List<String> org = new ArrayList<>();
            List<String> managerId = new ArrayList<>();
            List<String> subordinateList = new ArrayList<>();
            for (UserRelationEntity relation : userPositionList) {
                PositionEntity positionInfo = serviceUtil.getPositionInfo(relation.getObjectId());
                if (positionInfo != null) {
                    userEntity.setPositionId(positionInfo.getId());
                    pos.add(positionInfo.getId());
                    OrganizeEntity organizeInfo = serviceUtil.getOrganizeInfo(positionInfo.getOrganizeId());
                    if (organizeInfo != null) {
                        org.add(organizeInfo.getId());
                    }
                    String managerByLevel = getManagerByLevel(userEntity, 1);
                    if (StringUtil.isNotEmpty(managerByLevel)) {
                        managerId.add(managerByLevel);
                    }
                    List<PositionEntity> childPosition = serviceUtil.getChildPosition(userEntity.getPositionId());
                    List<String> positionList = childPosition.stream()
                            .map(PositionEntity::getId)
                            .collect(Collectors.toList());
                    positionList.remove(userEntity.getPositionId());
                    List<UserRelationEntity> userRelationList = serviceUtil.getListByObjectIdAll(positionList);
                    subordinateList.addAll(
                            userRelationList.stream().map(UserRelationEntity::getUserId).collect(Collectors.toList()));
                }
            }
            flowUser.setPositionId(String.join(",", pos));
            flowUser.setOrganizeId(String.join(",", org));
            flowUser.setManagerId(String.join(",", managerId));
            String subordinate = serviceUtil.getUserName(subordinateList, true)
                    .stream()
                    .map(UserEntity::getId)
                    .collect(Collectors.joining(","));
            flowUser.setSubordinate(subordinate);
        }
    }
    
    /**
     * 保存、更新数据，仅处理数据
     *
     * @param flowMethod 参数
     */
    public Map<String, Object> createOrUpdate(FlowMethod flowMethod) throws WorkFlowException {
        TaskEntity taskEntity = flowMethod.getTaskEntity();
        TemplateNodeEntity nodeEntity = flowMethod.getNodeEntity();
        NodeModel nodeModel = JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class);
        FlowModel flowModel = flowMethod.getFlowModel();
        Map<String, Object> formData = flowModel.getFormData();
        Map<String, Object> data = new HashMap<>();
        //保存数据的表单
        String formId = nodeEntity.getFormId();
        // 子流程选择的流程版本id
        String taskId = taskEntity.getId();
        String resultNodeCode = resultNodeCode(flowMethod);
        flowMethod.setResultNodeCode(resultNodeCode);
        List<Assign> assignList = nodeModel.getAssignList()
                .stream()
                .filter(e -> e.getNodeId().equals(resultNodeCode))
                .collect(Collectors.toList());
        //获取当前表单
        Map<String, Object> thisNodeData = infoData(formId, taskId);
        data.putAll(thisNodeData);
        data.putAll(formData(formData, assignList, taskEntity, flowMethod));
        data.put(TableFeildsEnum.VERSION.getField(), thisNodeData.get(TableFeildsEnum.VERSION.getField()));
        return data;
    }
    
    /**
     * 获取节点的最后一个审批节点
     *
     * @param flowMethod 参数
     */
    public String resultNodeCode(FlowMethod flowMethod) throws WorkFlowException {
        TaskEntity taskEntity = flowMethod.getTaskEntity();
        TemplateNodeEntity nodeEntity = flowMethod.getNodeEntity();
        
        List<TemplateNodeEntity> nodeEntityList = flowMethod.getNodeEntityList();
        
        FlowModel flowModel = flowMethod.getFlowModel();
        Map<String, Object> formData = flowModel.getFormData();
        // 子流程选择的流程版本id
        String taskId = taskEntity.getId();
        
        List<Integer> handleStatus = ImmutableList.of(RecordEnum.AUDIT.getCode(), RecordEnum.SUBMIT.getCode());
        //递归
        List<String> nodeIdList = new ArrayList<>();
        prevNodeList(flowModel.getDeploymentId(), nodeEntity.getNodeCode(), nodeEntityList, nodeIdList);
        List<RecordEntity> list = recordMapper.getRecordList(taskId, handleStatus)
                .stream()
                .filter(t -> nodeIdList.contains(t.getNodeCode()))
                .sorted(Comparator.comparing(RecordEntity::getHandleTime).reversed())
                .collect(Collectors.toList());
        List<String> recordNodeIdList = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            if (i == 0) {
                recordNodeIdList.add(list.get(i).getNodeCode());
            }
        }
        List<TemplateNodeEntity> taskNodeEntity = nodeEntityList.stream()
                .filter(t -> nodeIdList.contains(t.getNodeCode()))
                .collect(Collectors.toList());
        if (taskNodeEntity.isEmpty()) {
            taskNodeEntity.addAll(nodeEntityList.stream()
                    .filter(t -> recordNodeIdList.contains(t.getNodeCode()))
                    .collect(Collectors.toList()));
        }
        String nodeCode = "";
        if (CollUtil.isNotEmpty(list)) {
            nodeCode = list.get(0).getNodeCode();
        } else {
            if (!taskNodeEntity.isEmpty()) {
                nodeCode = taskNodeEntity.get(0).getNodeCode();
            }
        }
        if (!taskNodeEntity.isEmpty()) {
            Map<String, Object> map = serviceUtil.infoData(taskNodeEntity.get(0).getFormId(), taskId);
            formData.put(FlowConstant.PREV_NODE_FORM_ID, map.get(FlowFormConstant.ID));
        }
        return nodeCode;
    }
    
    /**
     * 截取数据传递字段，获取表单id
     *
     * @param ruleList 传递数据
     */
    public List<AssignRule> handleAssignRule(List<AssignRule> ruleList) {
        List<AssignRule> list = new ArrayList<>();
        if (CollUtil.isNotEmpty(ruleList)) {
            for (AssignRule assignRule : ruleList) {
                AssignRule rule = JsonUtil.getJsonToBean(assignRule, AssignRule.class);
                String parentField = assignRule.getParentField();
                int index = parentField.lastIndexOf("|");
                if (index != -1) {
                    String field = parentField.substring(0, index);
                    rule.setParentField(field);
                    String substring = parentField.substring(index + 1);
                    rule.setFormId(substring);
                }
                list.add(rule);
            }
        }
        return list;
    }
    
    /**
     * 获取上级节点
     *
     * @param deploymentId   部署id
     * @param nodeCode       节点编码
     * @param nodeEntityList 节点集合
     * @param nodeCodeList   上一级节点编码集合
     */
    public void prevNodeList(String deploymentId, String nodeCode, List<TemplateNodeEntity> nodeEntityList,
            List<String> nodeCodeList) throws WorkFlowException {
        NextOrPrevFo fo = new NextOrPrevFo();
        fo.setDeploymentId(deploymentId);
        fo.setTaskKey(nodeCode);
        List<String> prevList = flowAbleUrl.getPrev(fo);
        if (CollUtil.isNotEmpty(prevList)) {
            for (String prev : prevList) {
                TemplateNodeEntity nodeEntity = nodeEntityList.stream()
                        .filter(e -> e.getNodeCode().equals(prev))
                        .findFirst()
                        .orElse(null);
                if (nodeEntity != null) {
                    // 获取 不是子流程、决策流类型的节点
                    List<String> typeList = new ArrayList<>(NodeEnum.DECISION_PROCESS);
                    typeList.add(NodeEnum.SUB_FLOW.getType());
                    if (typeList.contains(nodeEntity.getNodeType())) {
                        prevNodeList(deploymentId, nodeEntity.getNodeCode(), nodeEntityList, nodeCodeList);
                    } else {
                        nodeCodeList.add(nodeEntity.getNodeCode());
                    }
                }
            }
        }
    }
    
    /**
     * 表单赋值
     *
     * @param formData      表单数据
     * @param assignListAll 传递数据
     * @param taskEntity    实例对象
     * @param flowMethod    参数
     */
    public Map<String, Object> formData(Map<String, Object> formData, List<Assign> assignListAll, TaskEntity taskEntity,
            FlowMethod flowMethod) {
        String taskId = taskEntity.getId();
        List<TemplateNodeEntity> nodeEntityList = flowMethod.getNodeEntityList();
        
        TemplateNodeEntity startNode = nodeEntityList.stream()
                .filter(e -> ObjectUtil.equals(e.getNodeType(), NodeEnum.START.getType()))
                .findFirst()
                .orElse(null);
        if (startNode != null) {
            Map<String, Object> map = serviceUtil.infoData(startNode.getFormId(), taskId);
            formData.put(FlowConstant.START_NODE_FORM_ID, map.get(FlowFormConstant.ID));
        }
        
        // 全局参数
        String globalParameter = taskEntity.getGlobalParameter();
        Map<String, Object> taskMap = globalParameter != null ? JsonUtil.stringToMap(globalParameter) : new HashMap<>();
        formData.putAll(taskMap);
        
        Map<String, Object> result = new HashMap<>(formData);
        Map<String, Object> oldData = new HashMap<>(formData);
        
        Map<String, Map<String, Object>> map = new HashMap<>();
        
        for (Assign assignModel : assignListAll) {
            List<AssignRule> ruleList = this.handleAssignRule(assignModel.getRuleList());
            for (AssignRule assignMode : ruleList) {
                String parentField = assignMode.getParentField();
                String[] parentFieldList = parentField.split("-");
                String childField = assignMode.getChildField();
                String[] childFieldList = childField.split("-");
                
                if (childFieldList.length > 1 && parentFieldList.length > 1) {
                    int end = 0;
                    if (oldData.get(parentFieldList[0]) instanceof List) {
                        List<Map<String, Object>> parentList = (List<Map<String, Object>>) oldData.get(
                                parentFieldList[0]);
                        end = parentList.size();
                    }
                    if (result.get(childFieldList[0]) instanceof List) {
                        List<Map<String, Object>> childList = (List<Map<String, Object>>) result.get(childFieldList[0]);
                        for (int i = 0; i < childList.size() - end; i++) {
                            childList.add(new HashMap<>());
                        }
                    } else {
                        List<Map<String, Object>> childList = new ArrayList<>();
                        for (int i = 0; i < end; i++) {
                            childList.add(new HashMap<>());
                        }
                        result.put(childFieldList[0], childList);
                        result.put(childFieldList[0] + FlowNature.FORM_FIELD_SUFFIX, childList);
                    }
                }
            }
        }
        
        for (Assign assignModel : assignListAll) {
            List<AssignRule> ruleList = this.handleAssignRule(assignModel.getRuleList());
            for (AssignRule assignMode : ruleList) {
                String formId = assignMode.getFormId();
                if (Objects.equals(formId, FlowNature.GLOBAL_PARAMETER)) {
                    oldData.putAll(taskMap);
                } else {
                    if (StringUtil.isNotEmpty(formId)) {
                        Map<String, Object> mapData = map.get(formId);
                        if (CollUtil.isEmpty(mapData)) {
                            Map<String, Object> data = serviceUtil.infoData(formId, taskId);
                            map.put(formId, data);
                            oldData.putAll(data);
                        }
                    } else {
                        oldData.putAll(formData);
                    }
                }
                //子表处理规则
                String parentField = assignMode.getParentField();
                String[] parentFieldList = parentField.split("-");
                String childField = assignMode.getChildField();
                String[] childFieldList = childField.split("-");
                Object childData = formData.get(parentField);
                if (childFieldList.length > 1) {
                    List<Map<String, Object>> childMapAll = new ArrayList<>();
                    if (result.get(childFieldList[0]) instanceof List) {
                        List<Map<String, Object>> childList = (List<Map<String, Object>>) result.get(childFieldList[0]);
                        for (Map<String, Object> objectMap : childList) {
                            Map<String, Object> childMap = new HashMap<>(objectMap);
                            childMapAll.add(childMap);
                        }
                    }
                    if (parentFieldList.length > 1) {
                        if (oldData.get(parentFieldList[0]) instanceof List) {
                            List<Map<String, Object>> parentList = (List<Map<String, Object>>) oldData.get(
                                    parentFieldList[0]);
                            int num = parentList.size() - childMapAll.size();
                            for (int i = 0; i < num; i++) {
                                childMapAll.add(new HashMap<>());
                            }
                            for (int i = 0; i < parentList.size(); i++) {
                                Map<String, Object> parentMap = parentList.get(i);
                                Map<String, Object> childMap = childMapAll.get(i);
                                childMap.put(childFieldList[1], parentMap.get(parentFieldList[1]));
                            }
                        }
                    } else {
                        // 主传子
                        if (childMapAll.isEmpty()) {
                            childMapAll.add(new HashMap<>());
                        }
                        for (Map<String, Object> childMap : childMapAll) {
                            childMap.put(childFieldList[1], childData);
                        }
                    }
                    result.put(childFieldList[0], childMapAll);
                    result.put(childFieldList[0] + FlowNature.FORM_FIELD_SUFFIX, childMapAll);
                } else {
                    if (parentFieldList.length > 1 && oldData.get(parentFieldList[0]) instanceof List) {
                        List<Map<String, Object>> parentList = (List<Map<String, Object>>) oldData.get(
                                parentFieldList[0]);
                        for (int i = 0; i < parentList.size(); i++) {
                            Map<String, Object> parentMap = parentList.get(i);
                            if (i == 0) {
                                childData = parentMap.get(parentFieldList[1]);
                            }
                        }
                    }
                    result.put(childField, childData);
                    result.put(childField + FlowNature.FORM_FIELD_SUFFIX, childData);
                }
            }
        }
        return result;
    }
    
    /**
     * 验证用户是否有流程权限
     *
     * @param userId 用户主键
     * @param flowId 流程主键
     */
    public List<String> getToUser(String userId, String flowId) {
        Date thisTime = DateUtil.getNowDate();
        QueryWrapper<DelegateEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DelegateEntity::getType, FlowNature.APPROVAL_DELEGATION);
        queryWrapper.lambda().le(DelegateEntity::getStartTime, thisTime).ge(DelegateEntity::getEndTime, thisTime);
        if (StringUtil.isNotEmpty(userId)) {
            queryWrapper.lambda().eq(DelegateEntity::getUserId, userId);
        }
        List<DelegateEntity> list = delegateMapper.selectList(queryWrapper);
        List<DelegateEntity> listRes = new ArrayList<>();
        if (StringUtil.isNotEmpty(flowId)) {
            for (DelegateEntity item : list) {
                if (StringUtil.isNotEmpty(item.getFlowId())) {
                    String[] split = item.getFlowId().split(",");
                    if (Arrays.asList(split).contains(flowId)) {
                        listRes.add(item);
                    }
                } else {
                    //为空是全部流程
                    listRes.add(item);
                }
            }
        } else {
            listRes = list;
        }
        List<String> toUser = new ArrayList<>();
        if (CollUtil.isNotEmpty(listRes)) {
            List<String> ids = listRes.stream().map(DelegateEntity::getId).distinct().collect(Collectors.toList());
            List<DelegateInfoEntity> infoList = delegateInfoMapper.getList(ids);
            toUser = infoList.stream()
                    .filter(e -> ObjectUtil.equals(e.getStatus(), 1))
                    .map(DelegateInfoEntity::getToUserId)
                    .collect(Collectors.toList());
        }
        return toUser;
    }
    
    /**
     * 事件处理
     *
     * @param flowModel 参数
     * @param status    事件类型
     */
    public void event(FlowModel flowModel, Integer status) {
        event(flowModel, status, FlowContextHolder.getAllData());
    }
    
    /**
     * 事件处理
     *
     * @param flowModel 参数
     * @param status    事件类型
     * @param allData   节点数据
     */
    public void event(FlowModel flowModel, Integer status, Map<String, Map<String, Object>> allData) {
        FlowModel model = JsonUtil.getJsonToBean(flowModel, FlowModel.class);
        TemplateNodeEntity nodeEntity = model.getNodeEntity();
        NodeModel nodeModel = JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class);
        RecordEntity recordEntity = new RecordEntity();
        recordEntity.setNodeCode(nodeModel.getNodeId());
        // 结束事件
        if (ObjectUtil.equals(status, EventEnum.END.getStatus())) {
            List<TemplateNodeEntity> nodeEntityList = model.getNodeEntityList();
            TemplateNodeEntity start = nodeEntityList.stream()
                    .filter(e -> ObjectUtil.equals(e.getNodeType(), NodeEnum.START.getType()))
                    .findFirst()
                    .orElse(null);
            if (null != start) {
                nodeModel = JsonUtil.getJsonToBean(start.getNodeJson(), NodeModel.class);
            }
        }
        TaskEntity taskEntity = model.getTaskEntity();
        String formId = nodeEntity.getFormId();
        String taskId = taskEntity.getId();
        Map<String, Object> map = allData.get(taskId + KingcmaioaConst.SIDE_MARK + formId) != null ? allData.get(
                taskId + KingcmaioaConst.SIDE_MARK + formId) : serviceUtil.infoData(formId, taskId);
        model.setFormData(map);
        event(status, nodeModel, recordEntity, model);
    }
    
    /**
     * 流程事件
     *
     * @param status       事件状态 1.发起 2.结束 3.发起撤回 4同意 5拒绝 6当前节点撤回 7 超时 8提醒 9退回
     * @param nodeModel    节点数据
     * @param recordEntity 审批数据
     */
    public void event(Integer status, NodeModel nodeModel, RecordEntity recordEntity, FlowModel flowModel) {
        if (nodeModel != null) {
            FuncConfig config = new FuncConfig();
            EventEnum eventStatus = EventEnum.getEventStatus(status);
            switch (eventStatus) {
                case INIT:
                    config = nodeModel.getInitFuncConfig();
                    break;
                case END:
                    config = nodeModel.getEndFuncConfig();
                    break;
                case FLOW_RECALL:
                    config = nodeModel.getFlowRecallFuncConfig();
                    break;
                case APPROVE:
                    config = nodeModel.getApproveFuncConfig();
                    break;
                case REJECT:
                    config = nodeModel.getRejectFuncConfig();
                    break;
                case RECALL:
                    config = nodeModel.getRecallFuncConfig();
                    break;
                case OVERTIME:
                    config = nodeModel.getOvertimeFuncConfig();
                    break;
                case NOTICE:
                    config = nodeModel.getNoticeFuncConfig();
                    break;
                case BACK:
                    config = nodeModel.getBackFuncConfig();
                    break;
                default:
                    break;
            }
            boolean on = config.getOn();
            String interId = config.getInterfaceId();
            List<TemplateJsonModel> templateJsonModelList = config.getTemplateJson();
            if (on && StringUtil.isNotEmpty(interId)) {
                Map<String, Object> data = flowModel.getFormData();
                TaskEntity taskEntity = flowModel.getTaskEntity();
                FlowModel parameterModel = new FlowModel();
                parameterModel.setFormData(data);
                parameterModel.setRecordEntity(recordEntity);
                parameterModel.setTaskEntity(taskEntity);
                Map<String, String> parameterMap = parameterMap(parameterModel, templateJsonModelList);
                ActionResult<Object> result = serviceUtil.infoToId(interId, parameterMap);
                if (null == result || !Objects.equals(Constants.SUCCESS, result.getCode())) {
                    log.info("接口调用失败: {}", result);
                }
            }
        }
    }
    
    /**
     * 创建异常、候选人数据
     *
     * @param fo             参数
     * @param taskId         实例主键
     * @param operator       代办
     * @param nodeEntityList 节点数据
     */
    public void create(FlowModel fo, String taskId, List<TemplateNodeEntity> nodeEntityList, OperatorEntity operator) {
        UserInfo userInfo = UserProvider.getUser();
        // 候选人
        Map<String, List<String>> candidateList = fo.getCandidateList();
        for (Map.Entry<String, List<String>> object : candidateList.entrySet()) {
            String key = object.getKey();
            TemplateNodeEntity nodeEntity = nodeEntityList.stream()
                    .filter(e -> e.getNodeCode().equals(key))
                    .findFirst()
                    .orElse(null);
            if (null == nodeEntity) {
                continue;
            }
            List<String> list = candidateList.get(key);
            this.create(taskId, nodeEntity, operator, userInfo, list, FlowNature.CANDIDATES);
        }
        // 异常人
        Map<String, List<String>> errorRuleUserList = fo.getErrorRuleUserList();
        for (Map.Entry<String, List<String>> object : errorRuleUserList.entrySet()) {
            String key = object.getKey();
            TemplateNodeEntity nodeEntity = nodeEntityList.stream()
                    .filter(e -> e.getNodeCode().equals(key))
                    .findFirst()
                    .orElse(null);
            if (null == nodeEntity) {
                continue;
            }
            List<String> list = errorRuleUserList.get(key);
            this.create(taskId, nodeEntity, operator, userInfo, list, FlowNature.CANDIDATES_ERROR);
        }
    }
    
    /**
     * 创建异常、候选人数据
     *
     * @param taskId     实例主键
     * @param nodeEntity 节点
     * @param operator   代办
     * @param userInfo   参数
     * @param list       用户
     * @param type       类型
     */
    public void create(String taskId, TemplateNodeEntity nodeEntity, OperatorEntity operator, UserInfo userInfo,
            List<String> list, Integer type) {
        CandidatesEntity entity = new CandidatesEntity();
        entity.setId(RandomUtil.uuId());
        entity.setTaskId(taskId);
        entity.setNodeCode(nodeEntity.getNodeCode());
        
        String nodeId = "";
        if (operator != null) {
            entity.setOperatorId(operator.getId());
            nodeId = operator.getNodeId();
        } else {
            entity.setOperatorId(FlowNature.PARENT_ID);
        }
        List<CandidatesEntity> entityList = candidatesMapper.getListByCode(taskId, nodeEntity.getNodeCode());
        if (CollUtil.isNotEmpty(entityList)) {
            QueryWrapper<OperatorEntity> operatorWrapper = new QueryWrapper<>();
            operatorWrapper.lambda().eq(OperatorEntity::getTaskId, taskId).eq(OperatorEntity::getNodeId, nodeId);
            List<OperatorEntity> opList = operatorMapper.selectList(operatorWrapper);
            if (CollUtil.isNotEmpty(opList)) {
                List<String> opIds = opList.stream().map(OperatorEntity::getId).collect(Collectors.toList());
                List<CandidatesEntity> deleteList = entityList.stream()
                        .filter(e -> !opIds.contains(e.getOperatorId()))
                        .collect(Collectors.toList());
                if (CollUtil.isNotEmpty(deleteList)) {
                    candidatesMapper.deleteByIds(deleteList);
                }
            }
        }
        
        entity.setAccount(userInfo.getUserAccount());
        entity.setHandleId(userInfo.getUserId());
        entity.setType(type);
        
        entity.setCandidates(String.join(",", list));
        candidatesMapper.insert(entity);
    }
    
    /**
     * 保存流程设计
     *
     * @param from 参数
     */
    public void create(TemplateNodeUpFrom from) {
        Map<String, Map<String, Object>> flowNodes = from.getFlowNodes();
        String flowXml = from.getFlowXml();
        String templateJsonId = from.getFlowId();
        Boolean isAddVersion = from.getIsAddVersion();
        String id = from.getId();
        List<TemplateJsonEntity> jsonList = templateJsonMapper.getList(id)
                .stream()
                .filter(e -> ObjectUtil.isNotEmpty(e.getVersion()))
                .collect(Collectors.toList());
        int version =
                jsonList.stream().map(TemplateJsonEntity::getVersion).mapToInt(Integer::parseInt).max().orElse(0) + 1;
        TemplateJsonEntity entity = new TemplateJsonEntity();
        entity.setId(StringUtil.isNotEmpty(templateJsonId) ? templateJsonId : RandomUtil.uuId());
        entity.setTemplateId(id);
        entity.setFlowXml(flowXml);
        NodeModel startNode = JsonUtil.getJsonToList(new ArrayList<>(flowNodes.values()), NodeModel.class)
                .stream()
                .filter(t -> NodeEnum.START.getType().equals(t.getType()))
                .findFirst()
                .orElse(null);
        if (Boolean.TRUE.equals(isAddVersion)) {
            entity.setVersion(String.valueOf(version));
        }
        entity.setState(TemplateJsonStatueEnum.DESIGN.getCode());
        entity.setSortCode(0L);
        String formId = null != startNode ? startNode.getFormId() : null;
        for (Map.Entry<String, Map<String, Object>> stringMapEntry : flowNodes.entrySet()) {
            String key = stringMapEntry.getKey();
            NodeModel nodeModel = JsonUtil.getJsonToBean(flowNodes.get(key), NodeModel.class);
            TemplateNodeEntity nodeEntity = new TemplateNodeEntity();
            nodeEntity.setId(RandomUtil.uuId());
            nodeEntity.setFlowId(entity.getId());
            nodeEntity.setNodeCode(key);
            nodeEntity.setNodeJson(JsonUtil.getObjectToString(flowNodes.get(key)));
            nodeEntity.setNodeType(nodeModel.getType());
            nodeEntity.setFormId(StringUtils.isBlank(nodeModel.getFormId()) ? formId : nodeModel.getFormId());
            nodeEntity.setSortCode(0L);
            templateNodeMapper.deleteById(nodeEntity.getId());
            templateNodeMapper.insertOrUpdate(nodeEntity);
        }
        templateJsonMapper.deleteById(entity.getId());
        templateJsonMapper.insertOrUpdate(entity);
    }
    
    /**
     * 保存委托流程
     *
     * @param toUserIdList   用户
     * @param delegateEntity 参数
     */
    public DelegateModel create(List<String> toUserIdList, DelegateEntity delegateEntity) {
        DelegateModel model = new DelegateModel();
        if (CollUtil.isNotEmpty(toUserIdList)) {
            Integer type = delegateEntity.getType();
            // 获取全局配置，是否确认
            SysConfigModel sysConfig = serviceUtil.getSysConfig();
            boolean isDelegate = ObjectUtil.equals(type, FlowNature.INITIATE_DELEGATION);
            Integer ack = isDelegate ? sysConfig.getDelegateAck() : sysConfig.getProxyAck();
            List<UserEntity> userList = serviceUtil.getUserName(toUserIdList);
            List<DelegateInfoEntity> list = new ArrayList<>();
            for (String toUserId : toUserIdList) {
                DelegateInfoEntity entity = new DelegateInfoEntity();
                entity.setId(RandomUtil.uuId());
                entity.setStatus(0);
                if (ObjectUtil.equals(ack, 0)) {
                    entity.setStatus(1);
                }
                entity.setDelegateId(delegateEntity.getId());
                entity.setToUserId(toUserId);
                userList.stream()
                        .filter(e -> ObjectUtil.equals(e.getId(), toUserId))
                        .findFirst()
                        .ifPresent(user -> entity.setToUserName(user.getRealName() + "/" + user.getAccount()));
                list.add(entity);
            }
            delegateInfoMapper.insert(list);
            
            // 委托消息
            UserInfo userInfo = UserProvider.getUser();
            model.setToUserIds(toUserIdList);
            model.setType(type);
            model.setUserInfo(userInfo);
            model.setDelegate(isDelegate);
        }
        return model;
    }
    
    /**
     * 发送消息
     *
     * @param entity 实体
     */
    public FlowMsgModel sendMsg(CommentEntity entity) throws WorkFlowException {
        FlowMsgModel flowMsgModel = new FlowMsgModel();
        flowMsgModel.setWait(false);
        FlowModel flowModel = new FlowModel();
        setFlowModel(entity.getTaskId(), flowModel);
        TaskEntity taskEntity = flowModel.getTaskEntity();
        List<TemplateNodeEntity> nodeEntityList = flowModel.getNodeEntityList();
        TemplateNodeEntity start = nodeEntityList.stream()
                .filter(e -> e.getNodeType().equals(NodeEnum.START.getType()))
                .findFirst()
                .orElse(null);
        if (null == start) {
            return flowMsgModel;
        }
        // 开始节点的评论配置
        NodeModel startNode = JsonUtil.getJsonToBean(start.getNodeJson(), NodeModel.class);
        MsgConfig commentMsgConfig = startNode.getCommentMsgConfig();
        if (Objects.equals(ConfigEnum.NONE.getType(), commentMsgConfig.getOn())) {
            return flowMsgModel;
        }
        
        String text = entity.getText();
        
        // 不包含@{ 且 回复ID为空（不发消息）
        if (StringUtils.isBlank(text) || !text.contains("@{") && StringUtils.isBlank(entity.getReplyId())) {
            return flowMsgModel;
        }
        
        List<String> userIds = new ArrayList<>();
        
        // 回复的人
        if (StringUtil.isNotEmpty(entity.getReplyId())) {
            CommentEntity reply = commentMapper.getInfo(entity.getReplyId());
            if (reply != null) {
                userIds.add(reply.getCreatorUserId());
            }
        }
        
        String regex = "@\\{([^}]*)\\}";
        
        Pattern pattern = Pattern.compile(regex);
        
        List<String> userNameList = new ArrayList<>();
        
        Matcher matcher = pattern.matcher(text);
        while (matcher.find()) {
            String group = matcher.group();
            userNameList.add(group.substring(2, group.length() - 1));
        }
        
        // 获取@的人的account
        List<String> accountList = new ArrayList<>();
        if (CollUtil.isNotEmpty(userNameList)) {
            for (String userName : userNameList) {
                String[] split = userName.split("/");
                if (split.length >= 2) {
                    String account = split[split.length - 1];
                    accountList.add(account);
                }
            }
        }
        
        List<UserEntity> userList = serviceUtil.getUserByAccount(
                accountList.stream().distinct().collect(Collectors.toList()));
        
        List<String> ids = userList.stream().map(UserEntity::getId).collect(Collectors.toList());
        userIds.addAll(ids);
        
        // 过滤自己
        String userId = UserProvider.getLoginUserId();
        userIds = userIds.stream().filter(e -> !e.equals(userId)).distinct().collect(Collectors.toList());
        
        if (userIds.isEmpty()) {
            return flowMsgModel;
        }
        
        List<OperatorEntity> operatorList = new ArrayList<>();
        
        List<String> userIdList = new ArrayList<>(userIds);
        
        TaskUserListModel model = getTaskUserList(taskEntity.getId());
        
        // 经办
        for (OperatorEntity operator : model.getOperatorList()) {
            String handleId = operator.getHandleId();
            if (userIdList.contains(handleId)) {
                OperatorEntity operatorEntity = new OperatorEntity();
                operatorEntity.setNodeCode(startNode.getNodeId());
                operatorEntity.setTaskId(taskEntity.getId());
                operatorEntity.setHandleId(operator.getHandleId());
                operatorEntity.setId(taskEntity.getId());
                operatorList.add(operatorEntity);
                userIdList.remove(handleId);
            }
        }
        
        // 抄送
        if (!userIdList.isEmpty()) {
            for (CirculateEntity circulate : model.getCirculateList()) {
                String circulateUserId = circulate.getUserId();
                if (userIdList.contains(circulateUserId)) {
                    OperatorEntity operatorEntity = new OperatorEntity();
                    operatorEntity.setNodeCode(startNode.getNodeId());
                    operatorEntity.setTaskId(taskEntity.getId());
                    operatorEntity.setHandleId(circulateUserId);
                    operatorEntity.setId(taskEntity.getId());
                    operatorList.add(operatorEntity);
                    userIdList.remove(circulateUserId);
                }
            }
        }
        
        // 发起人
        boolean startHandleId = !userIdList.isEmpty() && userIdList.contains(taskEntity.getCreatorUserId());
        
        if (startHandleId) {
            OperatorEntity operatorEntity = new OperatorEntity();
            operatorEntity.setNodeCode(startNode.getNodeId());
            operatorEntity.setTaskId(taskEntity.getId());
            operatorEntity.setHandleId(taskEntity.getCreatorUserId());
            operatorEntity.setId(taskEntity.getId());
            operatorList.add(operatorEntity);
        }
        
        // 消息
        flowMsgModel.setNodeList(flowModel.getNodeEntityList());
        flowMsgModel.setUserInfo(flowModel.getUserInfo());
        flowMsgModel.setTaskEntity(taskEntity);
        flowMsgModel.setOperatorList(operatorList);
        flowMsgModel.setComment(true);
        return flowMsgModel;
    }
    
    /**
     * 获取启用流程数据
     *
     * @param flowIds 流程id
     */
    public List<TemplateEntity> getListByFlowIds(List<String> flowIds) {
        List<TemplateEntity> list = new ArrayList<>();
        List<TemplateJsonEntity> jsonEntityList = templateJsonMapper.selectByIds(flowIds);
        if (CollUtil.isNotEmpty(jsonEntityList)) {
            List<String> templateIds = jsonEntityList.stream()
                    .map(TemplateJsonEntity::getTemplateId)
                    .distinct()
                    .collect(Collectors.toList());
            if (CollUtil.isNotEmpty(templateIds)) {
                QueryWrapper<TemplateEntity> wrapper = new QueryWrapper<>();
                wrapper.lambda()
                        .in(TemplateEntity::getId, templateIds)
                        .eq(TemplateEntity::getStatus, TemplateStatueEnum.UP.getCode());
                list = templateMapper.selectList(wrapper);
            }
        }
        return list;
    }
    
    /**
     * 获取流程用户
     *
     * @param taskId 实例主键
     */
    public TaskUserListModel getTaskUserList(String taskId) {
        Set<String> userIdSet = new HashSet<>();
        
        // 发起人
        TaskEntity taskEntity = taskMapper.selectById(taskId);
        if (null != taskEntity) {
            userIdSet.add(taskEntity.getCreatorUserId());
        }
        
        // 审批人
        List<OperatorEntity> operatorList = operatorMapper.getList(taskId);
        if (CollUtil.isNotEmpty(operatorList)) {
            userIdSet.addAll(operatorList.stream().map(OperatorEntity::getHandleId).collect(Collectors.toList()));
        }
        
        // 抄送
        List<CirculateEntity> circulateList = circulateMapper.getList(taskId);
        if (CollUtil.isNotEmpty(circulateList)) {
            userIdSet.addAll(circulateList.stream().map(CirculateEntity::getUserId).collect(Collectors.toList()));
        }
        
        List<RecordEntity> recordList = recordMapper.getList(taskId);
        if (CollUtil.isNotEmpty(recordList)) {
            userIdSet.addAll(recordList.stream().map(RecordEntity::getHandleId).collect(Collectors.toList()));
        }
        
        TaskUserListModel model = new TaskUserListModel();
        model.setAllUserIdList(new ArrayList<>(userIdSet));
        model.setFlowTask(taskEntity);
        model.setOperatorList(operatorList);
        model.setCirculateList(circulateList);
        model.setOperatorRecordList(recordList);
        
        return model;
    }
    
    /**
     * 更新委托流程
     *
     * @param toUserIdList   用户
     * @param delegateEntity 参数
     */
    public List<String> update(List<String> toUserIdList, DelegateEntity delegateEntity) {
        List<String> createList = new ArrayList<>();
        String delegateId = delegateEntity.getId();
        if (CollUtil.isNotEmpty(toUserIdList)) {
            List<String> deleteList = new ArrayList<>();
            List<DelegateInfoEntity> list = delegateInfoMapper.getList(delegateId);
            
            for (String userId : toUserIdList) {
                DelegateInfoEntity infoEntity = list.stream()
                        .filter(e -> ObjectUtil.equals(e.getToUserId(), userId))
                        .findFirst()
                        .orElse(null);
                if (null == infoEntity) {
                    createList.add(userId);
                }
            }
            for (DelegateInfoEntity entity : list) {
                String userId = toUserIdList.stream()
                        .filter(e -> ObjectUtil.equals(entity.getToUserId(), e))
                        .findFirst()
                        .orElse(null);
                if (StringUtil.isEmpty(userId)) {
                    deleteList.add(entity.getToUserId());
                }
            }
            if (CollUtil.isNotEmpty(deleteList)) {
                QueryWrapper<DelegateInfoEntity> wrapper = new QueryWrapper<>();
                wrapper.lambda()
                        .eq(DelegateInfoEntity::getDelegateId, delegateId)
                        .in(DelegateInfoEntity::getToUserId, deleteList);
                delegateInfoMapper.delete(wrapper);
            }
        }
        return createList;
    }
    
    /**
     * 获取委托数据
     *
     * @param toUserId 用户
     */
    public List<DelegateEntity> getByToUserId(String toUserId) {
        return this.getByToUserId(toUserId, 1);
    }
    
    /**
     * 获取委托数据
     *
     * @param toUserId 用户
     * @param type     类型
     */
    public List<DelegateEntity> getByToUserId(String toUserId, Integer type) {
        List<DelegateInfoEntity> infoList = delegateInfoMapper.getByToUserId(toUserId);
        List<String> ids = infoList.stream()
                .filter(e -> ObjectUtil.equals(e.getStatus(), 1))
                .map(DelegateInfoEntity::getDelegateId)
                .distinct()
                .collect(Collectors.toList());
        List<DelegateEntity> list = new ArrayList<>();
        if (CollUtil.isNotEmpty(ids)) {
            Date thisTime = DateUtil.getNowDate();
            QueryWrapper<DelegateEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda()
                    .in(DelegateEntity::getId, ids)
                    .eq(DelegateEntity::getType, type)
                    .le(DelegateEntity::getStartTime, thisTime)
                    .ge(DelegateEntity::getEndTime, thisTime);
            list = delegateMapper.selectList(queryWrapper);
        }
        return list;
    }
    
    /**
     * 返回流程编码
     *
     * @param entity 实体
     */
    public String getEnCode(TemplateEntity entity) {
        String code = serviceUtil.getCode();
        boolean existByEnCode = templateMapper.isExistByEnCode(code, entity.getId(), null);
        if (existByEnCode) {
            return getEnCode(entity);
        }
        return code;
    }
    
    /**
     * 获取流程信息
     *
     * @param id 流程id
     */
    public TemplateJsonInfoVO getInfoVo(String id) throws WorkFlowException {
        TemplateJsonEntity jsonEntity = templateJsonMapper.getInfo(id);
        TemplateEntity entity = templateMapper.getInfo(jsonEntity.getTemplateId());
        TemplateJsonInfoVO vo = JsonUtil.getJsonToBean(entity, TemplateJsonInfoVO.class);
        vo.setFlowXml(jsonEntity.getFlowXml());
        List<TemplateNodeEntity> templateNodeList = templateNodeMapper.getList(jsonEntity.getId());
        Map<String, Map<String, Object>> flowNodes = new HashMap<>();
        for (TemplateNodeEntity nodeEntity : templateNodeList) {
            flowNodes.put(nodeEntity.getNodeCode(), JsonUtil.stringToMap(nodeEntity.getNodeJson()));
        }
        vo.setFlowableId(jsonEntity.getFlowableId());
        vo.setFlowNodes(flowNodes);
        vo.setFlowId(jsonEntity.getId());
        return vo;
    }
    
    /**
     * 获取代办数据
     *
     * @param pagination 参数
     */
    public List<OperatorVo> getOperatorList(TaskPagination pagination) {
        String loginUserId =
                StringUtil.isNotEmpty(pagination.getUserId()) ? pagination.getUserId() : UserProvider.getLoginUserId();
        // 是否委托
        Boolean delegateType = pagination.getDelegateType();
        List<DelegateEntity> delegateList =
                Boolean.TRUE.equals(delegateType) ? getByToUserId(loginUserId) : new ArrayList<>();
        return operatorMapper.getList(pagination, delegateList);
    }
    
    /**
     * 获取已办数据
     *
     * @param pagination 参数
     */
    public List<OperatorVo> getRecordList(TaskPagination pagination) {
        String loginUserId =
                StringUtil.isNotEmpty(pagination.getUserId()) ? pagination.getUserId() : UserProvider.getLoginUserId();
        List<DelegateEntity> delegateList = getByToUserId(loginUserId);
        List<RecordEntity> recordList = recordMapper.getList(pagination, delegateList);
        if (recordList.isEmpty()) {
            return new ArrayList<>();
        }
        return taskMapper.getlist(pagination, recordList);
    }
    
    /**
     * 设置参数
     *
     * @param taskId    实例主键
     * @param flowModel 参数
     */
    public void setFlowModel(String taskId, FlowModel flowModel) throws WorkFlowException {
        if (flowModel.getUserInfo() == null) {
            flowModel.setUserInfo(UserProvider.getUser());
        }
        TaskEntity taskEntity = taskMapper.getInfo(taskId);
        if (null == taskEntity) {
            throw new WorkFlowException(MsgCode.FA001.get());
        }
        TemplateJsonEntity jsonEntity = templateJsonMapper.getInfo(taskEntity.getFlowId());
        flowModel.setJsonEntity(jsonEntity);
        flowModel.setDeploymentId(jsonEntity.getFlowableId());
        flowModel.setTaskEntity(taskEntity);
        List<TemplateNodeEntity> nodeEntityList = templateNodeMapper.getList(taskEntity.getFlowId());
        flowModel.setNodeEntityList(nodeEntityList);
        Map<String, NodeModel> nodes = new HashMap<>();
        for (TemplateNodeEntity nodeEntity : nodeEntityList) {
            nodes.put(nodeEntity.getNodeCode(), JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class));
        }
        flowModel.setNodes(nodes);
    }
    
    /**
     * 验证用户是否可以发起流程
     *
     * @param userIdAll  用户
     * @param templateId 流程id
     */
    public FlowFormModel getFormIdAndFlowId(List<String> userIdAll, String templateId) throws WorkFlowException {
        List<String> userList = new ArrayList<>();
        TemplateEntity template = templateMapper.getInfo(templateId);
        List<TemplateNodeEntity> nodeEntityList = templateNodeMapper.getList(template.getFlowId());
        // 判断权限
        for (String userId : userIdAll) {
            userList.add(userId);
            if (ObjectUtil.equals(template.getVisibleType(), FlowNature.AUTHORITY)) {
                boolean commonUser = serviceUtil.isCommonUser(userId);
                if (commonUser) {
                    List<String> flowIds = serviceUtil.getPermission(userId);
                    if (!flowIds.contains(template.getId())) {
                        userList.remove(userId);
                    }
                }
            }
        }
        TemplateNodeEntity nodeEntity = nodeEntityList.stream()
                .filter(e -> ObjectUtil.equals(e.getNodeType(), NodeEnum.START.getType()))
                .findFirst()
                .orElse(null);
        if (null == nodeEntity) {
            throw new WorkFlowException(MsgCode.FA001.get());
        }
        FlowFormModel model = new FlowFormModel();
        model.setFormId(nodeEntity.getFormId());
        model.setFlowId(template.getFlowId());
        model.setUserId(userList);
        model.setUserIdAll(userIdAll);
        return model;
    }
    
    /**
     * 创建实例
     *
     * @param fo             用户
     * @param templateEntity 实体
     * @param nodes          节点
     */
    public TaskEntity createEntity(FlowModel fo, TemplateEntity templateEntity, Map<String, NodeModel> nodes) {
        UserInfo user = UserProvider.getUser();
        String userName = user.getUserName();
        String userId = user.getUserId();
        UserInfo userInfo = fo.getUserInfo();
        if (null != userInfo) {
            if (StringUtils.isBlank(fo.getUserId())) {
                fo.setUserId(userInfo.getUserId());
            }
            userName = userInfo.getUserName();
            userId = userInfo.getUserId();
        }
        Map<String, Object> data = fo.getFormData() == null ? new HashMap<>() : fo.getFormData();
        data.put(FlowConstant.FLOW_FULL_NAME, templateEntity.getFullName());
        data.put(FlowConstant.FLOW_FULL_CODE, templateEntity.getEnCode());
        data.put(FlowConstant.LAUNCH_USER_NAME, userName);
        data.put(FlowConstant.LAUNCH_TIME, DateUtil.daFormat(new Date()));
        data.put(FlowConstant.USER_NAME, userName);
        NodeModel global = nodes.get(NodeEnum.GLOBAL.getType());
        String titleContent = !FlowNature.TITLE_TYPE.equals(global.getTitleType()) ? global.getTitleContent()
                : global.getDefaultContent();
        if (StringUtil.isNotEmpty(fo.getId())) {
            TaskEntity taskEntity = taskMapper.selectById(fo.getId());
            if (null != taskEntity) {
                data.put(FlowConstant.FLOW_NAME, taskEntity.getFullName());
                if (StringUtils.isNotBlank(fo.getDelegateUser())) {
                    taskEntity.setDelegateUserId(fo.getDelegateUser());
                }
                taskEntity.setCreatorUserId(StringUtils.isNotBlank(fo.getUserId()) ? fo.getUserId() : userId);
                // 流程名称
                if (ObjectUtil.equals(TaskStatusEnum.RUNNING.getCode(), fo.getStatus()) && ObjectUtil.equals(
                        taskEntity.getStatus(), TaskStatusEnum.TO_BE_SUBMIT.getCode())) {
                    String fullName = FlowJsonUtil.field(titleContent, data);
                    taskEntity.setFullName(fullName);
                }
                taskEntity.setUrgent(fo.getFlowUrgent());
                return taskEntity;
            }
        }
        TaskEntity entity = new TaskEntity();
        
        entity.setType(fo.getIsFlow());
        if (StringUtil.isNotEmpty(fo.getId())) {
            entity.setId(fo.getId());
        } else {
            entity.setId(RandomUtil.uuId());
        }
        entity.setUrgent(fo.getFlowUrgent());
        entity.setSortCode(0L);
        
        if (StringUtils.isNotBlank(fo.getDelegateUser())) {
            entity.setDelegateUserId(fo.getDelegateUser());
        }
        
        // 发起人就是创建人
        entity.setCreatorUserId(StringUtils.isNotBlank(fo.getUserId()) ? fo.getUserId() : userId);
        entity.setCreatorTime(new Date());
        
        FileConfig fileConfig = global.getFileConfig();
        entity.setIsFile(Boolean.TRUE.equals(fileConfig.getOn()) ? 0 : null);
        // 流程名称
        String fullName = templateEntity.getFullName();
        if (!ObjectUtil.equals(fo.getStatus(), TaskStatusEnum.TO_BE_SUBMIT.getCode())) {
            data.put(FlowConstant.FLOW_NAME, fullName);
            fullName = FlowJsonUtil.field(titleContent, data);
        }
        entity.setParentId(fo.getParentId());
        if (!Objects.equals(FlowNature.PARENT_ID, fo.getParentId())) {
            fullName += "(子流程)";
            entity.setSubCode(fo.getSubCode());
            entity.setSubParameter(JsonUtil.getObjectToString(fo.getSubParameter()));
            entity.setIsAsync(fo.getIsAsync());
        }
        entity.setFullName(fullName);
        
        entity.setDelegateUserId(fo.getDelegateUser());
        entity.setFlowCode(templateEntity.getEnCode());
        entity.setFlowName(templateEntity.getFullName());
        entity.setFlowCategory(templateEntity.getCategory());
        TemplateJsonEntity jsonEntity = fo.getJsonEntity();
        if (null != jsonEntity && StringUtils.isNotBlank(jsonEntity.getVersion())) {
            entity.setFlowVersion(jsonEntity.getVersion());
        } else {
            entity.setFlowVersion(templateEntity.getVersion());
        }
        entity.setTemplateId(templateEntity.getId());
        entity.setFlowId(templateEntity.getFlowId());
        // entity.setIsBatch(1);// 0：否，1：是
        
        if (templateEntity.getType() != null) {
            entity.setFlowType(templateEntity.getType());
        }
        return entity;
    }
    
    //-------------------------------operatorUtil------------------------------------------------------------
    
    /**
     * 设置异常处理
     *
     * @param nodeModel 节点
     * @param errorList 异常数组
     */
    public void handleErrorRule(NodeModel nodeModel, List<FlowErrorModel> errorList) {
        if (null == nodeModel) {
            return;
        }
        FlowErrorModel errorModel = new FlowErrorModel();
        errorModel.setNodeCode(nodeModel.getNodeId());
        errorModel.setNodeName(nodeModel.getNodeName());
        errorList.add(errorModel);
    }
    
    /**
     * 返回用户数组
     *
     * @param flowMethod 参数
     * @param type       类型
     */
    private List<String> user(FlowMethod flowMethod, int type) throws WorkFlowException {
        List<String> userIdAll = new ArrayList<>();
        Boolean auditFlag = flowMethod.getAuditFlag();
        TemplateNodeEntity nodeEntity = flowMethod.getNodeEntity();
        NodeModel nodeModel = JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class);
        TaskEntity taskEntity = flowMethod.getTaskEntity();
        String createUserId = taskEntity.getCreatorUserId();
        FlowModel flowModel = flowMethod.getFlowModel();
        OperatorEntity operator = flowModel.getOperatorEntity();
        String deploymentId = flowModel.getDeploymentId();
        Boolean autoAudit = flowModel.getAutoAudit();
        List<TemplateNodeEntity> nodeEntityList = flowMethod.getNodeEntityList();
        List<String> prevList = new ArrayList<>();
        TemplateNodeEntity startNode = nodeEntityList.stream()
                .filter(e -> ObjectUtil.equals(e.getNodeType(), NodeEnum.START.getType()))
                .findFirst()
                .orElse(null);
        boolean prevIsStart = false;
        if (Boolean.TRUE.equals(nodeModel.getIsCandidates()) && Boolean.FALSE.equals(auditFlag)) {
            String nodeCode = nodeEntity.getNodeCode();
            List<CandidatesEntity> candidatesList = candidatesMapper.getList(taskEntity.getId(), nodeCode);
            if (CollUtil.isNotEmpty(candidatesList)) {
                List<String> opIds = candidatesList.stream()
                        .map(CandidatesEntity::getOperatorId)
                        .collect(Collectors.toList());
                List<OperatorEntity> operators = operatorMapper.selectByIds(opIds);
                for (CandidatesEntity t : candidatesList) {
                    OperatorEntity op = operators.stream()
                            .filter(e -> ObjectUtil.equals(e.getId(), t.getOperatorId()))
                            .findFirst()
                            .orElse(null);
                    if (null != op && null == op.getHandleStatus() && null != op.getHandleParameter()) {
                        continue;
                    }
                    List<String> candidates =
                            StringUtil.isNotEmpty(t.getCandidates()) ? Arrays.stream(t.getCandidates().split(","))
                                                                       .collect(Collectors.toList())
                                    : new ArrayList<>();
                    userIdAll.addAll(candidates);
                }
            }
            return userIdAll;
        }
        //发起者【发起者主管】
        if (OperatorEnum.LAUNCH_CHARGE.getCode().equals(type)) {
            this.prevNode(deploymentId, nodeEntity.getNodeCode(), nodeEntityList, prevList);
            if (null != startNode) {
                prevIsStart = prevList.contains(startNode.getNodeCode());
            }
            List<String> userId = new ArrayList<>();
            // 判断 发起人、上一个节点
            Integer approverType = nodeModel.getApproverType();
            if (ObjectUtil.equals(approverType, FlowNature.PREVIOUSLY) && !prevIsStart) {
                List<String> handleIds = new ArrayList<>();
                if (!Boolean.TRUE.equals(auditFlag)) {
                    handleIds.addAll(this.getHandleIds(taskEntity.getId(), operator, autoAudit));
                } else {
                    if (prevList.contains(operator.getNodeCode())) {
                        handleIds.add(operator.getHandleId());
                    }
                }
                List<UserEntity> userList = serviceUtil.getUserName(handleIds);
                userId.addAll(userList.stream().map(UserEntity::getId).collect(Collectors.toList()));
            } else {
                userId.add(createUserId);
            }
            for (String id : userId) {
                if (StringUtil.isEmpty(id)) {
                    continue;
                }
                List<UserRelationEntity> userPositionList = serviceUtil.getListByUserIdAll(ImmutableList.of(id))
                        .stream()
                        .filter(t -> PermissionConst.POSITION.equals(t.getObjectType()))
                        .collect(Collectors.toList());
                for (UserRelationEntity relation : userPositionList) {
                    UserEntity user = new UserEntity();
                    user.setPositionId(relation.getObjectId());
                    String managerByLevel = getManagerByLevel(user, nodeModel.getManagerLevel());
                    if (StringUtil.isNotEmpty(managerByLevel)) {
                        userIdAll.add(managerByLevel);
                    }
                }
            }
        }
        //【发起本人】
        if (OperatorEnum.INITIATOR_ME.getCode().equals(type)) {
            userIdAll.add(createUserId);
        }
        //【变量】
        if (OperatorEnum.VARIATE.getCode().equals(type)) {
            flowMethod.setIsAssign(false);
            Map<String, Object> dataAll = flowMethod.getSubFormData();
            if (CollUtil.isEmpty(dataAll)) {
                dataAll = Boolean.TRUE.equals(auditFlag) ? flowModel.getFormData() : createOrUpdate(flowMethod);
            }
            Object data = getOneData(dataAll, nodeModel.getFormField());
            List<String> handleIdAll = this.getUserId(data);
            userIdAll.addAll(handleIdAll);
        }
        //【环节】
        if (OperatorEnum.LINK.getCode().equals(type)) {
            List<RecordEntity> list = recordMapper.getList(taskEntity.getId());
            list = list.stream()
                    .filter(e -> ObjectUtil.equals(e.getNodeCode(), nodeModel.getApproverNodeId()) && (
                            FlowNature.AUDIT_COMPLETION.equals(e.getHandleType())
                                    || FlowNature.REJECT_COMPLETION.equals(e.getHandleType()))
                            && !FlowNature.INVALID.equals(e.getStatus()) && !e.getHandleId()
                            .equals(FlowNature.SYSTEM_CODE) && !e.getHandleId().equals(FlowNature.PARENT_ID))
                    .collect(Collectors.toList());
            List<String> handleId = list.stream().map(RecordEntity::getHandleId).collect(Collectors.toList());
            if (CollUtil.isEmpty(handleId) && Boolean.TRUE.equals(autoAudit)) {
                handleId.add(operator.getHandleId());
            }
            userIdAll.addAll(handleId);
        }
        //【服务】
        if (OperatorEnum.SERVE.getCode().equals(type)) {
            flowMethod.setIsAssign(false);
            Map<String, Object> dataAll =
                    Boolean.TRUE.equals(auditFlag) ? flowModel.getFormData() : createOrUpdate(flowMethod);
            InterfaceConfig interfaceConfig = nodeModel.getInterfaceConfig();
            String interfaceId = interfaceConfig.getInterfaceId();
            if (StringUtil.isNotEmpty(interfaceId)) {
                UserInfo userInfo = UserProvider.getUser();
                List<TemplateJsonModel> templateJsonModelList = interfaceConfig.getTemplateJson();
                RecordEntity recordEntity = new RecordEntity();
                recordEntity.setTaskId(taskEntity.getId());
                recordEntity.setNodeCode(nodeEntity.getNodeCode());
                recordEntity.setHandleId(userInfo.getUserId());
                FlowModel parameterModel = new FlowModel();
                parameterModel.setFormData(dataAll);
                parameterModel.setRecordEntity(recordEntity);
                parameterModel.setTaskEntity(taskEntity);
                Map<String, String> parameterMap = parameterMap(parameterModel, templateJsonModelList);
                ActionResult<Object> result = serviceUtil.infoToId(interfaceId, parameterMap);
                if (Objects.equals(Constants.SUCCESS, result.getCode())) {
                    Object data = result.getData();
                    if (data instanceof Map) {
                        JSONObject map = new JSONObject((Map) data);
                        List<String> handleId = StringUtil.isNotEmpty(map.getString("handleId")) ? Arrays.asList(
                                map.getString("handleId").split(",")) : new ArrayList<>();
                        userIdAll.addAll(handleId);
                    }
                }
            }
        }
        //【指定人】
        if (OperatorEnum.NOMINATOR.getCode().equals(type)) {
            List<String> handleIdAll = serviceUtil.getUserListAll(nodeModel.getApprovers());
            userIdAll.addAll(handleIdAll);
        }
        //【逐级】
        if (OperatorEnum.STEP.getCode().equals(type)) {
            LaunchUserEntity launchUser = new LaunchUserEntity();
            launchUser.setId(RandomUtil.uuId());
            launchUser.setNodeCode(nodeModel.getNodeId());
            launchUser.setTaskId(taskEntity.getId());
            launchUser.setType(FlowNature.STEP_INITIATION);
            launchUser.setCreatorTime(new Date());
            
            this.prevNode(deploymentId, nodeEntity.getNodeCode(), nodeEntityList, prevList);
            if (null != startNode) {
                prevIsStart = prevList.contains(startNode.getNodeCode());
            }
            // 判断 发起人、上一个节点
            String userId = createUserId;
            ApproversConfig approversConfig = nodeModel.getApproversConfig();
            Integer start = approversConfig.getStart();
            if (ObjectUtil.equals(start, FlowNature.PREVIOUSLY) && !prevIsStart) {
                List<String> handleIds = this.getHandleIds(taskEntity.getId(), operator, autoAudit);
                userId = !handleIds.isEmpty() ? handleIds.get(0) : "";
            }
            UserEntity info = serviceUtil.getUserInfo(userId);
            String managerByLevel = getManagerByLevel(info, 1);
            //直属主管
            UserEntity managerInfo = serviceUtil.getUserInfo(managerByLevel);
            if (managerInfo != null) {
                userIdAll.add(managerInfo.getId());
                //保存逐级对象
                PositionEntity positionInfo = serviceUtil.getPositionInfo(info.getPositionId());
                if (positionInfo != null) {
                    launchUser.setPositionId(positionInfo.getPositionIdTree());
                    launchUser.setOrganizeId(positionInfo.getOrganizeId());
                    OrganizeEntity organizeInfo = serviceUtil.getOrganizeInfo(positionInfo.getOrganizeId());
                    if (organizeInfo != null) {
                        launchUser.setOrganizeId(organizeInfo.getOrganizeIdTree());
                    }
                    launchUser.setCreatorUserId(userId);
                    flowMethod.setLaunchUser(launchUser);
                }
            }
        }
        return userIdAll;
    }
    
    /**
     * 更新全局参数
     *
     * @param taskEntity 实例
     * @param nodeModel  节点
     * @param global     全局节点
     * @param formData   数据
     */
    public void updateGlobalParam(TaskEntity taskEntity, NodeModel nodeModel, NodeModel global,
            Map<String, Object> formData) {
        this.getGlobalParam(taskEntity, nodeModel, global, formData);
        taskMapper.updateById(taskEntity);
    }
    
    /**
     * 更新全局参数
     *
     * @param taskEntity 实例
     * @param nodeModel  节点
     * @param global     全局节点
     * @param formData   数据
     */
    public void getGlobalParam(TaskEntity taskEntity, NodeModel nodeModel, NodeModel global,
            Map<String, Object> formData) {
        List<FlowParamModel> paramModelList = global.getGlobalParameterList();
        if (CollUtil.isEmpty(paramModelList)) {
            return;
        }
        Map<String, Object> taskMap =
                taskEntity.getGlobalParameter() != null ? JsonUtil.stringToMap(taskEntity.getGlobalParameter())
                        : new HashMap<>();
        if (taskEntity.getGlobalParameter() == null) {
            RecordEntity entity = new RecordEntity();
            entity.setNodeCode(nodeModel.getNodeId());
            Map<String, Object> data = new HashMap<>(variableData(taskEntity, entity, nodeModel.getFormId()));
            taskMap.putAll(getVariableData(paramModelList, data));
        }
        
        List<TemplateJsonModel> list = new ArrayList<>();
        for (GroupsModel group : nodeModel.getParameterList()) {
            TemplateJsonModel model = new TemplateJsonModel();
            model.setField(group.getField());
            model.setSourceType(Objects.equals(FieldEnum.CONDITION.getCode(), group.getFieldValueType())
                    ? FieldEnum.SOURCE_SYSTEM.getCode() : group.getFieldValueType());
            model.setRelationField(String.valueOf(group.getFieldValue()));
            list.add(model);
        }
        
        RecordEntity recordEntity = new RecordEntity();
        recordEntity.setNodeCode(nodeModel.getNodeId());
        FlowModel parameterModel = new FlowModel();
        parameterModel.setFormData(formData);
        parameterModel.setRecordEntity(recordEntity);
        parameterModel.setTaskEntity(taskEntity);
        Map<String, String> map = parameterMap(parameterModel, list);
        taskMap.putAll(map);
        taskEntity.setGlobalParameter(JsonUtil.getObjectToString(taskMap));
    }
    
    /**
     * 全局变量
     *
     * @param paramModelList 赋值数据
     * @param data           表单数据
     */
    public Map<String, Object> getVariableData(List<FlowParamModel> paramModelList, Map<String, Object> data) {
        List<CommonVariate> paramList = new ArrayList<>();
        if (CollUtil.isNotEmpty(paramModelList)) {
            StringSubstitutor strSubstitutor = new StringSubstitutor(data, "{", "}");
            for (FlowParamModel model : paramModelList) {
                String expression = model.getExpression();
                if (StringUtils.isEmpty(expression)) {
                    continue;
                }
                model.setExpression(strSubstitutor.replace(expression));
                CommonVariate variate = new CommonVariate();
                variate.setField(model.getField());
                variate.setExpression(model.getExpression());
                paramList.add(variate);
            }
        }
        return serviceUtil.getVariableData(paramList, data);
    }
    
    /**
     * 依次审批的排序
     *
     * @param userIds   用户主键集合
     * @param nodeModel 节点属性
     */
    public List<String> improperSort(List<String> userIds, NodeModel nodeModel) {
        List<String> list = new ArrayList<>();
        List<String> sortList = nodeModel.getApproversSortList();
        if (sortList.isEmpty()) {
            return userIds;
        }
        for (String id : sortList) {
            List<String> collect = userIds.stream().filter(id::contains).collect(Collectors.toList());
            list.addAll(collect);
        }
        return list.stream().distinct().collect(Collectors.toList());
    }
    
    /**
     * 结束任务
     *
     * @param flowMethod 参数
     * @param isEnd      是否删除flable数据
     */
    public void endTask(FlowMethod flowMethod, boolean isEnd) {
        TaskEntity taskEntity = flowMethod.getTaskEntity();
        Integer state = flowMethod.getState();
        taskEntity.setStatus(state);
        taskEntity.setEndTime(new Date());
        if (taskMapper.updateById(taskEntity) > 0) {
            flowMethod.setTaskId(taskEntity.getId());
            flowMethod.setNodeCode(null);
            endOperator(flowMethod);
            if (isEnd) {
                flowAbleUrl.deleteInstance(taskEntity.getInstanceId(), "reject");
            }
        }
    }
    
    /**
     * 结束经办
     *
     * @param flowMethod 参数
     */
    public void endOperator(FlowMethod flowMethod) {
        operatorMapper.endOperator(flowMethod);
    }
    
    /**
     * 结束经办
     *
     * @param deploymentId 部署id
     * @param nodeCode     节点编码
     */
    public Map<String, Boolean> getVariables(String deploymentId, String nodeCode) throws WorkFlowException {
        OutgoingFlowsFo flowsFo = new OutgoingFlowsFo();
        flowsFo.setDeploymentId(deploymentId);
        flowsFo.setTaskKey(nodeCode);
        List<String> outgoingFlows = flowAbleUrl.getOutgoingFlows(flowsFo);
        Map<String, Boolean> variables = new HashMap<>();
        for (String line : outgoingFlows) {
            variables.put(line, true);
        }
        return variables;
    }
    
    /**
     * 决策流、任务流异常消息
     *
     * @param e 异常
     */
    public String getErrMsg(Exception e) {
        ActionResult<Object> result = new ActionResult<>();
        result.setMsg(e.getMessage());
        if (e instanceof WorkFlowException) {
            WorkFlowException workException = (WorkFlowException) e;
            result.setCode(workException.getCode());
        } else {
            result.setCode(400);
        }
        return JsonUtil.getObjectToString(result);
    }
    
    /**
     * flowable通过
     *
     * @param id        节点id
     * @param variables 数据
     */
    public void complete(String id, Map<String, Object> variables) throws WorkFlowException {
        CompleteFo fo = new CompleteFo();
        fo.setTaskId(id);
        fo.setVariables(variables);
        flowAbleUrl.complete(fo);
    }
    
    /**
     * 验证是否有异常消息
     *
     * @param msg 异常消息
     */
    public void errRequiredMsg(Set<String> msg) throws WorkFlowException {
        if (!msg.isEmpty()) {
            throw new WorkFlowException(new ArrayList<>(msg).get(0) + MsgCode.VS015.get());
        }
    }
    
    /**
     * 发送消息
     *
     * @param msgId        消息id
     * @param userIdList   用户
     * @param parameterMap 数据
     * @param userInfo     用户
     */
    public void message(String msgId, List<String> userIdList, Map<String, Object> parameterMap, UserInfo userInfo)
            throws WorkFlowException {
        List<SentMessageForm> formList = new ArrayList<>();
        SentMessageForm sentMessageForm = new SentMessageForm();
        sentMessageForm.setUserInfo(userInfo);
        sentMessageForm.setTemplateId(msgId);
        sentMessageForm.setToUserIds(userIdList);
        sentMessageForm.setParameterMap(parameterMap);
        sentMessageForm.setId(msgId);
        Map<String, Object> formData = new HashMap<>();
        for (Map.Entry<String, Object> entry : parameterMap.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (key.contains(MsgSysParam.FORM_DATA_ID)) {
                formData.put("formDataId", value);
            }
            if (key.contains(MsgSysParam.FORM_TEMPLATE_ID)) {
                formData.put("formTemplateId", value);
            }
        }
        if (!formData.isEmpty()) {
            sentMessageForm.setContent(JsonUtil.getObjectToString(formData));
        }
        formList.add(sentMessageForm);
        List<String> errList = serviceUtil.sendMessage(formList);
        if (CollUtil.isNotEmpty(errList)) {
            throw new WorkFlowException(errList.get(0));
        }
    }
    
    /**
     * 发送消息
     *
     * @param flowMethod 参数
     */
    public OperatorEntity createOperatorEntity(FlowMethod flowMethod) {
        TaskEntity taskEntity = flowMethod.getTaskEntity();
        TemplateNodeEntity nodeEntity = flowMethod.getNodeEntity();
        NodeModel nodeModel = flowMethod.getNodeModel();
        String flowableTaskId = flowMethod.getFlowableTaskId();
        OperatorEntity entity = new OperatorEntity();
        entity.setId(RandomUtil.uuId());
        entity.setIsProcessing(
                ObjectUtil.equals(nodeEntity.getNodeType(), NodeEnum.PROCESSING.getType()) ? FlowNature.PROCESSING
                        : FlowNature.NOT_PROCESSING);
        entity.setNodeId(flowableTaskId);
        entity.setNodeName(nodeModel.getNodeName());
        entity.setNodeCode(nodeEntity.getNodeCode());
        entity.setStatus(OperatorStateEnum.RUNNING.getCode());
        this.operatorTime(entity, flowMethod.getNodes());
        entity.setCompletion(FlowNature.NORMAL);
        entity.setTaskId(taskEntity.getId());
        entity.setEngineType(taskEntity.getEngineType());
        return entity;
    }
    
    /**
     * 修改代办接收时间
     *
     * @param entity 实体
     * @param nodes  节点
     */
    public boolean operatorTime(OperatorEntity entity, Map<String, NodeModel> nodes) {
        NodeModel global = nodes.get(NodeEnum.GLOBAL.getType());
        boolean flowTodo = serviceUtil.getFlowTodo();
        boolean hasSign = false;
        if (flowTodo) {
            entity.setSignTime(new Date());
            entity.setStartHandleTime(new Date());
        } else {
            boolean flowSign = serviceUtil.getFlowSign();
            if (flowSign) {
                entity.setSignTime(new Date());
            } else {
                if (!global.getHasSignFor()) {
                    entity.setSignTime(new Date());
                } else {
                    hasSign = true;
                }
            }
        }
        return hasSign;
    }
    
    /**
     * 组建FlowMethod
     *
     * @param flowMethod 参数
     */
    public FlowMethod getFlowMethod(FlowMethod flowMethod) {
        FlowModel flowModel = flowMethod.getFlowModel();
        String nodeCode = flowMethod.getNodeCode();
        Map<String, NodeModel> nodes = flowMethod.getNodes();
        FlowModel model = JsonUtil.getJsonToBean(flowModel, FlowModel.class);
        model.setHandleOpinion("系统审批");
        model.setSignImg(null);
        model.setFileList(null);
        model.setHandleStatus(FlowNature.AUDIT_COMPLETION);
        model.setTaskEntity(flowMethod.getTaskEntity());
        model.setFlowableTaskId(flowMethod.getFlowableTaskId());
        FlowMethod method = new FlowMethod();
        method.setFlowModel(model);
        NodeModel nodeModel = nodes.get(nodeCode);
        method.setNodeModel(nodeModel);
        method.setNodeCode(nodeCode);
        return method;
    }
    
    /**
     * 校验经办
     *
     * @param id 代办id
     */
    public OperatorEntity checkOperator(String id) throws WorkFlowException {
        OperatorEntity operator = operatorMapper.getInfo(id);
        if (null == operator) {
            throw new WorkFlowException(MsgCode.FA001.get());
        }
        if (null == operator.getSignTime()) {
            throw new WorkFlowException(MsgCode.WF087.get());
        }
        if (null == operator.getStartHandleTime()) {
            throw new WorkFlowException(MsgCode.WF088.get());
        }
        if (null != operator.getHandleStatus()) {
            throw new WorkFlowException(MsgCode.WF031.get());
        }
        return operator;
    }
    
    /**
     * 更新自由流程
     *
     * @param taskEntity    实例对象
     * @param freeParameter 参数
     * @param nodeCode      节点编码
     * @param isStart       是否开始
     */
    public TemplateJsonEntity freeNode(TaskEntity taskEntity, FreeModel freeParameter, String nodeCode, boolean isStart)
            throws WorkFlowException {
        String flowId = taskEntity.getFlowId();
        Integer flowType = taskEntity.getFlowType();
        String templateId = taskEntity.getTemplateId();
        TemplateJsonEntity templateJson = templateJsonMapper.getInfo(flowId);
        if (freeParameter == null) {
            return templateJson;
        }
        boolean isFree = Objects.equals(flowType, FlowNature.FREE);
        List<TemplateNodeEntity> list = templateNodeMapper.getList(flowId);
        Map<String, Map<String, Object>> flowNodes = new HashMap<>();
        String flowXml = templateJson.getFlowXml();
        String freeNodeName = "自由节点";
        XmlModel model = FlowXmlUtil.model(flowXml, nodeCode, isStart);
        
        for (TemplateNodeEntity nodeEntity : list) {
            FreeModel freeModel = new FreeModel();
            NodeModel nodeModel = JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class);
            Map<String, Object> nodeMap = JsonUtil.stringToMap(nodeEntity.getNodeJson());
            if (Objects.equals(NodeEnum.START.getType(), nodeEntity.getNodeType())) {
                freeModel.setFreeNode(false);
                freeModel.setOneSelfEndApproval(false);
            }
            
            if (Objects.equals(NodeEnum.GLOBAL.getType(), nodeEntity.getNodeType()) && !isStart) {
                List<String> connectList = nodeModel.getConnectList();
                connectList.add(model.getNewLineCode());
                freeModel.setConnectList(connectList);
            }
            
            if (isStart && !isFree && ObjectUtil.isNotEmpty(nodeModel.getApprovalNumber())) {
                freeModel.setApprovalNumber(nodeModel.getApprovalNumber() + 1);
            }
            
            if (ObjectUtil.isNotEmpty(nodeCode) && !isStart) {
                Map<String, List<TemplateJsonModel>> outsideOptions = new HashMap<>(nodeModel.getOutsideOptions());
                if (CollUtil.isNotEmpty(outsideOptions)) {
                    List<TemplateJsonModel> templateList = outsideOptions.get(nodeCode);
                    if (CollUtil.isNotEmpty(templateList)) {
                        outsideOptions.put(model.getNewNodeCode(), templateList);
                        outsideOptions.remove(nodeCode);
                        freeModel.setOutsideOptions(outsideOptions);
                    }
                }
                
                Map<String, List<TemplateJsonModel>> decisionOptions = new HashMap<>(nodeModel.getDecisionOptions());
                if (CollUtil.isNotEmpty(decisionOptions)) {
                    List<TemplateJsonModel> templateList = decisionOptions.get(nodeCode);
                    if (CollUtil.isNotEmpty(templateList)) {
                        decisionOptions.put(model.getNewNodeCode(), templateList);
                        decisionOptions.remove(nodeCode);
                        freeModel.setDecisionOptions(decisionOptions);
                    }
                }
                
                //数据传递
                List<Assign> assignListAll = new ArrayList<>(nodeModel.getAssignList());
                if (CollUtil.isNotEmpty(assignListAll)) {
                    List<Assign> assignList = assignListAll.stream()
                            .filter(e -> Objects.equals(nodeCode, e.getNodeId()))
                            .collect(Collectors.toList());
                    if (CollUtil.isNotEmpty(assignList)) {
                        for (Assign assign : assignList) {
                            assign.setNodeId(model.getNewNodeCode());
                        }
                        freeModel.setAssignList(assignListAll);
                    }
                }
            }
            
            //更改节点配置
            if (Objects.equals(nodeModel.getNodeId(), nodeCode)) {
                flowXml = FlowXmlUtil.xml(model);
                if (isStart) {
                    freeModel.setNodeId(model.getNewNodeCode());
                    nodeModel.setNodeId(freeModel.getNodeId());
                    if (isFree) {
                        freeModel.setApprovers(freeParameter.getApprovers());
                        freeModel.setCounterSign(freeParameter.getCounterSign());
                        freeModel.setCounterSignConfig(freeParameter.getCounterSignConfig());
                        freeModel.setApproversSortList(freeParameter.getApprovers());
                        freeModel.setNodeName(nodeModel.getNodeName() + freeModel.getNodeId());
                    }
                } else {
                    //更改这个节点的自由流程
                    freeModel.setFreeNode(false);
                    freeModel.setIsCustomCopy(false);
                    freeModel.setOneSelfEndApproval(false);
                    freeModel.setDivideRule(DivideRuleEnum.INCLUSION.getType());
                    //新增自由节点
                    Map<String, Object> newCodeMap = new HashMap<>(nodeMap);
                    FreeModel newCodefreeModel = new FreeModel();
                    newCodefreeModel.setIsCandidates(false);
                    newCodefreeModel.setHasAutoApprover(false);
                    newCodefreeModel.setAssignList(new ArrayList<>());
                    newCodefreeModel.setNodeId(model.getNewNodeCode());
                    newCodefreeModel.setApprovers(freeParameter.getApprovers());
                    newCodefreeModel.setCounterSign(freeParameter.getCounterSign());
                    newCodefreeModel.setCounterSignConfig(freeParameter.getCounterSignConfig());
                    newCodefreeModel.setApproversSortList(freeParameter.getApprovers());
                    newCodefreeModel.setAssigneeType(OperatorEnum.NOMINATOR.getCode());
                    String nodeName =
                            !isFree ? freeNodeName : nodeModel.getNodeName().replace(nodeModel.getNodeId(), "");
                    newCodefreeModel.setNodeName(nodeName + newCodefreeModel.getNodeId());
                    newCodefreeModel.setApprovalNumber(nodeModel.getApprovalNumber() - 1);
                    Map<String, Object> parameter = JsonUtil.entityToMap(newCodefreeModel);
                    newCodeMap.putAll(parameter);
                    flowNodes.put(newCodefreeModel.getNodeId(), newCodeMap);
                }
            }
            Map<String, Object> parameter = JsonUtil.entityToMap(JSONUtil.parse(freeModel));
            nodeMap.putAll(parameter);
            flowNodes.put(nodeModel.getNodeId(), nodeMap);
        }
        
        if (!isStart) {
            templateNodeMapper.deleteByIds(list);
        }
        
        TemplateNodeUpFrom form = new TemplateNodeUpFrom();
        form.setFlowNodes(flowNodes);
        form.setFlowXml(flowXml);
        form.setId(templateId);
        form.setFlowId(isStart ? RandomUtil.uuId() : templateJson.getId());
        form.setIsAddVersion(false);
        create(form);
        String deploymentId = flowAbleUrl.deployFlowAble(form.getFlowXml(), RandomUtil.uuId());
        
        UpdateWrapper<TemplateJsonEntity> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(TemplateJsonEntity::getId, form.getFlowId());
        updateWrapper.lambda().set(TemplateJsonEntity::getState, TemplateJsonStatueEnum.HISTORY.getCode());
        updateWrapper.lambda().set(TemplateJsonEntity::getFlowableId, deploymentId);
        templateJsonMapper.update(updateWrapper);
        
        if (!isStart) {
            TemplateNodeEntity startEntity = list.stream()
                    .filter(e -> Objects.equals(e.getNodeType(), NodeEnum.START.getType()))
                    .findFirst()
                    .orElse(null);
            if (startEntity != null) {
                
                OutgoingFlowsFo flowsFo = new OutgoingFlowsFo();
                flowsFo.setDeploymentId(deploymentId);
                flowsFo.setTaskKey(startEntity.getNodeCode());
                Map<String, Object> resMap = new HashMap<>();
                List<String> lineKeyList = taskLineMapper.getLineKeyList(taskEntity.getId());
                List<String> outgoingFlows = flowAbleUrl.getOutgoingFlows(flowsFo);
                for (String linekey : outgoingFlows) {
                    resMap.put(linekey, lineKeyList.contains(linekey));
                }
                
                String instanceId = flowAbleUrl.startInstance(deploymentId, new HashMap<>(resMap));
                
                taskEntity.setInstanceId(instanceId);
                
                updateFree(taskEntity);
            }
        }
        
        taskEntity.setFlowId(form.getFlowId());
        taskMapper.updateById(taskEntity);
        
        return templateJsonMapper.selectById(form.getFlowId());
    }
    
    /**
     * 验证流程权限
     *
     * @param id 代办id
     */
    public void checkOperatorPermission(String id) throws WorkFlowException {
        OperatorEntity operator = operatorMapper.getInfo(id);
        if (Objects.equals(operator.getHandleId(), UserProvider.getLoginUserId())) {
            return;
        }
        List<DelegateEntity> delegateList = getByToUserId(UserProvider.getLoginUserId());
        List<String> handleId = new ArrayList<>();
        Map<String, String[]> delegateListAll = new HashMap<>();
        for (DelegateEntity delegate : delegateList) {
            if (StringUtils.isNotEmpty(delegate.getFlowId())) {
                String[] flowIds = delegate.getFlowId().split(",");
                delegateListAll.put(delegate.getUserId(), flowIds);
            } else {
                handleId.add(delegate.getUserId());
            }
        }
        if (handleId.contains(operator.getHandleId())) {
            return;
        }
        boolean isCheckOperator = false;
        TaskEntity task = taskMapper.getInfo(operator.getTaskId());
        for (Map.Entry<String, String[]> stringEntry : delegateListAll.entrySet()) {
            String userId = stringEntry.getKey();
            List<String> templateId = Arrays.asList(delegateListAll.get(userId));
            if (Objects.equals(userId, operator.getHandleId()) && templateId.contains(task.getTemplateId())) {
                isCheckOperator = true;
                break;
            }
        }
        if (!isCheckOperator) {
            throw new WorkFlowException(MsgCode.AD104.get());
        }
    }
    
    /**
     * 创建经办
     *
     * @param flowMethod 参数
     */
    public List<OperatorEntity> createOperator(FlowMethod flowMethod) {
        List<String> userIds = flowMethod.getUserIds();
        NodeModel nodeModel = flowMethod.getNodeModel();
        FlowModel flowModel = flowMethod.getFlowModel();
        List<OperatorEntity> entityList = new ArrayList<>();
        if (userIds.isEmpty()) {
            return entityList;
        }
        TaskEntity taskEntity = flowModel.getTaskEntity();
        String flowableTaskId = flowModel.getFlowableTaskId();
        
        flowMethod.setTaskEntity(taskEntity);
        flowMethod.setFlowableTaskId(flowableTaskId);
        
        if (nodeModel.getCounterSign().equals(FlowNature.IMPROPER_APPROVER)) {
            List<String> list = improperSort(userIds, nodeModel);
            if (CollUtil.isNotEmpty(list)) {
                OperatorEntity entity = createOperatorEntity(flowMethod);
                entity.setHandleId(list.get(0));
                entity.setHandleAll(String.join(",", list));
                entity.setParentId(FlowNature.PARENT_ID);
                entityList.add(entity);
            }
        } else {
            // 或签、会签
            for (String userId : userIds) {
                OperatorEntity entity = createOperatorEntity(flowMethod);
                entity.setHandleId(userId);
                entity.setParentId(FlowNature.PARENT_ID);
                entityList.add(entity);
            }
        }
        
        if (CollUtil.isNotEmpty(entityList)) {
            operatorMapper.insert(entityList);
        }
        return entityList;
    }
    
    /**
     * 创建经办
     *
     * @param operator 代办
     * @param state    状态
     * @param handleId 用户
     * @param global   全局节点
     */
    public OperatorEntity createOperator(OperatorEntity operator, Integer state, String handleId, NodeModel global) {
        OperatorEntity entity = new OperatorEntity();
        entity.setId(RandomUtil.uuId());
        entity.setNodeName(operator.getNodeName());
        entity.setNodeId(operator.getNodeId());
        entity.setNodeCode(operator.getNodeCode());
        entity.setStatus(state);
        entity.setTaskId(operator.getTaskId());
        entity.setIsProcessing(operator.getIsProcessing());
        entity.setEngineType(operator.getEngineType());
        Map<String, NodeModel> nodes = new HashMap<>();
        nodes.put(NodeEnum.GLOBAL.getType(), global);
        operatorTime(entity, nodes);
        entity.setHandleId(handleId);
        entity.setHandleAll(operator.getHandleAll());
        entity.setParentId(operator.getParentId());
        entity.setCompletion(FlowNature.NORMAL);
        return entity;
    }
    
    /**
     * 结束加签经办
     *
     * @param parentId 上个节点id
     */
    public void endAddSign(String parentId) {
        List<OperatorEntity> list = new ArrayList<>();
        this.getAddSignChildren(parentId, list);
        if (CollUtil.isNotEmpty(list)) {
            operatorMapper.updateById(list);
        }
    }
    
    /**
     * 结束加签经办
     *
     * @param operatorId 代办id
     * @param list       代办数据
     */
    public void getAddSignChildren(String operatorId, List<OperatorEntity> list) {
        List<OperatorEntity> childList = this.getChildList(operatorId);
        if (CollUtil.isNotEmpty(childList)) {
            for (OperatorEntity operator : childList) {
                operator.setCompletion(FlowNature.ACTION);
                list.add(operator);
                this.getAddSignChildren(operator.getId(), list);
            }
        }
    }
    
    /**
     * 获取加签用户
     *
     * @param id 代办id
     */
    public List<OperatorEntity> getChildList(String id) {
        QueryWrapper<OperatorEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda()
                .eq(OperatorEntity::getParentId, id)
                .ne(OperatorEntity::getStatus, OperatorStateEnum.ASSIST.getCode());
        return operatorMapper.selectList(wrapper);
    }
    
    /**
     * 更新自由流程部署id
     *
     * @param taskEntity 实例
     */
    public void updateFree(TaskEntity taskEntity) throws WorkFlowException {
        List<String> nodeIdList = operatorMapper.getList(taskEntity.getId())
                .stream()
                .filter(e -> !Objects.equals(e.getStatus(), OperatorStateEnum.FUTILITY.getCode()))
                .map(OperatorEntity::getNodeId)
                .collect(Collectors.toList());
        
        List<TaskEntity> subTaskList = taskMapper.getSubTask(taskEntity.getId(), null);
        Map<String, SubParameterModel> subTaskMap = new HashMap<>();
        for (TaskEntity entity : subTaskList) {
            if (StringUtils.isNotEmpty(entity.getSubParameter())) {
                SubParameterModel subParameter = JsonUtil.getJsonToBean(entity.getSubParameter(),
                        SubParameterModel.class);
                subTaskMap.put(entity.getSubCode(), subParameter);
            }
        }
        JumpFo fo = new JumpFo();
        fo.setInstanceId(taskEntity.getInstanceId());
        fo.setSource(Arrays.asList(taskEntity.getFreeCode().split(",")));
        fo.setTarget(Arrays.asList(taskEntity.getCurrentNodeCode().split(",")));
        flowAbleUrl.jump(fo);
        
        List<FlowableTaskModel> currentTask = flowAbleUrl.getCurrentTask(taskEntity.getInstanceId());
        for (FlowableTaskModel model : currentTask) {
            if (CollUtil.isNotEmpty(nodeIdList)) {
                
                UpdateWrapper<RecordEntity> records = new UpdateWrapper<>();
                records.lambda().eq(RecordEntity::getTaskId, taskEntity.getId());
                records.lambda().eq(RecordEntity::getNodeCode, model.getTaskKey());
                records.lambda().in(RecordEntity::getNodeId, nodeIdList);
                records.lambda().set(RecordEntity::getNodeId, model.getTaskId());
                recordMapper.update(records);
                
                UpdateWrapper<EventLogEntity> eventLog = new UpdateWrapper<>();
                eventLog.lambda().eq(EventLogEntity::getTaskId, taskEntity.getId());
                eventLog.lambda().eq(EventLogEntity::getNodeCode, model.getTaskKey());
                eventLog.lambda().in(EventLogEntity::getNodeId, nodeIdList);
                eventLog.lambda().set(EventLogEntity::getNodeId, model.getTaskId());
                eventLogMapper.update(eventLog);
                
                UpdateWrapper<CirculateEntity> circulate = new UpdateWrapper<>();
                circulate.lambda().eq(CirculateEntity::getTaskId, taskEntity.getId());
                circulate.lambda().eq(CirculateEntity::getNodeCode, model.getTaskKey());
                circulate.lambda().in(CirculateEntity::getNodeId, nodeIdList);
                circulate.lambda().set(CirculateEntity::getNodeId, model.getTaskId());
                circulateMapper.update(circulate);
                
                UpdateWrapper<OperatorEntity> operator = new UpdateWrapper<>();
                operator.lambda().eq(OperatorEntity::getTaskId, taskEntity.getId());
                operator.lambda().eq(OperatorEntity::getNodeCode, model.getTaskKey());
                operator.lambda().in(OperatorEntity::getNodeId, nodeIdList);
                operator.lambda().set(OperatorEntity::getNodeId, model.getTaskId());
                operatorMapper.update(operator);
            }
            
            SubParameterModel parameter = subTaskMap.get(model.getTaskKey());
            if (parameter != null) {
                parameter.setNodeId(model.getTaskId());
                UpdateWrapper<TaskEntity> task = new UpdateWrapper<>();
                task.lambda().eq(TaskEntity::getParentId, taskEntity.getId());
                task.lambda().eq(TaskEntity::getSubCode, model.getTaskKey());
                task.lambda().set(TaskEntity::getSubParameter, JsonUtil.getObjectToString(parameter));
                taskMapper.update(task);
            }
        }
    }
    
    /**
     * 获取流程系统数据
     *
     * @param entity       实例
     * @param recordEntity 实例
     * @param formId       表单id
     */
    public Map<String, String> variableData(TaskEntity entity, RecordEntity recordEntity, String formId) {
        List<String> templateJsonList = ImmutableList.of(FlowConstant.FORM_ID, FlowConstant.FLOW_ID,
                FlowConstant.TASK_ID, FlowConstant.TASK_NODE_ID, FlowConstant.FLOW_FULL_NAME,
                FlowConstant.TASK_FULL_NAME, FlowConstant.LAUNCH_USER_ID, FlowConstant.LAUNCH_USER_NAME,
                FlowConstant.FLOW_OPERATOR_USER_ID);
        Map<String, Object> data = new HashMap<>();
        data.put(FlowConstant.FORM_ID, formId);
        List<TemplateJsonModel> templateJson = new ArrayList<>();
        for (String id : templateJsonList) {
            TemplateJsonModel model = new TemplateJsonModel();
            model.setField(id + "|" + FieldEnum.CONDITION.getCode());
            model.setSourceType(Objects.equals(FlowConstant.FORM_ID, id) ? FieldEnum.FIELD.getCode()
                    : FieldEnum.SOURCE_SYSTEM.getCode());
            model.setRelationField(id);
            templateJson.add(model);
            
            TemplateJsonModel systemModel = new TemplateJsonModel();
            systemModel.setField(id.replace("@", "") + "|" + FieldEnum.CONDITION.getCode());
            systemModel.setSourceType(Objects.equals(FlowConstant.FORM_ID, id) ? FieldEnum.FIELD.getCode()
                    : FieldEnum.SOURCE_SYSTEM.getCode());
            systemModel.setRelationField(id);
            templateJson.add(systemModel);
        }
        FlowModel parameterModel = new FlowModel();
        parameterModel.setFormData(data);
        parameterModel.setTaskEntity(entity);
        parameterModel.setRecordEntity(recordEntity);
        UserEntity createUser = serviceUtil.getUserInfo(entity.getCreatorUserId());
        return FlowUtil.parameterMap(parameterModel, templateJson, createUser, null);
    }
    
}
