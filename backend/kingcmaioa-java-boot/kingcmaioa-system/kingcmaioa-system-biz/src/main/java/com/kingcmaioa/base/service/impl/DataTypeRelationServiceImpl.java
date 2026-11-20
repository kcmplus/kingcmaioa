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

import com.kingcmaioa.base.entity.DataTypeRelationEntity;
import com.kingcmaioa.base.mapper.DataTypeRelationMapper;
import com.kingcmaioa.base.model.relation.DataTypeRelationPage;
import com.kingcmaioa.base.service.DataBaseService;
import com.kingcmaioa.base.service.DataTypeRelationService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 数据库字段类型映射ServiceImpl
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.1.0
 * @copyright 高玥贸易有限公司
 * @date 2026-03-18
 */
@Service
@RequiredArgsConstructor
public class DataTypeRelationServiceImpl extends SuperServiceImpl<DataTypeRelationMapper, DataTypeRelationEntity>
        implements DataTypeRelationService {
    
    private final DataBaseService dataBaseService;
    
    @Override
    public List<DataTypeRelationEntity> getList(DataTypeRelationPage dataTypeRelationPage) {
        return this.baseMapper.getList(dataTypeRelationPage);
    }
    
    @Override
    public boolean create(DataTypeRelationEntity entity) {
        if (StringUtil.isEmpty(entity.getId())) {
            entity.setId(RandomUtil.uuId());
        }
        entity.setType(2);
        boolean flag = this.save(entity);
        dataBaseService.createReids();
        return flag;
    }
    
    @Override
    public boolean update(String id, DataTypeRelationEntity entity) {
        boolean flag = this.updateById(entity);
        dataBaseService.createReids();
        return flag;
    }
    
    @Override
    public boolean delete(String id) {
        boolean flag = this.removeById(id);
        dataBaseService.createReids();
        return flag;
    }
    
    @Override
    public DataTypeRelationEntity getInfo(String id) {
        return this.getById(id);
    }
    
    @Override
    public boolean existByEncode(String id, String enCode, String baseId) {
        return this.baseMapper.existByEncode(id, enCode, baseId);
    }
    
}
