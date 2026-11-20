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

import cn.hutool.core.text.StrPool;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.visualdata.entity.VisualMapEntity;
import com.kingcmaioa.visualdata.mapper.VisualMapMapper;
import com.kingcmaioa.visualdata.model.visual.VisualPaginationModel;
import com.kingcmaioa.visualdata.service.VisualMapService;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * 大屏地图配置
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024年6月15日
 */
@Service
public class VisualMapServiceImpl extends SuperServiceImpl<VisualMapMapper, VisualMapEntity>
        implements VisualMapService {
    
    @Override
    public List<VisualMapEntity> getList(VisualPaginationModel pagination) {
        return getListWithColnums(pagination);
    }
    
    @Override
    public List<VisualMapEntity> getListWithColnums(VisualPaginationModel pagination,
            SFunction<VisualMapEntity, ?>... columns) {
        if (StringUtil.isEmpty(pagination.getParentId())) {
            return Collections.emptyList();
        }
        QueryWrapper<VisualMapEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .select(columns)
                .eq(VisualMapEntity::getParentId, pagination.getParentId())
                .orderByAsc(VisualMapEntity::getId);
        if (ObjectUtil.isNotEmpty(pagination.getName())) {
            queryWrapper.lambda().like(VisualMapEntity::getName, pagination.getName());
        }
        return this.list(queryWrapper);
    }
    
    @Override
    public VisualMapEntity getInfo(String id) {
        if (StringUtil.isEmpty(id)) {
            return null;
        }
        QueryWrapper<VisualMapEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(VisualMapEntity::getId, id);
        return this.getOne(queryWrapper);
    }
    
    @Override
    public void create(VisualMapEntity entity) {
        entity.setId(RandomUtil.uuId());
        VisualMapEntity parent = getByCode(entity.getCode());
        Assert.isNull(parent, MsgCode.EXIST002::get);
        parent = getInfo(entity.getParentId());
        if (parent != null) {
            entity.setParentCode(parent.getCode());
            entity.setAncestors(parent.getAncestors() + StrPool.COMMA + parent.getCode());
        }
        this.save(entity);
    }
    
    @Override
    public boolean update(String id, VisualMapEntity entity) {
        VisualMapEntity parent = getByCode(entity.getCode());
        Assert.isTrue(parent == null || Objects.equals(parent.getId(), id), MsgCode.EXIST002::get);
        entity.setId(id);
        return this.updateById(entity);
    }
    
    @Override
    public void delete(VisualMapEntity entity) {
        if (entity != null) {
            this.removeById(entity.getId());
        }
    }
    
    @Override
    public boolean hasChild(String id) {
        if (StringUtil.isEmpty(id)) {
            return false;
        }
        QueryWrapper<VisualMapEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(VisualMapEntity::getParentId, id);
        return this.exists(queryWrapper);
    }
    
    private VisualMapEntity getByCode(String code) {
        if (StringUtil.isNotEmpty(code)) {
            QueryWrapper<VisualMapEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().eq(VisualMapEntity::getCode, code);
            return getBaseMapper().selectOne(queryWrapper);
        }
        return null;
    }
}
