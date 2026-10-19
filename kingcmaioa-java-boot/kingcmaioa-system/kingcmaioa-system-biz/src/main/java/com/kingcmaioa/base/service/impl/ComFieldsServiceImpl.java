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
package com.kingcmaioa.base.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.entity.ComFieldsEntity;
import com.kingcmaioa.base.mapper.BaseComFieldsMapper;
import com.kingcmaioa.base.model.comfields.ComFieldsListPage;
import com.kingcmaioa.base.service.ComFieldsService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/12 15:31
 */
@Service
public class ComFieldsServiceImpl extends SuperServiceImpl<BaseComFieldsMapper, ComFieldsEntity>
        implements ComFieldsService {
    
    @Override
    public List<ComFieldsEntity> getList(ComFieldsListPage page) {
        QueryWrapper<ComFieldsEntity> queryWrapper = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(page.getCategory())) {
            queryWrapper.lambda().eq(ComFieldsEntity::getCategory, page.getCategory());
        }
        if (StringUtil.isNotEmpty(page.getKeyword())) {
            queryWrapper.lambda().and(t -> {
                t.like(ComFieldsEntity::getField, page.getKeyword())
                        .or()
                        .like(ComFieldsEntity::getFieldName, page.getKeyword())
                        .or()
                        .like(ComFieldsEntity::getDataType, page.getKeyword());
            });
        }
        queryWrapper.lambda()
                .orderByAsc(ComFieldsEntity::getType)
                .orderByAsc(ComFieldsEntity::getSortCode)
                .orderByAsc(ComFieldsEntity::getCreatorTime);
        return this.list(queryWrapper);
    }
    
    @Override
    public ComFieldsEntity getInfo(String id) {
        QueryWrapper<ComFieldsEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ComFieldsEntity::getId, id);
        return this.getOne(queryWrapper);
    }
    
    @Override
    public boolean isExistByFullName(String fullName, String id) {
        QueryWrapper<ComFieldsEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ComFieldsEntity::getFieldName, fullName);
        if (!StringUtil.isEmpty(id)) {
            queryWrapper.lambda().ne(ComFieldsEntity::getId, id);
        }
        return this.count(queryWrapper) > 0;
    }
    
    @Override
    public void create(ComFieldsEntity entity) {
        entity.setId(RandomUtil.uuId());
        entity.setCreatorTime(new Date());
        entity.setCreatorUserId(UserProvider.getUser().getUserId());
        entity.setEnabledMark(1);
        entity.setType(2);
        this.save(entity);
    }
    
    @Override
    public boolean update(String id, ComFieldsEntity entity) {
        entity.setId(id);
        entity.setLastModifyTime(new Date());
        entity.setLastModifyUserId(UserProvider.getUser().getUserId());
        return this.updateById(entity);
    }
    
    @Override
    public void delete(ComFieldsEntity entity) {
        if (entity != null) {
            this.removeById(entity.getId());
        }
    }
    
}
