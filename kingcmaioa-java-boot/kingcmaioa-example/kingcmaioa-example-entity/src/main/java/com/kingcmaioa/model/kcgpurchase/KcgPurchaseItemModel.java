package com.kingcmaioa.model.kcgpurchase;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class KcgPurchaseItemModel {
    private String id;
    private String productId;
    private String skuCode;
    private String productName;
    private String productNameEn;
    private String upcCode;
    private String specModel;
    private String baseUnit;
    private BigDecimal qty;
    private BigDecimal intactQty;
    private BigDecimal damageQty;
    private BigDecimal lostQty;
    private BigDecimal unitPrice;
    private String taxRate;
    private BigDecimal lineAmount;
    private BigDecimal receivedQty;
    private String batchNo;
    private String lineRemark;
    private String targetWarehouse;
    private BigDecimal suggestQty;
    private BigDecimal availableQty;
    private BigDecimal demandQty;
    private String unifiedRecipe;
    private String unifiedRecipeUrl;
    private String unifiedIngredientFile;
}
