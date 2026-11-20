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
package com.kingcmaioa.permission.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.permission.entity.ActionEntity;
import com.kingcmaioa.permission.mapper.ActionMapper;
import com.kingcmaioa.permission.model.action.ActionPagination;
import com.kingcmaioa.permission.service.ActionService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ActionServiceImpl extends SuperServiceImpl<ActionMapper, ActionEntity> implements ActionService {
    
    @Override
    public Boolean insertOrUpdate(ActionEntity actionEntity) {
        if (actionEntity.getType() == null || actionEntity.getId() == null) {
            //新建是自定义
            actionEntity.setType(1);
        }
        //判重
        LambdaQueryWrapper<ActionEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ActionEntity::getEnCode, actionEntity.getEnCode());
        ActionEntity one = this.getOne(queryWrapper);
        if (BeanUtil.isNotEmpty(one) && !actionEntity.getId().equals(one.getId())) {
            return false;
        }
        return this.saveOrUpdate(actionEntity);
    }
    
    @Override
    public Boolean deleteById(String actionId) {
        ActionEntity byId = this.getById(actionId);
        if (byId == null) {
            return false;
        }
        return this.removeById(actionId);
    }
    
    @Override
    public List<ActionEntity> getActionList(ActionPagination actionPagination) {
        if (actionPagination == null) {
            return new ArrayList<>();
        }
        QueryWrapper<ActionEntity> queryWrapper = new QueryWrapper<>();
        String keyword = actionPagination.getKeyword();
        if (StringUtils.isNotBlank(keyword)) {
            queryWrapper.lambda()
                    .like(ActionEntity::getFullName, actionPagination.getKeyword())
                    .or()
                    .like(ActionEntity::getEnCode, actionPagination.getKeyword())
                    .or()
                    .like(ActionEntity::getDescription, actionPagination.getKeyword());
        }
        if (actionPagination.getType() != null) {
            queryWrapper.lambda().eq(ActionEntity::getType, actionPagination.getType());
        }
        queryWrapper.lambda().orderByAsc(ActionEntity::getId);
        Page<ActionEntity> page = new Page<>(actionPagination.getCurrentPage(), actionPagination.getPageSize());
        Page<ActionEntity> actionEntityPage = this.page(page, queryWrapper);
        return actionPagination.setData(actionEntityPage.getRecords(), page.getTotal());
        
    }
}
