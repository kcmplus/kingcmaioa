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

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 订单信息
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/15 8:46
 */
@Data
public class OrderInfoVO {
    
    @Schema(description = "订单明细")
    List<OrderInfoOrderEntryModel> goodsList;
    
    @Schema(description = "收款计划")
    List<OrderInfoOrderReceivableModel> collectionPlanList;
    
    @Schema(description = "有效标志", example = "1")
    private Integer enabledMark;
    
    @Schema(description = "制单人员")
    private String creatorUserId;
    
    @Schema(description = "附件信息")
    private String fileJson;
    
    @Schema(description = "付款方式")
    private String paymentMode;
    
    @Schema(description = "制单时间")
    private Long creatorTime;
    
    @Schema(description = "业务员Id")
    private String salesmanId;
    
    @Schema(description = "预付定金")
    private String prepayEarnest;
    
    @Schema(description = "运输方式")
    private String transportMode;
    
    @Schema(description = "客户名称")
    private String customerName;
    
    @Schema(description = "发货日期")
    private Long deliveryDate;
    
    @Schema(description = "订单主键")
    private String id;
    
    @Schema(description = "业务员")
    private String salesmanName;
    
    @Schema(description = "客户Id")
    private String customerId;
    
    @Schema(description = "修改时间")
    private Long lastModifyTime;
    
    @Schema(description = "应收金额")
    private String receivableMoney;
    
    @Schema(description = "发货地址")
    private String deliveryAddress;
    
    @Schema(description = "定金比率")
    private String earnestRate;
    
    @Schema(description = "描述")
    private String description;
    
    @Schema(description = "修改用户")
    private String lastModifyUserId;
    
    @Schema(description = "订单日期")
    private Long orderDate;
    
    @Schema(description = "订单编号")
    private String orderCode;
}
