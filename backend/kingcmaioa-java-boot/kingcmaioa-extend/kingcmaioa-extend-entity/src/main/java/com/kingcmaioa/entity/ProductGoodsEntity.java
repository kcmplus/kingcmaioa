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

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 产品商品
 *
 * @版本： V3.1.0
 * @版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2021-07-10 15:57:50
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("ext_product_goods")
public class ProductGoodsEntity extends SuperExtendEntity<String> {
    
    /**
     * 分类主键
     */
    @TableField("F_CLASSIFY_ID")
    private String classifyId;
    
    /**
     * 产品编号
     */
    @TableField("F_EN_CODE")
    @JSONField(name = "code")
    private String enCode;
    
    /**
     * 产品名称
     */
    @TableField("F_FULL_NAME")
    private String fullName;
    
    /**
     * 订货类型
     */
    @TableField("F_TYPE")
    private String type;
    
    /**
     * 产品规格
     */
    @TableField("F_PRODUCT_SPECIFICATION")
    private String productSpecification;
    
    /**
     * 单价
     */
    @TableField("F_MONEY")
    private String money;
    
    /**
     * 库存数
     */
    @TableField("F_QTY")
    private Integer qty;
    
    /**
     * 金额
     */
    @TableField("F_AMOUNT")
    private String amount;
    
}
