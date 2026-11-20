package com.kingcmaioa.model.kcgproduct;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 批量关联供应商
 */
@Data
@Schema(description = "批量关联供应商")
public class KcgProductBatchLinkSupplierForm {

    @Schema(description = "商品ID列表")
    private List<String> productIds;

    @Schema(description = "供应商ID")
    private String supplierId;

    @Schema(description = "是否设为默认供应商（若商品尚无默认，也会自动设为默认）")
    private Boolean setAsDefault;
}
