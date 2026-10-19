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
import java.util.Date;

/**
 * 销售订单
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-29 上午9:18
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("wform_salesorder")
public class SalesOrderEntity extends SuperBaseEntity<String> {
    
    /**
     * 流程主键
     */
    @TableField("F_FLOWID")
    private String flowId;
    
    /**
     * 流程标题
     */
    @TableField("F_FLOWTITLE")
    private String flowTitle;
    
    /**
     * 流程等级
     */
    @TableField("F_FLOWURGENT")
    private Integer flowUrgent;
    
    /**
     * 流程单据
     */
    @TableField("F_BILLNO")
    private String billNo;
    
    /**
     * 业务人员
     */
    @TableField("F_SALESMAN")
    private String salesman;
    
    /**
     * 客户名称
     */
    @TableField("F_CUSTOMERNAME")
    private String customerName;
    
    /**
     * 联系人
     */
    @TableField("F_CONTACTS")
    private String contacts;
    
    /**
     * 联系电话
     */
    @TableField("F_CONTACTPHONE")
    private String contactPhone;
    
    /**
     * 客户地址
     */
    @TableField("F_CUSTOMERADDRES")
    private String customerAddres;
    
    /**
     * 发票编码
     */
    @TableField("F_TICKETNUM")
    private String ticketNum;
    
    /**
     * 开票日期
     */
    @TableField("F_TICKETDATE")
    private Date ticketDate;
    
    /**
     * 发票类型
     */
    @TableField("F_INVOICETYPE")
    private String invoiceType;
    
    /**
     * 付款方式
     */
    @TableField("F_PAYMENTMETHOD")
    private String paymentMethod;
    
    /**
     * 付款金额
     */
    @TableField("F_PAYMENTMONEY")
    private BigDecimal paymentMoney;
    
    /**
     * 销售日期
     */
    @TableField("F_SALESDATE")
    private Date salesDate;
    
    /**
     * 相关附件
     */
    @TableField("F_FILEJSON")
    private String fileJson;
    
    /**
     * 描述
     */
    @TableField("F_DESCRIPTION")
    private String description;
    
    /**
     * 租户id
     */
    @TableField(value = TableFieldsNameConst.F_TENANT_ID, fill = FieldFill.INSERT_UPDATE)
    private String tenantId;
}
