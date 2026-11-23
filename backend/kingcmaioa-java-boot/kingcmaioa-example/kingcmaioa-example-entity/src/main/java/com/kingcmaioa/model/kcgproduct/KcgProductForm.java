package com.kingcmaioa.model.kcgproduct;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 商品中心表单
 */
@Data
@Schema(description = "商品中心表单")
public class KcgProductForm {

    @Schema(description = "主键")
    private String id;

    private String skuCode;
    private String spuCode;
    private String productName;
    private String productNameEn;
    private String shortName;
    private String barcode;
    private String productType;
    private String materialType;
    private String brand;
    private String productSeries;
    private String productTags;
    private String category1;
    private String category2;
    private String category3;
    private String virtualCategory;
    private String defaultSupplierId;
    private String defaultSupplierCode;
    private String defaultSupplierName;
    /** 图片 JSON 字符串或数组序列化结果 */
    private String productImages;
    private String productDesc;
    private String orderRemark;
    private String internalRemark;
    private String specModel;
    private String baseUnit;
    private String packConvert;
    private String netContent;
    private BigDecimal grossWeight;
    private String sizeLwh;
    private BigDecimal purchasePrice;
    /** 头程费用 */
    private BigDecimal firstMileFee;
    private String taxRate;
    private BigDecimal salePrice;
    private BigDecimal marketPrice;
    private BigDecimal costPrice;
    private BigDecimal protectedPrice;
    private String currency;
    private BigDecimal wholesalePrice;
    private BigDecimal memberPrice;
    private BigDecimal grossMargin;
    private String defaultWarehouse;
    private BigDecimal safetyStock;
    private BigDecimal reorderPoint;
    private Integer shelfLifeDays;
    private Integer expireWarnDays;
    private Integer batchManage;
    private String storageCond;
    private String originPlace;
    private BigDecimal availableStock;
    private BigDecimal lockStock;
    private String specFile;
    private String saleStatus;
    private Integer disabledMark;

    private String colorSpec;
    private String salesUnit;
    private String purchaseUnit;
    private BigDecimal netWeight;
    private BigDecimal lengthCm;
    private BigDecimal widthCm;
    private BigDecimal heightCm;
    private BigDecimal volumeCm3;
    private String mainImage;
    private String galleryImages;
    private String packageImage;
    private String inspectionReport;
    private String certificateFile;
    private String shelfLifeUnit;
    private Integer stopSaleDays;
    private Integer stopReceiveDays;
    private BigDecimal storageTempMin;
    private BigDecimal storageTempMax;
    private String manufacturer;
    private String productionLicenseNo;
    private String ingredients;
    private String allergenInfo;
    private Integer productionDateManaged;
    private Integer inventorySyncEnabled;
    private String inventorySyncRule;
    private BigDecimal inventorySyncRatio;
    private BigDecimal channelSafetyDeduction;
    private Integer presaleEnabled;
    private Date presaleStartAt;
    private Date presaleEndAt;
    private Date expectedArrivalDate;
    private BigDecimal presaleTotalQty;
    private BigDecimal presaleQty3d;
    private BigDecimal presaleQty7d;
    private BigDecimal presaleQty15d;
    private BigDecimal presaleQty30d;
    private BigDecimal presaleQty45d;
    private String defaultZoneId;
    private String defaultLocationId;
    private String pickingLocationId;
    private String replenishmentLocationId;
    private BigDecimal maxLocationQty;
    private BigDecimal minReplenishQty;
    private Integer mixedStorageAllowed;
    private String productStatus;
    /** 内部审核状态：draft/auditing/passed/rejected */
    private String productAuditStatus;
    /** 供应商审核状态：draft/auditing/passed/rejected */
    private String supplierAuditStatus;
    private String lastSubmitBy;
    private java.util.Date lastSubmitAt;
    private String lastAuditBy;
    private java.util.Date lastAuditAt;
    private String auditComment;
    private String supplierLastSubmitBy;
    private java.util.Date supplierLastSubmitAt;
    private String supplierLastAuditBy;
    private java.util.Date supplierLastAuditAt;
    private String supplierAuditComment;
    private String purchaseStatus;
    private Integer allowNegativeStock;
    private Integer returnable;
    private Integer breakBulkAllowed;
    private Integer serialManaged;
    private Integer weightedProduct;
    private String attributeTemplateId;
    private String attributeJson;

    /** 统一配料表状态：pending/auditing/passed/us_label */
    @Schema(description = "统一配料表状态")
    private String unifiedIngredientStatus;
    /** 统一配料表文件 JSON */
    @Schema(description = "统一配料表文件")
    private String unifiedIngredientFile;
    /** 统一配料表版本 */
    @Schema(description = "统一配料表版本")
    private String unifiedIngredientVer;
    /** 供应商资料齐全状态 */
    @Schema(description = "供应商资料状态")
    private String supplierDocStatus;
    @Schema(description = "KCG 商品ID")
    private String kcgId;

    /** 供应商与采购价格子表（含阶梯价） */
    @Schema(description = "供应商采购价格列表")
    private List<KcgProductSupplierModel> tableSupplier;

    /** 条码子表 */
    @Schema(description = "条码列表")
    private List<KcgProductBarcodeModel> tableBarcode;

    /** 分仓库存子表 */
    @Schema(description = "分仓库存列表")
    private List<KcgProductWarehouseModel> tableWarehouse;
}
