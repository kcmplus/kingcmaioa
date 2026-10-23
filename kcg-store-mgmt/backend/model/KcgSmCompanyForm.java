package com.kingcmaioa.model.kcgstoremgmt;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
@Schema(description = "KcgSmCompanyForm")
public class KcgSmCompanyForm {

    private String id;
    private String accountNo;
    private String companyName;
    private String legalName;
    private String dbaName;
    private String companyType;
    private String ein;
    private String regAddress;
    private String billAddress;
    private String shipAddress;
    private String contactName;
    private String contactPhone;
    private String contactEmail;
    private String apName;
    private String apEmail;
    private String apPhone;
    private String accountStatus;
    private String creditStatus;
    private String tradeMethod;
    private String paymentTerm;
    private String legalRep;
    private String legalPhone;
    private String bizLicense;
    private String taxCert;
    private String remark;
    private String customerId;
    private BigDecimal creditLimit;
    private Integer disabledMark;
}