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
 * 产品明细
 *
 * @版本： V3.1.0
 * @版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2021-07-10 10:40:59
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("ext_product_entry")
public class ProductEntryEntity extends SuperExtendEntity.SuperExtendDescriptionEntity<String> {
    
    /**
     * 订单主键
     */
    @TableField("F_PRODUCT_ID")
    private String productId;
    
    /**
     * 产品编码
     */
    @TableField("F_PRODUCT_CODE")
    private String productCode;
    
    /**
     * 产品名称
     */
    @TableField("F_PRODUCT_NAME")
    private String productName;
    
    /**
     * 产品规格
     */
    @TableField("F_PRODUCT_SPECIFICATION")
    private String productSpecification;
    
    /**
     * 数量
     */
    @TableField("F_QTY")
    private Integer qty;
    
    /**
     * 订货类型
     */
    @TableField("F_TYPE")
    private String type;
    
    /**
     * 单价
     */
    @TableField("F_MONEY")
    private BigDecimal money;
    
    /**
     * 折后单价
     */
    @TableField("F_PRICE")
    private BigDecimal price;
    
    /**
     * 单位
     */
    @TableField("F_UTIL")
    private String util;
    
    /**
     * 控制方式
     */
    @TableField("F_COMMAND_TYPE")
    private String commandType;
    
    /**
     * 金额
     */
    @TableField("F_AMOUNT")
    private BigDecimal amount;
    
    /**
     * 活动
     */
    @TableField("F_ACTIVITY")
    private String activity;
    
}
