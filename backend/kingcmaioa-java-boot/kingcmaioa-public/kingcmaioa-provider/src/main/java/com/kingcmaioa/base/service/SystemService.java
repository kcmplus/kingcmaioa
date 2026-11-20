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
package com.kingcmaioa.base.service;

import com.kingcmaioa.base.entity.SystemEntity;
import com.kingcmaioa.base.model.AppAuthorizationModel;
import com.kingcmaioa.base.model.base.SystemPageVO;
import com.kingcmaioa.permission.model.user.WorkHandoverModel;

import java.util.List;

/**
 * 系统
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
public interface SystemService extends SuperService<SystemEntity> {
    
    /**
     * 获取列表
     *
     */
    List<SystemEntity> getList();
    
    /**
     * 获取系统列表
     *
     */
    List<SystemEntity> getList(String keyword, boolean verifyAuth, boolean filterMain);
    
    /**
     * 获取系统列表
     *
     */
    List<SystemEntity> getList(SystemPageVO pageVO);
    
    /**
     * 获取列表
     *
     */
    List<SystemEntity> getListByIdsKey(List<String> ids, String keyword, String tagId);
    
    /**
     * 获取详情
     *
     */
    SystemEntity getInfo(String id);
    
    /**
     * 判断系统名称是否重复
     *
     */
    Boolean isExistFullName(String id, String fullName);
    
    /**
     * 判断系统编码是否重复
     *
     */
    Boolean isExistEnCode(String id, String enCode);
    
    /**
     * 新建
     *
     */
    Boolean create(SystemEntity entity);
    
    /**
     * 新建
     *
     */
    Boolean update(String id, SystemEntity entity);
    
    /**
     * 删除
     *
     */
    Boolean delete(String id);
    
    /**
     * 通过id获取系统列表
     *
     */
    List<SystemEntity> getListByIds(List<String> list, List<String> moduleAuthorize);
    
    List<SystemEntity> getListByIds(List<String> systemId, List<String> moduleAuthorize, int type);
    
    /**
     * 通过编码获取系统信息
     *
     */
    SystemEntity getInfoByEnCode(String enCode);
    
    /**
     * 获取
     *
     */
    List<SystemEntity> findSystemAdmin(List<String> moduleAuthorize);
    
    boolean saveSystemAuthorizion(AppAuthorizationModel model);
    
    /**
     * 获取当前用户有编辑权限的应用
     *
     * @param isStand 是否判断当前身份
     */
    List<SystemEntity> getAuthListByUser(String userId, Boolean isStand);
    
    /**
     * 工作交接-交接应用
     *
     */
    void workHandover(WorkHandoverModel workHandoverModel);
    
    void changeSystemAuthorizion(AppAuthorizationModel model);
    
    /**
     * 获取当前用户创建应用所有菜单id
     *
     */
    List<SystemEntity> getListByCreUser(String userId);
    
    void setAutoEnCode(SystemEntity entity);
    
    void importCopy(SystemEntity entity, boolean isImport);
    
    List<SystemEntity> getMainList();
}
