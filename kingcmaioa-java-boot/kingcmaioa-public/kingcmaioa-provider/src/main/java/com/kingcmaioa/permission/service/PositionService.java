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
import com.kingcmaioa.permission.entity.PositionEntity;
import com.kingcmaioa.permission.model.permission.PermissionModel;
import com.kingcmaioa.permission.model.position.PosConModel;
import com.kingcmaioa.permission.model.position.PositionListVO;
import com.kingcmaioa.permission.model.position.PositionPagination;

import java.util.List;
import java.util.Map;

/**
 * 岗位信息
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-26 上午9:18
 */
public interface PositionService extends SuperService<PositionEntity> {
    
    /**
     * 查询岗位列表
     *
     */
    List<PositionEntity> getList(PositionPagination pagination);
    
    /**
     * 列表
     *
     */
    List<PositionEntity> getList(boolean filterEnabledMark);
    
    /**
     * 验证名称
     *
     * @param isFilter 是否过滤
     */
    boolean isExistByFullName(PositionEntity entity, boolean isFilter);
    
    /**
     * 验证编码
     *
     */
    Boolean isExistByEnCode(String enCode, String id);
    
    /**
     * 创建
     *
     * @param entity 实体对象
     */
    void create(PositionEntity entity);
    
    /**
     * 更新
     *
     * @param id     主键值
     * @param entity 实体对象
     */
    boolean update(String id, PositionEntity entity);
    
    /**
     * 信息
     *
     * @param id 主键值
     */
    PositionEntity getInfo(String id);
    
    /**
     * 删除
     *
     * @param entity 实体对象
     */
    void delete(PositionEntity entity);
    
    /**
     * 通过组织删除岗位，前提是验证过岗位未绑定其他数据
     *
     * @param orgId 实体对象
     */
    void deleteByOrgId(String orgId);
    
    /**
     * 验证岗位层级
     *
     */
    boolean checkLevel(PositionEntity entity);
    
    /**
     * 递归获取所有父级（层级）
     *
     */
    List<PositionEntity> getParentList(String parentId);
    
    /**
     * 获取下级岗位
     *
     */
    List<PositionEntity> getByParentId(String parentId);
    
    /**
     * 根据组织id查询所有岗位
     *
     */
    List<PositionEntity> getListByOrgIds(List<String> orgIds);
    
    /**
     * 根据组织id获取一级岗位
     *
     */
    List<PositionEntity> getListByOrgIdOneLevel(List<String> orgIds);
    
    /**
     * 获取全部下级
     *
     */
    List<PositionEntity> getAllChild(String id);
    
    /**
     * 岗位名列表（在线开发）
     *
     */
    List<PositionEntity> getPosList(List<String> idList);
    
    List<PositionEntity> getListByIds(List<String> idList);
    
    /**
     * 根据id查询岗位列表
     *
     */
    List<PositionEntity> getListByIds(Pagination pagination, List<String> idList);
    
    Map<String, String> getPosMap();
    
    Map<String, String> getPosFullNameMap();
    
    Map<String, Object> getPosEncodeAndName();
    
    Map<String, Object> getPosEncodeAndName(boolean enabledMark);
    
    /**
     * 上移
     *
     * @param id 主键值
     */
    boolean first(String id);
    
    /**
     * 下移
     *
     * @param id 主键值
     */
    boolean next(String id);
    
    /**
     * 获取名称
     *
     */
    List<PositionEntity> getPositionName(List<String> id, boolean filterEnabledMark);
    
    /**
     * 获取名称
     *
     */
    List<PositionEntity> getPositionName(List<String> id, String keyword);
    
    /**
     * 获取岗位列表
     *
     * @param organizeIds 组织id
     */
    List<PositionEntity> getListByOrganizeId(List<String> organizeIds, boolean enabledMark);
    
    /**
     * 获取用户组织底下所有的岗位
     *
     */
    List<PositionEntity> getListByOrgIdAndUserId(String organizeId, String userId);
    
    /**
     * 通过名称获取岗位列表
     *
     * @param fullName 岗位名称
     * @param enCode   编码
     */
    List<PositionEntity> getListByFullName(String fullName, String enCode);
    
    /**
     * 根据组织列表获取
     *
     */
    List<PermissionModel> getListByOrganizeIds(List<String> organizeIds, boolean needCode, boolean enabledMark);
    
    /**
     * 岗位自定义范围回显
     *
     */
    List<PositionListVO> selectedList(List<String> idStrList);
    
    /**
     * 岗位范围下拉
     *
     */
    List<PositionEntity> positionCondition(List<String> idStrList);
    
    /**
     * 根据责任人查询岗位
     *
     * @param userId 责任人id
     * @return 返回数据
     */
    List<PositionEntity> getListByDutyUser(String userId);
    
    /**
     * 根据父id集合查询子岗位信息
     *
     * @param collect 父岗位id集合
     * @return 返回数据
     */
    List<PositionEntity> getListByParentIds(List<String> collect);
    
    /**
     * 联动修改岗位约束
     *
     */
    void linkUpdate(String id, PosConModel posConModel);
    
    /**
     * ids列表字符串获取名称（当前岗位）
     *
     */
    String getNameByIdStr(String idStr);
    
    /**
     * 获取子孙岗位
     *
     */
    List<PositionEntity> getProgeny(List<String> idList, Integer enabledMark);
}
