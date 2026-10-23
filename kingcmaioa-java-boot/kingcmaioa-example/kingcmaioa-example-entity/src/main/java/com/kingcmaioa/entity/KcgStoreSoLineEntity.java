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
 * men dian xiao shou ding dan ming xi mt_kcg_store_so_line
 */
@Data
@TableName("mt_kcg_store_so_line")
public class KcgStoreSoLineEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "soId", updateStrategy = FieldStrategy.ALWAYS)
    private String soId;

    @TableField(value = "soNo", updateStrategy = FieldStrategy.ALWAYS)
    private String soNo;

    @TableField(value = "lineNo", updateStrategy = FieldStrategy.ALWAYS)
    private Integer lineNo;

    @TableField(value = "productId", updateStrategy = FieldStrategy.ALWAYS)
    private String productId;

    @TableField(value = "skuCode", updateStrategy = FieldStrategy.ALWAYS)
    private String skuCode;

    @TableField(value = "productName", updateStrategy = FieldStrategy.ALWAYS)
    private String productName;

    @TableField(value = "productNameEn", updateStrategy = FieldStrategy.ALWAYS)
    private String productNameEn;

    @TableField(value = "baseUnit", updateStrategy = FieldStrategy.ALWAYS)
    private String baseUnit;

    @TableField(value = "packConvert", updateStrategy = FieldStrategy.ALWAYS)
    private String packConvert;

    @TableField(value = "orderQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal orderQty;

    @TableField(value = "unitPrice", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal unitPrice;

    @TableField(value = "amount", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal amount;

    @TableField(value = "shippedQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal shippedQty;

    @TableField(value = "returnedQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal returnedQty;

    @TableField(value = "availableQtySnapshot", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal availableQtySnapshot;

    @TableField(value = "remark", updateStrategy = FieldStrategy.ALWAYS)
    private String remark;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_creator_time")
    private Date creatorTime;

}