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
package com.kingcmaioa.flowable.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.DictionaryDataEntity;
import com.kingcmaioa.base.entity.SystemEntity;
import com.kingcmaioa.base.entity.VisualdevEntity;
import com.kingcmaioa.base.model.module.ModuleModel;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.constant.KingcmaioaConst;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.CirculateEntity;
import com.kingcmaioa.flowable.entity.DelegateEntity;
import com.kingcmaioa.flowable.entity.LaunchUserEntity;
import com.kingcmaioa.flowable.entity.OperatorEntity;
import com.kingcmaioa.flowable.entity.RecordEntity;
import com.kingcmaioa.flowable.entity.RevokeEntity;
import com.kingcmaioa.flowable.entity.TaskEntity;
import com.kingcmaioa.flowable.entity.TemplateEntity;
import com.kingcmaioa.flowable.entity.TemplateJsonEntity;
import com.kingcmaioa.flowable.entity.TemplateNodeEntity;
import com.kingcmaioa.flowable.entity.TriggerLaunchflowEntity;
import com.kingcmaioa.flowable.enums.CategoryEnum;
import com.kingcmaioa.flowable.enums.NodeEnum;
import com.kingcmaioa.flowable.enums.NodeStateEnum;
import com.kingcmaioa.flowable.enums.OpTypeEnum;
import com.kingcmaioa.flowable.enums.OperatorStateEnum;
import com.kingcmaioa.flowable.enums.RecordEnum;
import com.kingcmaioa.flowable.enums.TaskStatusEnum;
import com.kingcmaioa.flowable.enums.TemplateStatueEnum;
import com.kingcmaioa.flowable.mapper.CandidatesMapper;
import com.kingcmaioa.flowable.mapper.CirculateMapper;
import com.kingcmaioa.flowable.mapper.EventLogMapper;
import com.kingcmaioa.flowable.mapper.LaunchUserMapper;
import com.kingcmaioa.flowable.mapper.NodeRecordMapper;
import com.kingcmaioa.flowable.mapper.OperatorMapper;
import com.kingcmaioa.flowable.mapper.RecordMapper;
import com.kingcmaioa.flowable.mapper.RevokeMapper;
import com.kingcmaioa.flowable.mapper.TaskLineMapper;
import com.kingcmaioa.flowable.mapper.TaskMapper;
import com.kingcmaioa.flowable.mapper.TemplateJsonMapper;
import com.kingcmaioa.flowable.mapper.TemplateMapper;
import com.kingcmaioa.flowable.mapper.TemplateNodeMapper;
import com.kingcmaioa.flowable.mapper.TemplateUseNumMapper;
import com.kingcmaioa.flowable.mapper.TriggerLaunchflowMapper;
import com.kingcmaioa.flowable.model.candidates.CandidateCheckFo;
import com.kingcmaioa.flowable.model.candidates.CandidateCheckVo;
import com.kingcmaioa.flowable.model.candidates.CandidateListModel;
import com.kingcmaioa.flowable.model.candidates.CandidateUserVo;
import com.kingcmaioa.flowable.model.flowable.FlowAbleUrl;
import com.kingcmaioa.flowable.model.message.FlowMsgModel;
import com.kingcmaioa.flowable.model.monitor.MonitorVo;
import com.kingcmaioa.flowable.model.operator.OperatorVo;
import com.kingcmaioa.flowable.model.record.NodeRecordModel;
import com.kingcmaioa.flowable.model.task.FlowMethod;
import com.kingcmaioa.flowable.model.task.FlowModel;
import com.kingcmaioa.flowable.model.task.FlowTodoVO;
import com.kingcmaioa.flowable.model.task.TaskFlowTodoVO;
import com.kingcmaioa.flowable.model.task.TaskPagination;
import com.kingcmaioa.flowable.model.task.TaskTo;
import com.kingcmaioa.flowable.model.task.TaskUserListModel;
import com.kingcmaioa.flowable.model.task.TaskVo;
import com.kingcmaioa.flowable.model.task.ViewFormModel;
import com.kingcmaioa.flowable.model.template.BeforeInfoVo;
import com.kingcmaioa.flowable.model.templatejson.TemplateJsonInfoVO;
import com.kingcmaioa.flowable.model.templatenode.ButtonModel;
import com.kingcmaioa.flowable.model.templatenode.TaskNodeModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.NodeModel;
import com.kingcmaioa.flowable.model.util.FlowNature;
import com.kingcmaioa.flowable.service.RejectDataService;
import com.kingcmaioa.flowable.service.TaskService;
import com.kingcmaioa.flowable.util.ButtonUtil;
import com.kingcmaioa.flowable.util.FlowUtil;
import com.kingcmaioa.flowable.util.MsgUtil;
import com.kingcmaioa.flowable.util.NodeUtil;
import com.kingcmaioa.flowable.util.OperatorUtil;
import com.kingcmaioa.flowable.util.RecordUtil;
import com.kingcmaioa.flowable.util.ServiceUtil;
import com.kingcmaioa.flowable.util.TaskUtil;
import com.kingcmaioa.model.OnlineDevData;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.model.authorize.AuthorizeVO;
import com.kingcmaioa.util.FlowFormConstant;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TableFeildsEnum;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.context.RequestContext;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/17 15:09
 */
@Service
@RequiredArgsConstructor
public class TaskServiceImpl extends SuperServiceImpl<TaskMapper, TaskEntity> implements TaskService {
    
    private final FlowAbleUrl flowAbleUrl;
    
    private final ServiceUtil serviceUtil;
    
    private final OperatorUtil operatorUtil;
    
    private final NodeUtil nodeUtil;
    
    private final MsgUtil msgUtil;
    
    private final ButtonUtil buttonUtil;
    
    private final RecordUtil recordUtil;
    
    private final FlowUtil flowUtil;
    
    private final TaskUtil taskUtil;
    
    private final TemplateMapper templateMapper;
    
    private final TemplateJsonMapper templateJsonMapper;
    
    private final TemplateNodeMapper templateNodeMapper;
    
    private final LaunchUserMapper launchUserMapper;
    
    private final CandidatesMapper candidatesMapper;
    
    private final OperatorMapper operatorMapper;
    
    private final RecordMapper recordMapper;
    
    private final CirculateMapper circulateMapper;
    
    private final RejectDataService rejectDataService;
    
    private final NodeRecordMapper nodeRecordMapper;
    
    private final TaskLineMapper taskLineMapper;
    
    private final RevokeMapper revokeMapper;
    
    private final EventLogMapper eventLogMapper;
    
    private final TemplateUseNumMapper templateUseNumMapper;
    
    private final TriggerLaunchflowMapper triggerLaunchflowMapper;
    
    @Override
    public TaskEntity getInfoSubmit(String id, SFunction<TaskEntity, ?>... columns) {
        return this.baseMapper.getInfoSubmit(id, columns);
    }
    
    @Override
    public List<TaskEntity> getInfosSubmit(String[] ids, SFunction<TaskEntity, ?>... columns) {
        return this.baseMapper.getInfosSubmit(ids, columns);
    }
    
    @Override
    public List<TaskVo> getList(TaskPagination pagination) {
        String userId = UserProvider.getUser().getUserId();
        List<Integer> templateStatusList = ImmutableList.of(TemplateStatueEnum.UP.getCode(),
                TemplateStatueEnum.DOWN_CONTINUE.getCode());
        List<Integer> taskStatusList = ImmutableList.of(TaskStatusEnum.TO_BE_SUBMIT.getCode(),
                TaskStatusEnum.RUNNING.getCode(), TaskStatusEnum.PAUSED.getCode(), TaskStatusEnum.BACKED.getCode(),
                TaskStatusEnum.RECALL.getCode());
        MPJLambdaWrapper<TaskEntity> queryWrapper = JoinWrappers.lambda(TaskEntity.class)
                .select(TaskEntity::getId, TaskEntity::getFullName, TaskEntity::getStartTime,
                        TaskEntity::getCurrentNodeName, TaskEntity::getFlowName, TaskEntity::getFlowType,
                        TaskEntity::getFlowVersion, TaskEntity::getParentId, TaskEntity::getStatus,
                        TaskEntity::getFlowCategory, TaskEntity::getFlowCode, TaskEntity::getFlowId,
                        TaskEntity::getInstanceId, TaskEntity::getTemplateId)
                .selectAs(TaskEntity::getDelegateUserId, TaskVo::getDelegateUser)
                .selectAs(TaskEntity::getUrgent, TaskVo::getFlowUrgent)
                .selectAs(TemplateEntity::getSystemId, TaskVo::getSystemName)
                .selectAs(TaskEntity::getCreatorUserId, TaskVo::getCreatorUser)
                .leftJoin(TemplateEntity.class, TemplateEntity::getId, TaskEntity::getTemplateId)
                .and(e -> e.in(TemplateEntity::getStatus, templateStatusList)
                        .or(t -> t.eq(TemplateEntity::getStatus, TemplateStatueEnum.DOWN_HIDDEN.getCode())
                                .notIn(TaskEntity::getStatus, taskStatusList)))
                .ne(TaskEntity::getStatus, TaskStatusEnum.WAITING.getCode());
        
        List<DelegateEntity> delegateList = flowUtil.getByToUserId(userId, 0);
        queryWrapper.and(t -> {
            t.eq(TaskEntity::getCreatorUserId, userId);
            for (DelegateEntity delegate : delegateList) {
                if (StringUtil.isNotEmpty(delegate.getFlowId())) {
                    String[] flowIds = delegate.getFlowId().split(",");
                    t.or(tw -> tw.in(TaskEntity::getTemplateId, flowIds)
                            .eq(TaskEntity::getCreatorUserId, delegate.getUserId())
                            .eq(TaskEntity::getDelegateUserId, userId)
                            .between(TaskEntity::getStartTime, delegate.getStartTime(), delegate.getEndTime()));
                } else {
                    t.or()
                            .eq(TaskEntity::getCreatorUserId, delegate.getUserId())
                            .eq(TaskEntity::getDelegateUserId, userId)
                            .between(TaskEntity::getStartTime, delegate.getStartTime(), delegate.getEndTime());
                }
            }
        });
        
        //关键字（流程名称、流程编码）
        String keyWord = pagination.getKeyword();
        if (ObjectUtil.isNotEmpty(keyWord)) {
            queryWrapper.and(t -> t.like(TaskEntity::getEnCode, keyWord).or().like(TaskEntity::getFullName, keyWord));
        }
        //日期范围（近7天、近1月、近3月、自定义）
        if (ObjectUtil.isNotEmpty(pagination.getStartTime()) && ObjectUtil.isNotEmpty(pagination.getEndTime())) {
            queryWrapper.between(TaskEntity::getStartTime, new Date(pagination.getStartTime()),
                    new Date(pagination.getEndTime()));
        }
        //所属流程
        String templateId = pagination.getTemplateId();
        if (ObjectUtil.isNotEmpty(templateId)) {
            queryWrapper.eq(TaskEntity::getTemplateId, templateId);
        }
        //流程状态
        Integer status = pagination.getStatus();
        if (ObjectUtil.isNotEmpty(status)) {
            Map<Integer, List<Integer>> statusMap = new HashMap<>();
            //待提交
            statusMap.put(TaskStatusEnum.TO_BE_SUBMIT.getCode(),
                    ImmutableList.of(TaskStatusEnum.TO_BE_SUBMIT.getCode(), TaskStatusEnum.BACKED.getCode(),
                            TaskStatusEnum.RECALL.getCode()));
            //进行中
            statusMap.put(TaskStatusEnum.RUNNING.getCode(),
                    ImmutableList.of(TaskStatusEnum.RUNNING.getCode(), TaskStatusEnum.PAUSED.getCode()));
            //已通过
            statusMap.put(TaskStatusEnum.PASSED.getCode(),
                    ImmutableList.of(TaskStatusEnum.PASSED.getCode(), TaskStatusEnum.REJECTED.getCode(),
                            TaskStatusEnum.CANCEL.getCode(), TaskStatusEnum.REVOKED.getCode()));
            List<Integer> statusList = statusMap.get(status);
            if (CollUtil.isNotEmpty(statusList)) {
                queryWrapper.in(TaskEntity::getStatus, statusList);
            }
        }
        //紧急程度
        Integer flowUrgent = pagination.getFlowUrgent();
        if (ObjectUtil.isNotEmpty(flowUrgent)) {
            queryWrapper.eq(TaskEntity::getUrgent, flowUrgent);
        }
        //所属分类
        String flowCategory = pagination.getFlowCategory();
        if (ObjectUtil.isNotEmpty(flowCategory)) {
            queryWrapper.eq(TaskEntity::getFlowCategory, flowCategory);
        }
        //应用主键
        String systemId = pagination.getSystemId();
        if (ObjectUtil.isNotEmpty(systemId)) {
            queryWrapper.eq(TemplateEntity::getSystemId, systemId);
        }
        //排序
        queryWrapper.orderByAsc(TaskEntity::getStatus).orderByDesc(TaskEntity::getStartTime);
        Page<TaskVo> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<TaskVo> taskEntityPage = this.selectJoinListPage(page, TaskVo.class, queryWrapper);
        
        return pagination.setData(taskEntityPage.getRecords(), page.getTotal());
    }
    
    @Override
    public List<MonitorVo> getMonitorList(TaskPagination pagination) {
        return this.baseMapper.getMonitorList(pagination);
    }
    
    @Override
    public TaskEntity getInfo(String id) throws WorkFlowException {
        return this.baseMapper.getInfo(id);
    }
    
    // 发起、审批详情
    @Override
    public BeforeInfoVo getInfo(String id, FlowModel fo) throws WorkFlowException {
        BeforeInfoVo vo = new BeforeInfoVo();
        TemplateJsonInfoVO jsonInfoVO = null;
        TemplateEntity template = null;
        
        if (!Objects.equals(FlowNature.PARENT_ID, id)) {
            TaskEntity taskEntity = this.getById(id);
            if (null != taskEntity) {
                jsonInfoVO = flowUtil.getInfoVo(taskEntity.getFlowId());
                template = templateMapper.getInfo(taskEntity.getTemplateId());
            }
            vo.setLineKeyList(taskLineMapper.getLineKeyList(id));
        }
        if (null == jsonInfoVO) {
            template = null == template ? templateMapper.getInfo(fo.getFlowId()) : template;
            jsonInfoVO = flowUtil.getInfoVo(template.getFlowId());
        }
        fo.setTemplateEntity(template);
        vo.setFlowInfo(jsonInfoVO);
        fo.setDeploymentId(jsonInfoVO.getFlowableId());
        
        // 节点
        List<TemplateNodeEntity> nodeEntities = templateNodeMapper.getList(jsonInfoVO.getFlowId());
        
        TemplateNodeEntity nodeEntity = null;
        OperatorEntity operatorEntity = new OperatorEntity();
        RecordEntity recordEntity = new RecordEntity();
        Map<String, Object> map = new HashMap<>();
        Map<String, Object> draft = new HashMap<>();
        String operatorId = ObjectUtil.isNotEmpty(fo.getOperatorId()) ? fo.getOperatorId() : "";
        OpTypeEnum type = OpTypeEnum.getType(fo.getOpType());
        switch (type) {
            case LAUNCH_CREATE:
            case SIGN:
            case TODO:
            case DOING:
            case CIRCULATE:
                //抄送的类型,从消息跳转过来，查询的的代办数据
                OperatorEntity operator = operatorMapper.selectById(operatorId);
                if (null != operator) {
                    nodeEntity = nodeEntities.stream()
                            .filter(e -> Objects.equals(operator.getNodeCode(), e.getNodeCode()))
                            .findFirst()
                            .orElse(null);
                    operatorEntity = operator;
                } else {
                    if (Objects.equals(OpTypeEnum.CIRCULATE.getType(), type.getType())) {
                        CirculateEntity circulateEntity = circulateMapper.selectById(operatorId);
                        if (null != circulateEntity) {
                            nodeEntity = nodeEntities.stream()
                                    .filter(e -> Objects.equals(circulateEntity.getNodeCode(), e.getNodeCode()))
                                    .findFirst()
                                    .orElse(null);
                            circulateEntity.setCirculateRead(FlowNature.READ);
                            circulateMapper.updateById(circulateEntity);
                            if (StringUtils.isNotBlank(circulateEntity.getOperatorId())) {
                                OperatorEntity ope = operatorMapper.selectById(circulateEntity.getOperatorId());
                                if (null != ope) {
                                    operatorEntity = ope;
                                }
                            }
                        }
                    }
                }
                break;
            case DONE:
                RecordEntity recordMapperInfo = recordMapper.selectById(operatorId);
                if (null != recordMapperInfo) {
                    nodeEntity = nodeEntities.stream()
                            .filter(e -> Objects.equals(recordMapperInfo.getNodeCode(), e.getNodeCode())
                                    && !Objects.equals(NodeEnum.OUTSIDE.getType(), e.getNodeType()))
                            .findFirst()
                            .orElse(null);
                    if (StringUtils.isNotBlank(recordMapperInfo.getOperatorId())) {
                        OperatorEntity op = operatorMapper.selectById(recordMapperInfo.getOperatorId());
                        if (null != op) {
                            operatorEntity = op;
                        }
                    }
                    recordEntity = recordMapperInfo;
                }
                break;
            default:
                break;
        }
        //发起流程添加使用次数
        if (Objects.equals(FlowNature.LAUNCH_FLOW, fo.getIsFlow())) {
            templateUseNumMapper.insertOrUpdateUseNum(fo.getFlowId());
        }
        
        if (null == nodeEntity) {
            // 默认获取开始节点
            nodeEntity = nodeEntities.stream()
                    .filter(e -> Objects.equals(NodeEnum.START.getType(), e.getNodeType()))
                    .findFirst()
                    .orElse(null);
        }
        if (null == nodeEntity) {
            throw new WorkFlowException(MsgCode.WF076.get());
        }
        if (OpTypeEnum.DOING.equals(type) && null != operatorEntity.getDraftData()) {
            Map<String, Object> draftData = JsonUtil.stringToMap(operatorEntity.getDraftData());
            draftData.forEach((k, v) -> {
                if (ObjectUtil.isNotEmpty(v) && !Objects.equals(TableFeildsEnum.VERSION.getField(), k)) {
                    map.put(k, v);
                }
            });
            draft.putAll(draftData);
        }
        
        String formId = nodeEntity.getFormId();
        NodeModel currentNode = JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class);
        vo.setFormOperates(currentNode.getFormOperates());
        // 表单数据
        if (!Objects.equals(FlowNature.PARENT_ID, id)) {
            Map<String, Object> formData = serviceUtil.infoData(formId, id);
            vo.setFormData(formData);
            fo.setFormData(formData);
            formData.putAll(map);
            draft.putAll(formData);
            
            String flowTaskId = Objects.nonNull(formData.get(FlowFormConstant.FLOWTASKID)) ? formData.get(
                    FlowFormConstant.FLOWTASKID).toString() : "";
            id = StringUtils.isNotBlank(flowTaskId) ? flowTaskId : id;
            TaskEntity taskEntity = this.getById(id);
            if (null != taskEntity) {
                TaskVo taskVo = JsonUtil.getJsonToBean(taskEntity, TaskVo.class);
                taskVo.setFlowUrgent(taskEntity.getUrgent());
                UserEntity user = serviceUtil.getUserInfo(taskEntity.getCreatorUserId());
                taskVo.setCreatorUser(user.getRealName());
                taskVo.setHeadIcon(user.getHeadIcon());
                taskVo.setIsFreeCode(StringUtils.isNotEmpty(taskEntity.getFreeCode()));
                if (!Objects.equals(NodeEnum.START.getType(), currentNode.getType())) {
                    taskVo.setCurrentNodeName(currentNode.getNodeName());
                }
                String flowCategory = taskEntity.getFlowCategory();
                // 分类名称
                List<String> categoryIds = ImmutableList.of(flowCategory);
                List<DictionaryDataEntity> dictionName = serviceUtil.getDictionName(categoryIds);
                taskVo.setFlowCategory(
                        dictionName.stream().map(DictionaryDataEntity::getFullName).collect(Collectors.joining(",")));
                
                vo.setTaskInfo(taskVo);
                fo.setTaskEntity(taskEntity);
                
                // 流转记录
                List<RecordEntity> records = recordMapper.getList(taskEntity.getId());
                vo.setRecordList(recordUtil.getRecordList(records, nodeEntities));
                
                FlowModel flowModel = new FlowModel();
                flowModel.setFormData(formData);
                flowModel.setDeploymentId(fo.getDeploymentId());
                flowModel.setTaskEntity(taskEntity);
                flowModel.setNodeEntityList(nodeEntities);
                flowModel.setNodeEntity(nodeEntity);
                flowModel.setOpType(fo.getOpType());
                flowModel.setRecordEntity(recordEntity);
                // 节点
                List<TaskNodeModel> nodeList = nodeUtil.getNodeList(flowModel);
                vo.setNodeList(nodeList);
                fo.setNodeList(nodeList);
                
                vo.setFlowInfo(jsonInfoVO);
                Map<String, Object> nodeProperties = jsonInfoVO.getFlowNodes().get(nodeEntity.getNodeCode());
                nodeUtil.setFlowFile(currentNode, taskEntity, nodeProperties);
                vo.setNodeProperties(nodeProperties);
                
                if (!Objects.equals(type, OpTypeEnum.MONITOR)) {
                    vo.setProgressList(recordUtil.getProgressList(flowModel));
                }
            }
        }
        // 判断按钮
        fo.setOperatorEntity(operatorEntity);
        fo.setNodeEntity(nodeEntity);
        fo.setRecordEntity(recordEntity);
        fo.setNodeEntityList(nodeEntities);
        fo.setFlowId(jsonInfoVO.getFlowId());
        ButtonModel model = buttonUtil.handleButton(fo);
        vo.setBtnInfo(model);
        RevokeEntity revokeEntity = revokeMapper.getRevokeTask(id);
        if (null != revokeEntity) {
            Map<String, Object> revokeMap = JsonUtil.stringToMap(revokeEntity.getFormData());
            vo.setFormData(revokeMap);
            VisualdevEntity formInfo = new VisualdevEntity();
            formInfo.setEnCode(FlowNature.REVOKE_FORM_CODE);
            formInfo.setType(OnlineDevData.FORM_TYPE_SYS);
            vo.setFormInfo(formInfo);
            TaskVo taskInfo = vo.getTaskInfo();
            TaskEntity taskEntity = this.getInfoSubmit(revokeEntity.getTaskId(), TaskEntity::getId,
                    TaskEntity::getFreeCode);
            if (taskEntity != null) {
                taskInfo.setIsRevokeTask(true);
                taskInfo.setIsFreeCode(StringUtils.isNotEmpty(taskEntity.getFreeCode()));
                vo.setLineKeyList(taskLineMapper.getLineKeyList(taskEntity.getId()));
            }
        } else {
            vo.setFormData(draft);
            // 获取表单
            VisualdevEntity formInfo = serviceUtil.getFormInfo(formId);
            if (formInfo != null) {
                formInfo.setAppColumnData(null);
                formInfo.setColumnData(null);
                formInfo.setVisualTables(null);
                vo.setFormInfo(formInfo);
            }
        }
        return vo;
    }
    
    @Override
    public CandidateCheckVo checkCandidates(String id, CandidateCheckFo fo) throws WorkFlowException {
        return operatorUtil.checkCandidates(id, fo);
    }
    
    @Override
    public List<CandidateUserVo> getCandidateUser(String id, CandidateCheckFo fo) throws WorkFlowException {
        TemplateJsonEntity jsonEntity = templateJsonMapper.selectById(fo.getFlowId());
        if (null == jsonEntity) {
            TemplateEntity template = templateMapper.getInfo(fo.getFlowId());
            jsonEntity = templateJsonMapper.getInfo(template.getFlowId());
        }
        List<TemplateNodeEntity> nodeEntities = templateNodeMapper.getList(jsonEntity.getId());
        
        Map<String, NodeModel> nodes = new HashMap<>();
        for (TemplateNodeEntity nodeEntity : nodeEntities) {
            nodes.put(nodeEntity.getNodeCode(), JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class));
        }
        NodeModel nodeModel = nodes.get(fo.getNodeCode());
        if (null == nodeModel) {
            throw new WorkFlowException(MsgCode.WF076.get());
        }
        
        // 获取候选人
        CandidateCheckVo candidateCheckVo = checkCandidates(id, fo);
        List<CandidateListModel> list = candidateCheckVo.getList();
        Map<String, List<CandidateListModel>> nodeMap = list.stream()
                .collect(Collectors.groupingBy(CandidateListModel::getNodeCode));
        List<CandidateListModel> candidateList =
                nodeMap.get(fo.getNodeCode()) != null ? nodeMap.get(fo.getNodeCode()) : new ArrayList<>();
        List<String> userIds = new ArrayList<>();
        for (CandidateListModel model : candidateList) {
            userIds.addAll(model.getSelectIdList());
        }
        
        // 候选人范围过滤
        UserInfo userInfo = UserProvider.getUser();
        UserEntity userEntity = serviceUtil.getUserInfo(userInfo.getUserId());
        OperatorEntity operator = operatorMapper.selectById(id);
        if (null != operator) {
            userEntity = serviceUtil.getUserInfo(operator.getHandleId());
        } else {
            if (StringUtils.isNotBlank(fo.getDelegateUser())) {
                userEntity = serviceUtil.getUserInfo(fo.getDelegateUser());
            }
        }
        LaunchUserEntity flowUser = new LaunchUserEntity();
        flowUtil.launchUser(flowUser, userEntity);
        flowUtil.rule(userIds, flowUser, nodeModel.getExtraRule());
        
        return operatorUtil.getUserModel(userIds, fo);
    }
    
    @DSTransactional
    @Override
    public void batchSaveOrSubmit(FlowModel flowModel) throws WorkFlowException {
        operatorUtil.batchSaveOrSubmit(flowModel);
        TaskEntity taskEntity = flowModel.getTaskEntity();
        if (taskEntity.getRejectDataId() == null) {
            operatorUtil.autoAudit(flowModel);
            operatorUtil.launchTrigger(flowModel);
        }
    }
    
    // 提交或暂存
    @Override
    public void saveOrSubmit(FlowModel flowModel) throws WorkFlowException {
        operatorUtil.saveOrSubmit(flowModel);
    }
    
    // 发起撤回
    @DSTransactional
    @Override
    public void recall(String id, FlowModel flowModel) throws WorkFlowException {
        flowUtil.setFlowModel(id, flowModel);
        TaskEntity taskEntity = flowModel.getTaskEntity();
        operatorUtil.checkTemplateHide(taskEntity.getTemplateId());
        List<TemplateNodeEntity> nodeEntityList = flowModel.getNodeEntityList();
        if (CollUtil.isEmpty(nodeEntityList)) {
            throw new WorkFlowException(MsgCode.WF076.get());
        }
        operatorUtil.addTask(ImmutableList.of(taskEntity.getId()));
        // 开始节点
        TemplateNodeEntity nodeEntity = nodeEntityList.stream()
                .filter(e -> Objects.equals(NodeEnum.START.getType(), e.getNodeType()))
                .findFirst()
                .orElse(null);
        if (null == nodeEntity) {
            throw new WorkFlowException(MsgCode.WF076.get());
        }
        NodeModel start = JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class);
        
        flowModel.setNodeEntity(nodeEntity);
        flowModel.setIsException(true);
        if (!buttonUtil.checkRecall(flowModel)) {
            throw new WorkFlowException(MsgCode.WF077.get());
        }
        // 删除子流程(判断方法中，存在异步 或 同步子流程已提交 则不允许撤回)
        operatorUtil.deleteSubflow(taskEntity.getId(), null);
        // 删除外部节点
        eventLogMapper.delete(taskEntity.getId(), null);
        // 记录
        FlowMethod flowMethod = new FlowMethod();
        flowMethod.setType(RecordEnum.RECALL.getCode());
        flowMethod.setFlowModel(flowModel);
        OperatorEntity operatorEntity = new OperatorEntity();
        operatorEntity.setNodeCode(nodeEntity.getNodeCode());
        operatorEntity.setNodeName(start.getNodeName());
        operatorEntity.setTaskId(taskEntity.getId());
        operatorEntity.setHandleId(taskEntity.getCreatorUserId());
        operatorEntity.setHandleTime(new Date());
        flowMethod.setOperatorEntity(operatorEntity);
        recordMapper.createRecord(flowMethod);
        
        // 节点记录
        NodeRecordModel nodeRecordModel = new NodeRecordModel();
        nodeRecordModel.setTaskId(taskEntity.getId());
        nodeRecordModel.setNodeCode(nodeEntity.getNodeCode());
        nodeRecordModel.setNodeStatus(NodeStateEnum.RECALL.getCode());
        nodeRecordMapper.update(nodeRecordModel);
        
        // 删除经办
        QueryWrapper<OperatorEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(OperatorEntity::getTaskId, taskEntity.getId());
        List<OperatorEntity> operatorEntityList = operatorMapper.selectList(wrapper);
        operatorMapper.deleteByIds(operatorEntityList);
        
        // 删除候选人
        candidatesMapper.deleteByCodes(taskEntity.getId(), null);
        
        // 删除发起人
        launchUserMapper.delete(taskEntity.getId());
        
        //删除同步流程
        List<TriggerLaunchflowEntity> triggerLaunchList = operatorUtil.getLaunchFlowList(taskEntity.getId());
        triggerLaunchflowMapper.deleteByIds(triggerLaunchList);
        
        // 删除引擎实例
        flowAbleUrl.deleteInstance(taskEntity.getInstanceId(), "retract");
        
        // 变更任务状态
        UpdateWrapper<TaskEntity> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(TaskEntity::getId, taskEntity.getId())
                .set(TaskEntity::getInstanceId, null)
                .set(TaskEntity::getRejectDataId, null)
                .set(TaskEntity::getCurrentNodeName, FlowNature.START_NAME)
                .set(TaskEntity::getCurrentNodeCode, FlowNature.START_CODE)
                .set(TaskEntity::getStatus, TaskStatusEnum.RECALL.getCode());
        this.update(updateWrapper);
        if (taskEntity.getRejectDataId() != null) {
            rejectDataService.removeById(taskEntity.getRejectDataId());
        }
    }
    
    // 催办
    @Override
    public boolean press(String id) throws WorkFlowException {
        FlowModel flowModel = new FlowModel();
        flowUtil.setFlowModel(id, flowModel);
        TaskEntity taskEntity = flowModel.getTaskEntity();
        List<TemplateNodeEntity> nodeEntityList = flowModel.getNodeEntityList();
        
        // 消息
        QueryWrapper<OperatorEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(OperatorEntity::getTaskId, id)
                .eq(OperatorEntity::getCompletion, FlowNature.NORMAL)
                .ne(OperatorEntity::getStatus, OperatorStateEnum.FUTILITY.getCode())
                .isNull(OperatorEntity::getHandleStatus)
                .isNotNull(OperatorEntity::getDuedate);
        List<OperatorEntity> operatorList = operatorMapper.selectList(queryWrapper);
        if (operatorList.isEmpty()) {
            return false;
        }
        FlowMsgModel flowMsgModel = new FlowMsgModel();
        flowMsgModel.setNodeList(nodeEntityList);
        flowMsgModel.setUserInfo(flowModel.getUserInfo());
        flowMsgModel.setTaskEntity(taskEntity);
        flowMsgModel.setOperatorList(operatorList);
        flowMsgModel.setPress(true);
        flowMsgModel.setWait(false);
        msgUtil.message(flowMsgModel);
        return true;
    }
    
    @DSTransactional
    @Override
    public void revoke(String id, FlowModel flowModel) throws WorkFlowException {
        flowUtil.setFlowModel(id, flowModel);
        TaskEntity taskEntity = flowModel.getTaskEntity();
        if (!TaskStatusEnum.PASSED.getCode().equals(taskEntity.getStatus())) {
            throw new WorkFlowException(MsgCode.WF078.get());
        }
        // 处理撤销表单的数据
        operatorUtil.submitOfRevoke(flowModel);
    }
    
    @DSTransactional
    @Override
    public List<TaskEntity> delete(String id) throws WorkFlowException {
        List<TaskEntity> taskList = taskUtil.delete(ImmutableList.of(id), false);
        operatorUtil.deleteFormData(taskList);
        return taskList;
    }
    
    @DSTransactional
    @Override
    public void deleteBatch(List<String> ids) throws WorkFlowException {
        List<TaskEntity> taskList = taskUtil.delete(ids, true);
        operatorUtil.deleteFormData(taskList);
        
        List<String> instanceIds = taskList.stream()
                .filter(t -> TaskStatusEnum.RUNNING.getCode().equals(t.getStatus()) || TaskStatusEnum.CANCEL.getCode()
                        .equals(t.getStatus()))
                .map(TaskEntity::getInstanceId)
                .distinct()
                .collect(Collectors.toList());
        if (CollUtil.isNotEmpty(instanceIds)) {
            for (String instanceId : instanceIds) {
                flowAbleUrl.deleteInstance(instanceId, "monitor");
            }
        }
    }
    
    @Override
    public void deleTaskAll(List<String> idList, List<String> idAll) {
        this.baseMapper.deleTaskAll(idList, idAll);
    }
    
    // 终止与挂起的区别，就是能否在列表中查询到，撤销中不允许终止等操作
    @DSTransactional
    @Override
    public void cancel(String id, FlowModel flowModel, boolean isCancel) throws WorkFlowException {
        operatorUtil.cancel(id, flowModel, isCancel);
    }
    
    @Override
    public boolean checkAsync(String id) {
        return this.baseMapper.checkAsync(id);
    }
    
    // isSuspend: true 挂起、false 恢复
    @DSTransactional
    @Override
    public void pause(String id, FlowModel flowModel, boolean isSuspend) throws WorkFlowException {
        List<String> idList = new ArrayList<>();
        idList.add(id);
        
        boolean pause = false;
        
        // 暂停的选项，0.全部  1：仅主流程，同时暂停同步子流程
        if (isSuspend) {
            pause = Objects.equals(FlowNature.PAUSE_MAIN, flowModel.getPause());
        } else {
            TaskEntity taskEntity = this.getInfo(id);
            if (ObjectUtil.equals(taskEntity.getIsRestore(), FlowNature.NOT_RESTORE)) {
                throw new WorkFlowException("无法恢复");
            }
            List<TaskEntity> childList = this.baseMapper.getChildList(id, TaskEntity::getId, TaskEntity::getIsRestore);
            // 存在 0（能恢复的），就只恢复 1（不能恢复的，即同步的）
            pause = childList.stream().anyMatch(e -> ObjectUtil.equals(e.getIsRestore(), FlowNature.RESTORE));
        }
        String userId = UserProvider.getLoginUserId();
        
        this.baseMapper.getChildList(id, pause, idList);
        
        List<TaskEntity> orderStaList = this.baseMapper.getOrderStaList(idList);
        
        this.pause(orderStaList, isSuspend, id);
        
        for (TaskEntity entity : orderStaList) {
            // 记录
            FlowMethod flowMethod = new FlowMethod();
            flowMethod.setFlowModel(flowModel);
            flowMethod.setType(isSuspend ? RecordEnum.PAUSE.getCode() : RecordEnum.REBOOT.getCode());
            OperatorEntity operatorEntity = new OperatorEntity();
            operatorEntity.setNodeCode(StringUtils.isNotBlank(entity.getCurrentNodeCode()) ? entity.getCurrentNodeCode()
                    : FlowNature.START_CODE);
            operatorEntity.setNodeName(StringUtils.isNotBlank(entity.getCurrentNodeName()) ? entity.getCurrentNodeName()
                    : FlowNature.START_NAME);
            operatorEntity.setTaskId(entity.getId());
            operatorEntity.setHandleId(userId);
            flowMethod.setOperatorEntity(operatorEntity);
            recordMapper.createRecord(flowMethod);
            operatorUtil.addTask(ImmutableList.of(entity.getId()));
        }
        
    }
    
    public List<OperatorEntity> pause(List<TaskEntity> orderStaList, boolean isSuspend, String id) {
        List<OperatorEntity> operatorList = new ArrayList<>();
        for (TaskEntity taskEntity : orderStaList) {
            if (isSuspend) {
                // 暂停
                if (!ObjectUtil.equals(taskEntity.getStatus(), TaskStatusEnum.PAUSED.getCode())) {
                    taskEntity.setHisStatus(taskEntity.getStatus());
                    taskEntity.setStatus(TaskStatusEnum.PAUSED.getCode());
                }
                taskEntity.setIsRestore(
                        ObjectUtil.equals(taskEntity.getId(), id) ? FlowNature.RESTORE : FlowNature.NOT_RESTORE);
                this.updateById(taskEntity);
            } else {
                // 恢复
                taskEntity.setStatus(taskEntity.getHisStatus());
                taskEntity.setHisStatus(TaskStatusEnum.PAUSED.getCode());
                taskEntity.setIsRestore(FlowNature.RESTORE);
                this.updateById(taskEntity);
            }
            // 过滤作废的经办
            List<OperatorEntity> list = operatorMapper.getList(taskEntity.getId())
                    .stream()
                    .filter(e -> !e.getStatus().equals(OperatorStateEnum.FUTILITY.getCode()))
                    .collect(Collectors.toList());
            operatorList.addAll(list);
        }
        return operatorList;
    }
    
    @DSTransactional
    @Override
    public void assign(String id, FlowModel flowModel) throws WorkFlowException {
        flowUtil.setFlowModel(id, flowModel);
        TaskEntity entity = flowModel.getTaskEntity();
        flowUtil.isSuspend(entity);
        flowUtil.isCancel(entity);
        
        String handleId =
                flowModel.getUserInfo() == null ? UserProvider.getLoginUserId() : flowModel.getUserInfo().getUserId();
        
        List<TemplateNodeEntity> nodeEntityList = flowModel.getNodeEntityList();
        
        // 作废原先的经办、生成指派的经办
        OperatorEntity operator = operatorUtil.handleAssign(flowModel);
        List<OperatorEntity> list = new ArrayList<>();
        list.add(operator);
        
        String nodeCode = flowModel.getNodeCode();
        NodeModel nodeModel = flowModel.getNodes().get(nodeCode);
        Boolean autoTransfer = flowModel.getAutoTransferFlag();
        boolean isProcessing = ObjectUtil.equals(nodeModel.getType(), NodeEnum.PROCESSING.getType());
        if (Boolean.TRUE.equals(autoTransfer)) {
            flowModel.setHandleOpinion(isProcessing ? "系统转办" : "系统转审");
        }
        
        //指派逐级审批失效
        if (StringUtil.isNotEmpty(nodeCode)) {
            launchUserMapper.delete(operator.getTaskId(), ImmutableList.of(nodeCode));
        }
        
        // 记录
        FlowMethod flowMethod = new FlowMethod();
        flowMethod.setFlowModel(flowModel);
        Integer transferType = isProcessing ? RecordEnum.TRANSFER_PROCESSING.getCode() : RecordEnum.TRANSFER.getCode();
        flowMethod.setType(Boolean.TRUE.equals(autoTransfer) ? transferType : RecordEnum.ASSIGN.getCode());
        OperatorEntity operatorEntity = new OperatorEntity();
        operatorEntity.setId(operator.getId());
        operatorEntity.setNodeCode(nodeCode);
        operatorEntity.setNodeId(operator.getNodeId());
        operatorEntity.setNodeName(nodeModel.getNodeName());
        operatorEntity.setTaskId(entity.getId());
        operatorEntity.setHandleId(Boolean.TRUE.equals(autoTransfer) ? FlowNature.SYSTEM_CODE : handleId);
        flowMethod.setOperatorEntity(operatorEntity);
        List<String> userIds = ImmutableList.of(flowModel.getHandleIds());
        flowMethod.setUserId(String.join(",", userIds));
        recordMapper.createRecord(flowMethod);
        
        // 消息
        FlowMsgModel flowMsgModel = new FlowMsgModel();
        flowMsgModel.setNodeList(nodeEntityList);
        flowMsgModel.setUserInfo(flowModel.getUserInfo());
        flowMsgModel.setTaskEntity(entity);
        flowMsgModel.setOperatorList(list);
        flowMsgModel.setWait(false);
        if (Boolean.TRUE.equals(flowModel.getAutoTransferFlag())) {
            flowMsgModel.setTransfer(true);
        } else {
            flowMsgModel.setAssign(true);
        }
        msgUtil.message(flowMsgModel);
        
        operatorUtil.addOperatorList(list, flowModel);
    }
    
    @Override
    public TaskUserListModel getTaskUserList(String taskId) {
        return flowUtil.getTaskUserList(taskId);
    }
    
    @Override
    public List<BeforeInfoVo> subFlowInfo(FlowModel flowModel) throws WorkFlowException {
        List<BeforeInfoVo> list = new ArrayList<>();
        List<TaskEntity> entityList = this.baseMapper.subFlowInfo(flowModel);
        if (CollUtil.isNotEmpty(entityList)) {
            for (TaskEntity entity : entityList) {
                FlowModel model = new FlowModel();
                model.setFlowId(entity.getFlowId());
                BeforeInfoVo info = this.getInfo(entity.getId(), model);
                list.add(info);
            }
        }
        return list;
    }
    
    // 消息跳转流程时，校验以及返回opType
    @Override
    public String checkInfo(String id) throws WorkFlowException {
        CirculateEntity circulate = circulateMapper.selectById(id);
        if (null != circulate) {
            return OpTypeEnum.CIRCULATE.getType();
        }
        TaskEntity task = this.getById(id);
        if (null != task) {
            return OpTypeEnum.CIRCULATE.getType();
        }
        OperatorEntity operator = operatorMapper.getInfo(id);
        if (null == operator) {
            throw new WorkFlowException(MsgCode.FA001.get());
        }
        if (operator.getStatus().equals(OperatorStateEnum.FUTILITY.getCode())) {
            throw new WorkFlowException("该流程无权限查看");
        }
        
        TaskEntity taskEntity = this.getById(operator.getTaskId());
        if (null == taskEntity) {
            throw new WorkFlowException(MsgCode.FA001.get());
        }
        if (TaskStatusEnum.CANCEL.getCode().equals(taskEntity.getStatus())) {
            throw new WorkFlowException(MsgCode.WF041.get());
        }
        if (TaskStatusEnum.RECALL.getCode().equals(taskEntity.getStatus())) {
            throw new WorkFlowException(MsgCode.WF042.get());
        }
        operatorUtil.checkTemplateHide(taskEntity.getTemplateId());
        
        String handleId = operator.getHandleId();
        String userId = UserProvider.getLoginUserId();
        List<String> delegateList = flowUtil.getToUser(handleId, taskEntity.getFlowId());
        delegateList.add(handleId);
        if (!delegateList.contains(userId)) {
            throw new WorkFlowException(MsgCode.FA021.get());
        }
        
        String opType = OpTypeEnum.LAUNCH_DETAIL.getType();
        if (null == operator.getSignTime() && null == operator.getStartHandleTime()
                && null == operator.getHandleStatus()) {
            opType = OpTypeEnum.SIGN.getType();
        }
        if (null != operator.getSignTime() && null == operator.getStartHandleTime()
                && null == operator.getHandleStatus()) {
            opType = OpTypeEnum.TODO.getType();
        }
        if (null != operator.getSignTime() && null != operator.getStartHandleTime()
                && null == operator.getHandleStatus()) {
            opType = OpTypeEnum.DOING.getType();
        }
        if (null != operator.getHandleStatus() || operator.getCompletion().equals(FlowNature.ACTION)) {
            opType = OpTypeEnum.CIRCULATE.getType();
        }
        return opType;
    }
    
    @Override
    public void updateIsFile(String taskId) throws WorkFlowException {
        TaskEntity taskEntity = this.getInfo(taskId);
        if (null != taskEntity) {
            taskEntity.setIsFile(1);
            this.updateById(taskEntity);
        }
    }
    
    // 获取发起表单
    @Override
    public ViewFormModel getStartForm(String taskId) throws WorkFlowException {
        ViewFormModel model = new ViewFormModel();
        TaskEntity taskEntity = this.getInfo(taskId);
        List<TemplateNodeEntity> nodeEntityList = templateNodeMapper.getList(taskEntity.getFlowId());
        TemplateNodeEntity nodeEntity = nodeEntityList.stream()
                .filter(e -> ObjectUtil.equals(e.getNodeType(), NodeEnum.START.getType()))
                .findFirst()
                .orElse(null);
        if (null != nodeEntity) {
            String formId = nodeEntity.getFormId();
            VisualdevEntity formInfo = serviceUtil.getFormInfo(formId);
            model.setFormInfo(formInfo);
            Map<String, Object> map = serviceUtil.infoData(formId, taskId);
            model.setFormData(map);
        }
        return model;
    }
    
    @Override
    public TaskTo getFlowTodoCount(TaskTo taskTo) {
        TaskPagination pagination = new TaskPagination();
        pagination.setDelegateType(true);
        pagination.setPageSize(1L);
        pagination.setCurrentPage(1L);
        String appCode = RequestContext.getAppCode();
        boolean isMainSystem = Objects.equals(KingcmaioaConst.MAIN_SYSTEM_CODE, appCode);
        SystemEntity systemEntity = serviceUtil.getInfoByEnCode(!isMainSystem ? appCode : KingcmaioaConst.WORK_FLOW_CODE);
        if (!isMainSystem) {
            pagination.setSystemId(systemEntity.getId());
        }
        TaskTo vo = new TaskTo();
        boolean isPc = RequestContext.isOrignPc();
        String webType = isPc ? KingcmaioaConst.WEB : KingcmaioaConst.APP;
        List<ModuleModel> moduleListAll = taskTo.getModuleList() != null ? taskTo.getModuleList() : new ArrayList<>();
        List<ModuleModel> moduleList = moduleListAll.stream()
                .filter(e -> Objects.equals(e.getSystemId(), systemEntity.getId()) && Objects.equals(webType,
                        e.getCategory()))
                .collect(Collectors.toList());
        Map<String, List<ModuleModel>> encodeMap = moduleList.stream()
                .collect(Collectors.groupingBy(ModuleModel::getEnCode));
        
        vo.setIsLaunch(ObjectUtil.isNotEmpty(encodeMap.get(KingcmaioaConst.WORK_FLOWLAUNCH)));
        if (Boolean.TRUE.equals(vo.getIsLaunch())) {
            getList(pagination);
            vo.setFlowLaunch(pagination.getTotal());
        }
        
        vo.setIsToSign(ObjectUtil.isNotEmpty(encodeMap.get(KingcmaioaConst.WORK_FLOWSIGN)));
        if (Boolean.TRUE.equals(vo.getIsToSign())) {
            if (ObjectUtil.isNotEmpty(taskTo.getFlowToSignType())) {
                pagination.setFlowCategory(String.join(",", taskTo.getFlowToSignType()));
            }
            pagination.setCategory(CategoryEnum.SIGN.getType());
            flowUtil.getOperatorList(pagination);
            vo.setFlowToSign(pagination.getTotal());
        }
        
        vo.setIsTodo(ObjectUtil.isNotEmpty(encodeMap.get(KingcmaioaConst.WORK_FLOWTODO)));
        if (Boolean.TRUE.equals(vo.getIsTodo())) {
            if (ObjectUtil.isNotEmpty(taskTo.getFlowTodoType())) {
                pagination.setFlowCategory(String.join(",", taskTo.getFlowTodoType()));
            }
            pagination.setCategory(CategoryEnum.TODO.getType());
            flowUtil.getOperatorList(pagination);
            vo.setFlowTodo(pagination.getTotal());
        }
        
        vo.setIsDoing(ObjectUtil.isNotEmpty(encodeMap.get(KingcmaioaConst.WORK_FLOWDOING)));
        if (Boolean.TRUE.equals(vo.getIsDoing())) {
            if (ObjectUtil.isNotEmpty(taskTo.getFlowDoingType())) {
                pagination.setFlowCategory(String.join(",", taskTo.getFlowDoingType()));
            }
            pagination.setCategory(CategoryEnum.DOING.getType());
            flowUtil.getOperatorList(pagination);
            vo.setFlowDoing(pagination.getTotal());
        }
        
        vo.setIsDone(ObjectUtil.isNotEmpty(encodeMap.get(KingcmaioaConst.WORK_FLOWDONE)));
        if (Boolean.TRUE.equals(vo.getIsDone())) {
            if (ObjectUtil.isNotEmpty(taskTo.getFlowDoneType())) {
                pagination.setFlowCategory(String.join(",", taskTo.getFlowDoneType()));
            }
            flowUtil.getRecordList(pagination);
            vo.setFlowDone(pagination.getTotal());
        }
        
        vo.setIsCirculate(ObjectUtil.isNotEmpty(encodeMap.get(KingcmaioaConst.WORK_FLOWCIRCULATE)));
        if (Boolean.TRUE.equals(vo.getIsCirculate())) {
            if (ObjectUtil.isNotEmpty(taskTo.getFlowCirculateType())) {
                pagination.setFlowCategory(String.join(",", taskTo.getFlowCirculateType()));
            }
            circulateMapper.getList(pagination);
            vo.setFlowCirculate(pagination.getTotal());
        }
        
        return vo;
    }
    
    @Override
    public FlowTodoVO getFlowTodo(TaskPagination pagination) {
        FlowTodoVO flowTodoVO = new FlowTodoVO();
        String appCode = RequestContext.getAppCode();
        String category = pagination.getCategory();
        pagination.setSystemId(serviceUtil.getSystemCodeById(appCode));
        if (Objects.equals(KingcmaioaConst.MAIN_SYSTEM_CODE, appCode)) {
            appCode = KingcmaioaConst.WORK_FLOW_CODE;
        }
        boolean isPc = RequestContext.isOrignPc();
        String webType = isPc ? KingcmaioaConst.WEB : KingcmaioaConst.APP;
        SystemEntity systemEntity = serviceUtil.getInfoByEnCode(appCode);
        AuthorizeVO authorize = serviceUtil.getAuthorizeByUser();
        List<ModuleModel> moduleList = authorize.getModuleList()
                .stream()
                .filter(e -> Objects.equals(e.getSystemId(), systemEntity.getId()) && Objects.equals(webType,
                        e.getCategory()))
                .collect(Collectors.toList());
        Map<String, List<ModuleModel>> encodeMap = moduleList.stream()
                .collect(Collectors.groupingBy(ModuleModel::getEnCode));
        Map<String, String> flowType = ImmutableMap.of(CategoryEnum.SIGN.getType(), KingcmaioaConst.WORK_FLOWSIGN,
                CategoryEnum.TODO.getType(), KingcmaioaConst.WORK_FLOWTODO, CategoryEnum.DOING.getType(),
                KingcmaioaConst.WORK_FLOWDOING);
        String module = flowType.get(category);
        flowTodoVO.setIsAuthorize(ObjectUtil.isNotEmpty(encodeMap.get(module)));
        if (Boolean.TRUE.equals(flowTodoVO.getIsAuthorize())) {
            List<OperatorVo> waitList = flowUtil.getOperatorList(pagination);
            List<TaskFlowTodoVO> list = new ArrayList<>();
            for (OperatorVo operatorVo : waitList) {
                TaskFlowTodoVO vo = JsonUtil.getJsonToBean(operatorVo, TaskFlowTodoVO.class);
                vo.setTaskNodeId(operatorVo.getNodeCode());
                vo.setTaskOperatorId(operatorVo.getId());
                vo.setType(2);
                list.add(vo);
            }
            flowTodoVO.setList(list);
        }
        return flowTodoVO;
    }
}
