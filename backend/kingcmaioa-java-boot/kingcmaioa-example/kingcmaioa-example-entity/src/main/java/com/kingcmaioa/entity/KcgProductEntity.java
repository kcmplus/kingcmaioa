package com.kingcmaioa.entity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.Version;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 商品SKU主表 mt_kcg_product（复用低代码现网表，补齐清单字段）
 */
@Data
@TableName("mt_kcg_product")
public class KcgProductEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "skuCode", updateStrategy = FieldStrategy.ALWAYS)
    private String skuCode;

    @TableField(value = "spuCode", updateStrategy = FieldStrategy.ALWAYS)
    private String spuCode;

    @TableField(value = "productName", updateStrategy = FieldStrategy.ALWAYS)
    private String productName;

    @TableField(value = "productNameEn", updateStrategy = FieldStrategy.ALWAYS)
    private String productNameEn;

    @TableField(value = "shortName", updateStrategy = FieldStrategy.ALWAYS)
    private String shortName;

    @TableField(value = "barcode", updateStrategy = FieldStrategy.ALWAYS)
    private String barcode;

    @TableField(value = "productType", updateStrategy = FieldStrategy.ALWAYS)
    private String productType;

    @TableField(value = "materialType", updateStrategy = FieldStrategy.ALWAYS)
    private String materialType;

    @TableField(value = "brand", updateStrategy = FieldStrategy.ALWAYS)
    private String brand;

    @TableField(value = "productSeries", updateStrategy = FieldStrategy.ALWAYS)
    private String productSeries;

    @TableField(value = "productTags", updateStrategy = FieldStrategy.ALWAYS)
    private String productTags;

    @TableField(value = "category1", updateStrategy = FieldStrategy.ALWAYS)
    private String category1;

    @TableField(value = "category2", updateStrategy = FieldStrategy.ALWAYS)
    private String category2;

    @TableField(value = "category3", updateStrategy = FieldStrategy.ALWAYS)
    private String category3;

    @TableField(value = "virtualCategory", updateStrategy = FieldStrategy.ALWAYS)
    private String virtualCategory;

    @TableField(value = "defaultSupplierId", updateStrategy = FieldStrategy.ALWAYS)
    private String defaultSupplierId;

    @TableField(value = "defaultSupplierCode", updateStrategy = FieldStrategy.ALWAYS)
    private String defaultSupplierCode;

    @TableField(value = "defaultSupplierName", updateStrategy = FieldStrategy.ALWAYS)
    private String defaultSupplierName;

    @TableField(value = "productImages", updateStrategy = FieldStrategy.ALWAYS)
    private String productImages;

    @TableField(value = "productDesc", updateStrategy = FieldStrategy.ALWAYS)
    private String productDesc;

    @TableField(value = "orderRemark", updateStrategy = FieldStrategy.ALWAYS)
    private String orderRemark;

    @TableField(value = "internalRemark", updateStrategy = FieldStrategy.ALWAYS)
    private String internalRemark;

    @TableField(value = "specModel", updateStrategy = FieldStrategy.ALWAYS)
    private String specModel;

    @TableField(value = "baseUnit", updateStrategy = FieldStrategy.ALWAYS)
    private String baseUnit;

    @TableField(value = "packConvert", updateStrategy = FieldStrategy.ALWAYS)
    private String packConvert;

    @TableField(value = "netContent", updateStrategy = FieldStrategy.ALWAYS)
    private String netContent;

    @TableField(value = "grossWeight", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal grossWeight;

    @TableField(value = "sizeLwh", updateStrategy = FieldStrategy.ALWAYS)
    private String sizeLwh;

    @TableField(value = "purchasePrice", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal purchasePrice;

    /** 头程费用 */
    @TableField(value = "firstMileFee", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal firstMileFee;

    @TableField(value = "taxRate", updateStrategy = FieldStrategy.ALWAYS)
    private String taxRate;

    /** 基本售价（对应清单 base_price，沿用现网 salePrice） */
    @TableField(value = "salePrice", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal salePrice;

    @TableField(value = "marketPrice", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal marketPrice;

    @TableField(value = "costPrice", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal costPrice;

    @TableField(value = "protectedPrice", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal protectedPrice;

    @TableField(value = "currency", updateStrategy = FieldStrategy.ALWAYS)
    private String currency;

    @TableField(value = "wholesalePrice", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal wholesalePrice;

    @TableField(value = "memberPrice", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal memberPrice;

    @TableField(value = "grossMargin", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal grossMargin;

    @TableField(value = "defaultWarehouse", updateStrategy = FieldStrategy.ALWAYS)
    private String defaultWarehouse;

    @TableField(value = "safetyStock", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal safetyStock;

    @TableField(value = "reorderPoint", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal reorderPoint;

    @TableField(value = "shelfLifeDays", updateStrategy = FieldStrategy.ALWAYS)
    private Integer shelfLifeDays;

    @TableField(value = "expireWarnDays", updateStrategy = FieldStrategy.ALWAYS)
    private Integer expireWarnDays;

    @TableField(value = "batchManage", updateStrategy = FieldStrategy.ALWAYS)
    private Integer batchManage;

    @TableField(value = "storageCond", updateStrategy = FieldStrategy.ALWAYS)
    private String storageCond;

    @TableField(value = "originPlace", updateStrategy = FieldStrategy.ALWAYS)
    private String originPlace;

    @TableField(value = "availableStock", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal availableStock;

    @TableField(value = "lockStock", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal lockStock;

    @TableField(value = "specFile", updateStrategy = FieldStrategy.ALWAYS)
    private String specFile;

    @TableField(value = "saleStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String saleStatus;

    @TableField(value = "disabledMark", updateStrategy = FieldStrategy.ALWAYS)
    private Integer disabledMark;

    /** 回收站状态：0=正常，1=回收站。 */
    @TableField("recycleStatus")
    private Integer recycleStatus;

    @TableField(value = "colorSpec", updateStrategy = FieldStrategy.ALWAYS)
    private String colorSpec;

    @TableField(value = "salesUnit", updateStrategy = FieldStrategy.ALWAYS)
    private String salesUnit;

    @TableField(value = "purchaseUnit", updateStrategy = FieldStrategy.ALWAYS)
    private String purchaseUnit;

    @TableField(value = "netWeight", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal netWeight;

    @TableField(value = "lengthCm", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal lengthCm;

    @TableField(value = "widthCm", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal widthCm;

    @TableField(value = "heightCm", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal heightCm;

    @TableField(value = "volumeCm3", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal volumeCm3;

    @TableField(value = "mainImage", updateStrategy = FieldStrategy.ALWAYS)
    private String mainImage;

    @TableField(value = "galleryImages", updateStrategy = FieldStrategy.ALWAYS)
    private String galleryImages;

    @TableField(value = "packageImage", updateStrategy = FieldStrategy.ALWAYS)
    private String packageImage;

    @TableField(value = "inspectionReport", updateStrategy = FieldStrategy.ALWAYS)
    private String inspectionReport;

    @TableField(value = "certificateFile", updateStrategy = FieldStrategy.ALWAYS)
    private String certificateFile;

    @TableField(value = "shelfLifeUnit", updateStrategy = FieldStrategy.ALWAYS)
    private String shelfLifeUnit;

    @TableField(value = "stopSaleDays", updateStrategy = FieldStrategy.ALWAYS)
    private Integer stopSaleDays;

    @TableField(value = "stopReceiveDays", updateStrategy = FieldStrategy.ALWAYS)
    private Integer stopReceiveDays;

    @TableField(value = "storageTempMin", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal storageTempMin;

    @TableField(value = "storageTempMax", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal storageTempMax;

    @TableField(value = "manufacturer", updateStrategy = FieldStrategy.ALWAYS)
    private String manufacturer;

    @TableField(value = "productionLicenseNo", updateStrategy = FieldStrategy.ALWAYS)
    private String productionLicenseNo;

    @TableField(value = "ingredients", updateStrategy = FieldStrategy.ALWAYS)
    private String ingredients;

    @TableField(value = "allergenInfo", updateStrategy = FieldStrategy.ALWAYS)
    private String allergenInfo;

    @TableField(value = "productionDateManaged", updateStrategy = FieldStrategy.ALWAYS)
    private Integer productionDateManaged;

    @TableField(value = "inventorySyncEnabled", updateStrategy = FieldStrategy.ALWAYS)
    private Integer inventorySyncEnabled;

    @TableField(value = "inventorySyncRule", updateStrategy = FieldStrategy.ALWAYS)
    private String inventorySyncRule;

    @TableField(value = "inventorySyncRatio", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal inventorySyncRatio;

    @TableField(value = "channelSafetyDeduction", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal channelSafetyDeduction;

    @TableField(value = "presaleEnabled", updateStrategy = FieldStrategy.ALWAYS)
    private Integer presaleEnabled;

    @TableField(value = "presaleStartAt", updateStrategy = FieldStrategy.ALWAYS)
    private Date presaleStartAt;

    @TableField(value = "presaleEndAt", updateStrategy = FieldStrategy.ALWAYS)
    private Date presaleEndAt;

    @TableField(value = "expectedArrivalDate", updateStrategy = FieldStrategy.ALWAYS)
    private Date expectedArrivalDate;

    @TableField(value = "presaleTotalQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal presaleTotalQty;

    @TableField(value = "presaleQty3d", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal presaleQty3d;

    @TableField(value = "presaleQty7d", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal presaleQty7d;

    @TableField(value = "presaleQty15d", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal presaleQty15d;

    @TableField(value = "presaleQty30d", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal presaleQty30d;

    @TableField(value = "presaleQty45d", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal presaleQty45d;

    @TableField(value = "defaultZoneId", updateStrategy = FieldStrategy.ALWAYS)
    private String defaultZoneId;

    @TableField(value = "defaultLocationId", updateStrategy = FieldStrategy.ALWAYS)
    private String defaultLocationId;

    @TableField(value = "pickingLocationId", updateStrategy = FieldStrategy.ALWAYS)
    private String pickingLocationId;

    @TableField(value = "replenishmentLocationId", updateStrategy = FieldStrategy.ALWAYS)
    private String replenishmentLocationId;

    @TableField(value = "maxLocationQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal maxLocationQty;

    @TableField(value = "minReplenishQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal minReplenishQty;

    @TableField(value = "mixedStorageAllowed", updateStrategy = FieldStrategy.ALWAYS)
    private Integer mixedStorageAllowed;

    @TableField(value = "productStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String productStatus;

    @TableField(value = "purchaseStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String purchaseStatus;

    @TableField(value = "allowNegativeStock", updateStrategy = FieldStrategy.ALWAYS)
    private Integer allowNegativeStock;

    @TableField(value = "returnable", updateStrategy = FieldStrategy.ALWAYS)
    private Integer returnable;

    @TableField(value = "breakBulkAllowed", updateStrategy = FieldStrategy.ALWAYS)
    private Integer breakBulkAllowed;

    @TableField(value = "serialManaged", updateStrategy = FieldStrategy.ALWAYS)
    private Integer serialManaged;

    @TableField(value = "weightedProduct", updateStrategy = FieldStrategy.ALWAYS)
    private Integer weightedProduct;

    @TableField(value = "attributeTemplateId", updateStrategy = FieldStrategy.ALWAYS)
    private String attributeTemplateId;

    @TableField(value = "attributeJson", updateStrategy = FieldStrategy.ALWAYS)
    private String attributeJson;

    /** 系统展示用商品ID（如 kcg001） */
    @TableField(value = "kcgId", updateStrategy = FieldStrategy.ALWAYS)
    private String kcgId;

    @TableField(value = "unifiedIngredientStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String unifiedIngredientStatus;

    @TableField(value = "unifiedIngredientFile", updateStrategy = FieldStrategy.ALWAYS)
    private String unifiedIngredientFile;

    @TableField(value = "unifiedIngredientVer", updateStrategy = FieldStrategy.ALWAYS)
    private String unifiedIngredientVer;

    @TableField(value = "supplierDocStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierDocStatus;

    @TableField(value = "supplierCount", updateStrategy = FieldStrategy.ALWAYS)
    private Integer supplierCount;

    @TableField(value = "priceRangeCny", updateStrategy = FieldStrategy.ALWAYS)
    private String priceRangeCny;

    @TableField(value = "priceRangeUsd", updateStrategy = FieldStrategy.ALWAYS)
    private String priceRangeUsd;

    @TableField(value = "shelfLifePromise", updateStrategy = FieldStrategy.ALWAYS)
    private String shelfLifePromise;

    @TableField(value = "remainShelfPromise", updateStrategy = FieldStrategy.ALWAYS)
    private String remainShelfPromise;

    @TableField(value = "domesticStock", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal domesticStock;

    @TableField(value = "transitStock", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal transitStock;

    @TableField(value = "usStock", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal usStock;

    @TableField(value = "clueOrderCount", updateStrategy = FieldStrategy.ALWAYS)
    private Integer clueOrderCount;

    @TableField(value = "clueOrderQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal clueOrderQty;

    @TableField(value = "storeOrderCount", updateStrategy = FieldStrategy.ALWAYS)
    private Integer storeOrderCount;

    @TableField(value = "storeOrderQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal storeOrderQty;

    @TableField(value = "stockLocation", updateStrategy = FieldStrategy.ALWAYS)
    private String stockLocation;

    /** 同步采购线索池：0未同步 1已同步（线索池仅展示已同步商品） */
    @TableField(value = "clueSyncStatus", updateStrategy = FieldStrategy.ALWAYS)
    private Integer clueSyncStatus;

    @TableField(value = "clueSyncTime", updateStrategy = FieldStrategy.ALWAYS)
    private Date clueSyncTime;

    /** 内部审核状态：draft/auditing/passed/rejected */
    @TableField(value = "productAuditStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String productAuditStatus;

    @TableField(value = "lastSubmitBy", updateStrategy = FieldStrategy.ALWAYS)
    private String lastSubmitBy;

    @TableField(value = "lastSubmitAt", updateStrategy = FieldStrategy.ALWAYS)
    private Date lastSubmitAt;

    @TableField(value = "lastAuditBy", updateStrategy = FieldStrategy.ALWAYS)
    private String lastAuditBy;

    @TableField(value = "lastAuditAt", updateStrategy = FieldStrategy.ALWAYS)
    private Date lastAuditAt;

    @TableField(value = "auditComment", updateStrategy = FieldStrategy.ALWAYS)
    private String auditComment;

    /** 供应商审核状态：draft/auditing/passed/rejected */
    @TableField(value = "supplierAuditStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierAuditStatus;

    @TableField(value = "supplierLastSubmitBy", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierLastSubmitBy;

    @TableField(value = "supplierLastSubmitAt", updateStrategy = FieldStrategy.ALWAYS)
    private Date supplierLastSubmitAt;

    @TableField(value = "supplierLastAuditBy", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierLastAuditBy;

    @TableField(value = "supplierLastAuditAt", updateStrategy = FieldStrategy.ALWAYS)
    private Date supplierLastAuditAt;

    @TableField(value = "supplierAuditComment", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierAuditComment;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_flow_id")
    private String flowId;

    @TableField("f_version")
    @Version
    private Integer version;

    @TableField("f_flow_task_id")
    private String flowTaskId;

    @TableField("f_flow_state")
    private Integer flowState;

    @TableField("f_creator_time")
    private Date creatorTime;

    @TableField("f_creator_user_id")
    private String creatorUserId;

    @TableField("f_last_modify_time")
    private Date lastModifyTime;

    @TableField("f_last_modify_user_id")
    private String lastModifyUserId;

    /** 供应商与采购价格子表（非表字段） */
    @TableField(exist = false)
    @JSONField(name = "tableSupplier")
    private List<KcgProductSupplierEntity> tableSupplier;

    /** 条码子表（非表字段） */
    @TableField(exist = false)
    @JSONField(name = "tableBarcode")
    private List<KcgProductBarcodeEntity> tableBarcode;

    /** 分仓库存子表（非表字段） */
    @TableField(exist = false)
    @JSONField(name = "tableWarehouse")
    private List<KcgProductWarehouseEntity> tableWarehouse;
}
