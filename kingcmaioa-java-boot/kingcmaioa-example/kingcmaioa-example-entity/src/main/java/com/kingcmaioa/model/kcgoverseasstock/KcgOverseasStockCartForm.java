package com.kingcmaioa.model.kcgoverseasstock;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 国外仓加购建单（占位）
 */
@Data
public class KcgOverseasStockCartForm {

    private String warehouseCode;
    private List<Item> items;

    @Data
    public static class Item {
        private String productId;
        private String stockId;
        private BigDecimal qty;
        private BigDecimal salePrice;
    }
}
