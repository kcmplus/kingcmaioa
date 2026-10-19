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

import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.entity.ModuleDataAuthorizeSchemeEntity;

import java.util.List;

/**
 * 数据权限方案
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
public interface ModuleDataAuthorizeSchemeService extends SuperService<ModuleDataAuthorizeSchemeEntity> {
    
    /**
     * 列表
     *
     * @return ignore
     */
    List<ModuleDataAuthorizeSchemeEntity> getList();
    
    /**
     * 列表
     *
     * @param moduleId 功能主键
     * @return ignore
     */
    List<ModuleDataAuthorizeSchemeEntity> getList(String moduleId);
    
    /**
     * 列表
     *
     * @param moduleId 功能主键
     * @return ignore
     */
    List<ModuleDataAuthorizeSchemeEntity> getList(String moduleId, Pagination pagination);
    
    /**
     * 列表
     *
     * @return ignore
     */
    List<ModuleDataAuthorizeSchemeEntity> getEnabledMarkList(String enabledMark);
    
    /**
     * 信息
     *
     * @param id 主键值
     * @return ignore
     */
    ModuleDataAuthorizeSchemeEntity getInfo(String id);
    
    /**
     * 创建
     *
     * @param entity 实体对象
     */
    void create(ModuleDataAuthorizeSchemeEntity entity);
    
    /**
     * 更新
     *
     * @param id     主键值
     * @param entity 实体对象
     * @return ignore
     */
    boolean update(String id, ModuleDataAuthorizeSchemeEntity entity);
    
    /**
     * 删除
     *
     * @param entity 实体对象
     */
    void delete(ModuleDataAuthorizeSchemeEntity entity);
    
    /**
     * 判断名称是否重复
     *
     */
    Boolean isExistByFullName(String id, String fullName, String moduleId);
    
    /**
     * 判断名称是否重复
     *
     */
    Boolean isExistByEnCode(String id, String enCode, String moduleId);
    
    /**
     * 是否存在全部数据
     *
     */
    Boolean isExistAllData(String moduleId);
    
    /**
     * 通过moduleIds获取权限
     *
     */
    List<ModuleDataAuthorizeSchemeEntity> getListByModuleId(List<String> ids, Integer type);
    
    /**
     * 通过moduleIds获取权限
     *
     */
    List<ModuleDataAuthorizeSchemeEntity> getListByIds(List<String> ids);
}
