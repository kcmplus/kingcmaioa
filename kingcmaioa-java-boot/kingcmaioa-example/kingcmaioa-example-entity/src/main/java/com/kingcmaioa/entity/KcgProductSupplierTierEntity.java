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
 * 商品供应商阶梯价 mt_kcg_product_supplier_tier
 */
@Data
@TableName("mt_kcg_product_supplier_tier")
public class KcgProductSupplierTierEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    /** 供应商关系行ID */
    @TableField("f_foreign_id")
    @JSONField(name = "foreignId")
    private String foreignId;

    @TableField(value = "productId", updateStrategy = FieldStrategy.ALWAYS)
    private String productId;

    @TableField(value = "tierStartQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal tierStartQty;

    @TableField(value = "tierEndQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal tierEndQty;

    @TableField(value = "tierPurchasePrice", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal tierPurchasePrice;

    @TableField(value = "priceEffectiveDate", updateStrategy = FieldStrategy.ALWAYS)
    private Date priceEffectiveDate;

    @TableField(value = "priceExpiryDate", updateStrategy = FieldStrategy.ALWAYS)
    private Date priceExpiryDate;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_sort_code")
    private Long sortCode;
}
