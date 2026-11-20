package com.kingcmaioa.model.kcgstoremgmt;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "KcgSmCreditRefModel")
public class KcgSmCreditRefModel {

    private String id;
    private String foreignId;
    private String companyName;
    private String contactName;
    private String phone;
    private String email;
    private String coopYears;
    private Long sortCode;
}