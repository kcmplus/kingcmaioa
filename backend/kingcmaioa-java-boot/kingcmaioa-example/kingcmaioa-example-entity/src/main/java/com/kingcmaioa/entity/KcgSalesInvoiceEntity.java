package com.kingcmaioa.entity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * xiao shou fa piao mt_kcg_sales_invoice
 */
@Data
@TableName("mt_kcg_sales_invoice")
public class KcgSalesInvoiceEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "invoiceNo", updateStrategy = FieldStrategy.ALWAYS)
    private String invoiceNo;

    @TableField(value = "invoiceDate", updateStrategy = FieldStrategy.ALWAYS)
    private Date invoiceDate;

    @TableField(value = "soId", updateStrategy = FieldStrategy.ALWAYS)
    private String soId;

    @TableField(value = "soNo", updateStrategy = FieldStrategy.ALWAYS)
    private String soNo;

    @TableField(value = "deliveryId", updateStrategy = FieldStrategy.ALWAYS)
    private String deliveryId;

    @TableField(value = "deliveryNo", updateStrategy = FieldStrategy.ALWAYS)
    private String deliveryNo;

    @TableField(value = "outId", updateStrategy = FieldStrategy.ALWAYS)
    private String outId;

    @TableField(value = "outNo", updateStrategy = FieldStrategy.ALWAYS)
    private String outNo;

    @TableField(value = "companyId", updateStrategy = FieldStrategy.ALWAYS)
    private String companyId;

    @TableField(value = "companyName", updateStrategy = FieldStrategy.ALWAYS)
    private String companyName;

    @TableField(value = "storeId", updateStrategy = FieldStrategy.ALWAYS)
    private String storeId;

    @TableField(value = "storeName", updateStrategy = FieldStrategy.ALWAYS)
    private String storeName;

    @TableField(value = "currency", updateStrategy = FieldStrategy.ALWAYS)
    private String currency;

    @TableField(value = "totalAmount", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal totalAmount;

    @TableField(value = "dueDate", updateStrategy = FieldStrategy.ALWAYS)
    private Date dueDate;

    @TableField(value = "paymentStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String paymentStatus;

    @TableField(value = "paymentId", updateStrategy = FieldStrategy.ALWAYS)
    private String paymentId;

    @TableField(value = "paymentNo", updateStrategy = FieldStrategy.ALWAYS)
    private String paymentNo;

    @TableField(value = "tradeMethod", updateStrategy = FieldStrategy.ALWAYS)
    private String tradeMethod;

    @TableField(value = "paymentTerm", updateStrategy = FieldStrategy.ALWAYS)
    private String paymentTerm;

    @TableField(value = "templateCode", updateStrategy = FieldStrategy.ALWAYS)
    private String templateCode;

    @TableField(value = "statementId", updateStrategy = FieldStrategy.ALWAYS)
    private String statementId;

    @TableField(value = "remark", updateStrategy = FieldStrategy.ALWAYS)
    private String remark;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_creator_time")
    private Date creatorTime;

    @TableField("f_creator_user_id")
    private String creatorUserId;

    @TableField("f_last_modify_time")
    private Date lastModifyTime;

    @TableField("f_last_modify_user_id")
    private String lastModifyUserId;

    @TableField(exist = false)
    private List<KcgSalesInvoiceLineEntity> lines;

}