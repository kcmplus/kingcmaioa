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
package com.kingcmaioa.onlinedev.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.onlinedev.entity.VisualLogEntity;
import com.kingcmaioa.onlinedev.model.log.VisualLogPage;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 数据日志mapper
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/8/27 18:22:40
 */
@Mapper
public interface VisualLogMapper extends SuperMapper<VisualLogEntity> {
    
    default List<VisualLogEntity> getList(VisualLogPage pagination) {
        QueryWrapper<VisualLogEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(VisualLogEntity::getModelId, pagination.getModelId());
        queryWrapper.lambda().eq(VisualLogEntity::getDataId, pagination.getDataId());
        //排序
        queryWrapper.lambda().orderByDesc(VisualLogEntity::getCreatorTime);
        Page<VisualLogEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<VisualLogEntity> iPage = this.selectPage(page, queryWrapper);
        return pagination.setData(iPage.getRecords(), iPage.getTotal());
    }
}
