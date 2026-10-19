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

import com.kingcmaioa.base.entity.DataSetRelationEntity;
import com.kingcmaioa.base.mapper.DataSetRelationMapper;
import com.kingcmaioa.base.model.dataset.DataForm;
import com.kingcmaioa.base.service.DataSetRelationService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 数据集关联
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2024/5/6 14:07:11
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class DataSetRelationServiceImpl extends SuperServiceImpl<DataSetRelationMapper, DataSetRelationEntity>
        implements DataSetRelationService {
    
    @Override
    public List<DataSetRelationEntity> getList(String interfaceId) {
        return this.baseMapper.getList(interfaceId);
    }
    
    @Override
    public boolean create(DataSetRelationEntity entity) {
        if (StringUtil.isEmpty(entity.getId())) {
            entity.setId(RandomUtil.uuId());
        }
        return this.save(entity);
    }
    
    @Override
    public boolean update(String id, DataSetRelationEntity entity) {
        entity.setId(id);
        return this.updateById(entity);
    }
    
    @Override
    public boolean delete(String id) {
        return this.removeById(id);
    }
    
    @Override
    public List<String> getListByObjectId(String objectId) {
        return this.baseMapper.getListByObjectId(objectId)
                .stream()
                .map(DataSetRelationEntity::getInterfaceId)
                .collect(Collectors.toList());
    }
    
    @Override
    public void saveRelation(DataForm form) {
        this.baseMapper.saveRelation(form.getList(), form.getObjectId(), form.getObjectType());
    }
}
