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
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.google.common.collect.ImmutableList;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.constant.PermissionConst;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.LaunchUserEntity;
import com.kingcmaioa.flowable.entity.OperatorEntity;
import com.kingcmaioa.flowable.entity.RecordEntity;
import com.kingcmaioa.flowable.entity.TaskEntity;
import com.kingcmaioa.flowable.entity.TemplateEntity;
import com.kingcmaioa.flowable.entity.TemplateJsonEntity;
import com.kingcmaioa.flowable.entity.TemplateNodeEntity;
import com.kingcmaioa.flowable.enums.NodeEnum;
import com.kingcmaioa.flowable.enums.OperatorStateEnum;
import com.kingcmaioa.flowable.mapper.LaunchUserMapper;
import com.kingcmaioa.flowable.mapper.OperatorMapper;
import com.kingcmaioa.flowable.mapper.RecordMapper;
import com.kingcmaioa.flowable.mapper.TaskMapper;
import com.kingcmaioa.flowable.mapper.TemplateJsonMapper;
import com.kingcmaioa.flowable.mapper.TemplateMapper;
import com.kingcmaioa.flowable.mapper.TemplateNodeMapper;
import com.kingcmaioa.flowable.model.task.FileModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.FileConfig;
import com.kingcmaioa.flowable.model.templatenode.nodejson.NodeModel;
import com.kingcmaioa.flowable.model.util.FlowNature;
import com.kingcmaioa.flowable.util.TaskUtil;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.workflow.service.WorkFlowApi;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class WorkFlowApiController implements WorkFlowApi {
    
    private final TaskUtil taskUtil;
    
    private final TaskMapper taskMapper;
    
    private final TemplateNodeMapper templateNodeMapper;
    
    private final TemplateJsonMapper templateJsonMapper;
    
    private final TemplateMapper templateMapper;
    
    private final RecordMapper recordMapper;
    
    private final LaunchUserMapper launchUserMapper;
    
    private final OperatorMapper operatorMapper;
    
    // 获取归档信息
    @Override
    public FileModel getFileModel(String taskId) throws WorkFlowException {
        TaskEntity taskEntity = taskMapper.getInfo(taskId);
        if (null == taskEntity) {
            throw new WorkFlowException(MsgCode.FA001.get());
        }
        FileModel model = new FileModel();
        
        List<TemplateNodeEntity> nodeEntityList = templateNodeMapper.getList(taskEntity.getFlowId());
        TemplateNodeEntity globalEntity = nodeEntityList.stream()
                .filter(e -> Objects.equals(NodeEnum.GLOBAL.getType(), e.getNodeType()))
                .findFirst()
                .orElse(new TemplateNodeEntity());
        NodeModel global = JsonUtil.getJsonToBean(globalEntity.getNodeJson(), NodeModel.class);
        if (null != global) {
            FileConfig fileConfig = global.getFileConfig();
            // 归档路径
            model.setParentId(fileConfig.getParentId());
            
            String userId = taskEntity.getCreatorUserId();
            if (fileConfig.getPermissionType().equals(FlowNature.FLOW_ALL)) {
                // 创建人
                model.setUserId(userId);
                // 分享人
                List<String> list = taskUtil.getListOfFile(taskId);
                List<String> userList = new ArrayList<>();
                for (String id : list) {
                    if (!id.equals(userId)) {
                        userList.add(id + "--" + PermissionConst.USER);
                    }
                }
                model.setUserList(userList);
            } else if (fileConfig.getPermissionType().equals(FlowNature.FLOW_LAST)) {
                // 最后节点审批人
                List<String> list = taskUtil.getListOfLast(taskId);
                if (CollUtil.isNotEmpty(list)) {
                    model.setUserId(list.get(0));
                    list.remove(0);
                    if (CollUtil.isNotEmpty(list)) {
                        List<String> userList = new ArrayList<>();
                        for (String id : list) {
                            userList.add(id + "--" + PermissionConst.USER);
                        }
                        model.setUserList(userList);
                    }
                } else {
                    model.setUserId(userId);
                }
            } else {
                // 创建人
                model.setUserId(userId);
            }
        }
        
        // 文件名称
        String filename = taskEntity.getFullName();
        String datetime;
        if (null != taskEntity.getEndTime()) {
            datetime = DateUtil.dateToString(taskEntity.getEndTime(), "yyyyMMddHHmmss");
        } else {
            datetime = DateUtil.dateToString(new Date(), "yyyyMMddHHmmss");
        }
        filename += "-" + datetime;
        model.setFilename(filename + ".pdf");
        
        return model;
    }
    
    @Override
    public TaskEntity getInfoSubmit(String id, SFunction<TaskEntity, ?>... columns) {
        return taskMapper.getInfoSubmit(id, columns);
    }
    
    @Override
    public List<TaskEntity> getInfosSubmit(String[] ids, SFunction<TaskEntity, ?>... columns) {
        return taskMapper.getInfosSubmit(ids, columns);
    }
    
    @Override
    public void delete(TaskEntity taskEntity) throws WorkFlowException {
        taskUtil.delete(ImmutableList.of(taskEntity.getId()), false);
    }
    
    @Override
    public void updateIsFile(String taskId) {
        TaskEntity taskEntity = taskMapper.selectById(taskId);
        if (null != taskEntity) {
            taskEntity.setIsFile(1);
            taskMapper.updateById(taskEntity);
        }
    }
    
    @Override
    public List<RecordEntity> getRecordList(String taskId) {
        return recordMapper.getList(taskId);
    }
    
    @Override
    public List<String> getFlowIdsByTemplateId(String templateId) {
        List<TemplateJsonEntity> list = templateJsonMapper.getList(templateId);
        return list.stream().map(TemplateJsonEntity::getId).distinct().collect(Collectors.toList());
    }
    
    @Override
    public String getTemplateByVersionId(String flowId) {
        String templateId = "";
        TemplateJsonEntity byId = templateJsonMapper.selectById(flowId);
        if (byId != null) {
            templateId = byId.getTemplateId();
        }
        return templateId;
    }
    
    @Override
    public List<TemplateJsonEntity> getFlowIdsByTemplate(String templateId) {
        return templateJsonMapper.getList(templateId);
    }
    
    @Override
    public List<String> getFormList() {
        List<String> resList = new ArrayList<>();
        List<TemplateJsonEntity> list = templateJsonMapper.getListOfEnable();
        if (CollUtil.isNotEmpty(list)) {
            List<String> flowIds = list.stream().map(TemplateJsonEntity::getId).distinct().collect(Collectors.toList());
            List<TemplateNodeEntity> startNodeList = templateNodeMapper.getList(flowIds, NodeEnum.START.getType());
            resList = startNodeList.stream().map(TemplateNodeEntity::getFormId).distinct().collect(Collectors.toList());
        }
        return resList;
    }
    
    @Override
    public List<String> getStepList() {
        QueryWrapper<LaunchUserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(LaunchUserEntity::getType, FlowNature.STEP_INITIATION);
        List<LaunchUserEntity> list = launchUserMapper.selectList(queryWrapper);
        List<String> stepList = new ArrayList<>();
        for (LaunchUserEntity entity : list) {
            String organizeId = entity.getOrganizeId();
            if (StringUtil.isNotEmpty(organizeId)) {
                stepList.addAll(Arrays.asList(organizeId.split(",")));
            }
            String positionId = entity.getPositionId();
            if (StringUtil.isNotEmpty(positionId)) {
                stepList.addAll(Arrays.asList(positionId.split(",")));
            }
        }
        return stepList;
    }
    
    @Override
    public List<String> getSendList(String sendId) {
        QueryWrapper<TemplateNodeEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().select(TemplateNodeEntity::getId);
        queryWrapper.lambda().like(TemplateNodeEntity::getNodeJson, sendId);
        List<TemplateNodeEntity> list = templateNodeMapper.selectList(queryWrapper);
        return list.stream().map(TemplateNodeEntity::getId).collect(Collectors.toList());
    }
    
    @Override
    public Map<String, String> getFlowFormMap() {
        Map<String, String> map = new HashMap<>();
        List<TemplateJsonEntity> listOfEnable = templateJsonMapper.getListOfEnable();
        List<TemplateNodeEntity> listStart = templateNodeMapper.getListStart(listOfEnable);
        List<String> collect = listStart.stream().map(TemplateNodeEntity::getFlowId).collect(Collectors.toList());
        if (ObjectUtil.isNotEmpty(collect)) {
            QueryWrapper<TemplateEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().select(TemplateEntity::getId, TemplateEntity::getFlowId);
            queryWrapper.lambda().in(TemplateEntity::getFlowId, collect);
            Map<String, String> flowTempMap = templateMapper.selectList(queryWrapper)
                    .stream()
                    .collect(Collectors.toMap(TemplateEntity::getFlowId, TemplateEntity::getId));
            for (TemplateNodeEntity templateNodeEntity : listStart) {
                if (ObjectUtil.isNotEmpty(flowTempMap.get(templateNodeEntity.getFlowId()))) {
                    map.put(flowTempMap.get(templateNodeEntity.getFlowId()), templateNodeEntity.getFormId());
                }
            }
        }
        return map;
    }
    
    @Override
    public boolean checkSign() {
        QueryWrapper<OperatorEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(OperatorEntity::getCompletion, FlowNature.NORMAL)
                .ne(OperatorEntity::getStatus, OperatorStateEnum.FUTILITY.getCode())
                .isNull(OperatorEntity::getSignTime);
        long count = operatorMapper.selectCount(queryWrapper);
        return count > 0;
    }
    
    @Override
    public boolean checkTodo() {
        QueryWrapper<OperatorEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(OperatorEntity::getCompletion, FlowNature.NORMAL)
                .ne(OperatorEntity::getStatus, OperatorStateEnum.FUTILITY.getCode())
                .isNotNull(OperatorEntity::getSignTime)
                .isNull(OperatorEntity::getStartHandleTime);
        long count = operatorMapper.selectCount(queryWrapper);
        return count > 0;
    }
}
