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

import com.kingcmaioa.entity.TenantAccountEntity;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.model.user.PaginationTenantAccount;

import java.util.List;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 9:47
 */
public interface TenantAccountService extends SuperService<TenantAccountEntity> {

    /**
     * 获取列表
     * @param pagination
     * @return
     */
    List<TenantAccountEntity> getList(PaginationTenantAccount pagination);

    /**
     * 根据id获取该id账户信息
     * @param id
     * @return
     */
    TenantAccountEntity getInfo(String id);

    /**
     * 创建
     * @param entity
     */
    void create(TenantAccountEntity entity);

    /**
     * 更新
     * @param id
     * @param entity
     */
    void update(String id, TenantAccountEntity entity);

    /**
     * 删除
     * @param entity
     */
    void delete(TenantAccountEntity entity);

    /**
     * 根据账号获取账户信息
     * @param account
     * @return
     */
    TenantAccountEntity getInfoByAccount(String account);

}
