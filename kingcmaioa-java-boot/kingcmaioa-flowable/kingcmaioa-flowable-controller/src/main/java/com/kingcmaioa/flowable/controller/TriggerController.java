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
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.TemplateJsonEntity;
import com.kingcmaioa.flowable.entity.TemplateNodeEntity;
import com.kingcmaioa.flowable.enums.NodeEnum;
import com.kingcmaioa.flowable.enums.TemplateJsonStatueEnum;
import com.kingcmaioa.flowable.model.trigger.TriggerDataFo;
import com.kingcmaioa.flowable.model.trigger.TriggerDataModel;
import com.kingcmaioa.flowable.model.trigger.TriggerModel;
import com.kingcmaioa.flowable.service.TemplateJsonService;
import com.kingcmaioa.flowable.service.TemplateNodeService;
import com.kingcmaioa.flowable.util.OperatorUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.workflow.service.TriggerApi;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/9/11 10:39
 */
@Slf4j
@Tag(name = "流程触发", description = "trigger")
@RestController
@RequestMapping("/api/workflow/trigger")
@RequiredArgsConstructor
public class TriggerController implements TriggerApi {
    
    private final OperatorUtil operatorUtil;
    
    private final TemplateNodeService templateNodeService;
    
    private final TemplateJsonService templateJsonService;
    
    /**
     * 任务流程触发
     *
     * @param model 参数
     */
    @PostMapping("/Execute")
    public ActionResult<String> execute(@RequestBody TriggerModel model) {
        for (TriggerDataModel dataModel : model.getDataList()) {
            try {
                operatorUtil.handleTrigger(dataModel, model.getUserInfo());
                log.debug("任务流程触发成功");
            } catch (WorkFlowException e) {
                log.debug("任务流程触发失败: {}", e.getMessage());
                e.getStackTrace();
            }
        }
        return ActionResult.success();
    }
    
    /**
     * 定时触发
     *
     * @param triggerModel 参数
     */
    @PostMapping("/TimeExecute")
    public ActionResult<String> timeExecute(@RequestBody TriggerModel triggerModel) {
        try {
            TemplateJsonEntity jsonEntity = templateJsonService.getById(triggerModel.getId());
            if (null != jsonEntity && ObjectUtil.equals(jsonEntity.getState(),
                    TemplateJsonStatueEnum.START.getCode())) {
                operatorUtil.handleTimeTrigger(triggerModel);
                log.debug("定时任务流程触发成功");
            }
        } catch (WorkFlowException e) {
            log.debug("定时任务流程触发失败: {}", e.getMessage());
            e.getStackTrace();
        }
        return ActionResult.success();
    }
    
    /**
     * 通知触发
     *
     * @param triggerModel 参数
     */
    @PostMapping("/MsgExecute")
    public ActionResult<String> msgExecute(@RequestBody TriggerModel triggerModel) {
        log.debug("MsgExecute: {}", JsonUtil.getObjectToString(triggerModel));
        String msgId = triggerModel.getId();
        UserInfo userInfo = triggerModel.getUserInfo();
        
        QueryWrapper<TemplateNodeEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(TemplateNodeEntity::getNodeType, NodeEnum.NOTICE_TRIGGER.getType())
                .eq(TemplateNodeEntity::getFormId, msgId);
        List<TemplateNodeEntity> triggerNodeList = templateNodeService.list(queryWrapper);
        log.debug("triggerNodeList: {}", JsonUtil.getObjectToString(triggerNodeList));
        if (CollUtil.isNotEmpty(triggerNodeList)) {
            List<String> flowIds = triggerNodeList.stream()
                    .map(TemplateNodeEntity::getFlowId)
                    .distinct()
                    .collect(Collectors.toList());
            
            QueryWrapper<TemplateJsonEntity> wrapper = new QueryWrapper<>();
            wrapper.lambda()
                    .eq(TemplateJsonEntity::getState, TemplateJsonStatueEnum.START.getCode())
                    .in(TemplateJsonEntity::getId, flowIds);
            List<TemplateJsonEntity> jsonEntityList = templateJsonService.list(wrapper);
            
            for (TemplateNodeEntity triggerNode : triggerNodeList) {
                String flowId = triggerNode.getFlowId();
                TemplateJsonEntity jsonEntity = jsonEntityList.stream()
                        .filter(e -> ObjectUtil.equals(e.getId(), flowId))
                        .findFirst()
                        .orElse(null);
                log.debug("jsonEntity: {}", jsonEntity);
                if (null == jsonEntity) {
                    continue;
                }
                try {
                    operatorUtil.msgTrigger(triggerNode, userInfo);
                    log.debug("消息任务流程触发成功");
                } catch (WorkFlowException e) {
                    log.debug("消息任务流程触发失败: {}", e.getMessage());
                    e.getStackTrace();
                }
            }
        }
        return ActionResult.success();
    }
    
    /**
     * 验证触发
     *
     * @param fo 参数
     */
    @PostMapping("/AsyncExecute")
    public void asyncExecute(@RequestBody TriggerDataFo fo) {
        UserInfo userInfo = UserProvider.getUser();
        List<TriggerDataModel> resultData = getTriggerDataModel(fo);
        TriggerModel model = new TriggerModel();
        model.setUserInfo(userInfo);
        model.setDataList(resultData);
        execute(model);
    }
    
    @Override
    public List<TriggerDataModel> getTriggerDataModel(TriggerDataFo fo) {
        return operatorUtil.getTriggerDataModel(fo);
    }
}
