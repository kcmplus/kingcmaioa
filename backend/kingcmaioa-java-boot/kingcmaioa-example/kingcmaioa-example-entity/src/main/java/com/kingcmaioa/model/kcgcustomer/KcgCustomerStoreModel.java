package com.kingcmaioa.model.kcgcustomer;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 客户门店行
 */
@Data
@Schema(description = "客户门店")
public class KcgCustomerStoreModel {
    private String id;
    private String foreignId;
    @Schema(description = "关联门店档案ID")
    private String smStoreId;
    private String storeName;
    private String storeCode;
    @Schema(description = "门店编号（展示）")
    private String storeNo;
    private String storePhone;
    private String shipContact;
    private String shipPhone;
    private String shipTime;
    private String shipRemark;
    private String billToName;
    private String billToAddress;
    private Integer billToSameAsReg;
    private String shipToName;
    private String shipToAddress;
    private Integer shipToSameAsShip;
    private Long sortCode;
}
