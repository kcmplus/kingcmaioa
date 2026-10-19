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

import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.visualdata.entity.VisualMapEntity;
import com.kingcmaioa.visualdata.model.visual.VisualPaginationModel;

import java.util.List;

/**
 * 大屏地图配置
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024年6月15日
 */
public interface VisualMapService extends SuperService<VisualMapEntity> {
    
    /**
     * 列表
     *
     * @param pagination 条件
     */
    List<VisualMapEntity> getList(VisualPaginationModel pagination);
    
    /**
     * 列表
     *
     * @param pagination 条件
     * @param columns    筛选字段
     */
    List<VisualMapEntity> getListWithColnums(VisualPaginationModel pagination,
            SFunction<VisualMapEntity, ?>... columns);
    
    /**
     * 信息
     *
     * @param id 主键值
     */
    VisualMapEntity getInfo(String id);
    
    /**
     * 创建
     *
     * @param entity 实体对象
     */
    void create(VisualMapEntity entity);
    
    /**
     * 更新
     *
     * @param id     主键值
     * @param entity 实体对象
     */
    boolean update(String id, VisualMapEntity entity);
    
    /**
     * 删除
     *
     * @param entity 实体对象
     */
    void delete(VisualMapEntity entity);
    
    /**
     * 是否存在夏季
     */
    boolean hasChild(String id);
}
