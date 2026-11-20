package com.kingcmaioa.entity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 国外仓库存 mt_kcg_overseas_stock
 */
@Data
@TableName("mt_kcg_overseas_stock")
public class KcgOverseasStockEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "warehouseCode", updateStrategy = FieldStrategy.ALWAYS)
    private String warehouseCode;

    @TableField(value = "warehouseName", updateStrategy = FieldStrategy.ALWAYS)
    private String warehouseName;

    @TableField(value = "productId", updateStrategy = FieldStrategy.ALWAYS)
    private String productId;

    @TableField(value = "skuCode", updateStrategy = FieldStrategy.ALWAYS)
    private String skuCode;

    @TableField(value = "productName", updateStrategy = FieldStrategy.ALWAYS)
    private String productName;

    @TableField(value = "productNameEn", updateStrategy = FieldStrategy.ALWAYS)
    private String productNameEn;

    @TableField(value = "barcode", updateStrategy = FieldStrategy.ALWAYS)
    private String barcode;

    @TableField(value = "brand", updateStrategy = FieldStrategy.ALWAYS)
    private String brand;

    @TableField(value = "category1", updateStrategy = FieldStrategy.ALWAYS)
    private String category1;

    @TableField(value = "specModel", updateStrategy = FieldStrategy.ALWAYS)
    private String specModel;

    @TableField(value = "baseUnit", updateStrategy = FieldStrategy.ALWAYS)
    private String baseUnit;

    @TableField(value = "packConvert", updateStrategy = FieldStrategy.ALWAYS)
    private String packConvert;

    @TableField(value = "productImages", updateStrategy = FieldStrategy.ALWAYS)
    private String productImages;

    @TableField(value = "purchasePrice", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal purchasePrice;

    @TableField(value = "salePrice", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal salePrice;

    @TableField(value = "marketPrice", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal marketPrice;

    @TableField(value = "receivedQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal receivedQty;

    @TableField(value = "availableQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal availableQty;

    @TableField(value = "lockQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal lockQty;

    /** 同步门店进货：0未同步 1已同步（门店进货单商品池仅展示已同步） */
    @TableField(value = "storeSyncStatus", updateStrategy = FieldStrategy.ALWAYS)
    private Integer storeSyncStatus;

    @TableField(value = "storeSyncTime", updateStrategy = FieldStrategy.ALWAYS)
    private Date storeSyncTime;

    @TableField(value = "originUnitPrice", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal originUnitPrice;

    @TableField(value = "allocatedUnitCost", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal allocatedUnitCost;

    @TableField(value = "landedUnitCost", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal landedUnitCost;

    @TableField(value = "costStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String costStatus;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_creator_time")
    private Date creatorTime;

    @TableField("f_creator_user_id")
    private String creatorUserId;

    @TableField("f_last_modify_time")
    private Date lastModifyTime;

    @TableField("f_last_modify_user_id")
    private String lastModifyUserId;
}
