package com.kingcmaioa.model.kcgpurchase;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 选品购物车一键创建采购单
 */
@Data
public class KcgPurchaseCartForm {
    private List<CartItem> items;
    /** Optional supplier selected at purchase time; this does not change the product default. */
    private String supplierId;

    @Data
    public static class CartItem {
        private String productId;
        private BigDecimal qty;
        private BigDecimal salePrice;
    }
}
