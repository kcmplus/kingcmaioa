package com.kingcmaioa.entity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 线索订单明细 mt_kcg_clue_order_line
 */
@Data
@TableName("mt_kcg_clue_order_line")
public class KcgClueOrderLineEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "orderId", updateStrategy = FieldStrategy.ALWAYS)
    private String orderId;

    @TableField(value = "productId", updateStrategy = FieldStrategy.ALWAYS)
    private String productId;

    @TableField(value = "skuCode", updateStrategy = FieldStrategy.ALWAYS)
    private String skuCode;

    @TableField(value = "productName", updateStrategy = FieldStrategy.ALWAYS)
    private String productName;

    @TableField(value = "packSpec", updateStrategy = FieldStrategy.ALWAYS)
    private String packSpec;

    @TableField(value = "qty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal qty;

    @TableField(value = "refPrice", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal refPrice;

    @TableField(value = "currency", updateStrategy = FieldStrategy.ALWAYS)
    private String currency;

    @TableField(value = "marketNote", updateStrategy = FieldStrategy.ALWAYS)
    private String marketNote;

    @TableField(value = "supplierId", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierId;

    @TableField(value = "supplierName", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierName;

    @TableField(value = "purchaseUnit", updateStrategy = FieldStrategy.ALWAYS)
    private String purchaseUnit;

    @TableField(value = "purchasedQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal purchasedQty;
}
