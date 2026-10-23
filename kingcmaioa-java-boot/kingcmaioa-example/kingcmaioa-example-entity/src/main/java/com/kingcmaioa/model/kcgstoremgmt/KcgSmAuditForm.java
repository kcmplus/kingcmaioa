package com.kingcmaioa.model.kcgstoremgmt;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
@Schema(description = "KcgSmAuditForm")
public class KcgSmAuditForm {

    private String id;
    private String action;
    private String auditOpinion;
    private String approvedTerm;
    private BigDecimal approvedLimit;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date effectiveDate;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date expireDate;
    private String overLimitHandle;
}