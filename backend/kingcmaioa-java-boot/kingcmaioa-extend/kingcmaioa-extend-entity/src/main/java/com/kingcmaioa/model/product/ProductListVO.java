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
package com.kingcmaioa.model.product;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 *
 * Product模型
 *
 * @版本： V3.1.0
 * @版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2021-07-10 10:40:59
 */
@Data
public class ProductListVO {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "订单编号")
    private String code;
    
    @Schema(description = "客户名称")
    private String customerName;
    
    @Schema(description = "业务员")
    private String business;
    
    @Schema(description = "送货地址")
    private String address;
    
    @Schema(description = "联系方式")
    private String contactTel;
    
    @Schema(description = "制单人")
    private String salesmanName;
    
    @Schema(description = "审核状态")
    private Integer auditState;
    
    @Schema(description = "发货状态")
    private Integer goodsState;
    
    @Schema(description = "关闭状态")
    private Integer closeState;
    
    @Schema(description = "关闭日期")
    private Long closeDate;
    
    @Schema(description = "联系人")
    private String contactName;
}
