package com.kingcmaioa.model.kcgproduct;

import com.kingcmaioa.base.Pagination;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 商品中心分页查询
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class KcgProductPagination extends Pagination {

    @Schema(description = "关键词（名称/SKU/条码）")
    private String keyword;

    @Schema(description = "商品名称")
    private String productName;

    @Schema(description = "SKU")
    private String skuCode;

    @Schema(description = "条码")
    private String barcode;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "一级类目")
    private String category1;

    @Schema(description = "分类（前端别名，等同 category1）")
    private String category;

    @Schema(description = "销售状态")
    private String saleStatus;

    @Schema(description = "商品类型")
    private String productType;

    @Schema(description = "商品属性")
    private String materialType;

    @Schema(description = "商品状态")
    private String productStatus;

    @Schema(description = "状态（前端别名，等同 productStatus）")
    private String status;

    @Schema(description = "合作审核状态 draft/auditing/passed/rejected")
    /** 内部审核 */
    private String productAuditStatus;
    /** 供应商审核 */
    private String supplierAuditStatus;

    @Schema(description = "统一配料状态")
    private String ingredient;

    @Schema(description = "统一配料状态（标准字段）")
    private String unifiedIngredientStatus;

    @Schema(description = "线索池同步筛选（0/1 或 synced/unsynced）")
    private String clue;

    @Schema(description = "线索池同步状态")
    private Integer clueSyncStatus;

    @Schema(description = "供应商（默认供应商或任意关联供应商）")
    private String supplierId;

    @Schema(description = "默认供应商ID")
    private String defaultSupplierId;

    @Schema(description = "供应商资料状态")
    private String supplierDocStatus;

    @Schema(description = "库存位置")
    private String stockLocation;

    @Schema(description = "回收站状态：0=正常商品，1=回收站")
    private Integer recycleStatus;

    @Schema(description = "售价下限")
    private java.math.BigDecimal salePriceMin;

    @Schema(description = "售价上限")
    private java.math.BigDecimal salePriceMax;

    @Schema(description = "创建时间起")
    private String creatorTimeStart;

    @Schema(description = "创建时间止")
    private String creatorTimeEnd;
}
