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
 * 国外仓入库明细 mt_kcg_overseas_inbound_line
 */
@Data
@TableName("mt_kcg_overseas_inbound_line")
public class KcgOverseasInboundLineEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "inboundId", updateStrategy = FieldStrategy.ALWAYS)
    private String inboundId;

    @TableField(value = "productId", updateStrategy = FieldStrategy.ALWAYS)
    private String productId;

    @TableField(value = "skuCode", updateStrategy = FieldStrategy.ALWAYS)
    private String skuCode;

    @TableField(value = "productName", updateStrategy = FieldStrategy.ALWAYS)
    private String productName;

    @TableField(value = "expectQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal expectQty;

    /** 完好可入可售 */
    @TableField(value = "intactQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal intactQty;

    /** 破损不入库存 */
    @TableField(value = "damageQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal damageQty;

    /** 丢件/短少不入库存 */
    @TableField(value = "lostQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal lostQty;

    /** 兼容字段：= intactQty（实收可售） */
    @TableField(value = "actualQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal actualQty;

    @TableField(value = "batchNo", updateStrategy = FieldStrategy.ALWAYS)
    private String batchNo;

    @TableField(value = "unitGrossWeight", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal unitGrossWeight;

    @TableField(value = "chargeableWeight", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal chargeableWeight;

    @TableField(value = "originUnitPriceCny", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal originUnitPriceCny;

    @TableField(value = "originUnitPriceUsd", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal originUnitPriceUsd;

    @TableField(value = "weightRatio", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal weightRatio;

    @TableField(value = "allocAmountUsd", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal allocAmountUsd;

    @TableField(value = "firstMileUnitUsd", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal firstMileUnitUsd;

    @TableField(value = "landedUnitUsd", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal landedUnitUsd;

    @TableField(value = "acceptStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String acceptStatus;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_creator_time")
    private Date creatorTime;

    @TableField("f_sort_code")
    private Long sortCode;
}
