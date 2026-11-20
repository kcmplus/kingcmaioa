package com.kingcmaioa.model.kcgproduct;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 商品供应商阶梯价子表行
 */
@Data
@Schema(description = "商品供应商阶梯价")
public class KcgProductSupplierTierModel {

    private String id;
    private String foreignId;
    private String productId;
    private BigDecimal tierStartQty;
    private BigDecimal tierEndQty;
    private BigDecimal tierPurchasePrice;
    private Date priceEffectiveDate;
    private Date priceExpiryDate;
    private Long sortCode;
}
