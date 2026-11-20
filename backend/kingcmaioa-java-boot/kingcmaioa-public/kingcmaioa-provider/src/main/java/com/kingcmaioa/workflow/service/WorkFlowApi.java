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
package com.kingcmaioa.workflow.service;

import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.RecordEntity;
import com.kingcmaioa.flowable.entity.TaskEntity;
import com.kingcmaioa.flowable.entity.TemplateJsonEntity;
import com.kingcmaioa.flowable.model.task.FileModel;

import java.util.List;
import java.util.Map;

public interface WorkFlowApi {
    
    /**
     * 获取归档所需的信息
     *
     * @param taskId 任务主键
     */
    FileModel getFileModel(String taskId) throws WorkFlowException;
    
    /**
     * 信息
     *
     * @param id      主键值
     * @param columns 指定获取的列数据
     */
    TaskEntity getInfoSubmit(String id, SFunction<TaskEntity, ?>... columns);
    
    /**
     * 信息
     *
     * @param ids     主键值
     * @param columns 指定获取的列数据
     */
    List<TaskEntity> getInfosSubmit(String[] ids, SFunction<TaskEntity, ?>... columns);
    
    /**
     * 删除
     *
     * @param taskEntity 任务实体
     */
    void delete(TaskEntity taskEntity) throws WorkFlowException;
    
    void updateIsFile(String taskId);
    
    List<RecordEntity> getRecordList(String taskId);
    
    List<String> getFlowIdsByTemplateId(String templateId);
    
    String getTemplateByVersionId(String flowId);
    
    List<TemplateJsonEntity> getFlowIdsByTemplate(String templateId);
    
    List<String> getFormList();
    
    List<String> getStepList();
    
    List<String> getSendList(String sendId);
    
    Map<String, String> getFlowFormMap();
    
    boolean checkTodo();
    
    boolean checkSign();
    
}
