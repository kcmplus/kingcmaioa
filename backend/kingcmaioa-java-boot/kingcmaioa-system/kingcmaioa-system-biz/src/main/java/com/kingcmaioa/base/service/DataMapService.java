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
import com.kingcmaioa.base.entity.VisualDataMapEntity;

import java.util.List;

/**
 * 大屏地图
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-26 上午9:18
 */
public interface DataMapService extends SuperService<VisualDataMapEntity> {
    
    /**
     * 获取大屏列表(分页)
     *
     * @param pagination 分页参数
     * @return ignore
     */
    List<VisualDataMapEntity> getList(Pagination pagination);
    
    /**
     * 获取大屏列表
     *
     * @return ignore
     */
    List<VisualDataMapEntity> getList();
    
    /**
     * 获取大屏基本信息
     *
     * @param id 主键
     * @return ignore
     */
    VisualDataMapEntity getInfo(String id);
    
    /**
     * 新增
     *
     * @param entity 实体
     */
    void create(VisualDataMapEntity entity);
    
    /**
     * 修改
     *
     * @param id     主键
     * @param entity 实体
     * @return ignore
     */
    boolean update(String id, VisualDataMapEntity entity);
    
    /**
     * 删除
     *
     * @param entity 实体
     */
    void delete(VisualDataMapEntity entity);
    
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
}
