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

/**
 * 订单明细
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-09-26 上午9:18
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("ext_order_entry")
public class OrderEntryEntity extends SuperExtendEntity.SuperExtendDescriptionEntity<String> {
    
    /**
     * 订单主键
     */
    @TableField("F_ORDER_ID")
    private String orderId;
    
    /**
     * 商品Id
     */
    @TableField("F_GOODS_ID")
    private String goodsId;
    
    /**
     * 商品编码
     */
    @TableField("F_GOODS_CODE")
    private String goodsCode;
    
    /**
     * 商品名称
     */
    @TableField("F_GOODS_NAME")
    private String goodsName;
    
    /**
     * 规格型号
     */
    @TableField("F_SPECIFICATIONS")
    private String specifications;
    
    /**
     * 单位
     */
    @TableField("F_UNIT")
    private String unit;
    
    /**
     * 数量
     */
    @TableField("F_QTY")
    private BigDecimal qty;
    
    /**
     * 单价
     */
    @TableField("F_PRICE")
    private BigDecimal price;
    
    /**
     * 金额
     */
    @TableField("F_AMOUNT")
    private BigDecimal amount;
    
    /**
     * 折扣%
     */
    @TableField("F_DISCOUNT")
    private BigDecimal discount;
    
    /**
     * 税率%
     */
    @TableField("F_CESS")
    private BigDecimal cess;
    
    /**
     * 实际单价
     */
    @TableField("F_ACTUAL_PRICE")
    private BigDecimal actualPrice;
    
    /**
     * 实际金额
     */
    @TableField("F_ACTUAL_AMOUNT")
    private BigDecimal actualAmount;
    
}
