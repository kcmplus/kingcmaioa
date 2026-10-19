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

import com.kingcmaioa.base.mapper.DbLinkMapper;
import com.kingcmaioa.base.model.dblink.PaginationDbLink;
import com.kingcmaioa.base.service.DbLinkService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.database.model.dto.PrepSqlDTO;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.util.ConnUtil;
import com.kingcmaioa.database.util.DataSourceUtil;
import com.kingcmaioa.database.util.DbTypeUtil;
import com.kingcmaioa.database.util.DynamicDataSourceUtil;
import com.kingcmaioa.database.util.TenantDataSourceUtil;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.TenantHolder;
import lombok.Cleanup;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/**
 * 数据连接
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@Service
@RequiredArgsConstructor
public class DbLinkServiceImpl extends SuperServiceImpl<DbLinkMapper, DbLinkEntity>
        implements DbLinkService, InitializingBean {
    
    private final DataSourceUtil dataSourceUtils;
    
    @Override
    public List<DbLinkEntity> getList() {
        return this.baseMapper.getList();
    }
    
    @Override
    public List<DbLinkEntity> getList(PaginationDbLink pagination) {
        return this.baseMapper.getList(pagination);
    }
    
    @Override
    public DbLinkEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public boolean isExistByFullName(String fullName, String id) {
        return this.baseMapper.isExistByFullName(fullName, id);
    }
    
    @Override
    public void create(DbLinkEntity entity) {
        this.baseMapper.create(entity);
    }
    
    @Override
    public boolean update(String id, DbLinkEntity entity) {
        return this.baseMapper.update(id, entity);
    }
    
    @Override
    public void delete(DbLinkEntity entity) {
        this.baseMapper.deleteById(entity);
    }
    
    @Override
    public boolean testDbConnection(DbLinkEntity entity) {
        //判断字典数据类型编码是否错误，大小写不敏感
        DbBase db = DbTypeUtil.getDb(entity);
        if (db == null) {
            throw new DataException(MsgCode.DB001.get());
        }
        try {
            @Cleanup Connection conn = ConnUtil.getConn(entity.getUserName(), entity.getPassword(),
                    ConnUtil.getUrl(entity));
            return conn != null;
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return false;
    }
    
    /**
     * 设置数据源
     *
     * @param dbLinkId 数据连接id
     * @throws DataException ignore
     */
    @Override
    public DbLinkEntity getResource(String dbLinkId) throws SQLException {
        DbLinkEntity dbLinkEntity = new DbLinkEntity();
        //多租户是否开启
        if ("0".equals(dbLinkId)) {
            if (TenantDataSourceUtil.isTenantAssignDataSource()) {
                // 默认数据库, 租户管理指定租户数据源
                dbLinkEntity = TenantDataSourceUtil.getTenantAssignDataSource(TenantHolder.getDatasourceId())
                        .toDbLink(new DbLinkEntity());
                dbLinkEntity.setId("0");
            } else {
                // 默认数据库查询，从配置获取数据源信息
                BeanUtils.copyProperties(dataSourceUtils, dbLinkEntity);
                dbLinkEntity.setId("0");
                // 是系统默认的多租户
                TenantDataSourceUtil.initDataSourceTenantDbName(dbLinkEntity);
            }
        } else {
            try {
                DynamicDataSourceUtil.switchToDataSource(null);
                dbLinkEntity = this.getInfo(dbLinkId);
            } finally {
                DynamicDataSourceUtil.clearSwitchDataSource();
            }
        }
        // 添加并且切换数据源
        return dbLinkEntity;
    }
    
    @Override
    public void afterPropertiesSet() {
        PrepSqlDTO.setDbLinkFun(dbLinkId -> {
            try {
                return getResource(dbLinkId);
            } catch (Exception e) {
                log.error(e.getMessage(), e);
            }
            return null;
        });
    }
    
}
