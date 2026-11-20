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
package com.kingcmaioa.permission.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.permission.entity.PositionEntity;
import com.kingcmaioa.permission.entity.RoleEntity;
import com.kingcmaioa.permission.entity.StandingEntity;
import com.kingcmaioa.permission.model.standing.StandingModel;
import com.kingcmaioa.permission.model.standing.StandingPagination;

import java.util.List;

/**
 * 身份管理service
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.0.0
 * @copyright 高玥贸易有限公司
 * @date 2025/3/4 18:23:22
 */
public interface StandingService extends SuperService<StandingEntity> {
    
    /**
     * 列表
     *
     * @param pagination 关键字
     */
    List<StandingEntity> getList(StandingPagination pagination);
    
    /**
     * 创建
     *
     */
    void crete(StandingEntity entity);
    
    /**
     * 修改
     *
     */
    Boolean update(String id, StandingEntity entity);
    
    /**
     * 详情
     *
     */
    StandingEntity getInfo(String id);
    
    /**
     * 删除
     *
     */
    void delete(StandingEntity entity);
    
    /**
     * 判断名称是否重复
     *
     */
    Boolean isExistByFullName(String fullName, String id);
    
    /**
     * 判断编码是否重复
     *
     */
    Boolean isExistByEnCode(String enCode, String id);
    
    /**
     * 获取身份列表
     *
     * @param idList 身份主键列表
     */
    List<StandingEntity> getListByIds(List<String> idList);
    
    /**
     * 获取角色列表
     *
     */
    List<RoleEntity> getRolePage(StandingPagination pagination);
    
    /**
     * 获取岗位列表
     *
     */
    List<PositionEntity> getPosPage(StandingPagination pagination);
    
    /**
     * 根据不同的岗位和角色获取身份列表
     *
     */
    List<StandingModel> getByObjectIds(List<String> objectIds);
}
