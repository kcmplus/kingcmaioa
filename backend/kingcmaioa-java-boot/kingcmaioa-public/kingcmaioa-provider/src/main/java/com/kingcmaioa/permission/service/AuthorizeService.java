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

import com.kingcmaioa.base.model.portalmanage.SavePortalAuthModel;
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.database.model.query.SuperJsonModel;
import com.kingcmaioa.permission.entity.AuthorizeEntity;
import com.kingcmaioa.permission.model.authorize.AuthorizeDataUpForm;
import com.kingcmaioa.permission.model.authorize.AuthorizeVO;

import java.util.List;

/**
 * 操作权限
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-26 上午9:18
 */
public interface AuthorizeService extends SuperService<AuthorizeEntity> {
    
    /**
     * 获取当前系统权限列表
     *
     * @param singletonOrg      是否启用
     * @param currentSystemCode 当前系统编码
     * @param isBackend         是否后台（当前用户信息用）
     */
    AuthorizeVO getAuthorize(boolean singletonOrg, String currentSystemCode, Integer isBackend);
    
    /**
     * 获取全部系统的权限
     *
     * @param singletonOrg      是否启用
     * @param currentSystemCode 当前系统编码
     * @param isBackend         是否后台（当前用户信息用）
     */
    AuthorizeVO getAuthorize(boolean singletonOrg, String currentSystemCode, Integer isBackend, boolean allSystem);
    
    /**
     * 全部系统权限
     *
     */
    AuthorizeVO getAuthorizeByUser(boolean singletonOrg);
    
    /**
     * 创建
     *
     * @param authorizeList 实体对象
     */
    String save(AuthorizeDataUpForm authorizeList);
    
    /**
     * 根据用户id获取列表
     *
     * @param isAdmin        是否管理员
     * @param userId         用户主键
     * @param standingfilter 是否根据身份过滤（个人权限部分不需要过滤）
     */
    List<AuthorizeEntity> getListByUserId(boolean isAdmin, String userId, boolean standingfilter);
    
    /**
     * 根据岗位或者角色获取全部权限
     *
     * @param objectId   岗位/角色id
     * @param objectType 类型:岗位-position/角色-role
     */
    List<AuthorizeEntity> getListByPosOrRoleId(String objectId, String objectType);
    
    void saveItemAuth(SavePortalAuthModel portalAuthModel);
    
    List<SuperJsonModel> getConditionSql(String moduleId, String systemCode);
    
    void removeAuthByUserOrMenu(List<String> userIds, List<String> menuIds);
    
    void saveObjectAuth(SavePortalAuthModel portalAuthModel);
    
    /**
     * 通过Item获取权限列表
     *
     */
    List<AuthorizeEntity> getAuthorizeByItem(String itemType, String itemId);
    
    List<AuthorizeEntity> getListByRoleIdsAndItemType(List<String> roleIds, String itemType);
    
    /**
     * 根据对象Id获取列表
     *
     * @param objectId 对象主键
     */
    List<AuthorizeEntity> getListByObjectId(List<String> objectId);
    
    /**
     * 根据对象Id获取列表
     *
     * @param objectId 对象主键
     * @param itemType 对象主键
     */
    List<AuthorizeEntity> getListByObjectId(String objectId, String itemType);
    
    /**
     * 判断当前角色是否有权限
     *
     */
    List<AuthorizeEntity> getListByRoleId(String roleId);
    
    /**
     * 根据对象Id获取列表
     *
     * @param objectType 对象主键
     */
    List<AuthorizeEntity> getListByObjectAndItem(String itemId, String objectType);
    
    /**
     * 根据对象Id获取列表
     *
     * @param itemId   对象主键
     * @param itemType 对象类型
     */
    List<AuthorizeEntity> getListByObjectAndItemIdAndType(String itemId, String itemType);
    
    /**
     * 配置权限集合权限
     *
     */
    void setPermissionGroup(String objectId, String objectType);
}
