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
import com.kingcmaioa.permission.entity.GroupEntity;
import com.kingcmaioa.permission.model.usergroup.GroupPagination;

import java.util.List;
import java.util.Map;

/**
 * 用户管理业务层
 *
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/3/10 17:59
 */
public interface GroupService extends SuperService<GroupEntity> {
    
    /**
     * 获取用户列表
     *
     * @param pagination 关键字
     */
    List<GroupEntity> getList(GroupPagination pagination);
    
    /**
     * 获取所有格分组信息
     *
     */
    @Override
    List<GroupEntity> list();
    
    Map<String, Object> getGroupMap();
    
    /**
     * fullName/encode,id
     *
     */
    Map<String, Object> getGroupEncodeMap();
    
    Map<String, Object> getGroupEncodeMap(boolean enabledMark);
    
    /**
     * 获取用户详情
     *
     */
    GroupEntity getInfo(String id);
    
    /**
     * 获取分组详情
     *
     */
    GroupEntity getInfo(String fullName, String encode);
    
    /**
     * 添加
     *
     */
    void crete(GroupEntity entity);
    
    /**
     * 修改
     *
     */
    Boolean update(String id, GroupEntity entity);
    
    /**
     * 删除
     *
     */
    void delete(GroupEntity entity);
    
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
     * 通过分组id获取分组集合
     *
     */
    List<GroupEntity> getListByIds(List<String> idList);
    
    /**
     * 通过分组id获取分组集合
     *
     */
    List<GroupEntity> getListByIds(List<String> idList, Boolean filter);
}
