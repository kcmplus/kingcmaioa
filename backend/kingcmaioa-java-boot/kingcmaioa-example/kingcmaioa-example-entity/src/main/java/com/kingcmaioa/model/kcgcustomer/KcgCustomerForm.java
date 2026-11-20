package com.kingcmaioa.model.kcgcustomer;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 客户与门店表单
 */
@Data
@Schema(description = "客户与门店表单")
public class KcgCustomerForm {

    private String id;
    private String applyNo;
    @Schema(description = "所属客户公司ID（可选；为空时服务端自动创建公司壳并双向绑定）")
    private String smCompanyId;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date applyDate;
    private String customerSource;
    private String bizRegion;
    private String salesOwner;
    private String salesOwnerName;
    private String legalName;
    private String dbaName;
    private String federalTaxId;
    private String businessType;
    private String ownershipType;
    private String regState;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date foundDate;
    private String companyPhone;
    private String fax;
    private String companyEmail;
    private String yearsInBusiness;
    private String employeeCount;
    private Integer leasedPremises;
    private BigDecimal monthlyRent;
    private String regStreet;
    private String regCity;
    private String regStateAddr;
    private String regZip;
    private Integer shipSameAsReg;
    private String shipStreet;
    private String shipCity;
    private String shipState;
    private String shipZip;
    private String apName;
    private String apTitle;
    private String apPhone;
    private String apFax;
    private String apEmail;
    private String invoiceRecvMethod;
    private String statementRecvMethod;
    private String bankName;
    private String bankBranch;
    private String bankContact;
    private String bankPhone;
    private String accountType;
    private String bankAccountNo;
    private String settleMethod;
    private BigDecimal applyCreditLimit;
    private String applyPaymentTerm;
    private BigDecimal estMonthlyPurchase;
    private String creditRemark;
    private String taxExempt;
    private String resaleCertNo;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date taxEffectiveDate;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date taxExpireDate;
    private String authRepName;
    private String authRepTitle;
    private String eSignature;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date signDate;
    private Integer needPersonalGuarantee;
    private String guarantorName;
    private String guarantorSsn;
    private String pgDocument;
    private String attBusinessLicense;
    private String attFederalTaxId;
    private String attResaleCert;
    private String attTaxExempt;
    private String attBankCert;
    private String attOther;
    private String customerStatus;
    private Integer disabledMark;

    @Schema(description = "负责人列表")
    private List<KcgCustomerOwnerModel> tableOwner;

    @Schema(description = "贸易参考列表")
    private List<KcgCustomerTradeRefModel> tableTradeRef;

    @Schema(description = "门店列表")
    private List<KcgCustomerStoreModel> tableStore;
}
