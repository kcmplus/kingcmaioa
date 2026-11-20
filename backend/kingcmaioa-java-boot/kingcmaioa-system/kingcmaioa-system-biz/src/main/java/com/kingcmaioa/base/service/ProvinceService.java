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

import com.kingcmaioa.base.entity.ProvinceEntity;
import com.kingcmaioa.base.model.province.PaginationProvince;

import java.util.List;

/**
 * 行政区划
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
public interface ProvinceService extends SuperService<ProvinceEntity> {
    
    /**
     * 验证名称
     *
     * @param fullName 名称
     * @param id       主键值
     * @return ignore
     */
    boolean isExistByFullName(String fullName, String id);
    
    /**
     * 验证编码
     *
     * @param enCode 编码
     * @param id     主键值
     * @return ignore
     */
    boolean isExistByEnCode(String enCode, String id);
    
    /**
     * 普通列表
     *
     * @param parentId 节点Id
     * @return ignore
     */
    List<ProvinceEntity> getList(String parentId);
    
    /**
     * 普通列表
     *
     * @param parentId 节点Id
     * @return ignore
     */
    List<ProvinceEntity> getList(String parentId, PaginationProvince page);
    
    /**
     * 普通列表
     *
     * @return ignore
     */
    List<ProvinceEntity> getAllList();
    
    /**
     * 省市区单条数据集合(代码生成器)
     *
     * @param proIdList 省市区id集合
     */
    List<ProvinceEntity> getProList(List<String> proIdList);
    
    /**
     * 地域名列表（在线开发）
     *
     * @return ignore
     */
    List<ProvinceEntity> getProListBytype(String type);
    
    /**
     * 信息
     *
     * @param id 主键值
     * @return ignore
     */
    ProvinceEntity getInfo(String id);
    
    /**
     * 信息
     *
     * @return ignore
     */
    ProvinceEntity getInfo(String fullName, List<String> parentId);
    
    /**
     * 删除
     *
     * @param entity 实体对象
     */
    void delete(ProvinceEntity entity);
    
    /**
     * 创建
     *
     * @param entity 实体对象
     */
    void create(ProvinceEntity entity);
    
    /**
     * 更新
     *
     * @param id     主键值
     * @param entity 实体对象
     * @return ignore
     */
    boolean update(String id, ProvinceEntity entity);
    
}
