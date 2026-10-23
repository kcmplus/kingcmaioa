package com.kingcmaioa.model.kcgdomesticstock;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 国内仓库存手工调整
 */
@Data
public class KcgDomesticStockManualForm {

    private String warehouseCode;
    private String productId;
    /** manual_in / manual_out */
    private String changeType;
    private BigDecimal changeQty;
    private String remark;
}
