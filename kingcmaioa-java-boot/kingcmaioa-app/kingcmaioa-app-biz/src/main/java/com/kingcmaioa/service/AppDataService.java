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
import com.kingcmaioa.entity.AppDataEntity;

import java.util.List;

/**
 * app常用数据
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-08-08
 */
public interface AppDataService extends SuperService<AppDataEntity> {
    
    /**
     * 列表
     *
     */
    List<AppDataEntity> getList();
    
    /**
     * 信息
     *
     * @param objectId 对象主键
     */
    AppDataEntity getInfo(String objectId);
    
    /**
     * 验证名称
     *
     * @param objectId 对象主键
     */
    boolean isExistByObjectId(String objectId, String systemId);
    
    /**
     * 创建
     *
     * @param entity 实体对象
     */
    void create(AppDataEntity entity);
    
    /**
     * 删除
     *
     * @param entity 实体对象
     */
    void delete(AppDataEntity entity);
    
}
