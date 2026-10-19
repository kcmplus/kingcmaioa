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

/**
 * 订单信息
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/15 8:46
 */
@Data
public class OrderListVO {
    
    @Schema(description = "订单日期")
    private Long orderDate;
    
    @Schema(description = "订单编号")
    private String orderCode;
    
    @Schema(description = "客户名称")
    private String customerName;
    
    @Schema(description = "业务员")
    private String salesmanName;
    
    @Schema(description = "描述")
    private String description;
    
    @Schema(description = "付款金额")
    private String receivableMoney;
    
    @Schema(description = "制单人员")
    private String creatorUser;
    
    @Schema(description = "制单人员Id")
    private String creatorUserId;
    
    @Schema(description = "主键id")
    private String id;
    
    @Schema(description = "当前状态")
    private Integer currentState;
    
    @Schema(description = "流程主键")
    private String flowId;
}
