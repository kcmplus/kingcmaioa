package com.kingcmaioa.model.kcgstoremgmt;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
@Schema(description = "KcgSmCreditForm")
public class KcgSmCreditForm {

    private String id;
    private String applyNo;
    private String storeId;
    private String companyId;
    private String status;
    private String applyTerm;
    private String reason;
    private String attCreditForm;
    private String bankInfo;
    private String applicant;
    private String applicantId;
    private String approvedTerm;
    private String auditOpinion;
    private String overLimitHandle;
    private BigDecimal applyLimit;
    private BigDecimal estMonthly;
    private Integer signedAuth;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date applyTime;
    private BigDecimal approvedLimit;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date effectiveDate;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date expireDate;
    private Boolean submit;
    private List<KcgSmCreditRefModel> tradeRefs;
}