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
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.TemplateNodeEntity;

import java.util.List;

public interface TemplateNodeService extends SuperService<TemplateNodeEntity> {
    
    /**
     * 列表
     *
     */
    List<TemplateNodeEntity> getList(String flowId);
    
    /**
     * 获取节点
     *
     * @param flowIds 版本主键集合
     */
    List<TemplateNodeEntity> getList(List<String> flowIds, String nodeType);
    
    /**
     * 根据用户主键 获取节点
     *
     * @param userId 用户主键
     */
    List<TemplateNodeEntity> getListLikeUserId(String userId);
    
    /**
     * 信息
     *
     * @param id 主键值
     * @return ignore
     */
    TemplateNodeEntity getInfo(String id) throws WorkFlowException;
    
    /**
     * 创建
     *
     * @param entity 实体对象
     */
    void create(TemplateNodeEntity entity);
    
    /**
     * 更新
     *
     * @param id     主键值
     * @param entity 实体对象
     * @return ignore
     */
    boolean update(String id, TemplateNodeEntity entity);
    
    /**
     * 删除
     *
     * @param entity 实体对象
     */
    void delete(TemplateNodeEntity entity);
    
    /**
     * 删除
     *
     */
    void delete(List<String> idList);
    
    /**
     * 删除
     *
     */
    void deleteList(List<String> idList);
    
    /**
     * 获取开始节点表单列表
     */
    List<TemplateNodeEntity> getListStart();
}
