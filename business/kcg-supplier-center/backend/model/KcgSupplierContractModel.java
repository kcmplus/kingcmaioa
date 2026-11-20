package com.kingcmaioa.model.kcgsupplier;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 供应商合同子表行
 */
@Data
@Schema(description = "供应商合同")
public class KcgSupplierContractModel {

    private String id;
    private String foreignId;
    private String contractNo;
    private String contractName;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date contractStart;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date contractEnd;
    private BigDecimal contractAmount;
    private String contractSettle;
    private String contractFile;
    private String contractStatus;
}
