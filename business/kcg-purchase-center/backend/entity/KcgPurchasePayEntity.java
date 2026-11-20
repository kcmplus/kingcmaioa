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
 * 采购付款记录 mt_kcg_purchase_pay
 */
@Data
@TableName("mt_kcg_purchase_pay")
public class KcgPurchasePayEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField("f_foreign_id")
    @JSONField(name = "foreignId")
    private String foreignId;

    @TableField(value = "payNo", updateStrategy = FieldStrategy.ALWAYS)
    private String payNo;

    @TableField(value = "payDate", updateStrategy = FieldStrategy.ALWAYS)
    private Date payDate;

    @TableField(value = "payType", updateStrategy = FieldStrategy.ALWAYS)
    private String payType;

    @TableField(value = "payAmount", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal payAmount;

    @TableField(value = "currency", updateStrategy = FieldStrategy.ALWAYS)
    private String currency;

    @TableField(value = "payMethod", updateStrategy = FieldStrategy.ALWAYS)
    private String payMethod;

    @TableField(value = "payStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String payStatus;

    @TableField(value = "voucherFile", updateStrategy = FieldStrategy.ALWAYS)
    private String voucherFile;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_sort_code")
    private Long sortCode;
}
