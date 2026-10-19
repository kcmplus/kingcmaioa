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
package com.kingcmaioa.visualdata.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.druid.util.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.visualdata.entity.VisualCategoryEntity;
import com.kingcmaioa.visualdata.mapper.VisualCategoryMapper;
import com.kingcmaioa.visualdata.model.visual.VisualPaginationModel;
import com.kingcmaioa.visualdata.service.VisualCategoryService;
import com.kingcmaioa.visualdata.service.VisualService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 大屏分类
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024年6月15日
 */
@Service
@RequiredArgsConstructor
public class VisualCategoryServiceImpl extends SuperServiceImpl<VisualCategoryMapper, VisualCategoryEntity>
        implements VisualCategoryService {
    
    private final VisualService visualService;
    
    @Override
    public List getList(VisualPaginationModel pagination, boolean isPage) {
        QueryWrapper<VisualCategoryEntity> queryWrapper = new QueryWrapper<>();
        if (ObjectUtil.isNotEmpty(pagination.getCategoryValue())) {
            queryWrapper.lambda().like(VisualCategoryEntity::getCategoryKey, pagination.getCategoryValue());
        }
        queryWrapper.lambda().eq(VisualCategoryEntity::getSystemId, visualService.getSystemIdByReq());
        queryWrapper.lambda().orderByAsc(VisualCategoryEntity::getCategoryKey);
        if (isPage) {
            Page<VisualCategoryEntity> page = new Page<>(pagination.getCurrent(), pagination.getSize());
            Page<VisualCategoryEntity> iPages = this.page(page, queryWrapper);
            return pagination.setData(iPages);
        }
        return this.list(queryWrapper);
    }
    
    @Override
    public List<VisualCategoryEntity> getList() {
        QueryWrapper<VisualCategoryEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(VisualCategoryEntity::getSystemId, visualService.getSystemIdByReq());
        return this.list(queryWrapper);
    }
    
    @Override
    public boolean isExistByValue(String value, String id, String systemId) {
        QueryWrapper<VisualCategoryEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(VisualCategoryEntity::getCategoryValue, value);
        if (!StringUtils.isEmpty(id)) {
            queryWrapper.lambda().ne(VisualCategoryEntity::getId, id);
        }
        if (!StringUtils.isEmpty(systemId)) {
            queryWrapper.lambda().eq(VisualCategoryEntity::getSystemId, systemId);
        }
        return this.count(queryWrapper) > 0;
    }
    
    @Override
    public VisualCategoryEntity getInfo(String id) {
        QueryWrapper<VisualCategoryEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(VisualCategoryEntity::getId, id);
        return this.getOne(queryWrapper);
    }
    
    @Override
    public void create(VisualCategoryEntity entity) {
        entity.setSystemId(visualService.getSystemIdByReq());
        this.creUpdateCheck(entity, true);
        entity.setId(RandomUtil.uuId());
        this.save(entity);
    }
    
    @Override
    public boolean update(String id, VisualCategoryEntity entity) {
        entity.setSystemId(visualService.getSystemIdByReq());
        this.creUpdateCheck(entity, true);
        entity.setId(id);
        return this.updateById(entity);
    }
    
    @Override
    public void delete(VisualCategoryEntity entity) {
        if (entity != null) {
            this.removeById(entity.getId());
        }
    }
    
    public void creUpdateCheck(VisualCategoryEntity entity, Boolean fullNameCheck) {
        String title = entity.getCategoryKey();
        String systemId = entity.getSystemId();
        
        // 名称长度验证（假设长度限制为80）
        if (StringUtil.isNotEmpty(title) && title.length() > 80) {
            throw new DataException(MsgCode.EXIST005.get());
        }
        
        // 动态构建查询条件
        LambdaQueryWrapper<VisualCategoryEntity> queryWrapper = new LambdaQueryWrapper<>();
        if (Boolean.TRUE.equals(fullNameCheck)) {
            queryWrapper.eq(VisualCategoryEntity::getCategoryKey, title)
                    .eq(VisualCategoryEntity::getSystemId, systemId);
            List<VisualCategoryEntity> list = this.list(queryWrapper);
            if (!list.isEmpty()) {
                if (StringUtil.isNotEmpty(entity.getId()) && list.get(0).getId().equals(entity.getId())) {
                    return;
                }
                throw new DataException(MsgCode.EXIST003.get());
            }
        }
    }
    
    @Override
    public List<VisualCategoryEntity> getListBySystemId(String systemId) {
        QueryWrapper<VisualCategoryEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(VisualCategoryEntity::getSystemId, systemId);
        return this.list(queryWrapper);
    }
    
    @Override
    public void deleteBySystemId(String systemId) {
        QueryWrapper<VisualCategoryEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(VisualCategoryEntity::getSystemId, systemId);
        this.baseMapper.deleteByIds(this.list(queryWrapper));
    }
}
