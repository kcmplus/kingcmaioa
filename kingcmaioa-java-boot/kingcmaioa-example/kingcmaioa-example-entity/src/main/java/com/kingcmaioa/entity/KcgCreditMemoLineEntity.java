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
 * Credit Memo ming xi mt_kcg_credit_memo_line
 */
@Data
@TableName("mt_kcg_credit_memo_line")
public class KcgCreditMemoLineEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "cmId", updateStrategy = FieldStrategy.ALWAYS)
    private String cmId;

    @TableField(value = "cmNo", updateStrategy = FieldStrategy.ALWAYS)
    private String cmNo;

    @TableField(value = "productId", updateStrategy = FieldStrategy.ALWAYS)
    private String productId;

    @TableField(value = "skuCode", updateStrategy = FieldStrategy.ALWAYS)
    private String skuCode;

    @TableField(value = "productName", updateStrategy = FieldStrategy.ALWAYS)
    private String productName;

    @TableField(value = "shippedQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal shippedQty;

    @TableField(value = "creditQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal creditQty;

    @TableField(value = "unitPrice", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal unitPrice;

    @TableField(value = "amount", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal amount;

    @TableField(value = "reason", updateStrategy = FieldStrategy.ALWAYS)
    private String reason;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_creator_time")
    private Date creatorTime;

}