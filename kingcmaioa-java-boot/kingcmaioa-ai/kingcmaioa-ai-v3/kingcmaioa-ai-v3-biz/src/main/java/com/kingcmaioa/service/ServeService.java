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

import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.ServeEntity;

import java.util.List;

/**
 * 智能服务
 *
 */
public interface ServeService extends SuperService<ServeEntity> {
    
    /**
     * 列表
     */
    List<ServeEntity> getList(Page page);
    
    /**
     * 新增
     */
    void create(ServeEntity entity);
    
    /**
     * 详情
     */
    ServeEntity getInfo(String id);
    
    /**
     * 下拉
     */
    List<ServeEntity> selector();
    
    /**
     * 验证编码
     *
     * @param id 对象主键
     */
    boolean isExistByEnCode(String enCode, String id);
    
    /**
     * 更新
     */
    void update(String id, ServeEntity entity);
    
    /**
     * 删除
     */
    void delete(String id);
    
}
