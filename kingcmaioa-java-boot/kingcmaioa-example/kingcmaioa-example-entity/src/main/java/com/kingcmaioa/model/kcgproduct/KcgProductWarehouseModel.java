package com.kingcmaioa.model.kcgproduct;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 商品分仓库存子表行
 */
@Data
@Schema(description = "商品分仓库存")
public class KcgProductWarehouseModel {

    private String id;
    private String foreignId;
    private String warehouseId;
    private String warehouseName;
    private BigDecimal actualStock;
    private BigDecimal virtualStock;
    private BigDecimal safetyStockMin;
    private BigDecimal safetyStockMax;
    private Integer safetyDaysMin;
    private Integer safetyDaysMax;
    private Long sortCode;
}
