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
import com.kingcmaioa.model.SystemParamModel;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.model.rolerelaiton.RoleRelationPage;
import com.kingcmaioa.permission.model.user.UserRelationIds;
import com.kingcmaioa.permission.model.user.UserSystemCountModel;
import com.kingcmaioa.permission.model.user.mod.UserConditionModel;
import com.kingcmaioa.permission.model.user.page.PageUser;
import com.kingcmaioa.permission.model.user.page.PaginationUser;
import com.kingcmaioa.permission.model.user.page.UserPagination;
import com.kingcmaioa.permission.model.user.vo.BaseInfoVo;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 用户信息
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-26 上午9:18
 */
public interface UserService extends SuperService<UserEntity> {
    
    List<UserEntity> getList(UserPagination pagination);
    
    /**
     * 列表
     *
     * @param pagination 条件
     */
    List<UserEntity> getList(PaginationUser pagination, String organizeId, boolean flag, boolean filter,
            Integer enabledMark, String gender);
    
    /**
     * 列表
     */
    List<UserEntity> getList(boolean enabledMark);
    
    /**
     * 列表
     *
     * @param pagination 条件
     */
    List<UserEntity> getList(PageUser pagination, Boolean filterCurrentUser);
    
    /**
     * 获取用户信息
     */
    List<UserEntity> getList(List<String> orgIdList, String keyword);
    
    /*======================get接口========================*/
    List<UserEntity> getAdminList();
    
    /**
     * 通过关键字查询
     */
    List<UserEntity> getUserPage(Pagination pagination);
    
    /**
     * 通过组织id获取用户列表
     *
     * @param organizeId 组织id
     * @param keyword    关键字
     */
    List<UserEntity> getListByOrganizeId(String organizeId, String keyword);
    
    /**
     * 用户名列表（在线开发）
     */
    List<UserEntity> getUserNameList(List<String> idList);
    
    /**
     * 用户名列表（在线开发）
     */
    List<UserEntity> getUserNameList(Set<String> idList);
    
    /**
     * （id : name/account）
     */
    Map<String, Object> getUserMap();
    
    /**
     * （ name/account: id）
     */
    Map<String, Object> getUserNameAndIdMap();
    
    Map<String, Object> getUserNameAndIdMap(boolean enabledMark);
    
    /**
     * 通过名称查询id
     */
    UserEntity getByRealName(String realName);
    
    /**
     * 通过名称查询id
     */
    UserEntity getByRealName(String realName, String account);
    
    /**
     * 列表
     *
     * @param managerId 主管Id
     * @param keyword   关键字
     */
    List<UserEntity> getListByManagerId(String managerId, String keyword);
    
    /**
     * 信息
     *
     * @param id 主键值
     */
    UserEntity getInfo(String id);
    
    /**
     * 信息
     *
     * @param account 账户
     */
    UserEntity getUserByAccount(String account);
    
    /**
     * 信息
     *
     * @param mobile 手机号码
     */
    UserEntity getUserByMobile(String mobile);
    
    /*==============================================*/
    
    Boolean setAdminListByIds(List<String> adminIds);
    
    /**
     * 验证账户
     *
     * @param account 账户
     */
    boolean isExistByAccount(String account);
    
    /**
     * 创建
     *
     * @param entity 实体对象
     */
    Boolean create(UserEntity entity);
    
    /**
     * 判断用户额度
     */
    void beforeCheck();
    
    /**
     * 更新
     *
     * @param id     主键值
     * @param entity 实体对象
     */
    Boolean update(String id, UserEntity entity);
    
    /**
     * 添加岗位或角色成员
     */
    void update(UserEntity entity, String type);
    
    /**
     * 删除
     *
     * @param entity 实体对象
     */
    void delete(UserEntity entity);
    
    /**
     * 批量删除用户信息
     *
     * @param userIdList 用户id列表
     */
    void batchDelete(List<String> userIdList);
    
    /**
     * 修改密码
     *
     * @param entity 实体对象
     */
    void updatePassword(UserEntity entity);
    
    /**
     * 查询用户名称
     *
     * @param id 主键值
     */
    List<UserEntity> getUserName(List<String> id);
    
    /**
     * 查询用户名称
     *
     * @param id 主键值
     */
    List<UserEntity> getUserName(List<String> id, boolean filterEnabledMark);
    
    /**
     * 候选人分页查询
     */
    List<UserEntity> getUserName(List<String> id, Pagination pagination);
    
    /**
     * 查询用户名称
     *
     * @param id 主键值
     */
    List<UserEntity> getListByUserIds(List<String> id);
    
    /**
     * 查询出分页被禁用的账号
     *
     * @param id 主键值
     */
    List<UserEntity> getUserList(List<String> id);
    
    /**
     * 通过account返回user实体
     *
     * @param account 账户
     */
    UserEntity getUserEntity(String account);
    
    /**
     * 获取用户id
     */
    List<String> getListId();
    
    /**
     * 通过组织id获取上级id集合
     */
    void getOrganizeIdTree(String organizeId, StringBuilder organizeParentIdList);
    
    /**
     * 候选人分页查询
     *
     * @param flag 是否过滤自己
     */
    List<UserEntity> getUserNames(List<String> id, PaginationUser pagination, Boolean flag, Boolean enabledMark);
    
    /**
     * 删除在线的角色用户
     */
    Boolean delCurRoleUser(String message, List<String> objectIdAll);
    
    List<UserEntity> getListBySyn(List<String> orgIdList, String keyword);
    
    /**
     * 得到用户关系
     */
    List<String> getUserIdList(List<String> userIds);
    
    /**
     * 根据用户关系获取所有用户数据
     */
    List<String> getRelUserEnable(List<String> userIds);
    
    /**
     * 得到用户关系
     */
    List<BaseInfoVo> getObjList(List<String> userIds, PaginationUser pagination);
    
    /**
     * 查询给定的条件是否有默认当前登录者的默认用户值
     */
    String getDefaultCurrentValueUserId(UserConditionModel userConditionModel);
    
    /**
     * 通过ids转换数据
     */
    List<String> getFullNameByIds(List<String> ids);
    
    /**
     * 通过ids返回相应的数据
     */
    List<BaseInfoVo> selectedByIds(List<String> ids);
    
    List<UserEntity> getUserAccount(List<String> ids);
    
    void updateStand(List<String> ids, int standing);
    
    /**
     * 删除在线用户（仅提示刷新）
     *
     * @param userIds 用户IDs
     */
    void delCurUser(String message, List<String> userIds);
    
    /**
     * 切换身份刷新其他在线用户（仅提示刷新）
     */
    void majorStandFreshUser();
    
    /**
     * 删除在线用户(强制下线) 密码修改时用
     *
     * @param userIds 用户IDs
     * @return 执行结果
     */
    Boolean logoutUser(String message, List<String> userIds);
    
    /**
     * 根据用户id列表查询用户分页
     *
     * @return 执行结果
     */
    List<UserEntity> getPageByIds(RoleRelationPage pagination);
    
    /**
     * 获取用户组织角色等数据列表
     */
    UserRelationIds getUserObjectIdList(String userId);
    
    Map<String, String> getSystemFieldValue(SystemParamModel model);
    
    /**
     * 关键词及ids范围查询用户信息
     */
    List<UserEntity> pageUser(UserSystemCountModel model);
}
