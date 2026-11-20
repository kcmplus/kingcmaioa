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

import com.fasterxml.jackson.annotation.JsonProperty;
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
public class OrderInfoOrderReceivableModel {
    
    @Schema(description = "自然主键")
    private String id;
    
    @Schema(description = "收款日期")
    private Long receivableDate;
    
    @Schema(description = "收款比率", example = "1")
    private int receivableRate;
    
    @Schema(description = "收款金额")
    private String receivableMoney;
    
    @Schema(description = "收款方式")
    private String receivableMode;
    
    @Schema(description = "收款摘要")
    @JsonProperty("abstract")
    private String fabstract;
    
    @Schema(description = "排序", example = "1")
    private int sortCode;
    
    @Schema(description = "收款状态")
    private String receivableState;
    
    @Schema(description = "订单主键")
    private String orderId;
    
    @Schema(description = "描述")
    private String description;
    
}
