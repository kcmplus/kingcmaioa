package com.kingcmaioa.model.kcgprecoopproduct;

import com.kingcmaioa.base.Pagination;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 预合作商品分页
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class KcgPreCoopProductPagination extends Pagination {

    @Schema(description = "关键词（名称/SKU/条码/供应商）")
    private String keyword;

    @Schema(description = "商品ID")
    private String productId;

    @Schema(description = "供应商ID")
    private String supplierId;

    @Schema(description = "SKU")
    private String skuCode;

    @Schema(description = "状态 valid/invalid，默认 valid")
    private String status;
}
