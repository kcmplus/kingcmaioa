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
package com.kingcmaioa.service;

import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.ProjectGanttEntity;

import java.util.List;

/**
 * 项目计划
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-09-26 上午9:18
 */
public interface ProjectGanttService extends SuperService<ProjectGanttEntity> {
    
    /**
     * 项目列表
     *
     */
    List<ProjectGanttEntity> getList(Page page);
    
    /**
     * 任务列表
     *
     * @param projectId 项目Id
     */
    List<ProjectGanttEntity> getTaskList(String projectId);
    
    /**
     * 信息
     *
     * @param id 主键值
     */
    ProjectGanttEntity getInfo(String id);
    
    /**
     * 判断是否允许删除
     *
     * @param id 主键值
     */
    boolean allowDelete(String id);
    
    /**
     * 删除
     *
     * @param entity 实体对象
     */
    void delete(ProjectGanttEntity entity);
    
    /**
     * 创建
     *
     * @param entity 实体对象
     */
    void create(ProjectGanttEntity entity);
    
    /**
     * 更新
     *
     * @param id     主键值
     * @param entity 实体对象
     */
    boolean update(String id, ProjectGanttEntity entity);
    
    /**
     * 验证名称
     *
     * @param fullName 名称
     * @param id       主键值
     */
    boolean isExistByFullName(String fullName, String id);
    
    /**
     * 验证编码
     *
     * @param enCode 编码
     * @param id     主键值
     */
    boolean isExistByEnCode(String enCode, String id);
    
}
