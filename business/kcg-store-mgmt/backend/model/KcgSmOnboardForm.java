package com.kingcmaioa.model.kcgstoremgmt;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
@Schema(description = "KcgSmOnboardForm")
public class KcgSmOnboardForm {

    private String id;
    private String applyNo;
    private String storeId;
    private String companyId;
    private String status;
    private String legalName;
    private String dbaName;
    private String companyType;
    private String ein;
    private String regAddress;
    private String billAddress;
    private String shipAddress;
    private String apName;
    private String apEmail;
    private String attCompanyCert;
    private String attEinCert;
    private String applicant;
    private String applicantId;
    private String auditOpinion;
    private Integer billSameAsReg;
    private Integer shipSameAsStore;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date applyTime;
    private Boolean submit;
}