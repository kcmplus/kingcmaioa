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

import com.kingcmaioa.base.entity.DataBaseEntity;
import com.kingcmaioa.base.entity.DataTypeEntity;
import com.kingcmaioa.base.entity.DataTypeRelationEntity;
import com.kingcmaioa.base.mapper.DataBaseMapper;
import com.kingcmaioa.base.mapper.DataTypeMapper;
import com.kingcmaioa.base.mapper.DataTypeRelationMapper;
import com.kingcmaioa.base.service.DataBaseService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.GlobalConst;
import com.kingcmaioa.consts.ProjectEventConst;
import com.kingcmaioa.metadata.constant.BaseTypeConst;
import com.kingcmaioa.metadata.model.CustomerDtInterface;
import com.kingcmaioa.metadata.model.DbBaseNew;
import com.kingcmaioa.module.ProjectEventBuilder;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.PublishEventUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TenantHolder;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 数据库管理ServiceImpl
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.1.0
 * @copyright 高玥贸易有限公司
 * @date 2026-03-18
 */
@Service
@AllArgsConstructor
public class DataBaseServiceImpl extends SuperServiceImpl<DataBaseMapper, DataBaseEntity> implements DataBaseService {
    
    private final ConfigValueUtil configValueUtil;
    
    private final DataTypeRelationMapper dataTypeRelationMapper;
    
    private final DataTypeMapper dataTypeMapper;
    
    @Override
    public List<DataBaseEntity> getList() {
        return this.baseMapper.getList();
    }
    
    @Override
    public boolean create(DataBaseEntity entity) {
        if (StringUtil.isEmpty(entity.getId())) {
            entity.setId(RandomUtil.uuId());
        }
        entity.setType(2);
        boolean flag = this.save(entity);
        createReids();
        return flag;
    }
    
    @Override
    public boolean update(String id, DataBaseEntity entity) {
        boolean flag = this.updateById(entity);
        createReids();
        return flag;
    }
    
    @Override
    public boolean delete(String id) {
        boolean flag = this.removeById(id);
        createReids();
        return flag;
    }
    
    @Override
    public DataBaseEntity getInfo(String id) {
        return this.getById(id);
    }
    
    @Override
    public boolean existByDbType(String id, String dbType) {
        return this.baseMapper.existByDbType(id, dbType);
    }
    
    @Override
    public String dbBase() {
        List<DbBaseNew> list = new ArrayList<>();
        // 组装数据
        List<DataBaseEntity> dbList = this.baseMapper.getListAll();
        List<DataTypeEntity> typeList = this.dataTypeMapper.getListAll();
        List<DataTypeRelationEntity> relationList = dataTypeRelationMapper.getListAll();
        for (DataBaseEntity item : dbList) {
            DbBaseNew dbBaseNew = DbBaseNew.getByKingcmaioaDbEncode(item.getDbType());
            dbBaseNew.setKingcmaioaDbEncode(item.getDbType());
            dbBaseNew.setDriver(item.getDbDrive());
            dbBaseNew.setDefaultPrepareUrl(item.getDbUrl());
            
            List<DataTypeRelationEntity> dbFileds = relationList.stream()
                    .filter(t -> StringUtil.isNotEmpty(t.getBaseId()) && t.getBaseId().equals(item.getId()))
                    .collect(Collectors.toList());
            Map<String, CustomerDtInterface> currentBase = new HashMap<>();
            Map<String, CustomerDtInterface> baseCurrent = new HashMap<>();
            for (DataTypeRelationEntity entity : dbFileds) {
                String enCode = entity.getEnCode();
                String typeCode = "";
                DataTypeEntity dataTypeEntity = typeList.stream()
                        .filter(t -> t.getId().equals(entity.getTypeId()))
                        .findFirst()
                        .orElse(null);
                if (dataTypeEntity == null) {
                    continue;
                }
                typeCode = dataTypeEntity.getEnCode();
                // Map1：数据库类型-kingcmaioa基准数据类型
                currentBase.put(enCode, getDt(typeCode, entity));
                // Map2：kingcmaioa基准数据类型-数据库类型（重复的跳过）
                baseCurrent.putIfAbsent(typeCode, getDt(enCode, entity));
            }
            dbBaseNew.setCurrentBase(currentBase);
            dbBaseNew.setBaseCurrent(baseCurrent);
            list.add(dbBaseNew);
        }
        return JsonUtil.getObjectToString(list);
    }
    
    private CustomerDtInterface getDt(String dataType, DataTypeRelationEntity entity) {
        return new CustomerDtInterface(dataType, entity.getLengthMax(), entity.getLengthMin(),
                entity.getLengthDefault(), entity.getPrecisionMax(), entity.getPrecisionMin(),
                entity.getPrecisionDefault());
    }
    
    /**
     * 创建修改添加缓存触发
     */
    @Override
    public void createReids() {
        String tenantId = GlobalConst.DEFAULT_TENANT_VALUE;
        if (configValueUtil.isMultiTenancy()) {
            tenantId = TenantHolder.getDatasourceId();
        }
        String redisKey = BaseTypeConst.CACHE_KEY_BASE_TYPE + tenantId;
        PublishEventUtil.publish(new ProjectEventBuilder(redisKey, System.currentTimeMillis()).setMessageModel(
                ProjectEventConst.EVENT_PUBLISH_MODEL_BROADCASTING));
    }
}
