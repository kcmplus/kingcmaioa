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
package com.kingcmaioa.service;

import com.kingcmaioa.entity.TenantEntity;
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.model.PaginationTenant;
import com.kingcmaioa.model.TenantDeForm;
import com.kingcmaioa.model.TenantLinkModel;

import java.util.List;
import java.util.function.Consumer;

/**
 *
 * baseTenant
 * 版本： V3.1.0
 * 版权： 高玥贸易有限公司（https://www.kcm123.com）
 * 作者： KINGCMAIOA开发平台组
 * 日期： 2020-12-17 16:09:07
 */
public interface TenantService extends SuperService<TenantEntity> {

    /**
     * 获取列表
     * @param tenantPage
     * @return
     */
    List<TenantEntity> getList(PaginationTenant tenantPage);

    /**
     * 根据id获取信息
     * @param id
     * @return
     */
    TenantEntity getInfo(String id);

    /**
     * 获取租户号码
     * @param enCode
     * @return
     */
    TenantEntity getInfoByEnCode(String enCode, String id);

    /**
     * 获取租户号码
     * @param fullName
     * @return
     */
    TenantEntity getInfoByFullName(String fullName, String id);

    /**
     * 删除
     * @param entity
     * @param deForm
     */
    void delete(TenantEntity entity, TenantDeForm deForm);

    /**
     * 创建
     * @param entity
     * @param linkList
     */
    void create(TenantEntity entity, List<TenantLinkModel> linkList);

    /**
     * 更新
     * @param id
     * @param entity
     * @param linkList
     * @return
     */
    boolean update(String id, TenantEntity entity, List<TenantLinkModel> linkList);

    /**
     * 创建租户库
     * @param dbName
     * @return
     */
    boolean createDb(String dbName);

    /**
     * 创建租户库关联maxkey
     * @param dbName
     * @return
     */
    boolean createDb(String dbName, String tenantId, Consumer<String> dbNameCallback);

    /**
     * 创建字段隔离数据表
     *
     * @param dbName
     * @return
     */
    boolean createColumnDb(String dbName, String tenantId);


    /**
     * 删除
     * @param entity
     * @param deForm
     */
    void deleteColumnData(TenantEntity entity, TenantDeForm deForm);

    boolean delete(TenantEntity entity);
}
