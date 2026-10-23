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
 * 商品-供应商采购价格 mt_kcg_product_supplier
 */
@Data
@TableName("mt_kcg_product_supplier")
public class KcgProductSupplierEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField("f_foreign_id")
    @JSONField(name = "foreignId")
    private String foreignId;

    @TableField(value = "supplierId", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierId;

    @TableField(value = "supplierCode", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierCode;

    @TableField(value = "supplierName", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierName;

    @TableField(value = "supplierProductCode", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierProductCode;

    @TableField(value = "supplierStyleCode", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierStyleCode;

    @TableField(value = "supplierPurchasePrice", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal supplierPurchasePrice;

    @TableField(value = "supplierCaseQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal supplierCaseQty;

    @TableField(value = "moq", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal moq;

    @TableField(value = "purchaseMultiple", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal purchaseMultiple;

    @TableField(value = "leadTimeDays", updateStrategy = FieldStrategy.ALWAYS)
    private Integer leadTimeDays;

    @TableField(value = "taxRate", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal taxRate;

    @TableField(value = "isDefaultSupplier", updateStrategy = FieldStrategy.ALWAYS)
    private Integer isDefaultSupplier;

    @TableField(value = "tierStartQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal tierStartQty;

    @TableField(value = "tierEndQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal tierEndQty;

    @TableField(value = "tierPurchasePrice", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal tierPurchasePrice;

    @TableField(value = "priceEffectiveDate", updateStrategy = FieldStrategy.ALWAYS)
    private Date priceEffectiveDate;

    @TableField(value = "priceExpiryDate", updateStrategy = FieldStrategy.ALWAYS)
    private Date priceExpiryDate;

    @TableField(value = "purchaseUnit", updateStrategy = FieldStrategy.ALWAYS)
    private String purchaseUnit;

    @TableField(value = "taxInclusive", updateStrategy = FieldStrategy.ALWAYS)
    private String taxInclusive;

    @TableField(value = "quoteNo", updateStrategy = FieldStrategy.ALWAYS)
    private String quoteNo;

    @TableField(value = "quoteFile", updateStrategy = FieldStrategy.ALWAYS)
    private String quoteFile;

    @TableField(value = "purchaseRemark", updateStrategy = FieldStrategy.ALWAYS)
    private String purchaseRemark;

    /** 从供应商管理带入的快照字段 */
    @TableField(value = "supplierType", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierType;

    @TableField(value = "settleType", updateStrategy = FieldStrategy.ALWAYS)
    private String settleType;

    @TableField(value = "invoiceType", updateStrategy = FieldStrategy.ALWAYS)
    private String invoiceType;

    @TableField(value = "contactName", updateStrategy = FieldStrategy.ALWAYS)
    private String contactName;

    @TableField(value = "contactPhone", updateStrategy = FieldStrategy.ALWAYS)
    private String contactPhone;

    @TableField(value = "contactEmail", updateStrategy = FieldStrategy.ALWAYS)
    private String contactEmail;

    @TableField(value = "supplierRegion", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierRegion;

    @TableField(value = "countryCity", updateStrategy = FieldStrategy.ALWAYS)
    private String countryCity;

    @TableField(value = "legalPerson", updateStrategy = FieldStrategy.ALWAYS)
    private String legalPerson;

    @TableField(value = "regAddress", updateStrategy = FieldStrategy.ALWAYS)
    private String regAddress;

    @TableField(value = "businessAddress", updateStrategy = FieldStrategy.ALWAYS)
    private String businessAddress;

    @TableField(value = "buyerOwner", updateStrategy = FieldStrategy.ALWAYS)
    private String buyerOwner;

    @TableField(value = "partnerLevel", updateStrategy = FieldStrategy.ALWAYS)
    private String partnerLevel;

    @TableField(value = "mainCategory", updateStrategy = FieldStrategy.ALWAYS)
    private String mainCategory;

    @TableField(value = "bankName", updateStrategy = FieldStrategy.ALWAYS)
    private String bankName;

    @TableField(value = "bankAccountNo", updateStrategy = FieldStrategy.ALWAYS)
    private String bankAccountNo;

    @TableField(value = "currency", updateStrategy = FieldStrategy.ALWAYS)
    private String currency;

    @TableField(value = "isJoint", updateStrategy = FieldStrategy.ALWAYS)
    private Integer isJoint;

    @TableField(value = "outerBoxSize", updateStrategy = FieldStrategy.ALWAYS)
    private String outerBoxSize;

    @TableField(value = "outerBoxWeight", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal outerBoxWeight;

    @TableField(value = "shelfLifeMonths", updateStrategy = FieldStrategy.ALWAYS)
    private Integer shelfLifeMonths;

    @TableField(value = "remainMonths", updateStrategy = FieldStrategy.ALWAYS)
    private Integer remainMonths;

    @TableField(value = "verifyPath", updateStrategy = FieldStrategy.ALWAYS)
    private String verifyPath;

    @TableField(value = "verifyStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String verifyStatus;

    @TableField(value = "ingredientFile", updateStrategy = FieldStrategy.ALWAYS)
    private String ingredientFile;

    @TableField(value = "certFile", updateStrategy = FieldStrategy.ALWAYS)
    private String certFile;

    @TableField(value = "latestArrivalDate", updateStrategy = FieldStrategy.ALWAYS)
    private Date latestArrivalDate;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_sort_code")
    private Long sortCode;

    /** 阶梯价子表（非表字段） */
    @TableField(exist = false)
    private List<KcgProductSupplierTierEntity> tiers;
}
