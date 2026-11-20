package com.kingcmaioa.entity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.Version;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
@TableName("mt_kcg_sm_company")
public class KcgSmCompanyEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "accountNo", updateStrategy = FieldStrategy.ALWAYS)
    private String accountNo;

    @TableField(value = "companyName", updateStrategy = FieldStrategy.ALWAYS)
    private String companyName;

    @TableField(value = "legalName", updateStrategy = FieldStrategy.ALWAYS)
    private String legalName;

    @TableField(value = "dbaName", updateStrategy = FieldStrategy.ALWAYS)
    private String dbaName;

    @TableField(value = "companyType", updateStrategy = FieldStrategy.ALWAYS)
    private String companyType;

    @TableField(value = "ein", updateStrategy = FieldStrategy.ALWAYS)
    private String ein;

    @TableField(value = "regAddress", updateStrategy = FieldStrategy.ALWAYS)
    private String regAddress;

    @TableField(value = "billAddress", updateStrategy = FieldStrategy.ALWAYS)
    private String billAddress;

    @TableField(value = "shipAddress", updateStrategy = FieldStrategy.ALWAYS)
    private String shipAddress;

    @TableField(value = "contactName", updateStrategy = FieldStrategy.ALWAYS)
    private String contactName;

    @TableField(value = "contactPhone", updateStrategy = FieldStrategy.ALWAYS)
    private String contactPhone;

    @TableField(value = "contactEmail", updateStrategy = FieldStrategy.ALWAYS)
    private String contactEmail;

    @TableField(value = "apName", updateStrategy = FieldStrategy.ALWAYS)
    private String apName;

    @TableField(value = "apEmail", updateStrategy = FieldStrategy.ALWAYS)
    private String apEmail;

    @TableField(value = "apPhone", updateStrategy = FieldStrategy.ALWAYS)
    private String apPhone;

    @TableField(value = "accountStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String accountStatus;

    @TableField(value = "creditStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String creditStatus;

    @TableField(value = "tradeMethod", updateStrategy = FieldStrategy.ALWAYS)
    private String tradeMethod;

    @TableField(value = "creditLimit", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal creditLimit;

    @TableField(value = "paymentTerm", updateStrategy = FieldStrategy.ALWAYS)
    private String paymentTerm;

    @TableField(value = "legalRep", updateStrategy = FieldStrategy.ALWAYS)
    private String legalRep;

    @TableField(value = "legalPhone", updateStrategy = FieldStrategy.ALWAYS)
    private String legalPhone;

    @TableField(value = "bizLicense", updateStrategy = FieldStrategy.ALWAYS)
    private String bizLicense;

    @TableField(value = "taxCert", updateStrategy = FieldStrategy.ALWAYS)
    private String taxCert;

    @TableField(value = "disabledMark", updateStrategy = FieldStrategy.ALWAYS)
    private Integer disabledMark;

    @TableField(value = "remark", updateStrategy = FieldStrategy.ALWAYS)
    private String remark;

    @TableField(value = "customerId", updateStrategy = FieldStrategy.ALWAYS)
    private String customerId;

    @TableField(exist = false)
    private Integer storeCount;

    @TableField(exist = false)
    private List<java.util.Map<String, Object>> stores;

    @TableField(exist = false)
    private String customerApplyNo;

    @TableField(exist = false)
    private String customerLegalName;

    @TableField(exist = false)
    private String customerStatus;


    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_version")
    @Version
    private Integer version;

    @TableField("f_creator_time")
    private Date creatorTime;

    @TableField("f_creator_user_id")
    private String creatorUserId;

    @TableField("f_last_modify_time")
    private Date lastModifyTime;

    @TableField("f_last_modify_user_id")
    private String lastModifyUserId;
}