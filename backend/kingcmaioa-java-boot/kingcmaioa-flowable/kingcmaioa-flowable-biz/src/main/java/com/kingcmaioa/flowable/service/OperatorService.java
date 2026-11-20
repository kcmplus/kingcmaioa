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
package com.kingcmaioa.flowable.service;

import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.OperatorEntity;
import com.kingcmaioa.flowable.model.candidates.CandidateCheckVo;
import com.kingcmaioa.flowable.model.candidates.CandidateUserVo;
import com.kingcmaioa.flowable.model.operator.FlowBatchModel;
import com.kingcmaioa.flowable.model.operator.OperatorVo;
import com.kingcmaioa.flowable.model.task.FlowModel;
import com.kingcmaioa.flowable.model.task.TaskPagination;
import com.kingcmaioa.flowable.model.templatenode.BackNodeModel;
import com.kingcmaioa.model.FlowWorkListVO;
import com.kingcmaioa.permission.model.user.WorkHandoverModel;

import java.util.List;
import java.util.Map;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/18 15:29
 */
public interface OperatorService extends SuperService<OperatorEntity> {
    
    /**
     * 经办实体
     *
     * @param id 经办主键
     */
    OperatorEntity getInfo(String id) throws WorkFlowException;
    
    /**
     * 列表
     *
     * @param taskId 任务主键
     */
    List<OperatorEntity> getList(String taskId);
    
    /**
     * 列表
     *
     * @param pagination 参数
     */
    List<OperatorVo> getList(TaskPagination pagination);
    
    /**
     * 处理经办
     *
     * @param flowModel 参数
     */
    List<OperatorEntity> handleOperator(FlowModel flowModel) throws WorkFlowException;
    
    /**
     * 同意
     *
     * @param id        经办主键
     * @param flowModel 参数
     */
    void auditWithCheck(String id, FlowModel flowModel) throws WorkFlowException;
    
    /**
     * 同意
     *
     * @param id        经办主键
     * @param flowModel 参数
     */
    void audit(String id, FlowModel flowModel) throws WorkFlowException;
    
    /**
     * 同意（发起时自动通过）
     *
     * @param operator  经办实体
     * @param flowModel 参数
     */
    void audit(OperatorEntity operator, FlowModel flowModel) throws WorkFlowException;
    
    /**
     * 签收
     *
     * @param flowModel 参数，ids 、type 0 签收 1 退签
     */
    void sign(FlowModel flowModel) throws WorkFlowException;
    
    /**
     * 开始办理
     *
     * @param flowModel 参数，ids
     */
    void startHandle(FlowModel flowModel) throws WorkFlowException;
    
    /**
     * 暂存
     *
     * @param id        经办主键
     * @param flowModel 参数
     */
    void saveAudit(String id, FlowModel flowModel) throws WorkFlowException;
    
    /**
     * 加签
     *
     * @param id        经办主键
     * @param flowModel 参数
     */
    void addSign(String id, FlowModel flowModel) throws WorkFlowException;
    
    /**
     * 获取加签的人
     *
     * @param id         经办主键
     * @param pagination 参数
     */
    List<CandidateUserVo> getReduceList(String id, Pagination pagination) throws WorkFlowException;
    
    /**
     * 减签
     *
     * @param id        记录主键
     * @param flowModel 参数
     */
    void reduce(String id, FlowModel flowModel) throws WorkFlowException;
    
    /**
     * 获取退回的节点
     *
     * @param id 经办主键
     */
    List<BackNodeModel> getFallbacks(String id) throws WorkFlowException;
    
    /**
     * 退回
     *
     * @param id        经办主键
     * @param flowModel 参数
     */
    void back(String id, FlowModel flowModel) throws WorkFlowException;
    
    /**
     * 撤回
     *
     * @param id        记录主键
     * @param flowModel 参数
     */
    void recall(String id, FlowModel flowModel) throws WorkFlowException;
    
    /**
     * 转审
     *
     * @param id        经办主键
     * @param flowModel 参数
     */
    void transfer(String id, FlowModel flowModel) throws WorkFlowException;
    
    /**
     * 协办
     *
     * @param id        经办主键
     * @param flowModel 参数
     */
    void assist(String id, FlowModel flowModel) throws WorkFlowException;
    
    /**
     * 协办保存
     *
     * @param id        经办主键
     * @param flowModel 参数
     */
    void assistSave(String id, FlowModel flowModel) throws WorkFlowException;
    
    /**
     * 批量审批流程分类列表
     */
    List<FlowBatchModel> batchFlowSelector();
    
    /**
     * 批量审批流程版本列表
     *
     * @param templateId 流程定义主键
     */
    List<FlowBatchModel> batchVersionSelector(String templateId);
    
    /**
     * 批量审批节点列表
     *
     * @param flowId 流程定义版本主键
     */
    List<FlowBatchModel> batchNodeSelector(String flowId);
    
    /**
     * 批量审批节点属性
     *
     * @param flowModel 参数
     */
    Map<String, Object> batchNode(FlowModel flowModel) throws WorkFlowException;
    
    /**
     * 批量审批获取候选人
     *
     * @param flowId     版本主键
     * @param operatorId 经办主键
     * @param batchType  类型，0.同意  1.拒绝
     */
    CandidateCheckVo batchCandidates(String flowId, String operatorId, Integer batchType) throws WorkFlowException;
    
    /**
     * 批量审批
     *
     * @param flowModel 参数
     */
    void batch(FlowModel flowModel) throws WorkFlowException;
    
    /**
     * 流程交接
     *
     * @param fromId 移交人
     */
    FlowWorkListVO flowWork(String fromId);
    
    /**
     * 流程交接
     *
     * @param workHandoverModel 参数
     */
    boolean flowWork(WorkHandoverModel workHandoverModel);
    
}
