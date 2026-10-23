package com.kingcmaioa.entity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.Version;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 客户主表 mt_kcg_customer
 */
@Data
@TableName("mt_kcg_customer")
public class KcgCustomerEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "applyNo", updateStrategy = FieldStrategy.ALWAYS)
    private String applyNo;

    @TableField(value = "smCompanyId", updateStrategy = FieldStrategy.ALWAYS)
    private String smCompanyId;

    @TableField(value = "applyDate", updateStrategy = FieldStrategy.ALWAYS)
    @JSONField(format = "yyyy-MM-dd")
    private Date applyDate;

    @TableField(value = "customerSource", updateStrategy = FieldStrategy.ALWAYS)
    private String customerSource;

    @TableField(value = "bizRegion", updateStrategy = FieldStrategy.ALWAYS)
    private String bizRegion;

    @TableField(value = "salesOwner", updateStrategy = FieldStrategy.ALWAYS)
    private String salesOwner;

    @TableField(value = "salesOwnerName", updateStrategy = FieldStrategy.ALWAYS)
    private String salesOwnerName;

    @TableField(value = "legalName", updateStrategy = FieldStrategy.ALWAYS)
    private String legalName;

    @TableField(value = "dbaName", updateStrategy = FieldStrategy.ALWAYS)
    private String dbaName;

    @TableField(value = "federalTaxId", updateStrategy = FieldStrategy.ALWAYS)
    private String federalTaxId;

    @TableField(value = "businessType", updateStrategy = FieldStrategy.ALWAYS)
    private String businessType;

    @TableField(value = "ownershipType", updateStrategy = FieldStrategy.ALWAYS)
    private String ownershipType;

    @TableField(value = "regState", updateStrategy = FieldStrategy.ALWAYS)
    private String regState;

    @TableField(value = "foundDate", updateStrategy = FieldStrategy.ALWAYS)
    @JSONField(format = "yyyy-MM-dd")
    private Date foundDate;

    @TableField(value = "companyPhone", updateStrategy = FieldStrategy.ALWAYS)
    private String companyPhone;

    @TableField(value = "fax", updateStrategy = FieldStrategy.ALWAYS)
    private String fax;

    @TableField(value = "companyEmail", updateStrategy = FieldStrategy.ALWAYS)
    private String companyEmail;

    @TableField(value = "yearsInBusiness", updateStrategy = FieldStrategy.ALWAYS)
    private String yearsInBusiness;

    @TableField(value = "employeeCount", updateStrategy = FieldStrategy.ALWAYS)
    private String employeeCount;

    @TableField(value = "leasedPremises", updateStrategy = FieldStrategy.ALWAYS)
    private Integer leasedPremises;

    @TableField(value = "monthlyRent", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal monthlyRent;

    @TableField(value = "regStreet", updateStrategy = FieldStrategy.ALWAYS)
    private String regStreet;

    @TableField(value = "regCity", updateStrategy = FieldStrategy.ALWAYS)
    private String regCity;

    @TableField(value = "regStateAddr", updateStrategy = FieldStrategy.ALWAYS)
    private String regStateAddr;

    @TableField(value = "regZip", updateStrategy = FieldStrategy.ALWAYS)
    private String regZip;

    @TableField(value = "shipSameAsReg", updateStrategy = FieldStrategy.ALWAYS)
    private Integer shipSameAsReg;

    @TableField(value = "shipStreet", updateStrategy = FieldStrategy.ALWAYS)
    private String shipStreet;

    @TableField(value = "shipCity", updateStrategy = FieldStrategy.ALWAYS)
    private String shipCity;

    @TableField(value = "shipState", updateStrategy = FieldStrategy.ALWAYS)
    private String shipState;

    @TableField(value = "shipZip", updateStrategy = FieldStrategy.ALWAYS)
    private String shipZip;

    @TableField(value = "apName", updateStrategy = FieldStrategy.ALWAYS)
    private String apName;

    @TableField(value = "apTitle", updateStrategy = FieldStrategy.ALWAYS)
    private String apTitle;

    @TableField(value = "apPhone", updateStrategy = FieldStrategy.ALWAYS)
    private String apPhone;

    @TableField(value = "apFax", updateStrategy = FieldStrategy.ALWAYS)
    private String apFax;

    @TableField(value = "apEmail", updateStrategy = FieldStrategy.ALWAYS)
    private String apEmail;

    @TableField(value = "invoiceRecvMethod", updateStrategy = FieldStrategy.ALWAYS)
    private String invoiceRecvMethod;

    @TableField(value = "statementRecvMethod", updateStrategy = FieldStrategy.ALWAYS)
    private String statementRecvMethod;

    @TableField(value = "bankName", updateStrategy = FieldStrategy.ALWAYS)
    private String bankName;

    @TableField(value = "bankBranch", updateStrategy = FieldStrategy.ALWAYS)
    private String bankBranch;

    @TableField(value = "bankContact", updateStrategy = FieldStrategy.ALWAYS)
    private String bankContact;

    @TableField(value = "bankPhone", updateStrategy = FieldStrategy.ALWAYS)
    private String bankPhone;

    @TableField(value = "accountType", updateStrategy = FieldStrategy.ALWAYS)
    private String accountType;

    @TableField(value = "bankAccountNo", updateStrategy = FieldStrategy.ALWAYS)
    private String bankAccountNo;

    @TableField(value = "settleMethod", updateStrategy = FieldStrategy.ALWAYS)
    private String settleMethod;

    @TableField(value = "applyCreditLimit", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal applyCreditLimit;

    @TableField(value = "applyPaymentTerm", updateStrategy = FieldStrategy.ALWAYS)
    private String applyPaymentTerm;

    @TableField(value = "estMonthlyPurchase", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal estMonthlyPurchase;

    @TableField(value = "creditRemark", updateStrategy = FieldStrategy.ALWAYS)
    private String creditRemark;

    @TableField(value = "taxExempt", updateStrategy = FieldStrategy.ALWAYS)
    private String taxExempt;

    @TableField(value = "resaleCertNo", updateStrategy = FieldStrategy.ALWAYS)
    private String resaleCertNo;

    @TableField(value = "taxEffectiveDate", updateStrategy = FieldStrategy.ALWAYS)
    @JSONField(format = "yyyy-MM-dd")
    private Date taxEffectiveDate;

    @TableField(value = "taxExpireDate", updateStrategy = FieldStrategy.ALWAYS)
    @JSONField(format = "yyyy-MM-dd")
    private Date taxExpireDate;

    @TableField(value = "authRepName", updateStrategy = FieldStrategy.ALWAYS)
    private String authRepName;

    @TableField(value = "authRepTitle", updateStrategy = FieldStrategy.ALWAYS)
    private String authRepTitle;

    @TableField(value = "eSignature", updateStrategy = FieldStrategy.ALWAYS)
    private String eSignature;

    @TableField(value = "signDate", updateStrategy = FieldStrategy.ALWAYS)
    @JSONField(format = "yyyy-MM-dd")
    private Date signDate;

    @TableField(value = "needPersonalGuarantee", updateStrategy = FieldStrategy.ALWAYS)
    private Integer needPersonalGuarantee;

    @TableField(value = "guarantorName", updateStrategy = FieldStrategy.ALWAYS)
    private String guarantorName;

    @TableField(value = "guarantorSsn", updateStrategy = FieldStrategy.ALWAYS)
    private String guarantorSsn;

    @TableField(value = "pgDocument", updateStrategy = FieldStrategy.ALWAYS)
    private String pgDocument;

    @TableField(value = "attBusinessLicense", updateStrategy = FieldStrategy.ALWAYS)
    private String attBusinessLicense;

    @TableField(value = "attFederalTaxId", updateStrategy = FieldStrategy.ALWAYS)
    private String attFederalTaxId;

    @TableField(value = "attResaleCert", updateStrategy = FieldStrategy.ALWAYS)
    private String attResaleCert;

    @TableField(value = "attTaxExempt", updateStrategy = FieldStrategy.ALWAYS)
    private String attTaxExempt;

    @TableField(value = "attBankCert", updateStrategy = FieldStrategy.ALWAYS)
    private String attBankCert;

    @TableField(value = "attOther", updateStrategy = FieldStrategy.ALWAYS)
    private String attOther;

    @TableField(value = "customerStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String customerStatus;

    @TableField(value = "disabledMark", updateStrategy = FieldStrategy.ALWAYS)
    private Integer disabledMark;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_flow_id")
    private String flowId;

    @TableField("f_version")
    @Version
    private Integer version;

    @TableField("f_flow_task_id")
    private String flowTaskId;

    @TableField("f_flow_state")
    private Integer flowState;

    @TableField("f_creator_time")
    private Date creatorTime;

    @TableField("f_creator_user_id")
    private String creatorUserId;

    @TableField("f_last_modify_time")
    private Date lastModifyTime;

    @TableField("f_last_modify_user_id")
    private String lastModifyUserId;

    @TableField(exist = false)
    @JSONField(name = "tableOwner")
    private List<KcgCustomerOwnerEntity> tableOwner;

    @TableField(exist = false)
    @JSONField(name = "tableTradeRef")
    private List<KcgCustomerTradeRefEntity> tableTradeRef;

    @TableField(exist = false)
    @JSONField(name = "tableStore")
    private List<KcgCustomerStoreEntity> tableStore;

    @TableField(exist = false)
    private String accountNo;

    @TableField(exist = false)
    private String companyName;

    @TableField(exist = false)
    private Integer storeCount;
}
