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

/**
 * 预合作商品（商品 × 供应商） mt_kcg_pre_coop_product
 */
@Data
@TableName("mt_kcg_pre_coop_product")
public class KcgPreCoopProductEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "productId", updateStrategy = FieldStrategy.ALWAYS)
    private String productId;

    @TableField(value = "supplierId", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierId;

    @TableField(value = "sourceProductSupplierId", updateStrategy = FieldStrategy.ALWAYS)
    private String sourceProductSupplierId;

    @TableField(value = "skuCode", updateStrategy = FieldStrategy.ALWAYS)
    private String skuCode;

    @TableField(value = "spuCode", updateStrategy = FieldStrategy.ALWAYS)
    private String spuCode;

    @TableField(value = "productName", updateStrategy = FieldStrategy.ALWAYS)
    private String productName;

    @TableField(value = "barcode", updateStrategy = FieldStrategy.ALWAYS)
    private String barcode;

    @TableField(value = "brand", updateStrategy = FieldStrategy.ALWAYS)
    private String brand;

    @TableField(value = "productStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String productStatus;

    @TableField(value = "productAuditStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String productAuditStatus;

    @TableField(value = "supplierCode", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierCode;

    @TableField(value = "supplierName", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierName;

    @TableField(value = "supplierStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierStatus;

    @TableField(value = "supplierPurchasePrice", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal supplierPurchasePrice;

    @TableField(value = "purchaseUnit", updateStrategy = FieldStrategy.ALWAYS)
    private String purchaseUnit;

    @TableField(value = "moq", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal moq;

    @TableField(value = "leadTimeDays", updateStrategy = FieldStrategy.ALWAYS)
    private Integer leadTimeDays;

    /** valid / invalid */
    @TableField(value = "status", updateStrategy = FieldStrategy.ALWAYS)
    private String status;

    @TableField(value = "enteredAt", updateStrategy = FieldStrategy.ALWAYS)
    private Date enteredAt;

    @TableField(value = "enteredBy", updateStrategy = FieldStrategy.ALWAYS)
    private String enteredBy;

    @TableField(value = "productAuditBy", updateStrategy = FieldStrategy.ALWAYS)
    private String productAuditBy;

    @TableField(value = "productAuditAt", updateStrategy = FieldStrategy.ALWAYS)
    private Date productAuditAt;

    @TableField("f_creator_time")
    private Date creatorTime;

    @TableField("f_creator_user_id")
    private String creatorUserId;

    @TableField("f_last_modify_time")
    private Date lastModifyTime;

    @TableField("f_last_modify_user_id")
    private String lastModifyUserId;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_sort_code")
    private Long sortCode;
}
