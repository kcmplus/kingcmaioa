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

import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.permission.entity.OrganizeEntity;
import com.kingcmaioa.permission.model.organize.OrganizeListVO;
import com.kingcmaioa.permission.model.organize.OrganizePagination;

import java.util.List;
import java.util.Map;

/**
 * 组织机构
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-26 上午9:18
 */
public interface OrganizeService extends SuperService<OrganizeEntity> {
    
    /**
     * 组织异步列表
     *
     */
    List<OrganizeEntity> getList(OrganizePagination pagination);
    
    /**
     * 列表
     *
     */
    List<OrganizeEntity> getList(boolean filterEnabledMark);
    
    /**
     * 列表
     *
     */
    List<OrganizeEntity> getList(String keyword, boolean filterEnabledMark);
    
    /**
     * 验证名称 原来是，同级下不同类型可以重名，改成同级下所有类型都不能重名
     *
     * @param isCheck  组织名称是否不分级判断
     * @param isFilter 是否需要过滤id
     */
    boolean isExistByFullName(OrganizeEntity entity, boolean isCheck, boolean isFilter);
    
    /**
     * 验证编码
     *
     */
    boolean isExistByEnCode(String enCode, String id);
    
    /**
     * 创建
     *
     * @param entity 实体对象
     */
    void create(OrganizeEntity entity);
    
    /**
     * 更新
     *
     * @param id     主键值
     * @param entity 实体对象
     */
    boolean update(String id, OrganizeEntity entity);
    
    /**
     * 信息
     *
     * @param id 主键值
     */
    OrganizeEntity getInfo(String id);
    
    /**
     * 删除
     *
     * @param orgId 实体对象
     */
    List<OrganizeEntity> delete(String orgId);
    
    /**
     * 验证层级
     *
     * @param entity 实体对象
     */
    boolean checkLevel(OrganizeEntity entity);
    
    /**
     * 验证下级组织类型
     *
     * @param entity 实体对象
     */
    boolean checkOrgType(OrganizeEntity entity);
    
    /**
     * 获取所有组织全路径名称
     *
     */
    Map<String, Object> getAllOrgsTreeName();
    
    Map<String, String> getAllOrgsTreeName(boolean enabledMark);
    
    /**
     * 根据id获取列表
     *
     */
    List<OrganizeEntity> getListAll(List<String> idAll, String keyWord);
    
    /**
     * 根据id获取列表
     *
     */
    List<OrganizeEntity> getListByIds(List<String> idList);
    
    /**
     * 获取全部父级组织
     *
     */
    List<OrganizeEntity> getParentList(String parentId);
    
    /**
     *
     */
    List<OrganizeEntity> getListByParentIds(List<String> idList);
    
    /**
     * 设置组织的树形id和名称
     *
     */
    void setOrgTreeIdAndName(OrganizeEntity entity);
    
    /**
     * 列表
     *
     */
    List<OrganizeEntity> getDepsByParentId(String id);
    
    /**
     * 获取组织信息
     *
     * @return OrgId, OrgEntity
     */
    Map<String, OrganizeEntity> getOrgMaps(String keyword, boolean filterEnabledMark, String category,
            SFunction<OrganizeEntity, ?>... columns);
    
    /**
     * 获取组织信息
     *
     * @return OrgId, OrgEntity
     */
    Map<String, OrganizeEntity> getOrgMapsAll(SFunction<OrganizeEntity, ?>... columns);
    
    /**
     * 列表
     *
     * @param fullName 组织名称
     */
    OrganizeEntity getInfoByFullName(String fullName);
    
    /**
     * 获取部门名列表
     *
     */
    List<OrganizeEntity> getOrgEntityList(List<String> idList, Boolean enable);
    
    /**
     * 全部组织（id : name）
     *
     */
    Map<String, Object> getOrgMap();
    
    /**
     * 全部组织（Encode/name : id）
     *
     */
    Map<String, Object> getOrgEncodeAndName(String category);
    
    /**
     * 全部组织（name : id）
     *
     */
    Map<String, Object> getOrgNameAndId(String category);
    
    /**
     * 通过名称查询id
     *
     * @param fullName 名称
     */
    OrganizeEntity getByFullName(String fullName);
    
    /**
     * 获取父级id
     *
     * @param organizeId           组织id
     * @param organizeParentIdList 父级id集合
     */
    void getOrganizeIdTree(String organizeId, List<String> organizeParentIdList);
    
    /**
     * 获取父级组织id
     *
     */
    String getOrganizeIdTree(OrganizeEntity entity);
    
    /**
     * 获取父级id
     *
     * @param organizeId           组织id
     * @param organizeParentIdList 父级id集合
     */
    void getOrganizeId(String organizeId, List<OrganizeEntity> organizeParentIdList);
    
    /**
     * 判断是否允许删除
     *
     * @param orgId 主键值
     */
    String allowDelete(String orgId);
    
    /**
     * 获取名称
     *
     */
    List<OrganizeEntity> getOrganizeName(List<String> id);
    
    /**
     * 获取名称
     *
     */
    Map<String, OrganizeEntity> getOrganizeName(List<String> id, String keyword, boolean filterEnabledMark,
            String category);
    
    /**
     * 获取所有当前用户的组织及子组织
     *
     */
    List<String> getUnderOrganizations(String organizeId, boolean filterEnabledMark);
    
    /**
     * 获取所有当前用户的组织及子组织 (有分级权限验证)
     *
     */
    List<String> getUnderOrganizationss(String organizeId);
    
    /**
     * 通过id判断是否有子集
     *
     * @param id 主键
     */
    List<OrganizeEntity> getListByParentId(String id);
    
    /**
     * 获取用户所有所在组织
     *
     * @return 组织对象集合
     */
    List<OrganizeEntity> getAllOrgByUserId(String userId);
    
    /**
     * 通过组织id树获取名称
     *
     * @param idNameMaps 预先获取的组织ID名称映射
     * @param orgIdTree  组织id树
     * @param regex      分隔符
     * @return 组织对象集合
     */
    String getFullNameByOrgIdTree(Map<String, String> idNameMaps, String orgIdTree, String regex);
    
    /**
     * 获取顶级组织
     *
     */
    List<OrganizeEntity> getOrganizeByParentId(String parentId);
    
    /**
     * 查询用户的所属公司下的部门
     *
     */
    List<OrganizeEntity> getDepartmentAll(String organizeId);
    
    /**
     * 获取所在公司
     *
     */
    OrganizeEntity getOrganizeCompany(String organizeId);
    
    /**
     * 获取所在公司下部门
     *
     */
    List<OrganizeEntity> getOrganizeDepartmentAll(String organize, List<OrganizeEntity> list);
    
    /**
     * 获取组织id树
     *
     */
    List<String> getOrgIdTree(OrganizeEntity entity);
    
    /**
     * 向上递归取组织id
     *
     */
    List<String> upWardRecursion(List<String> orgIDs, String orgID);
    
    /**
     * 获取名称及id组成map
     *
     */
    Map<String, String> getInfoList();
    
    /**
     * 组织自定义范围回显
     *
     */
    List<OrganizeListVO> selectedList(List<String> idStrList);
    
    /**
     * 组织范围下拉
     *
     */
    List<OrganizeEntity> organizeCondition(List<String> idStrList);
    
    /**
     * ids列表字符串获取名称（当前组织）
     *
     */
    String getNameByIdStr(String idStr);
    
    /**
     * 获取子孙组织
     *
     */
    List<OrganizeEntity> getProgeny(List<String> idList, Integer enabledMark);
    
    OrganizeEntity getInfoByFullNameAndParentId(String parentId, String fullName);
}
