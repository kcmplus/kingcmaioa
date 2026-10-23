package com.kingcmaioa.model.kcgoverseasstock;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 国外仓批量改售卖价
 */
@Data
public class KcgOverseasStockSalePriceForm {

    /** 统一售卖价（与 items 二选一；同时传时 items 优先） */
    private BigDecimal salePrice;

    /** 库存行 ID 列表（配合统一售卖价） */
    private List<String> ids;

    /** 逐行改价 */
    private List<Item> items;

    @Data
    public static class Item {
        private String id;
        private BigDecimal salePrice;
    }
}
