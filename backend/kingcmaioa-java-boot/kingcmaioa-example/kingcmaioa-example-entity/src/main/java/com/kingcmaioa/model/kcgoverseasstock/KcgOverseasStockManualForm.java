package com.kingcmaioa.model.kcgoverseasstock;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 国外仓库存手工调整
 */
@Data
public class KcgOverseasStockManualForm {

    /** US-NJ / US-LA / US-NY */
    private String warehouseCode;
    private String productId;
    /** manual_in / manual_out */
    private String changeType;
    private BigDecimal changeQty;
    private String remark;
}
