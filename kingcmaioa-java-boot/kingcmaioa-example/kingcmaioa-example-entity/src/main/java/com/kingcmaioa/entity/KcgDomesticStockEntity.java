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
 * 国内仓库存 mt_kcg_domestic_stock
 */
@Data
@TableName("mt_kcg_domestic_stock")
public class KcgDomesticStockEntity {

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

    /** 最近采购单号（列表聚合，非表字段） */
    @TableField(exist = false)
    private String latestPoNo;

    /** 关联采购单数（列表聚合，非表字段） */
    @TableField(exist = false)
    private Integer poCount;
}
