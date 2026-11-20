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
import java.util.List;

/**
 * Credit Memo mt_kcg_credit_memo
 */
@Data
@TableName("mt_kcg_credit_memo")
public class KcgCreditMemoEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "cmNo", updateStrategy = FieldStrategy.ALWAYS)
    private String cmNo;

    @TableField(value = "companyId", updateStrategy = FieldStrategy.ALWAYS)
    private String companyId;

    @TableField(value = "companyName", updateStrategy = FieldStrategy.ALWAYS)
    private String companyName;

    @TableField(value = "storeId", updateStrategy = FieldStrategy.ALWAYS)
    private String storeId;

    @TableField(value = "storeName", updateStrategy = FieldStrategy.ALWAYS)
    private String storeName;

    @TableField(value = "sourceType", updateStrategy = FieldStrategy.ALWAYS)
    private String sourceType;

    @TableField(value = "sourceId", updateStrategy = FieldStrategy.ALWAYS)
    private String sourceId;

    @TableField(value = "sourceNo", updateStrategy = FieldStrategy.ALWAYS)
    private String sourceNo;

    @TableField(value = "invoiceId", updateStrategy = FieldStrategy.ALWAYS)
    private String invoiceId;

    @TableField(value = "invoiceNo", updateStrategy = FieldStrategy.ALWAYS)
    private String invoiceNo;

    @TableField(value = "currency", updateStrategy = FieldStrategy.ALWAYS)
    private String currency;

    @TableField(value = "totalAmount", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal totalAmount;

    @TableField(value = "status", updateStrategy = FieldStrategy.ALWAYS)
    private String status;

    @TableField(value = "inventoryHandle", updateStrategy = FieldStrategy.ALWAYS)
    private String inventoryHandle;

    @TableField(value = "accountingHandle", updateStrategy = FieldStrategy.ALWAYS)
    private String accountingHandle;

    @TableField(value = "confirmTime", updateStrategy = FieldStrategy.ALWAYS)
    private Date confirmTime;

    @TableField(value = "statementId", updateStrategy = FieldStrategy.ALWAYS)
    private String statementId;

    @TableField(value = "templateCode", updateStrategy = FieldStrategy.ALWAYS)
    private String templateCode;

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

    @TableField(exist = false)
    private List<KcgCreditMemoLineEntity> lines;

}