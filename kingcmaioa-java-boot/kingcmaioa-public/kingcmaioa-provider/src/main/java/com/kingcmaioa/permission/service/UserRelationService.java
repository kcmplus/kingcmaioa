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
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.entity.UserRelationEntity;
import com.kingcmaioa.permission.model.position.PosistionCurrentModel;
import com.kingcmaioa.permission.model.user.page.UserPagination;
import com.kingcmaioa.permission.model.user.vo.UserListVO;
import com.kingcmaioa.permission.model.userrelation.UserRelationForm;

import java.util.List;

/**
 * 用户关系
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-26 上午9:18
 */
public interface UserRelationService extends SuperService<UserRelationEntity> {
    
    /**
     * 查询关联用户列表（分页）
     *
     */
    List<UserListVO> getListPage(UserPagination pagination);
    
    /**
     * 根据用户主键获取列表
     *
     * @param userId 用户主键
     */
    List<UserRelationEntity> getListByUserId(String userId);
    
    /**
     * 根据用户id获取关系
     *
     * @param userId     用户主键
     * @param objectType 类型
     */
    List<UserRelationEntity> getListByUserId(String userId, String objectType);
    
    List<UserRelationEntity> getListByUserIdAndObjType(String userId, String objectType);
    
    /**
     * 根据用户主键获取列表
     *
     * @param userId 用户主键
     */
    List<UserRelationEntity> getListByUserIdAll(List<String> userId);
    
    /**
     * 根据对象主键获取列表
     *
     * @param objectId 对象主键
     */
    List<UserRelationEntity> getListByObjectId(String objectId);
    
    List<UserRelationEntity> getListByObjectId(String objectId, String objectType);
    
    /**
     * 根据对象主键获取列表
     *
     */
    List<UserRelationEntity> getListByObjectType(String objectType);
    
    /**
     * 获取用户组织/岗位/角色集合
     *
     */
    List<UserRelationEntity> getListByObjectType(String userId, String objectType);
    
    /**
     * 根据对象主键获取列表
     *
     * @param objectId 对象主键
     */
    List<UserRelationEntity> getListByObjectIdAll(List<String> objectId);
    
    /**
     * 根据对象主键删除数据
     *
     * @param objId 对象主键
     */
    void deleteAllByObjId(String objId);
    
    /**
     * 删除用户所有的关联关系
     *
     * @param userId 用户ID
     */
    void deleteAllByUserId(List<String> userId);
    
    /**
     * 信息
     *
     * @param id 主键值
     */
    UserRelationEntity getInfo(String id);
    
    /**
     * 创建
     *
     * @param objectId 对象主键
     * @param entitys  实体对象
     */
    void save(String objectId, List<UserRelationEntity> entitys);
    
    /**
     * 创建
     *
     * @param list 实体对象
     */
    void save(List<UserRelationEntity> list);
    
    /**
     * 删除
     *
     * @param form 主键值
     */
    void delete(UserRelationForm form);
    
    /**
     * 通过用户id查询用户组织关系
     *
     */
    List<UserRelationEntity> getRelationByUserIds(List<String> userIds);
    
    /**
     * 获取用户所有组织关系
     *
     * @param userId 用户id
     * @return 组织关系集合
     */
    List<UserRelationEntity> getAllOrgRelationByUserId(String userId);
    
    /**
     * 获取个人信息页面用户岗位列表
     */
    List<PosistionCurrentModel> getObjectVoList();
    
    /**
     * 判断岗位/角色与用户是否存在关联关系
     *
     * @param objectType 类型
     * @param objectId   岗位/角色ID
     * @return 存在判断
     */
    Boolean existByObj(String objectType, String objectId);
    
    Boolean existByObj(String objectType, List<String> objectId);
    
    /**
     * 获取用户组织关联关系，通过组织ID
     */
    List<UserRelationEntity> getListByRoleId(String roleId);
    
    /**
     * 判断组织下有哪些人
     *
     * @param orgIdList 组织id
     */
    List<UserRelationEntity> getListByOrgId(List<String> orgIdList);
    
    List<UserEntity> getUserProgeny(List<String> idList, String enableMark);
    
    List<UserEntity> getUserAndSub(List<String> idList, String enableMark);
    
    void removeOrgRelation(List<UserRelationEntity> userRelationEntities, String userId);
    
    void updateOrgToNew(List<String> positionIds, String oldOrgId, String newOrgId);
}
