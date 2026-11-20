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
package com.kingcmaioa.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.WorkLogEntity;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 工作日志
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-26 上午9:18
 */
@Mapper
public interface WorkLogMapper extends SuperMapper<WorkLogEntity> {
    
    default List<WorkLogEntity> getSendList(Pagination pageModel) {
        QueryWrapper<WorkLogEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WorkLogEntity::getCreatorUserId, UserProvider.getUser().getUserId());
        //app搜索
        if (StringUtil.isNotEmpty(pageModel.getKeyword())) {
            queryWrapper.lambda().like(WorkLogEntity::getTitle, pageModel.getKeyword());
        }
        //排序
        if (StringUtils.isEmpty(pageModel.getSidx())) {
            queryWrapper.lambda().orderByDesc(WorkLogEntity::getCreatorTime);
        } else {
            queryWrapper = "ASC".equalsIgnoreCase(pageModel.getSort()) ? queryWrapper.orderByAsc(pageModel.getSidx())
                    : queryWrapper.orderByDesc(pageModel.getSidx());
        }
        Page<WorkLogEntity> page = new Page<>(pageModel.getCurrentPage(), pageModel.getPageSize());
        IPage<WorkLogEntity> iPage = this.selectPage(page, queryWrapper);
        return pageModel.setData(iPage.getRecords(), page.getTotal());
    }
    
    default List<WorkLogEntity> getReceiveList(Pagination pageModel) {
        QueryWrapper<WorkLogEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().like(WorkLogEntity::getToUserId, UserProvider.getUser().getUserId());
        //app搜索
        if (StringUtil.isNotEmpty(pageModel.getKeyword())) {
            queryWrapper.lambda().like(WorkLogEntity::getTitle, pageModel.getKeyword());
        }
        //排序
        if (StringUtils.isEmpty(pageModel.getSidx())) {
            queryWrapper.lambda().orderByDesc(WorkLogEntity::getCreatorTime);
        } else {
            queryWrapper = "ASC".equalsIgnoreCase(pageModel.getSort()) ? queryWrapper.orderByAsc(pageModel.getSidx())
                    : queryWrapper.orderByDesc(pageModel.getSidx());
        }
        Page<WorkLogEntity> page = new Page<>(pageModel.getCurrentPage(), pageModel.getPageSize());
        IPage<WorkLogEntity> iPage = this.selectPage(page, queryWrapper);
        return pageModel.setData(iPage.getRecords(), page.getTotal());
    }
    
    default WorkLogEntity getInfo(String id) {
        QueryWrapper<WorkLogEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WorkLogEntity::getId, id);
        return this.selectOne(queryWrapper);
    }
    
}
