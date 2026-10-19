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

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.TenantAuthorizeEntity;

import java.util.List;
import java.util.Map;

/**
 * baseTenantlog
 * 版本： V3.1.0
 * 版权： 高玥贸易有限公司（https://www.kcm123.com）
 * 作者： KINGCMAIOA开发平台组
 * 日期： 2020-12-17 16:43:00
 */
public interface TenantAuthorizeService extends SuperService<TenantAuthorizeEntity> {

    /**
     * 保存或修改数据
     *
     * @param id
     * @param ids
     * @return
     */
    boolean save(String id, List<String> ids, Map<String, Object> moduleIdsAndUrlAddress, List<String> containsUrlAddress);

    /**
     * 获取租户权限
     *
     * @param tenantId
     * @return
     */
    List<TenantAuthorizeEntity> getList(String tenantId);

    /**
     * 获取数据库中url地址
     *
     * @param tenantId
     * @param urlAddress
     * @return
     */
    List<String> getList(String tenantId, List<String> urlAddress);
}
