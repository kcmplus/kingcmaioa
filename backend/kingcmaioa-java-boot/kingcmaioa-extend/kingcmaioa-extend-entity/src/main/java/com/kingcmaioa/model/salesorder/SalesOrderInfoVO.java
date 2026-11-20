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
package com.kingcmaioa.model.salesorder;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 销售订单
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/15 8:46
 */
@Data
public class SalesOrderInfoVO {
    
    @Schema(description = "明细")
    List<SalesOrderEntryEntityInfoModel> entryList;
    
    @Schema(description = "主键")
    private String id;
    
    @NotBlank(message = "流程主键不能为空")
    @Schema(description = "流程主键")
    private String flowId;
    
    @NotBlank(message = "流程标题不能为空")
    @Schema(description = "流程标题")
    private String flowTitle;
    
    @NotNull(message = "流程等级不能为空")
    @Schema(description = "流程等级")
    private Integer flowUrgent;
    
    @NotBlank(message = "流程单据不能为空")
    @Schema(description = "流程单据")
    private String billNo;
    
    @Schema(description = "业务人员")
    private String salesman;
    
    @NotBlank(message = "客户名称不能为空")
    @Schema(description = "客户名称")
    private String customerName;
    
    @Schema(description = "联系人")
    private String contacts;
    
    @Schema(description = "联系电话")
    private String contactPhone;
    
    @Schema(description = "客户地址")
    private String customerAddres;
    
    @Schema(description = "发票编码")
    private String ticketNum;
    
    @NotBlank(message = "开票日期不能为空")
    @Schema(description = "开票日期")
    private Long ticketDate;
    
    @Schema(description = "发票类型")
    private String invoiceType;
    
    @Schema(description = "付款方式")
    private String paymentMethod;
    
    @Schema(description = "付款金额")
    private BigDecimal paymentMoney;
    
    @Schema(description = "销售日期")
    private Long salesDate;
    
    @Schema(description = "相关附件")
    private String fileJson;
    
    @Schema(description = "描述")
    private String description;
}
