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
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.entity.SystemEntity;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.base.service.SystemService;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.context.RequestContext;
import com.kingcmaioa.visualdata.entity.VisualConfigEntity;
import com.kingcmaioa.visualdata.entity.VisualEntity;
import com.kingcmaioa.visualdata.mapper.VisualMapper;
import com.kingcmaioa.visualdata.model.visual.VisualPaginationModel;
import com.kingcmaioa.visualdata.service.VisualConfigService;
import com.kingcmaioa.visualdata.service.VisualService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 大屏基本信息
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024年6月15日
 */
@Service
@RequiredArgsConstructor
public class VisualServiceImpl extends SuperServiceImpl<VisualMapper, VisualEntity> implements VisualService {
    
    private final VisualConfigService configService;
    
    private final SystemService systemService;
    
    @Override
    public List getList(VisualPaginationModel pagination) {
        QueryWrapper<VisualEntity> queryWrapper = new QueryWrapper<>();
        SystemEntity infoByEnCode = systemService.getInfoByEnCode(RequestContext.getAppCode());
        if (ObjectUtil.isNotEmpty(pagination.getTitle())) {
            queryWrapper.lambda().like(VisualEntity::getTitle, pagination.getTitle());
        }
        queryWrapper.lambda().eq(VisualEntity::getCategory, pagination.getCategory());
        queryWrapper.lambda().eq(VisualEntity::getSystemId, infoByEnCode.getId());
        queryWrapper.lambda().orderByDesc(VisualEntity::getCreateTime);
        Page<VisualEntity> page = new Page<>(pagination.getCurrent(), pagination.getSize());
        Page<VisualEntity> iPages = this.page(page, queryWrapper);
        return pagination.setData(iPages);
    }
    
    @Override
    public List<VisualEntity> getList() {
        SystemEntity infoByEnCode = systemService.getInfoByEnCode(RequestContext.getAppCode());
        QueryWrapper<VisualEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(VisualEntity::getSystemId, infoByEnCode.getId());
        queryWrapper.lambda().orderByDesc(VisualEntity::getCreateTime);
        
        return this.list(queryWrapper);
    }
    
    @Override
    public VisualEntity getInfo(String id) {
        QueryWrapper<VisualEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(VisualEntity::getId, id);
        return this.getOne(queryWrapper);
    }
    
    @Override
    public void create(VisualEntity entity, VisualConfigEntity configEntity) {
        getSystemId(entity);
        entity.setId(RandomUtil.uuId());
        entity.setCreateTime(new Date());
        entity.setUpdateUser(UserProvider.getLoginUserId());
        entity.setStatus(1);
        entity.setIsDeleted(0);
        this.creUpdateCheck(entity, true);
        this.save(entity);
        configEntity.setVisualId(entity.getId());
        configService.create(configEntity);
    }
    
    private void getSystemId(VisualEntity entity) {
        SystemEntity infoByEnCode = systemService.getInfoByEnCode(RequestContext.getAppCode());
        entity.setSystemId(infoByEnCode.getId());
    }
    
    @Override
    public String getSystemIdByReq() {
        SystemEntity infoByEnCode = systemService.getInfoByEnCode(RequestContext.getAppCode());
        return null == infoByEnCode.getId() ? "" : infoByEnCode.getId();
    }
    
    @Override
    public boolean update(String id, VisualEntity entity, VisualConfigEntity configEntity) {
        getSystemId(entity);
        entity.setId(id);
        entity.setUpdateTime(new Date());
        entity.setUpdateUser(UserProvider.getLoginUserId());
        this.creUpdateCheck(entity, true);
        boolean flag = this.updateById(entity);
        if (configEntity != null) {
            configService.update(configEntity.getId(), configEntity);
        }
        return flag;
    }
    
    @Override
    public void delete(VisualEntity entity) {
        if (entity != null) {
            this.removeById(entity.getId());
            VisualConfigEntity config = configService.getInfo(entity.getId());
            configService.delete(config);
        }
    }
    
    @Override
    public void createImport(VisualEntity entity, VisualConfigEntity configEntity) throws DataException {
        try {
            getSystemId(entity);
            this.creUpdateCheck(entity, true);
            entity.setId(RandomUtil.uuId());
            this.save(entity);
            configService.create(configEntity);
        } catch (Exception e) {
            throw new DataException(MsgCode.IMP003.get());
        }
        
    }
    
    @Override
    public void creUpdateCheck(VisualEntity entity, Boolean fullNameCheck) {
        String title = entity.getTitle();
        String systemId = entity.getSystemId();
        
        // 名称长度验证（假设长度限制为80）
        if (StringUtil.isNotEmpty(title) && title.length() > 80) {
            throw new DataException(MsgCode.EXIST005.get());
        }
        
        // 动态构建查询条件
        LambdaQueryWrapper<VisualEntity> queryWrapper = new LambdaQueryWrapper<>();
        if (Boolean.TRUE.equals(fullNameCheck)) {
            queryWrapper.eq(VisualEntity::getTitle, title).eq(VisualEntity::getSystemId, systemId);
            List<VisualEntity> list = this.list(queryWrapper);
            if (!list.isEmpty()) {
                if (StringUtil.isNotEmpty(entity.getId()) && list.get(0).getId().equals(entity.getId())) {
                    return;
                }
                throw new DataException(MsgCode.EXIST003.get());
            }
        }
    }
    
    @Override
    public List<VisualEntity> getListBySystemId(String systemId) {
        QueryWrapper<VisualEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(VisualEntity::getSystemId, systemId);
        queryWrapper.lambda().orderByDesc(VisualEntity::getCreateTime);
        
        return this.list(queryWrapper);
    }
}
