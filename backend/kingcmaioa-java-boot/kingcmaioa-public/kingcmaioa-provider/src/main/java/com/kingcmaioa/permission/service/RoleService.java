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

import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.permission.entity.RoleEntity;
import com.kingcmaioa.permission.model.position.PosConModel;
import com.kingcmaioa.permission.model.role.RolePagination;

import java.util.List;
import java.util.Map;

/**
 * 系统角色
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-26 上午9:18
 */
public interface RoleService extends SuperService<RoleEntity> {
    
    /**
     * 列表
     *
     * @param page 条件
     */
    List<RoleEntity> getList(RolePagination page);
    
    /**
     * 根据id集合
     *
     * @param idList ID集合
     */
    List<RoleEntity> getList(List<String> idList, Pagination pagination, boolean filterEnabledMark);
    
    /**
     * 列表
     *
     * @param type     用户、岗位、组织
     * @param isSystem null-全部，1-系统，2-自定义
     * @return 角色对象集合
     */
    List<RoleEntity> getList(boolean filterEnabledMark, String type, Integer isSystem);
    
    /**
     * 验证名称
     *
     * @param fullName 名称
     * @param id       主键值
     */
    Boolean isExistByFullName(String fullName, String id, String type);
    
    /**
     * 验证编码
     *
     * @param enCode 名称
     * @param id     主键值
     */
    Boolean isExistByEnCode(String enCode, String id);
    
    /**
     * 创建
     *
     * @param entity 实体对象
     */
    void create(RoleEntity entity);
    
    /**
     * 更新
     *
     * @param id     主键值
     * @param entity 实体对象
     */
    Boolean update(String id, RoleEntity entity);
    
    /**
     * 信息
     *
     * @param roleId 角色ID
     * @return 角色对象
     */
    RoleEntity getInfo(String roleId);
    
    /**
     * 删除
     *
     * @param entity 实体对象
     */
    void delete(RoleEntity entity);
    
    RoleEntity getByEnCode(String enCode);
    
    /**
     * 根据id集合返回角色对象集合
     *
     * @param roleIds 角色ID集合
     * @return 角色对象集合
     */
    List<RoleEntity> getListByIds(List<String> roleIds, String keyword, boolean filterEnabledMark);
    
    /**
     * 根据id查询角色列表
     */
    List<RoleEntity> getListByIds(List<String> idList);
    
    /**
     * 根据id查询角色列表
     */
    List<RoleEntity> getListByIds(Pagination pagination, List<String> idList);
    
    Map<String, Object> getRoleMap();
    
    /**
     * 角色编码/name.id
     */
    Map<String, Object> getRoleNameAndIdMap();
    
    Map<String, Object> getRoleNameAndIdMap(boolean enabledMark);
    
    /**
     * 获取角色实体
     *
     * @param fullName 角色名称
     * @return 角色对象
     */
    RoleEntity getInfoByFullName(String fullName);
    
    /**
     * 获取当前用户的默认组织下的所有角色集合
     *
     * @return 角色对象集合
     */
    List<RoleEntity> getCurRolesByOrgId();
    
    /**
     * 统计用户角色的用户数
     */
    Map<String, Integer> roleUserCount();
    
    /**
     * 获取用户角色列表
     */
    List<RoleEntity> getUserRoles(String userId);
    
    /**
     * 联动修改角色约束
     */
    void linkUpdate(String id, PosConModel posConModel);
    
    /**
     * 根据角色编码获取用户id列表
     *
     * @param roleCode
     * @return
     */
    List<String> getUserByRoleCode(String roleCode);
}
