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

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.controller.SuperController;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.database.util.TenantDataSourceUtil;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.EventLogEntity;
import com.kingcmaioa.flowable.entity.TaskEntity;
import com.kingcmaioa.flowable.enums.EventEnum;
import com.kingcmaioa.flowable.enums.TaskStatusEnum;
import com.kingcmaioa.flowable.model.candidates.CandidateUserVo;
import com.kingcmaioa.flowable.model.outside.OutsideModel;
import com.kingcmaioa.flowable.model.task.AuditModel;
import com.kingcmaioa.flowable.model.task.FlowModel;
import com.kingcmaioa.flowable.model.task.TaskPagination;
import com.kingcmaioa.flowable.model.task.TaskUserListModel;
import com.kingcmaioa.flowable.model.task.TaskVo;
import com.kingcmaioa.flowable.model.task.ViewFormModel;
import com.kingcmaioa.flowable.model.template.BeforeInfoVo;
import com.kingcmaioa.flowable.model.trigger.TriggerInfoModel;
import com.kingcmaioa.flowable.model.util.FlowNature;
import com.kingcmaioa.flowable.service.EventLogService;
import com.kingcmaioa.flowable.service.TaskService;
import com.kingcmaioa.flowable.service.TriggerTaskService;
import com.kingcmaioa.flowable.util.FlowUtil;
import com.kingcmaioa.flowable.util.OperatorUtil;
import com.kingcmaioa.flowable.util.OutsideUtil;
import com.kingcmaioa.flowable.util.ServiceUtil;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.util.AuthUtil;
import com.kingcmaioa.util.DesUtil;
import com.kingcmaioa.util.FlowFormConstant;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.NoDataSourceBind;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.context.RequestContext;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 流程任务
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/17 15:13
 */
@Tag(name = "流程任务", description = "TaskController")
@RestController
@RequestMapping("/api/workflow/task")
@RequiredArgsConstructor
public class TaskController extends SuperController<TaskService, TaskEntity> {
    
    private final FlowUtil flowUtil;
    
    private final ServiceUtil serviceUtil;
    
    private final OutsideUtil outsideUtil;
    
    private final OperatorUtil operatorUtil;
    
    private final ConfigValueUtil configValueUtil;
    
    private final TaskService taskService;
    
    private final EventLogService eventLogService;
    
    private final TriggerTaskService triggerTaskService;
    
    /**
     * 详情
     *
     * @param id 任务id
     * @param fo 参数类
     */
    @Operation(summary = "详情")
    @GetMapping("/{id}")
    public ActionResult<Object> getInfo(@PathVariable("id") String id, FlowModel fo) throws WorkFlowException {
        String fileNameAll = DesUtil.aesOrDecode(id, false, true);
        int i1 = fileNameAll.indexOf(",");
        int i2 = fileNameAll.lastIndexOf(",");
        id = fileNameAll.substring(i1 + 1, i2);
        if (!Objects.equals(id, UserProvider.getLoginUserId())) {
            throw new WorkFlowException(MsgCode.FA021.getMsg());
        }
        String taskId = fileNameAll.substring(0, i1);
        List<Integer> typeList = ImmutableList.of(FlowNature.DECISION, FlowNature.QUEST);
        if (typeList.contains(fo.getType())) {
            TriggerInfoModel triggerInfo = triggerTaskService.getInfo(taskId);
            return ActionResult.success(triggerInfo);
        }
        return ActionResult.success(taskService.getInfo(taskId, fo));
    }
    
    /**
     * 暂存或提交
     *
     * @param fo 参数类
     */
    @Operation(summary = "暂存或提交")
    @PostMapping
    public ActionResult<AuditModel> saveOrSubmit(@RequestBody FlowModel fo) throws WorkFlowException {
        taskService.batchSaveOrSubmit(fo);
        operatorUtil.handleOperator();
        operatorUtil.handleEvent();
        operatorUtil.handleTaskStatus();
        TaskEntity task = fo.getTaskEntity();
        String msg = TaskStatusEnum.TO_BE_SUBMIT.getCode().equals(fo.getStatus()) ? MsgCode.SU002.get()
                : MsgCode.SU006.get();
        AuditModel model = operatorUtil.getAuditModel(task.getId(), fo, null);
        return ActionResult.success(msg, model);
    }
    
    /**
     * 暂存或提交，已暂存的任务再次暂存或提交
     *
     * @param id 任务主键
     * @param fo 参数
     */
    @Operation(summary = "暂存或提交(我发起的)")
    @PutMapping("/{id}")
    public ActionResult<AuditModel> saveOrSubmit(@PathVariable("id") String id, @RequestBody FlowModel fo)
            throws WorkFlowException {
        Map<String, Object> data = fo.getFormData();
        String flowTaskId =
                Objects.nonNull(data.get(FlowFormConstant.FLOWTASKID)) ? data.get(FlowFormConstant.FLOWTASKID)
                                                                         .toString() : id;
        fo.setId(flowTaskId);
        TaskEntity taskEntity = taskService.getById(flowTaskId);
        if (taskEntity != null) {
            flowUtil.isSuspend(taskEntity);
            flowUtil.isCancel(taskEntity);
            if (StringUtils.isNotEmpty(taskEntity.getDelegateUserId()) && !Objects.equals(taskEntity.getCreatorUserId(),
                    UserProvider.getLoginUserId())) {
                fo.setDelegateUser(taskEntity.getCreatorUserId());
            }
        }
        taskService.batchSaveOrSubmit(fo);
        operatorUtil.handleOperator();
        operatorUtil.handleEvent();
        operatorUtil.handleTaskStatus();
        TaskEntity task = fo.getTaskEntity();
        String msg = TaskStatusEnum.TO_BE_SUBMIT.getCode().equals(fo.getStatus()) ? MsgCode.SU002.get()
                : MsgCode.SU006.get();
        AuditModel model = operatorUtil.getAuditModel(task.getId(), fo, null);
        return ActionResult.success(msg, model);
    }
    
    /**
     * 删除
     *
     * @param id 主键
     */
    @Operation(summary = "删除")
    @DeleteMapping("/{id}")
    public ActionResult<String> delete(@PathVariable("id") String id) throws WorkFlowException {
        taskService.delete(id);
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    /**
     * 我发起的 列表
     *
     * @param pagination 分页参数
     */
    @Operation(summary = "我发起的")
    @GetMapping
    public ActionResult<PageListVO<TaskVo>> list(TaskPagination pagination) {
        pagination.setSystemId(serviceUtil.getSystemCodeById(RequestContext.getAppCode()));
        List<TaskVo> list = taskService.getList(pagination);
        List<TaskVo> voList = new ArrayList<>();
        List<UserEntity> userList = serviceUtil.getUserName(
                list.stream().map(TaskVo::getCreatorUser).collect(Collectors.toList()));
        for (TaskVo vo : list) {
            UserEntity userEntity = userList.stream()
                    .filter(t -> t.getId().equals(vo.getCreatorUser()))
                    .findFirst()
                    .orElse(null);
            vo.setCreatorUser(userEntity != null ? userEntity.getRealName() + "/" + userEntity.getAccount() : "");
            voList.add(vo);
        }
        PaginationVO paginationVO = JsonUtil.getJsonToBean(pagination, PaginationVO.class);
        return ActionResult.page(voList, paginationVO);
    }
    
    /**
     * 发起撤回
     *
     * @param id 任务主键
     */
    @Operation(summary = "发起撤回")
    @PutMapping("/Recall/{id}")
    public ActionResult<String> recall(@PathVariable("id") String id, @RequestBody FlowModel flowModel)
            throws WorkFlowException {
        taskService.recall(id, flowModel);
        flowUtil.event(flowModel, EventEnum.FLOW_RECALL.getStatus());
        operatorUtil.handleTaskStatus();
        return ActionResult.success(MsgCode.WF008.get());
    }
    
    /**
     * 催办
     *
     * @param id 任务主键
     */
    @Operation(summary = "催办")
    @PostMapping("/Press/{id}")
    public ActionResult<String> press(@PathVariable("id") String id) throws WorkFlowException {
        if (taskService.press(id)) {
            return ActionResult.success(MsgCode.WF022.get());
        }
        return ActionResult.fail(MsgCode.WF023.get());
    }
    
    /**
     * 撤销
     *
     * @param id 任务主键
     */
    @Operation(summary = "撤销")
    @PutMapping("/Revoke/{id}")
    public ActionResult<String> revoke(@PathVariable("id") String id, @RequestBody FlowModel flowModel)
            throws WorkFlowException {
        taskService.revoke(id, flowModel);
        return ActionResult.success(MsgCode.SU006.get());
    }
    
    /**
     * 获取流程所关联的用户信息
     *
     * @param id         任务主键
     * @param pagination 分页参数
     */
    @Operation(summary = "获取流程所关联的用户信息")
    @GetMapping("/TaskUserList/{id}")
    public ActionResult<PageListVO<CandidateUserVo>> getTaskUserList(@PathVariable("id") String id,
            Pagination pagination) {
        TaskUserListModel model = taskService.getTaskUserList(id);
        String admin = serviceUtil.getAdmin();
        List<String> allUserIdList = model.getAllUserIdList();
        allUserIdList.remove(admin);
        List<CandidateUserVo> userList = operatorUtil.getUserModel(allUserIdList, pagination);
        PaginationVO paginationVO = JsonUtil.getJsonToBean(pagination, PaginationVO.class);
        return ActionResult.page(userList, paginationVO);
    }
    
    /**
     * 子流程详情
     *
     * @param flowModel 参数
     */
    @Operation(summary = "子流程详情")
    @GetMapping("/SubFlowInfo")
    public ActionResult<List<BeforeInfoVo>> subFlowInfo(FlowModel flowModel) throws WorkFlowException {
        List<BeforeInfoVo> list = taskService.subFlowInfo(flowModel);
        return ActionResult.success(list);
    }
    
    /**
     * 查看发起表单
     *
     * @param taskId 任务主键
     */
    @Operation(summary = "查看发起表单")
    @GetMapping("/ViewStartForm/{taskId}")
    public ActionResult<ViewFormModel> getStartForm(@PathVariable("taskId") String taskId) throws WorkFlowException {
        ViewFormModel model = taskService.getStartForm(taskId);
        return ActionResult.success(model);
    }
    
    /**
     * 外部重试
     */
    @Operation(summary = "外部重试")
    @GetMapping("/Hooks/Retry/{id}")
    public ActionResult<Boolean> outsideRetry(@PathVariable("id") String id) throws WorkFlowException {
        boolean retryResult = outsideUtil.retry(id);
        return ActionResult.success(MsgCode.SU005.get(), retryResult);
    }
    
    /**
     * 外部审批
     */
    @Operation(summary = "外部审批")
    @PostMapping("/Hooks")
    @NoDataSourceBind
    public ActionResult<String> outside(@RequestParam(value = "tenantId", required = false) String tenantId,
            @RequestBody OutsideModel outsideModel) throws WorkFlowException {
        if (configValueUtil.isMultiTenancy() && StringUtil.isNotEmpty(tenantId)) {
            //切换成租户库
            try {
                TenantDataSourceUtil.switchTenant(tenantId);
            } catch (Exception e) {
                return ActionResult.fail(MsgCode.LOG105.get());
            }
        }
        String eventId = outsideModel.getEventId();
        EventLogEntity eventLog = StringUtil.isNotEmpty(eventId) ? eventLogService.getById(eventId) : null;
        if (eventLog == null) {
            throw new WorkFlowException(MsgCode.FA001.get());
        }
        TaskEntity taskEntity = taskService.getInfo(eventLog.getTaskId());
        FlowModel flowModel = new FlowModel();
        flowModel.setFormData(outsideModel.getFormData());
        flowModel.setId(eventId);
        flowModel.setTaskId(eventLog.getTaskId());
        try {
            if (FlowNature.SYSTEM_CODE.equals(eventLog.getCreatorUserId())) {
                eventLog.setCreatorUserId(serviceUtil.getAdmin());
            }
            String token = AuthUtil.loginTempUser(eventLog.getCreatorUserId(), tenantId);
            UserInfo userInfo = UserProvider.getUser(token);
            UserProvider.setLoginUser(userInfo);
            UserProvider.setLocalLoginUser(userInfo);
            flowModel.setUserInfo(userInfo);
            outsideUtil.outsideAudit(flowModel, eventLog);
        } catch (Exception e) {
            operatorUtil.compensate(taskEntity);
            throw e;
        }
        operatorUtil.handleOperator();
        operatorUtil.handleEvent();
        if (taskEntity.getRejectDataId() == null) {
            operatorUtil.autoAudit(flowModel);
            operatorUtil.launchTrigger(flowModel);
            operatorUtil.handleOperator();
            operatorUtil.handleEvent();
        }
        operatorUtil.handleTaskStatus();
        return ActionResult.success(MsgCode.WF066.get());
    }
    
    @GetMapping("/test")
    public Map<String, String> test() {
        return ImmutableMap.of("handleId", "03d159a3-0f88-424c-a24f-02f63855fe4f,9624fa22-ac3a-4184-af0b-b2c720df9d60,"
                + "3977de33-668c-4585-b09b-239aacfb4ebe");
    }
}
