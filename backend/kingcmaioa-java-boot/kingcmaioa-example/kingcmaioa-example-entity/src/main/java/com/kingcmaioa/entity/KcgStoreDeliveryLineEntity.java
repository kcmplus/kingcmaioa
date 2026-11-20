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
 * men dian song huo dan ming xi mt_kcg_store_delivery_line
 */
@Data
@TableName("mt_kcg_store_delivery_line")
public class KcgStoreDeliveryLineEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "deliveryId", updateStrategy = FieldStrategy.ALWAYS)
    private String deliveryId;

    @TableField(value = "deliveryNo", updateStrategy = FieldStrategy.ALWAYS)
    private String deliveryNo;

    @TableField(value = "outLineId", updateStrategy = FieldStrategy.ALWAYS)
    private String outLineId;

    @TableField(value = "productId", updateStrategy = FieldStrategy.ALWAYS)
    private String productId;

    @TableField(value = "skuCode", updateStrategy = FieldStrategy.ALWAYS)
    private String skuCode;

    @TableField(value = "productName", updateStrategy = FieldStrategy.ALWAYS)
    private String productName;

    @TableField(value = "batchNo", updateStrategy = FieldStrategy.ALWAYS)
    private String batchNo;

    @TableField(value = "expiryDate", updateStrategy = FieldStrategy.ALWAYS)
    private String expiryDate;

    @TableField(value = "boxCount", updateStrategy = FieldStrategy.ALWAYS)
    private Integer boxCount;

    @TableField(value = "packConvert", updateStrategy = FieldStrategy.ALWAYS)
    private String packConvert;

    @TableField(value = "shipQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal shipQty;

    @TableField(value = "signedQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal signedQty;

    @TableField(value = "unitPrice", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal unitPrice;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_creator_time")
    private Date creatorTime;

}