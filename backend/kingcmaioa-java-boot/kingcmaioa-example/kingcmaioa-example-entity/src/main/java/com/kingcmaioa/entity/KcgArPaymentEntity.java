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
 * ying shou zhang kuan shou kuan mt_kcg_ar_payment
 */
@Data
@TableName("mt_kcg_ar_payment")
public class KcgArPaymentEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "paymentNo", updateStrategy = FieldStrategy.ALWAYS)
    private String paymentNo;

    @TableField(value = "companyId", updateStrategy = FieldStrategy.ALWAYS)
    private String companyId;

    @TableField(value = "companyName", updateStrategy = FieldStrategy.ALWAYS)
    private String companyName;

    @TableField(value = "currency", updateStrategy = FieldStrategy.ALWAYS)
    private String currency;

    @TableField(value = "amount", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal amount;

    @TableField(value = "payDate", updateStrategy = FieldStrategy.ALWAYS)
    private Date payDate;

    @TableField(value = "invoiceId", updateStrategy = FieldStrategy.ALWAYS)
    private String invoiceId;

    @TableField(value = "invoiceNo", updateStrategy = FieldStrategy.ALWAYS)
    private String invoiceNo;

    @TableField(value = "status", updateStrategy = FieldStrategy.ALWAYS)
    private String status;

    @TableField(value = "remark", updateStrategy = FieldStrategy.ALWAYS)
    private String remark;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_creator_time")
    private Date creatorTime;

    @TableField("f_creator_user_id")
    private String creatorUserId;

    @TableField("f_last_modify_time")
    private Date lastModifyTime;

    @TableField("f_last_modify_user_id")
    private String lastModifyUserId;

}