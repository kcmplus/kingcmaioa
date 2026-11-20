package com.kingcmaioa.model.kcgproduct;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 商品条码子表行
 */
@Data
@Schema(description = "商品条码")
public class KcgProductBarcodeModel {

    private String id;
    private String foreignId;
    private String barcodeType;
    private String barcodeValue;
    private BigDecimal barcodeQty;
    private String packageLevel;
    private String parentPackageUnit;
    private BigDecimal conversionQty;
    private Integer isPrimaryBarcode;
    private Integer barcodeStatus;
}
