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
 * men dian xiao shou ding dan mt_kcg_store_so
 */
@Data
@TableName("mt_kcg_store_so")
public class KcgStoreSoEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "soNo", updateStrategy = FieldStrategy.ALWAYS)
    private String soNo;

    @TableField(value = "companyId", updateStrategy = FieldStrategy.ALWAYS)
    private String companyId;

    @TableField(value = "companyName", updateStrategy = FieldStrategy.ALWAYS)
    private String companyName;

    @TableField(value = "storeId", updateStrategy = FieldStrategy.ALWAYS)
    private String storeId;

    @TableField(value = "storeNo", updateStrategy = FieldStrategy.ALWAYS)
    private String storeNo;

    @TableField(value = "storeName", updateStrategy = FieldStrategy.ALWAYS)
    private String storeName;

    @TableField(value = "shipAddress", updateStrategy = FieldStrategy.ALWAYS)
    private String shipAddress;

    @TableField(value = "warehouseCode", updateStrategy = FieldStrategy.ALWAYS)
    private String warehouseCode;

    @TableField(value = "warehouseName", updateStrategy = FieldStrategy.ALWAYS)
    private String warehouseName;

    @TableField(value = "tradeMethod", updateStrategy = FieldStrategy.ALWAYS)
    private String tradeMethod;

    @TableField(value = "paymentTerm", updateStrategy = FieldStrategy.ALWAYS)
    private String paymentTerm;

    @TableField(value = "currency", updateStrategy = FieldStrategy.ALWAYS)
    private String currency;

    @TableField(value = "status", updateStrategy = FieldStrategy.ALWAYS)
    private String status;

    @TableField(value = "totalQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal totalQty;

    @TableField(value = "totalAmount", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal totalAmount;

    @TableField(value = "skuCount", updateStrategy = FieldStrategy.ALWAYS)
    private Integer skuCount;

    @TableField(value = "productSummary", updateStrategy = FieldStrategy.ALWAYS)
    private String productSummary;

    @TableField(value = "ordererName", updateStrategy = FieldStrategy.ALWAYS)
    private String ordererName;

    @TableField(value = "ordererId", updateStrategy = FieldStrategy.ALWAYS)
    private String ordererId;

    @TableField(value = "auditStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String auditStatus;

    @TableField(value = "auditOpinion", updateStrategy = FieldStrategy.ALWAYS)
    private String auditOpinion;

    @TableField(value = "auditUser", updateStrategy = FieldStrategy.ALWAYS)
    private String auditUser;

    @TableField(value = "auditUserId", updateStrategy = FieldStrategy.ALWAYS)
    private String auditUserId;

    @TableField(value = "auditTime", updateStrategy = FieldStrategy.ALWAYS)
    private Date auditTime;

    @TableField(value = "outId", updateStrategy = FieldStrategy.ALWAYS)
    private String outId;

    @TableField(value = "outNo", updateStrategy = FieldStrategy.ALWAYS)
    private String outNo;

    @TableField(value = "deliveryId", updateStrategy = FieldStrategy.ALWAYS)
    private String deliveryId;

    @TableField(value = "deliveryNo", updateStrategy = FieldStrategy.ALWAYS)
    private String deliveryNo;

    @TableField(value = "invoiceId", updateStrategy = FieldStrategy.ALWAYS)
    private String invoiceId;

    @TableField(value = "invoiceNo", updateStrategy = FieldStrategy.ALWAYS)
    private String invoiceNo;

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
    private List<KcgStoreSoLineEntity> lines;

}