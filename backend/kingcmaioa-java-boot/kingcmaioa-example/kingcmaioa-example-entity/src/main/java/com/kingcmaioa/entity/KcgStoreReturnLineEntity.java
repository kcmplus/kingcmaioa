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
 * men dian tui huo ming xi mt_kcg_store_return_line
 */
@Data
@TableName("mt_kcg_store_return_line")
public class KcgStoreReturnLineEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "rtnId", updateStrategy = FieldStrategy.ALWAYS)
    private String rtnId;

    @TableField(value = "rtnNo", updateStrategy = FieldStrategy.ALWAYS)
    private String rtnNo;

    @TableField(value = "soLineId", updateStrategy = FieldStrategy.ALWAYS)
    private String soLineId;

    @TableField(value = "productId", updateStrategy = FieldStrategy.ALWAYS)
    private String productId;

    @TableField(value = "skuCode", updateStrategy = FieldStrategy.ALWAYS)
    private String skuCode;

    @TableField(value = "productName", updateStrategy = FieldStrategy.ALWAYS)
    private String productName;

    @TableField(value = "shippedQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal shippedQty;

    @TableField(value = "returnQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal returnQty;

    @TableField(value = "unitPrice", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal unitPrice;

    @TableField(value = "amount", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal amount;

    @TableField(value = "disposition", updateStrategy = FieldStrategy.ALWAYS)
    private String disposition;

    @TableField(value = "remark", updateStrategy = FieldStrategy.ALWAYS)
    private String remark;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_creator_time")
    private Date creatorTime;

}