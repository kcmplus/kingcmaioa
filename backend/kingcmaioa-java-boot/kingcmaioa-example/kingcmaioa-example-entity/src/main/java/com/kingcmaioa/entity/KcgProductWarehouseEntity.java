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
 * 商品分仓库存设置 mt_kcg_product_warehouse
 */
@Data
@TableName("mt_kcg_product_warehouse")
public class KcgProductWarehouseEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField("f_foreign_id")
    @JSONField(name = "foreignId")
    private String foreignId;

    @TableField(value = "warehouseId", updateStrategy = FieldStrategy.ALWAYS)
    private String warehouseId;

    @TableField(value = "warehouseName", updateStrategy = FieldStrategy.ALWAYS)
    private String warehouseName;

    @TableField(value = "actualStock", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal actualStock;

    @TableField(value = "virtualStock", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal virtualStock;

    @TableField(value = "safetyStockMin", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal safetyStockMin;

    @TableField(value = "safetyStockMax", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal safetyStockMax;

    @TableField(value = "safetyDaysMin", updateStrategy = FieldStrategy.ALWAYS)
    private Integer safetyDaysMin;

    @TableField(value = "safetyDaysMax", updateStrategy = FieldStrategy.ALWAYS)
    private Integer safetyDaysMax;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_sort_code")
    private Long sortCode;
}
