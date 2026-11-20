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
package com.kingcmaioa.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 订单信息
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-09-26 上午9:18
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("ext_order")
public class OrderEntity extends SuperExtendEntity.SuperExtendDEEntity<String> {
    
    /**
     * 客户Id
     */
    @TableField("F_CUSTOMER_ID")
    private String customerId;
    
    /**
     * 客户名称
     */
    @TableField("F_CUSTOMER_NAME")
    private String customerName;
    
    /**
     * 业务员Id
     */
    @TableField("F_SALESMAN_ID")
    private String salesmanId;
    
    /**
     * 业务员
     */
    @TableField("F_SALESMAN_NAME")
    private String salesmanName;
    
    /**
     * 订单日期
     */
    @TableField("F_ORDER_DATE")
    private Date orderDate;
    
    /**
     * 订单编码
     */
    @TableField("F_ORDER_CODE")
    private String orderCode;
    
    /**
     * 运输方式
     */
    @TableField("F_TRANSPORT_MODE")
    private String transportMode;
    
    /**
     * 发货日期
     */
    @TableField("F_DELIVERY_DATE")
    private Date deliveryDate;
    
    /**
     * 发货地址
     */
    @TableField("F_DELIVERY_ADDRESS")
    private String deliveryAddress;
    
    /**
     * 付款方式
     */
    @TableField("F_PAYMENT_MODE")
    private String paymentMode;
    
    /**
     * 应收金额
     */
    @TableField("F_RECEIVABLE_MONEY")
    private BigDecimal receivableMoney;
    
    /**
     * 定金比率
     */
    @TableField("F_EARNEST_RATE")
    private BigDecimal earnestRate;
    
    /**
     * 预付定金
     */
    @TableField("F_PREPAY_EARNEST")
    private BigDecimal prepayEarnest;
    
    /**
     * 当前状态
     */
    @TableField("F_CURRENT_STATE")
    private Integer currentState;
    
    /**
     * 流程引擎
     */
    @TableField("F_FLOW_ID")
    private String flowId;
    
    /**
     * 附件信息
     */
    @TableField("F_FILE_JSON")
    private String fileJson;
    
}
