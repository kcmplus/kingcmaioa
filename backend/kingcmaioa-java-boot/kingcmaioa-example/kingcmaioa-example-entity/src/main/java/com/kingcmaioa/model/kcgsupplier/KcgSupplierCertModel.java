package com.kingcmaioa.model.kcgsupplier;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * 供应商资质子表行
 */
@Data
@Schema(description = "供应商资质")
public class KcgSupplierCertModel {

    private String id;
    private String foreignId;
    private String certType;
    private String certNo;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date certStart;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date certEnd;
    private String certFile;
    private Integer certWarnDays;
    private String certRemark;
}
