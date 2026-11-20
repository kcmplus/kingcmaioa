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

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.flowable.entity.CandidatesEntity;
import com.kingcmaioa.flowable.entity.OperatorEntity;
import com.kingcmaioa.flowable.entity.TemplateNodeEntity;
import com.kingcmaioa.flowable.model.task.FlowModel;

import java.util.List;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/18 16:01
 */
public interface CandidatesService extends SuperService<CandidatesEntity> {
    
    /**
     * 获取候选人
     *
     * @param taskId   任务主键
     * @param nodeCode 节点编码
     */
    List<CandidatesEntity> getList(String taskId, String nodeCode);
    
    /**
     * 新建
     *
     * @param fo             参数类
     * @param taskId         任务主键
     * @param nodeEntityList 节点集合
     * @param operator       经办实体
     */
    void create(FlowModel fo, String taskId, List<TemplateNodeEntity> nodeEntityList, OperatorEntity operator);
    
    /**
     * 删除
     *
     * @param taskId  任务主键
     * @param nodeIds 节点编码集合
     */
    void deleteByCodes(String taskId, List<String> nodeIds);
    
    /**
     * 删除
     *
     * @param taskId  任务主键
     * @param nodeIds 节点编码
     * @param userId  用户主键
     */
    void delete(String taskId, List<String> nodeIds, List<String> userId);
    
    /**
     * 获取选择分支
     *
     * @param taskId   任务主键
     * @param nodeCode 节点编码
     */
    List<String> getBranch(String taskId, String nodeCode);
    
    /**
     * 保存选择分支
     *
     * @param branchList 选择分支
     * @param operator   经办
     */
    void createBranch(List<String> branchList, OperatorEntity operator);
    
    /**
     * 删除选择分支
     *
     * @param taskId   任务主键
     * @param nodeCode 节点编码
     */
    void deleteBranch(String taskId, String nodeCode);
}
