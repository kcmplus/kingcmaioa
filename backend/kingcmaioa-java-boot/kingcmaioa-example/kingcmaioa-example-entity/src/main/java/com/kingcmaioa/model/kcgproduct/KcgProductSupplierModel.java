package com.kingcmaioa.model.kcgproduct;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 商品-供应商采购价格子表行
 */
@Data
@Schema(description = "商品供应商采购价格")
public class KcgProductSupplierModel {

    private String id;
    private String foreignId;
    private String supplierId;
    private String supplierCode;
    private String supplierName;
    private String supplierProductCode;
    private String supplierStyleCode;
    private BigDecimal supplierPurchasePrice;
    private BigDecimal supplierCaseQty;
    private BigDecimal moq;
    private BigDecimal purchaseMultiple;
    private Integer leadTimeDays;
    private BigDecimal taxRate;
    private Integer isDefaultSupplier;
    private BigDecimal tierStartQty;
    private BigDecimal tierEndQty;
    private BigDecimal tierPurchasePrice;
    private Date priceEffectiveDate;
    private Date priceExpiryDate;
    private String purchaseUnit;
    private String taxInclusive;
    private String quoteNo;
    /** 附件 JSON 字符串 */
    private String quoteFile;
    private String purchaseRemark;
    private Long sortCode;

    /** 供应商管理带入快照 */
    private String supplierType;
    private String settleType;
    private String invoiceType;
    private String contactName;
    private String contactPhone;
    private String contactEmail;
    private String supplierRegion;
    private String countryCity;
    private String legalPerson;
    private String regAddress;
    private String businessAddress;
    private String buyerOwner;
    private String partnerLevel;
    private String mainCategory;
    private String bankName;
    private String bankAccountNo;
    private String currency;
    private Integer isJoint;
    private String outerBoxSize;
    private BigDecimal outerBoxWeight;
    private Integer shelfLifeMonths;
    private Integer remainMonths;
    private String verifyPath;
    private String verifyStatus;
    private String ingredientFile;
    private String certFile;
    private Date latestArrivalDate;

    /** 阶梯价 */
    @Schema(description = "阶梯价列表")
    private List<KcgProductSupplierTierModel> tiers;
}
