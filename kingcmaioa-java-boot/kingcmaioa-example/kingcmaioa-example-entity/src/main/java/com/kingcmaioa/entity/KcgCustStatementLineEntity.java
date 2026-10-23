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
 * ke hu jie suan dan ming xi mt_kcg_cust_statement_line
 */
@Data
@TableName("mt_kcg_cust_statement_line")
public class KcgCustStatementLineEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "statementId", updateStrategy = FieldStrategy.ALWAYS)
    private String statementId;

    @TableField(value = "statementNo", updateStrategy = FieldStrategy.ALWAYS)
    private String statementNo;

    @TableField(value = "lineDate", updateStrategy = FieldStrategy.ALWAYS)
    private Date lineDate;

    @TableField(value = "docType", updateStrategy = FieldStrategy.ALWAYS)
    private String docType;

    @TableField(value = "docId", updateStrategy = FieldStrategy.ALWAYS)
    private String docId;

    @TableField(value = "docNo", updateStrategy = FieldStrategy.ALWAYS)
    private String docNo;

    @TableField(value = "storeName", updateStrategy = FieldStrategy.ALWAYS)
    private String storeName;

    @TableField(value = "debitAmount", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal debitAmount;

    @TableField(value = "creditAmount", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal creditAmount;

    @TableField(value = "balance", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal balance;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_creator_time")
    private Date creatorTime;

}