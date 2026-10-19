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

import com.kingcmaioa.base.entity.DataInterfaceEntity;
import com.kingcmaioa.base.mapper.DataInterfaceMapper;
import com.kingcmaioa.base.model.datainterface.PaginationDataInterface;
import com.kingcmaioa.base.service.DataInterfaceService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.exception.DataException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/12 15:31
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class DataInterfaceServiceImpl extends SuperServiceImpl<DataInterfaceMapper, DataInterfaceEntity>
        implements DataInterfaceService {
    
    @Override
    public List<DataInterfaceEntity> getList(PaginationDataInterface pagination, Integer isSelector) {
        return this.baseMapper.getList(pagination, isSelector);
    }
    
    @Override
    public List<DataInterfaceEntity> getList(boolean enabled) {
        return this.baseMapper.getList(enabled);
    }
    
    @Override
    public List<DataInterfaceEntity> getList(List<String> ids) {
        return this.baseMapper.getList(ids);
    }
    
    @Override
    public DataInterfaceEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public void create(DataInterfaceEntity entity) {
        this.baseMapper.create(entity);
    }
    
    @Override
    public boolean update(DataInterfaceEntity entity, String id) throws DataException {
        return this.baseMapper.update(entity, id);
    }
    
    @Override
    public void delete(DataInterfaceEntity entity) {
        this.baseMapper.deleteById(entity.getId());
    }
    
    @Override
    public boolean isExistByFullNameOrEnCode(String id, String fullName, String enCode) {
        return this.baseMapper.isExistByFullNameOrEnCode(id, fullName, enCode);
    }
}
