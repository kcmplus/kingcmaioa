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
 * 订单收款
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-09-26 上午9:18
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("ext_order_receivable")
public class OrderReceivableEntity extends SuperExtendEntity.SuperExtendDescriptionEntity<String> {
    
    /**
     * 订单主键
     */
    @TableField("F_ORDER_ID")
    private String orderId;
    
    /**
     * 收款摘要
     *
     */
    @TableField("F_ABSTRACT")
    private String fabstract;
    
    /**
     * 收款日期
     */
    @TableField("F_RECEIVABLE_DATE")
    private Date receivableDate;
    
    /**
     * 收款比率
     */
    @TableField("F_RECEIVABLE_RATE")
    private BigDecimal receivableRate;
    
    /**
     * 收款金额
     */
    @TableField("F_RECEIVABLE_MONEY")
    private BigDecimal receivableMoney;
    
    /**
     * 收款方式
     */
    @TableField("F_RECEIVABLE_MODE")
    private String receivableMode;
    
    /**
     * 收款状态
     */
    @TableField("F_RECEIVABLE_STATE")
    private Integer receivableState;
    
}
