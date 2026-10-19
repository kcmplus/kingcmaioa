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

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.permission.entity.RoleRelationEntity;
import com.kingcmaioa.permission.model.rolerelaiton.AddRolesForm;
import com.kingcmaioa.permission.model.rolerelaiton.RoleListPage;
import com.kingcmaioa.permission.model.rolerelaiton.RoleRelationForm;
import com.kingcmaioa.permission.model.rolerelaiton.RoleRelationOrgVo;
import com.kingcmaioa.permission.model.rolerelaiton.RoleRelationPage;
import com.kingcmaioa.permission.model.rolerelaiton.RoleRelationUserVo;

import java.util.List;

/**
 * 角色关系
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.0.0
 * @copyright 高玥贸易有限公司
 * @date 2025/2/26 18:13:43
 */
public interface RoleRelationService extends SuperService<RoleRelationEntity> {
    
    /**
     * 根据对象类型和主键查询列表
     *
     */
    List<RoleRelationEntity> getListPage(RoleListPage pagination);
    
    /**
     * 查询关联用户列表
     *
     */
    List<RoleRelationUserVo> getUserPage(RoleRelationPage pagination);
    
    /**
     * 查询关联组织列表
     *
     */
    List<RoleRelationOrgVo> getOrgPage(RoleRelationPage pagination);
    
    /**
     * 查询关联岗位列表
     *
     */
    List<RoleRelationOrgVo> getPosPage(RoleRelationPage pagination);
    
    /**
     * 根据对象类型和主键查询列表
     *
     * @param objectType:posistion,organize
     */
    List<RoleRelationEntity> getListByObjectId(String objectId, String objectType);
    
    /**
     * 根据对象类型和主键查询列表
     *
     */
    List<RoleRelationEntity> getListByObjectId(List<String> objectId, String objectType);
    
    /**
     * 根据对象类型和角色主键查询列表
     *
     */
    List<RoleRelationEntity> getListByRoleId(String roleId, String objectType);
    
    /**
     * 根据对象类型和角色主键查询列表
     *
     */
    List<RoleRelationEntity> getListByRoleId(List<String> roleId, String objectType);
    
    /**
     * 角色添加岗位或组织
     *
     */
    ActionResult<Object> roleAddObjectIds(RoleRelationForm form);
    
    /**
     * 角色移除绑定数据
     *
     */
    void delete(RoleRelationForm ids);
    
    /**
     * 组织或岗位添加角色
     *
     */
    void objectAddRoles(AddRolesForm form);
    
    /**
     * 组织或岗位移除角色
     *
     */
    void objectDeleteRoles(AddRolesForm form);
}
