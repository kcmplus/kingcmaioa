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
import com.kingcmaioa.base.entity.ModuleFormEntity;

import java.util.List;

/**
 * 表单权限
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-14
 */
public interface ModuleFormService extends SuperService<ModuleFormEntity> {
    
    /**
     * 列表
     *
     * @return ignore
     */
    List<ModuleFormEntity> getList();
    
    /**
     * 列表
     *
     * @param moduleId   功能主键
     * @param pagination 分页参数
     * @return ignore
     */
    List<ModuleFormEntity> getList(String moduleId, Pagination pagination);
    
    /**
     * 列表
     *
     * @param moduleId 功能主键
     * @return ignore
     */
    List<ModuleFormEntity> getList(String moduleId);
    
    /**
     * 列表
     *
     * @return ignore
     */
    List<ModuleFormEntity> getEnabledMarkList(String enabledMark);
    
    /**
     * 信息
     *
     * @param id 主键值
     * @return ignore
     */
    ModuleFormEntity getInfo(String id);
    
    /**
     * 信息
     *
     * @param id 主键值
     * @return ignore
     */
    ModuleFormEntity getInfo(String id, String moduleId);
    
    /**
     * 验证名称
     *
     * @param moduleId 功能主键
     * @param fullName 名称
     * @param id       主键值
     * @return ignore
     */
    boolean isExistByFullName(String moduleId, String fullName, String id);
    
    /**
     * 验证编码
     *
     * @param moduleId 功能主键
     * @param enCode   编码
     * @param id       主键值
     * @return ignore
     */
    boolean isExistByEnCode(String moduleId, String enCode, String id);
    
    /**
     * 创建
     *
     * @param entity 实体对象
     */
    void create(ModuleFormEntity entity);
    
    /**
     * 创建
     *
     * @param entitys 实体对象
     */
    void create(List<ModuleFormEntity> entitys);
    
    /**
     * 更新
     *
     * @param id     主键值
     * @param entity 实体对象
     * @return ignore
     */
    boolean update(String id, ModuleFormEntity entity);
    
    /**
     * 删除
     *
     * @param entity 实体对象
     */
    void delete(ModuleFormEntity entity);
    
    /**
     * 通过moduleIds获取权限
     *
     */
    List<ModuleFormEntity> getListByModuleId(List<String> ids, Integer type);
    
    /**
     * 通过moduleIds获取权限
     *
     */
    List<ModuleFormEntity> getListByIds(List<String> ids);
}
