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
import com.kingcmaioa.permission.entity.PermissionGroupEntity;
import com.kingcmaioa.permission.model.permissiongroup.PaginationPermissionGroup;

import java.util.List;

public interface PermissionGroupService extends SuperService<PermissionGroupEntity> {
    
    /**
     * 列表
     *
     */
    List<PermissionGroupEntity> list(PaginationPermissionGroup pagination);
    
    /**
     * 列表
     *
     */
    List<PermissionGroupEntity> list(boolean filterEnabledMark, List<String> ids);
    
    /**
     * 通过ids获取权限组列表
     *
     */
    List<PermissionGroupEntity> list(List<String> ids);
    
    /**
     * 详情
     *
     */
    PermissionGroupEntity info(String id);
    
    /**
     * 新建
     *
     */
    boolean create(PermissionGroupEntity entity);
    
    /**
     * 修改
     *
     * @param id     主键
     * @param entity 实体
     */
    boolean update(String id, PermissionGroupEntity entity);
    
    /**
     * 删除
     *
     * @param entity 实体
     */
    boolean delete(PermissionGroupEntity entity);
    
    /**
     * 验证名称是否重复
     *
     */
    boolean isExistByFullName(String id, PermissionGroupEntity entity);
    
    /**
     * 验证编码是否重复
     *
     */
    boolean isExistByEnCode(String enCode, String id);
    
    /**
     * 获取权限成员
     *
     * @param id 主键
     */
    PermissionGroupEntity permissionMember(String id);
    
    /**
     * 通过对象id获取当前权限组
     *
     * @param objectId   对象主键
     * @param objectType 对象类型
     */
    List<PermissionGroupEntity> getPermissionGroupByObjectId(String objectId, String objectType);
    
    /**
     * 权限集合授权
     *
     * @param id  权限集合id
     * @param ids 授权对象数组
     * @return List<String> 返回影响的用户列表
     */
    List<String> setAuthByIds(String id, List<String> ids);
}
