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
package com.kingcmaioa.visualdata.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.visualdata.entity.VisualRecordEntity;
import com.kingcmaioa.visualdata.model.visual.VisualPaginationModel;

import java.util.List;

/**
 * 大屏数据集
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.5.0
 * @copyright 高玥贸易有限公司
 * @date 2023年7月7日
 */
public interface VisualRecordService extends SuperService<VisualRecordEntity> {
    
    /**
     * 列表
     *
     * @param pagination 条件
     */
    List<VisualRecordEntity> getList(VisualPaginationModel pagination);
    
    /**
     * 列表
     *
     */
    List<VisualRecordEntity> getList();
    
    /**
     * 信息
     *
     * @param id 主键值
     */
    VisualRecordEntity getInfo(String id);
    
    /**
     * 创建
     *
     * @param entity 实体对象
     */
    void create(VisualRecordEntity entity);
    
    /**
     * 更新
     *
     * @param id     主键值
     * @param entity 实体对象
     */
    boolean update(String id, VisualRecordEntity entity);
    
    /**
     * 删除
     *
     * @param entity 实体对象
     */
    void delete(VisualRecordEntity entity);
}
