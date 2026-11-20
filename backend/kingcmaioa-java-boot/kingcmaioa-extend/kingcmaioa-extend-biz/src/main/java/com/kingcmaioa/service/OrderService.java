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
import com.kingcmaioa.entity.OrderEntity;
import com.kingcmaioa.entity.OrderEntryEntity;
import com.kingcmaioa.entity.OrderReceivableEntity;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.order.OrderInfoVO;
import com.kingcmaioa.model.order.PaginationOrder;

import java.util.List;

/**
 * 订单信息
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-26 上午9:18
 */
public interface OrderService extends SuperService<OrderEntity> {
    
    /**
     * 列表
     *
     * @param paginationOrder 分页
     */
    List<OrderEntity> getList(PaginationOrder paginationOrder);
    
    /**
     * 子列表（订单明细）
     *
     * @param id 主表Id
     */
    List<OrderEntryEntity> getOrderEntryList(String id);
    
    /**
     * 子列表（订单收款）
     *
     * @param id 主表Id
     */
    List<OrderReceivableEntity> getOrderReceivableList(String id);
    
    /**
     * 信息（前单、后单）
     *
     * @param id     主键值
     * @param method 方法:prev、next
     */
    OrderEntity getPrevOrNextInfo(String id, String method);
    
    /**
     * 信息（前单、后单）
     *
     * @param id     主键值
     * @param method 方法:prev、next
     * @throws DataException 异常
     */
    OrderInfoVO getInfoVo(String id, String method) throws DataException;
    
    /**
     * 信息
     *
     * @param id 主键值
     */
    OrderEntity getInfo(String id);
    
    /**
     * 删除
     *
     * @param entity 订单信息
     */
    void delete(OrderEntity entity);
    
    /**
     * 新增
     *
     * @param entity              订单信息
     * @param orderEntryList      订单明细
     * @param orderReceivableList 订单收款
     */
    void create(OrderEntity entity, List<OrderEntryEntity> orderEntryList,
            List<OrderReceivableEntity> orderReceivableList);
    
    /**
     * 更新
     *
     * @param id                  主键值
     * @param entity              订单信息
     * @param orderEntryList      订单明细
     * @param orderReceivableList 订单收款
     */
    boolean update(String id, OrderEntity entity, List<OrderEntryEntity> orderEntryList,
            List<OrderReceivableEntity> orderReceivableList);
    
    /**
     * 更改数据
     *
     * @param id   主键值
     * @param data 实体对象
     */
    void data(String id, String data);
    
}
