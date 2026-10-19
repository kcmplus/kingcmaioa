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
package com.kingcmaioa.model.order;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 订单信息
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/15 8:46
 */
@Data
public class OrderExportModel {
    
    private String customerId;
    
    private String customerName;
    
    private String salesmanId;
    
    private String salesmanName;
    
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    private Date orderDate;
    
    private String orderCode;
    
    private String transportMode;
    
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    private Date deliveryDate;
    
    private String deliveryAddress;
    
    private String paymentMode;
    
    private BigDecimal receivableMoney;
    
    private BigDecimal earnestRate;
    
    private BigDecimal prepayEarnest;
    
    private String description;
    
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    private Date creatorTime;
    
    private String creatorUserId;
    
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    private Date lastModifyTime;
    
    private String lastModifyUserId;
    
}
