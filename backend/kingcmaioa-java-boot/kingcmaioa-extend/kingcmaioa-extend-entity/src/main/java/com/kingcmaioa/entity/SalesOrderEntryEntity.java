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

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.base.entity.SuperBaseEntity;
import com.kingcmaioa.constant.TableFieldsNameConst;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 销售订单明细
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-29 上午9:18
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("wform_salesorderentry")
public class SalesOrderEntryEntity extends SuperBaseEntity<String> {
    
    /**
     * 订单主键
     */
    @TableField("F_SALESORDERID")
    private String salesOrderId;
    
    /**
     * 商品名称
     */
    @TableField("F_GOODSNAME")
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
     * 描述
     */
    @TableField("F_DESCRIPTION")
    private String description;
    
    /**
     * 排序码
     */
    @TableField("F_SORTCODE")
    private Long sortCode;
    
    /**
     * 租户id
     */
    @TableField(value = TableFieldsNameConst.F_TENANT_ID, fill = FieldFill.INSERT_UPDATE)
    private String tenantId;
}
