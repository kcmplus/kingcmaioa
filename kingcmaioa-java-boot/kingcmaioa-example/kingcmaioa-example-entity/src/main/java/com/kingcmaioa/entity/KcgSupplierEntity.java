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
 * 供应商主表 mt_kcg_supplier（复用低代码现网表，补齐清单字段）
 */
@Data
@TableName("mt_kcg_supplier")
public class KcgSupplierEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "supplierCode", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierCode;

    @TableField(value = "supplierName", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierName;

    @TableField(value = "supplierShort", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierShort;

    @TableField(value = "supplierType", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierType;

    @TableField(value = "creditCode", updateStrategy = FieldStrategy.ALWAYS)
    private String creditCode;

    @TableField(value = "mainCategory", updateStrategy = FieldStrategy.ALWAYS)
    private String mainCategory;

    @TableField(value = "foundDate", updateStrategy = FieldStrategy.ALWAYS)
    @JSONField(format = "yyyy-MM-dd")
    private Date foundDate;

    @TableField(value = "regCapital", updateStrategy = FieldStrategy.ALWAYS)
    private String regCapital;

    @TableField(value = "website", updateStrategy = FieldStrategy.ALWAYS)
    private String website;

    @TableField(value = "regAddress", updateStrategy = FieldStrategy.ALWAYS)
    private String regAddress;

    @TableField(value = "bizArea", updateStrategy = FieldStrategy.ALWAYS)
    private String bizArea;

    @TableField(value = "contactName", updateStrategy = FieldStrategy.ALWAYS)
    private String contactName;

    @TableField(value = "contactPhone", updateStrategy = FieldStrategy.ALWAYS)
    private String contactPhone;

    @TableField(value = "contactEmail", updateStrategy = FieldStrategy.ALWAYS)
    private String contactEmail;

    @TableField(value = "financeContact", updateStrategy = FieldStrategy.ALWAYS)
    private String financeContact;

    @TableField(value = "financePhone", updateStrategy = FieldStrategy.ALWAYS)
    private String financePhone;

    @TableField(value = "settleType", updateStrategy = FieldStrategy.ALWAYS)
    private String settleType;

    @TableField(value = "currency", updateStrategy = FieldStrategy.ALWAYS)
    private String currency;

    @TableField(value = "invoiceType", updateStrategy = FieldStrategy.ALWAYS)
    private String invoiceType;

    @TableField(value = "taxRate", updateStrategy = FieldStrategy.ALWAYS)
    private String taxRate;

    @TableField(value = "bankAccountName", updateStrategy = FieldStrategy.ALWAYS)
    private String bankAccountName;

    @TableField(value = "bankName", updateStrategy = FieldStrategy.ALWAYS)
    private String bankName;

    @TableField(value = "bankAccountNo", updateStrategy = FieldStrategy.ALWAYS)
    private String bankAccountNo;

    @TableField(value = "licenseExpire", updateStrategy = FieldStrategy.ALWAYS)
    @JSONField(format = "yyyy-MM-dd")
    private Date licenseExpire;

    @TableField(value = "foodLicenseNo", updateStrategy = FieldStrategy.ALWAYS)
    private String foodLicenseNo;

    @TableField(value = "foodLicenseExpire", updateStrategy = FieldStrategy.ALWAYS)
    @JSONField(format = "yyyy-MM-dd")
    private Date foodLicenseExpire;

    @TableField(value = "qualityCert", updateStrategy = FieldStrategy.ALWAYS)
    private String qualityCert;

    @TableField(value = "partnerLevel", updateStrategy = FieldStrategy.ALWAYS)
    private String partnerLevel;

    @TableField(value = "buyerOwner", updateStrategy = FieldStrategy.ALWAYS)
    private String buyerOwner;

    @TableField(value = "supplyRemark", updateStrategy = FieldStrategy.ALWAYS)
    private String supplyRemark;

    @TableField(value = "supplierStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierStatus;

    @TableField(value = "onTimeRate", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal onTimeRate;

    @TableField(value = "qualityRate", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal qualityRate;

    @TableField(value = "disabledMark", updateStrategy = FieldStrategy.ALWAYS)
    private Integer disabledMark;

    /** 省市区 */
    @TableField(value = "provinceCityDistrict", updateStrategy = FieldStrategy.ALWAYS)
    private String provinceCityDistrict;

    /** 详细地址 */
    @TableField(value = "detailAddress", updateStrategy = FieldStrategy.ALWAYS)
    private String detailAddress;

    /** 信用额度 */
    @TableField(value = "creditLimit", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal creditLimit;

    /** 交货周期(天) */
    @TableField(value = "leadTimeDays", updateStrategy = FieldStrategy.ALWAYS)
    private Integer leadTimeDays;

    /** 供货方式 */
    @TableField(value = "supplyMethod", updateStrategy = FieldStrategy.ALWAYS)
    private String supplyMethod;

    /** 最小起订金额 */
    @TableField(value = "minOrderAmount", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal minOrderAmount;

    /** 最小起订量 */
    @TableField(value = "minOrderQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal minOrderQty;

    /** 退货业务 */
    @TableField(value = "returnBiz", updateStrategy = FieldStrategy.ALWAYS)
    private String returnBiz;

    /** 价格有效天数 */
    @TableField(value = "priceValidDays", updateStrategy = FieldStrategy.ALWAYS)
    private Integer priceValidDays;

    /** 合同附件 */
    @TableField(value = "contractAttach", updateStrategy = FieldStrategy.ALWAYS)
    private String contractAttach;

    /** 经营范围标记 */
    @TableField(value = "scopeFlags", updateStrategy = FieldStrategy.ALWAYS)
    private String scopeFlags;

    /** 公司电话 */
    @TableField(value = "telephone", updateStrategy = FieldStrategy.ALWAYS)
    private String telephone;

    /** 传真 */
    @TableField(value = "fax", updateStrategy = FieldStrategy.ALWAYS)
    private String fax;

    /** 联系地址 */
    @TableField(value = "contactAddress", updateStrategy = FieldStrategy.ALWAYS)
    private String contactAddress;

    /** 邮编 */
    @TableField(value = "zipCode", updateStrategy = FieldStrategy.ALWAYS)
    private String zipCode;

    /** 联系人职务 */
    @TableField(value = "contactTitle", updateStrategy = FieldStrategy.ALWAYS)
    private String contactTitle;

    /** 首次合作日期 */
    @TableField(value = "firstCoopDate", updateStrategy = FieldStrategy.ALWAYS)
    @JSONField(format = "yyyy-MM-dd")
    private Date firstCoopDate;

    /** 供应商评分 */
    @TableField(value = "supplierScore", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal supplierScore;

    /** 评估结果 */
    @TableField(value = "evalResult", updateStrategy = FieldStrategy.ALWAYS)
    private String evalResult;

    /** 纳税人识别号 */
    @TableField(value = "taxIdNo", updateStrategy = FieldStrategy.ALWAYS)
    private String taxIdNo;

    /** 企业类型 */
    @TableField(value = "enterpriseType", updateStrategy = FieldStrategy.ALWAYS)
    private String enterpriseType;

    /** 经营范围 */
    @TableField(value = "bizScope", updateStrategy = FieldStrategy.ALWAYS)
    @JSONField(name = "bizScope", alternateNames = {"businessScope"})
    private String bizScope;

    /** 兼容前端经营范围字段名（只读投影，不落库） */
    @TableField(exist = false)
    @JSONField(name = "businessScope")
    private String businessScope;

    /** 工商注册号 */
    @TableField(value = "regNo", updateStrategy = FieldStrategy.ALWAYS)
    private String regNo;

    /** 收款人 */
    @TableField(value = "payeeName", updateStrategy = FieldStrategy.ALWAYS)
    private String payeeName;

    /** 结算模式 */
    @TableField(value = "settleMode", updateStrategy = FieldStrategy.ALWAYS)
    private String settleMode;

    /** 发票抬头 */
    @TableField(value = "invoiceHeader", updateStrategy = FieldStrategy.ALWAYS)
    private String invoiceHeader;

    /** 发票税号 */
    @TableField(value = "invoiceTaxNo", updateStrategy = FieldStrategy.ALWAYS)
    private String invoiceTaxNo;

    /** 发票地址电话 */
    @TableField(value = "invoiceAddrTel", updateStrategy = FieldStrategy.ALWAYS)
    private String invoiceAddrTel;

    /** 发票开户行账号 */
    @TableField(value = "invoiceBankAccount", updateStrategy = FieldStrategy.ALWAYS)
    private String invoiceBankAccount;

    /** 预付比例(%) */
    @TableField(value = "prepaidRatio", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal prepaidRatio;

    @TableField(value = "remark1", updateStrategy = FieldStrategy.ALWAYS)
    private String remark1;

    @TableField(value = "remark2", updateStrategy = FieldStrategy.ALWAYS)
    private String remark2;

    @TableField(value = "custom1", updateStrategy = FieldStrategy.ALWAYS)
    private String custom1;

    /** 合作附件 */
    @TableField(value = "coopAttach", updateStrategy = FieldStrategy.ALWAYS)
    private String coopAttach;

    /** 多银行账户 JSON */
    @TableField(value = "bankAccountsJson", updateStrategy = FieldStrategy.ALWAYS)
    private String bankAccountsJson;

    /** 结算周期 */
    @TableField(value = "settleCycle", updateStrategy = FieldStrategy.ALWAYS)
    private String settleCycle;

    /** 经营管理范围 */
    @TableField(value = "manageScope", updateStrategy = FieldStrategy.ALWAYS)
    private String manageScope;

    /** 报价包含 */
    @TableField(value = "quoteInclude", updateStrategy = FieldStrategy.ALWAYS)
    private String quoteInclude;

    /** 接收订单人 */
    @TableField(value = "orderReceiverName", updateStrategy = FieldStrategy.ALWAYS)
    private String orderReceiverName;

    /** 绩效评价周期 */
    @TableField(value = "perfEvalCycle", updateStrategy = FieldStrategy.ALWAYS)
    private String perfEvalCycle;

    /** 最近评分时间 */
    @TableField(value = "lastScoreTime", updateStrategy = FieldStrategy.ALWAYS)
    @JSONField(format = "yyyy-MM-dd")
    private Date lastScoreTime;

    /** 下次评价时间 */
    @TableField(value = "nextEvalTime", updateStrategy = FieldStrategy.ALWAYS)
    @JSONField(format = "yyyy-MM-dd")
    private Date nextEvalTime;

    /** 经营性质 */
    @TableField(value = "enterpriseNature", updateStrategy = FieldStrategy.ALWAYS)
    private String enterpriseNature;

    /** 开户行行号 */
    @TableField(value = "bankBranchCode", updateStrategy = FieldStrategy.ALWAYS)
    private String bankBranchCode;

    /** 开户地址 */
    @TableField(value = "bankAddress", updateStrategy = FieldStrategy.ALWAYS)
    private String bankAddress;

    /** 助记符 */
    @TableField(value = "mnemonic", updateStrategy = FieldStrategy.ALWAYS)
    private String mnemonic;

    /** 供应商来源 */
    @TableField(value = "supplierSource", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierSource;

    /** 发展日期 */
    @TableField(value = "developDate", updateStrategy = FieldStrategy.ALWAYS)
    @JSONField(format = "yyyy-MM-dd")
    private Date developDate;

    /** 默认仓库 */
    @TableField(value = "defaultWarehouse", updateStrategy = FieldStrategy.ALWAYS)
    private String defaultWarehouse;

    /** 旺旺/即时通讯 */
    @TableField(value = "imAccount", updateStrategy = FieldStrategy.ALWAYS)
    private String imAccount;

    /** 供应商评分方案 */
    @TableField(value = "scoreScheme", updateStrategy = FieldStrategy.ALWAYS)
    private String scoreScheme;

    /** 账期天数 */
    @TableField(value = "settleDays", updateStrategy = FieldStrategy.ALWAYS)
    private Integer settleDays;

    /** 备注3 */
    @TableField(value = "remark3", updateStrategy = FieldStrategy.ALWAYS)
    private String remark3;

    /** 合作标签 */
    @TableField(value = "coopTags", updateStrategy = FieldStrategy.ALWAYS)
    private String coopTags;

    /** 供应商区域：国内/海外 */
    @TableField(value = "supplierRegion", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierRegion;

    /** 国家/城市，如：中国/深圳 */
    @TableField(value = "countryCity", updateStrategy = FieldStrategy.ALWAYS)
    private String countryCity;

    /** 法定代表人 */
    @TableField(value = "legalPerson", updateStrategy = FieldStrategy.ALWAYS)
    private String legalPerson;

    /** 英文注册名称 */
    @TableField(value = "englishName", updateStrategy = FieldStrategy.ALWAYS)
    private String englishName;

    /** 注册国家/州 */
    @TableField(value = "regCountry", updateStrategy = FieldStrategy.ALWAYS)
    private String regCountry;

    /** 经营地址 */
    @TableField(value = "businessAddress", updateStrategy = FieldStrategy.ALWAYS)
    private String businessAddress;

    /** 品牌（基础数据 kcgSupplierBrand 维护，下拉选择） */
    @TableField(value = "brand", updateStrategy = FieldStrategy.ALWAYS)
    private String brand;

    /** 供应商资料附件JSON */
    @TableField(value = "supplierAttach", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierAttach;

    /** 联系人列表JSON */
    @TableField(value = "contactListJson", updateStrategy = FieldStrategy.ALWAYS)
    private String contactListJson;

    /** 地址列表JSON */
    @TableField(value = "addressListJson", updateStrategy = FieldStrategy.ALWAYS)
    private String addressListJson;

    /** 货期 */
    @TableField(value = "leadTime", updateStrategy = FieldStrategy.ALWAYS)
    private String leadTime;

    /** 供货币种 */
    @TableField(value = "supplyCurrency", updateStrategy = FieldStrategy.ALWAYS)
    private String supplyCurrency;

    /** 贸易条款 */
    @TableField(value = "tradeTerms", updateStrategy = FieldStrategy.ALWAYS)
    private String tradeTerms;

    /** 起运港 */
    @TableField(value = "originPort", updateStrategy = FieldStrategy.ALWAYS)
    private String originPort;

    /** 目的港 */
    @TableField(value = "destinationPort", updateStrategy = FieldStrategy.ALWAYS)
    private String destinationPort;

    /** 业务备注 */
    @TableField(value = "businessNotes", updateStrategy = FieldStrategy.ALWAYS)
    private String businessNotes;

    /** SWIFT代码 */
    @TableField(value = "swiftCode", updateStrategy = FieldStrategy.ALWAYS)
    private String swiftCode;

    /** IBAN账号 */
    @TableField(value = "ibanNo", updateStrategy = FieldStrategy.ALWAYS)
    private String ibanNo;

    /** 纳税人类型 */
    @TableField(value = "taxFormType", updateStrategy = FieldStrategy.ALWAYS)
    private String taxFormType;

    /** 账单地址 */
    @TableField(value = "billingAddress", updateStrategy = FieldStrategy.ALWAYS)
    private String billingAddress;

    /** 资质状态 */
    @TableField(value = "qualification", updateStrategy = FieldStrategy.ALWAYS)
    private String qualification;

    /** 供应商备注 */
    @TableField(value = "supplierRemark", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierRemark;

    /** 风险备注 */
    @TableField(value = "riskRemark", updateStrategy = FieldStrategy.ALWAYS)
    private String riskRemark;

    /** 是否出现重大食品安全问题：是 / 否 */
    @TableField(value = "majorFoodSafetyIssue", updateStrategy = FieldStrategy.ALWAYS)
    private String majorFoodSafetyIssue;

    /** 重大食品安全问题说明 */
    @TableField(value = "majorFoodSafetyDesc", updateStrategy = FieldStrategy.ALWAYS)
    private String majorFoodSafetyDesc;

    /** 跟进记录 */
    @TableField(value = "followNote", updateStrategy = FieldStrategy.ALWAYS)
    private String followNote;

    /** 补充附件JSON */
    @TableField(value = "extraAttach", updateStrategy = FieldStrategy.ALWAYS)
    private String extraAttach;

    /** 最后提交审核人 */
    @TableField(value = "lastSubmitBy", updateStrategy = FieldStrategy.ALWAYS)
    private String lastSubmitBy;

    /** 最后审核人 */
    @TableField(value = "lastAuditBy", updateStrategy = FieldStrategy.ALWAYS)
    private String lastAuditBy;

    /** 最后审核时间 */
    @TableField(value = "lastAuditAt", updateStrategy = FieldStrategy.ALWAYS)
    private Date lastAuditAt;

    /** 审核意见 */
    @TableField(value = "auditComment", updateStrategy = FieldStrategy.ALWAYS)
    private String auditComment;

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

    /** 资质附件子表（非表字段） */
    @TableField(exist = false)
    @JSONField(name = "tableCert")
    private List<KcgSupplierCertEntity> tableCert;

    /** 合同信息子表（非表字段） */
    @TableField(exist = false)
    @JSONField(name = "tableContract")
    private List<KcgSupplierContractEntity> tableContract;
}
