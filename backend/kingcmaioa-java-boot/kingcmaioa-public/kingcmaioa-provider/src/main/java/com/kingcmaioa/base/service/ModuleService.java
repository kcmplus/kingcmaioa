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

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.ModuleEntity;
import com.kingcmaioa.base.model.module.MenuListModel;
import com.kingcmaioa.base.model.module.MenuSelectAllVO;
import com.kingcmaioa.base.model.module.ModuleExportModel;
import com.kingcmaioa.base.model.module.ModuleNameVO;
import com.kingcmaioa.base.model.module.ModulePagination;
import com.kingcmaioa.base.model.module.ModuleSelectorVo;
import com.kingcmaioa.base.vo.DownloadVO;
import com.kingcmaioa.exception.DataException;

import java.util.List;
import java.util.Map;

/**
 * 系统功能
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
public interface ModuleService extends SuperService<ModuleEntity> {
    
    /**
     * 列表
     *
     * @return ignore
     */
    List<ModuleEntity> getList(MenuListModel param);
    
    /**
     * 列表
     *
     * @return ignore
     */
    List<ModuleEntity> getList(boolean filterFlowWork, List<String> moduleAuthorize,
            List<String> moduleUrlAddressAuthorize);
    
    /**
     * 列表
     *
     * @return ignore
     */
    List<ModuleEntity> getList();
    
    /**
     * 创建
     *
     * @param entity 实体对象
     */
    void create(ModuleEntity entity);
    
    /**
     * 更新
     *
     * @param id     主键值
     * @param entity 实体对象
     * @return ignore
     */
    boolean update(String id, ModuleEntity entity);
    
    /**
     * 删除
     *
     * @param entity 实体对象
     */
    void delete(ModuleEntity entity);
    
    /**
     * 信息
     *
     * @param id 主键值
     * @return ignore
     */
    ModuleEntity getInfo(String id);
    
    /**
     * 信息
     *
     * @param id 主键值
     * @return ignore
     */
    ModuleEntity getInfo(String id, String systemId);
    
    /**
     * 信息
     *
     * @param id 主键值
     * @return ignore
     */
    ModuleEntity getInfo(String id, String systemId, String parentId);
    
    /**
     * 租户菜单列表
     *
     * @return ignore
     */
    List<ModuleEntity> getListTenant();
    
    /**
     * 通过id获取子菜单
     *
     * @param id 主键
     * @return ignore
     */
    List<ModuleEntity> getListByParentId(String id);
    
    /**
     * 验证名称
     *
     * @param entity   ignore
     * @param category 分类
     * @param systemId 分类
     * @return ignore
     */
    boolean isExistByFullName(ModuleEntity entity, String category, String systemId);
    
    /**
     * 验证编码
     *
     * @param entity   实体
     * @param category 分类
     * @param systemId 分类
     * @return ignore
     */
    boolean isExistByEnCode(ModuleEntity entity, String category, String systemId);
    
    /**
     * 路由地址判重
     *
     * @param entity   实体
     * @param category 分类
     * @param systemId 分类
     * @return ignore
     */
    boolean isExistByAddress(ModuleEntity entity, String category, String systemId);
    
    /**
     * 删除
     *
     * @param systemId 实体对象
     */
    void deleteBySystemId(String systemId);
    
    /**
     * 导出数据
     *
     * @param id 主键
     * @return DownloadVO ignore
     */
    DownloadVO exportData(String id);
    
    /**
     * 导入数据
     *
     * @param exportModel 导出模型
     * @return ignore
     * @throws DataException ignore
     */
    ActionResult<Object> importData(ModuleExportModel exportModel, Integer type) throws DataException;
    
    /**
     * 功能设计发布功能自动创建app pc菜单
     *
     */
    List<ModuleEntity> getModuleList(String visualId);
    
    /**
     * 通过系统id获取菜单
     *
     */
    List<ModuleEntity> getModuleBySystemIds(List<String> ids, List<String> moduleAuthorize,
            List<String> moduleUrlAddressAuthorize, Integer type);
    
    List<ModuleEntity> getModuleByIds(List<String> moduleIds);
    
    /**
     * 通过ids获取系统菜单
     *
     */
    List<ModuleEntity> getListByEnCode(List<String> enCodeList);
    
    /**
     *
     */
    List<ModuleEntity> findModuleAdmin(int mark, String id, List<String> moduleAuthorize,
            List<String> moduleUrlAddressAuthorize);
    
    void getParentModule(List<ModuleEntity> data, Map<String, ModuleEntity> moduleEntityMap);
    
    /**
     * 通过urlAddressList找id
     *
     */
    List<ModuleEntity> getListByUrlAddress(List<String> ids, List<String> urlAddressList);
    
    /**
     * 功能发布app pc菜单名称列表
     *
     */
    ModuleNameVO getModuleNameList(String visualId);
    
    /**
     * 获取表单关联的菜单数据列表
     *
     * @return ignore
     */
    List<ModuleSelectorVo> getFormMenuList(ModulePagination page);
    
    /**
     * 获取应用菜单列表
     *
     * @param type      3代表表单
     * @param webType   页面类型（1、纯表单，2、表单加列表，4、数据视图）
     * @param categorys 菜单类型（web，app）
     */
    List<MenuSelectAllVO> getSystemMenu(Integer type, List<Integer> webType, List<String> categorys);
    
    /**
     * 根据参数查询菜单分页数据
     *
     */
    List<ModuleSelectorVo> getPageList(ModulePagination pagination);
    
    void setAutoEnCode(ModuleEntity entity);
}
