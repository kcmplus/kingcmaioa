package com.kingcmaioa.model.kcgsupplier;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 供应商中心表单
 */
@Data
@Schema(description = "供应商中心表单")
public class KcgSupplierForm {

    @Schema(description = "主键")
    private String id;

    private String supplierCode;
    private String supplierName;
    private String supplierShort;
    /** 品牌（基础数据 kcgSupplierBrand 维护） */
    private String brand;
    private String supplierType;
    private String creditCode;
    private String mainCategory;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date foundDate;
    private String regCapital;
    private String website;
    private String regAddress;
    private String bizArea;
    private String contactName;
    private String contactPhone;
    private String contactEmail;
    private String financeContact;
    private String financePhone;
    private String settleType;
    private String currency;
    private String invoiceType;
    private String taxRate;
    private String bankAccountName;
    private String bankName;
    private String bankAccountNo;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date licenseExpire;
    private String foodLicenseNo;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date foodLicenseExpire;
    private String qualityCert;
    private String partnerLevel;
    private String buyerOwner;
    private String supplyRemark;
    private String supplierStatus;
    private BigDecimal onTimeRate;
    private BigDecimal qualityRate;
    private Integer disabledMark;

    private String provinceCityDistrict;
    private String detailAddress;
    private BigDecimal creditLimit;
    private Integer leadTimeDays;
    private String supplyMethod;
    private BigDecimal minOrderAmount;
    private BigDecimal minOrderQty;
    private String returnBiz;
    private Integer priceValidDays;
    private String contractAttach;
    private String scopeFlags;
    private String telephone;
    private String fax;
    private String contactAddress;
    private String zipCode;
    private String contactTitle;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date firstCoopDate;
    private BigDecimal supplierScore;
    private String evalResult;
    private String taxIdNo;
    private String enterpriseType;
    /** 经营范围（库字段 bizScope；兼容前端 businessScope） */
    @JsonProperty("bizScope")
    @JsonAlias({"businessScope"})
    private String bizScope;
    /** 兼容旧前端字段名，写入时归一到 bizScope */
    @Schema(hidden = true)
    private String businessScope;
    private String regNo;
    private String payeeName;
    private String settleMode;
    private String invoiceHeader;
    private String invoiceTaxNo;
    private String invoiceAddrTel;
    private String invoiceBankAccount;
    private BigDecimal prepaidRatio;
    private String remark1;
    private String remark2;
    private String custom1;
    private String coopAttach;
    private String bankAccountsJson;
    private String settleCycle;
    private String manageScope;
    private String quoteInclude;
    private String orderReceiverName;
    private String perfEvalCycle;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date lastScoreTime;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date nextEvalTime;
    private String enterpriseNature;
    private String bankBranchCode;
    private String bankAddress;
    private String mnemonic;
    private String supplierSource;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date developDate;
    private String defaultWarehouse;
    private String imAccount;
    private String scoreScheme;
    private Integer settleDays;
    private String remark3;
    private String coopTags;
    private String supplierRegion;
    private String countryCity;
    private String legalPerson;
    private String englishName;
    private String regCountry;
    private String businessAddress;
    private String supplierAttach;
    private String contactListJson;
    private String addressListJson;
    private String leadTime;
    private String supplyCurrency;
    private String tradeTerms;
    private String originPort;
    private String destinationPort;
    private String businessNotes;
    private String swiftCode;
    private String ibanNo;
    private String taxFormType;
    private String billingAddress;
    private String qualification;
    private String supplierRemark;
    private String riskRemark;
    /** 是否出现重大食品安全问题：是 / 否 */
    private String majorFoodSafetyIssue;
    /** 重大食品安全问题说明 */
    private String majorFoodSafetyDesc;
    private String followNote;
    private String extraAttach;
    private String lastSubmitBy;
    private String lastAuditBy;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date lastAuditAt;
    private String auditComment;

    @Schema(description = "资质附件列表")
    private List<KcgSupplierCertModel> tableCert;

    @Schema(description = "合同信息列表")
    private List<KcgSupplierContractModel> tableContract;
}
