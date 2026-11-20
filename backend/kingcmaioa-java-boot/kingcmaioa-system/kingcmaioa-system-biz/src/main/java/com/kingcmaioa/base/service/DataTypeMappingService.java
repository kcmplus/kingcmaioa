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

import com.kingcmaioa.base.entity.DataTypeMappingEntity;
import com.kingcmaioa.base.model.mapping.DataTypeMappingPage;

import java.util.List;

/**
 * 控件映射Service
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.1.0
 * @copyright 高玥贸易有限公司
 * @date 2026-03-19
 */
public interface DataTypeMappingService extends SuperService<DataTypeMappingEntity> {
    
    /**
     * 列表
     */
    List<DataTypeMappingEntity> getList(DataTypeMappingPage mappingPage);
    
    List<DataTypeMappingEntity> getListAll();
    
    /**
     * 新建
     *
     * @param entity 实体
     */
    boolean create(DataTypeMappingEntity entity);
    
    /**
     * 修改
     *
     * @param entity 实体
     */
    boolean update(String id, DataTypeMappingEntity entity);
    
    /**
     * 删除
     *
     * @param id 主键
     */
    boolean delete(String id);
    
    /**
     * 获取详情
     *
     * @param id 主键
     */
    DataTypeMappingEntity getInfo(String id);
}
