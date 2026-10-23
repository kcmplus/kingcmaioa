package com.kingcmaioa.model.kcgcustomer;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 客户贸易参考行
 */
@Data
@Schema(description = "客户贸易参考")
public class KcgCustomerTradeRefModel {
    private String id;
    private String foreignId;
    private String companyName;
    private String contactName;
    private String phone;
    private String email;
    private String coopYears;
    private Long sortCode;
}
