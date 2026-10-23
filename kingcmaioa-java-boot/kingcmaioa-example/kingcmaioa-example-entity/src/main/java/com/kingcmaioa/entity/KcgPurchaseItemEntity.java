package com.kingcmaioa.entity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 采购明细 mt_kcg_purchase_item
 */
@Data
@TableName("mt_kcg_purchase_item")
public class KcgPurchaseItemEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField("f_foreign_id")
    @JSONField(name = "foreignId")
    private String foreignId;

    @TableField(value = "productId", updateStrategy = FieldStrategy.ALWAYS)
    private String productId;

    @TableField(value = "skuCode", updateStrategy = FieldStrategy.ALWAYS)
    private String skuCode;

    @TableField(value = "productName", updateStrategy = FieldStrategy.ALWAYS)
    private String productName;

    @TableField(value = "productNameEn", updateStrategy = FieldStrategy.ALWAYS)
    private String productNameEn;

    @TableField(value = "upcCode", updateStrategy = FieldStrategy.ALWAYS)
    private String upcCode;

    @TableField(value = "specModel", updateStrategy = FieldStrategy.ALWAYS)
    private String specModel;

    @TableField(value = "baseUnit", updateStrategy = FieldStrategy.ALWAYS)
    private String baseUnit;

    @TableField(value = "qty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal qty;

    /** 完好可入可售 */
    @TableField(value = "intactQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal intactQty;

    /** 破损不入库存 */
    @TableField(value = "damageQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal damageQty;

    /** 丢件/短少不入库存 */
    @TableField(value = "lostQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal lostQty;

    @TableField(value = "unitPrice", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal unitPrice;

    @TableField(value = "taxRate", updateStrategy = FieldStrategy.ALWAYS)
    private String taxRate;

    @TableField(value = "lineAmount", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal lineAmount;

    @TableField(value = "receivedQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal receivedQty;

    @TableField(value = "batchNo", updateStrategy = FieldStrategy.ALWAYS)
    private String batchNo;

    @TableField(value = "lineRemark", updateStrategy = FieldStrategy.ALWAYS)
    private String lineRemark;

    @TableField(value = "targetWarehouse", updateStrategy = FieldStrategy.ALWAYS)
    private String targetWarehouse;

    @TableField(value = "suggestQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal suggestQty;

    @TableField(value = "availableQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal availableQty;

    @TableField(value = "demandQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal demandQty;

    @TableField(value = "unifiedRecipe", updateStrategy = FieldStrategy.ALWAYS)
    private String unifiedRecipe;

    @TableField(value = "unifiedRecipeUrl", updateStrategy = FieldStrategy.ALWAYS)
    private String unifiedRecipeUrl;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;
}
