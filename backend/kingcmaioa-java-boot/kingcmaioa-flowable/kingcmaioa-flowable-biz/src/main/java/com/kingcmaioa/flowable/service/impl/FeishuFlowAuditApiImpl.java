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
 * Author: 高玥贸易有限公司
 */
package com.kingcmaioa.flowable.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.OperatorEntity;
import com.kingcmaioa.flowable.entity.TaskEntity;
import com.kingcmaioa.flowable.enums.CandidateEnum;
import com.kingcmaioa.flowable.model.candidates.CandidateCheckFo;
import com.kingcmaioa.flowable.model.candidates.CandidateCheckVo;
import com.kingcmaioa.flowable.model.task.FlowModel;
import com.kingcmaioa.flowable.model.util.FlowNature;
import com.kingcmaioa.flowable.service.OperatorService;
import com.kingcmaioa.flowable.service.TaskService;
import com.kingcmaioa.flowable.util.FlowUtil;
import com.kingcmaioa.flowable.util.OperatorUtil;
import com.kingcmaioa.flowable.util.RedisLock;
import com.kingcmaioa.flowable.util.ServiceUtil;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.workflow.service.FeishuCardSettleApi;
import com.kingcmaioa.workflow.service.FeishuFlowAuditApi;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

/**
 * 飞书卡片快捷审批实现。
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class FeishuFlowAuditApiImpl implements FeishuFlowAuditApi {

    private final OperatorService operatorService;

    private final TaskService taskService;

    private final FlowUtil flowUtil;

    private final OperatorUtil operatorUtil;

    private final RedisLock redisLock;

    private final ServiceUtil serviceUtil;

    private final ObjectProvider<FeishuCardSettleApi> feishuCardSettleApiProvider;

    @Override
    public boolean canQuickAudit(String operatorId) {
        if (StringUtil.isEmpty(operatorId)) {
            return false;
        }
        try {
            OperatorEntity operator = operatorService.getInfo(operatorId);
            if (operator == null || operator.getHandleStatus() != null) {
                return false;
            }
            CandidateCheckFo fo = new CandidateCheckFo();
            fo.setHandleStatus(FlowNature.AUDIT_COMPLETION);
            CandidateCheckVo vo = taskService.checkCandidates(operatorId, fo);
            if (vo == null) {
                return true;
            }
            Integer type = vo.getType();
            // 有分支或需选候选人时，引导去办理
            return !ObjectUtil.equals(type, CandidateEnum.BRANCH.getType())
                    && !ObjectUtil.equals(type, CandidateEnum.CANDIDATE.getType())
                    && CollUtil.isEmpty(vo.getList());
        } catch (Exception e) {
            log.debug("飞书快捷审批预检失败 operatorId={}: {}", operatorId, e.getMessage());
            return false;
        }
    }

    @Override
    public String auditFromCard(String operatorId, Integer handleStatus, String sysUserId) throws Exception {
        if (StringUtil.isEmpty(operatorId)) {
            throw new WorkFlowException("经办ID为空");
        }
        if (StringUtil.isEmpty(sysUserId)) {
            throw new WorkFlowException("用户未绑定");
        }
        OperatorEntity operator = flowUtil.checkOperator(operatorId);
        if (operator.getHandleStatus() != null) {
            settleQuietly(operatorId, "已在系统办理");
            return "该待办已处理";
        }
        String handleId = operator.getHandleId();
        if (handleId != null && handleId.contains("-weituo-")) {
            handleId = handleId.split("-weituo-")[0];
        }
        if (!ObjectUtil.equals(sysUserId, operator.getHandleId()) && !ObjectUtil.equals(sysUserId, handleId)) {
            // 委托场景：handleId 可能是 委托人-weituo-被委托人
            String raw = operator.getHandleId();
            boolean allowed = false;
            if (raw != null && raw.contains("-weituo-")) {
                String[] parts = raw.split("-weituo-");
                allowed = ObjectUtil.equals(sysUserId, parts[0])
                        || (parts.length > 1 && ObjectUtil.equals(sysUserId, parts[1]));
            }
            if (!allowed) {
                throw new WorkFlowException("无权办理该待办");
            }
        }
        if (!canQuickAudit(operatorId) && ObjectUtil.equals(handleStatus, FlowNature.AUDIT_COMPLETION)) {
            throw new WorkFlowException("当前节点需填写表单或选择审批人，请点击「去办理」");
        }

        TaskEntity taskEntity = taskService.getInfo(operator.getTaskId());
        if (taskEntity == null) {
            throw new WorkFlowException("流程任务不存在");
        }

        UserEntity userEntity = serviceUtil.getUserInfo(sysUserId);
        UserInfo userInfo = new UserInfo();
        userInfo.setUserId(sysUserId);
        userInfo.setId(sysUserId);
        if (userEntity != null) {
            userInfo.setUserName(userEntity.getRealName());
            userInfo.setUserAccount(userEntity.getAccount());
        }
        UserProvider.setLocalLoginUser(userInfo);

        FlowModel flowModel = new FlowModel();
        flowModel.setHandleStatus(
                handleStatus == null ? FlowNature.AUDIT_COMPLETION : handleStatus);
        flowModel.setHandleOpinion("飞书卡片审批");
        flowModel.setUserInfo(userInfo);

        boolean lock = redisLock.lock(taskEntity.getId() + operator.getNodeId(), operator.getId(), 5, TimeUnit.SECONDS);
        if (!lock) {
            throw new WorkFlowException("当前节点正在审批中，请稍后再试");
        }
        try {
            operatorService.auditWithCheck(operatorId, flowModel);
        } catch (WorkFlowException e) {
            operatorUtil.compensate(taskEntity);
            throw e;
        } finally {
            redisLock.unlock(taskEntity.getId() + operator.getNodeId(), operator.getId());
        }
        operatorUtil.handleOperator();
        operatorUtil.handleEvent();
        taskEntity = flowModel.getTaskEntity();
        if (taskEntity != null && taskEntity.getRejectDataId() == null) {
            operatorUtil.autoAudit(flowModel);
            operatorUtil.handleOperator();
            operatorUtil.handleEvent();
        }
        operatorUtil.launchTrigger(flowModel);
        operatorUtil.handleTaskStatus();

        String tip = ObjectUtil.equals(flowModel.getHandleStatus(), FlowNature.REJECT_COMPLETION) ? "已驳回" : "已同意";
        settleQuietly(operatorId, tip);
        return tip;
    }

    private void settleQuietly(String operatorId, String statusText) {
        FeishuCardSettleApi settleApi = feishuCardSettleApiProvider.getIfAvailable();
        if (settleApi != null) {
            try {
                settleApi.settle(operatorId, statusText);
            } catch (Exception e) {
                log.debug("飞书卡片办结回写失败: {}", e.getMessage());
            }
        }
    }
}
