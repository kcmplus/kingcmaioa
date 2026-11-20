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
 * men dian xiao shou chu ku ming xi mt_kcg_store_out_line
 */
@Data
@TableName("mt_kcg_store_out_line")
public class KcgStoreOutLineEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "outId", updateStrategy = FieldStrategy.ALWAYS)
    private String outId;

    @TableField(value = "outNo", updateStrategy = FieldStrategy.ALWAYS)
    private String outNo;

    @TableField(value = "soLineId", updateStrategy = FieldStrategy.ALWAYS)
    private String soLineId;

    @TableField(value = "productId", updateStrategy = FieldStrategy.ALWAYS)
    private String productId;

    @TableField(value = "skuCode", updateStrategy = FieldStrategy.ALWAYS)
    private String skuCode;

    @TableField(value = "productName", updateStrategy = FieldStrategy.ALWAYS)
    private String productName;

    @TableField(value = "baseUnit", updateStrategy = FieldStrategy.ALWAYS)
    private String baseUnit;

    @TableField(value = "orderQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal orderQty;

    @TableField(value = "pickQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal pickQty;

    @TableField(value = "shipQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal shipQty;

    @TableField(value = "batchNo", updateStrategy = FieldStrategy.ALWAYS)
    private String batchNo;

    @TableField(value = "expiryDate", updateStrategy = FieldStrategy.ALWAYS)
    private String expiryDate;

    @TableField(value = "unitPrice", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal unitPrice;

    @TableField(value = "amount", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal amount;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_creator_time")
    private Date creatorTime;

}