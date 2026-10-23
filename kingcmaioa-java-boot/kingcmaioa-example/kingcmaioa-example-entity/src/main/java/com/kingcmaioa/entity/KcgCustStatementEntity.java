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
 * ke hu jie suan dan mt_kcg_cust_statement
 */
@Data
@TableName("mt_kcg_cust_statement")
public class KcgCustStatementEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "statementNo", updateStrategy = FieldStrategy.ALWAYS)
    private String statementNo;

    @TableField(value = "companyId", updateStrategy = FieldStrategy.ALWAYS)
    private String companyId;

    @TableField(value = "companyName", updateStrategy = FieldStrategy.ALWAYS)
    private String companyName;

    @TableField(value = "billPeriod", updateStrategy = FieldStrategy.ALWAYS)
    private String billPeriod;

    @TableField(value = "storeNames", updateStrategy = FieldStrategy.ALWAYS)
    private String storeNames;

    @TableField(value = "statementDate", updateStrategy = FieldStrategy.ALWAYS)
    private Date statementDate;

    @TableField(value = "invoiceCount", updateStrategy = FieldStrategy.ALWAYS)
    private Integer invoiceCount;

    @TableField(value = "cmCount", updateStrategy = FieldStrategy.ALWAYS)
    private Integer cmCount;

    @TableField(value = "invoiceAmount", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal invoiceAmount;

    @TableField(value = "cmAmount", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal cmAmount;

    @TableField(value = "paymentAmount", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal paymentAmount;

    @TableField(value = "openingBalance", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal openingBalance;

    @TableField(value = "closingBalance", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal closingBalance;

    @TableField(value = "status", updateStrategy = FieldStrategy.ALWAYS)
    private String status;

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
    private List<KcgCustStatementLineEntity> lines;

}