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
@TableName("mt_kcg_sm_onboard")
public class KcgSmOnboardEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "applyNo", updateStrategy = FieldStrategy.ALWAYS)
    private String applyNo;

    @TableField(value = "storeId", updateStrategy = FieldStrategy.ALWAYS)
    private String storeId;

    @TableField(value = "companyId", updateStrategy = FieldStrategy.ALWAYS)
    private String companyId;

    @TableField(value = "status", updateStrategy = FieldStrategy.ALWAYS)
    private String status;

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

    @TableField(value = "billSameAsReg", updateStrategy = FieldStrategy.ALWAYS)
    private Integer billSameAsReg;

    @TableField(value = "shipAddress", updateStrategy = FieldStrategy.ALWAYS)
    private String shipAddress;

    @TableField(value = "shipSameAsStore", updateStrategy = FieldStrategy.ALWAYS)
    private Integer shipSameAsStore;

    @TableField(value = "apName", updateStrategy = FieldStrategy.ALWAYS)
    private String apName;

    @TableField(value = "apEmail", updateStrategy = FieldStrategy.ALWAYS)
    private String apEmail;

    @TableField(value = "attCompanyCert", updateStrategy = FieldStrategy.ALWAYS)
    private String attCompanyCert;

    @TableField(value = "attEinCert", updateStrategy = FieldStrategy.ALWAYS)
    private String attEinCert;

    @TableField(value = "applicant", updateStrategy = FieldStrategy.ALWAYS)
    private String applicant;

    @TableField(value = "applicantId", updateStrategy = FieldStrategy.ALWAYS)
    private String applicantId;

    @TableField(value = "applyTime", updateStrategy = FieldStrategy.ALWAYS)
    @JSONField(format = "yyyy-MM-dd")
    private Date applyTime;

    @TableField(value = "auditOpinion", updateStrategy = FieldStrategy.ALWAYS)
    private String auditOpinion;

    @TableField(value = "auditUser", updateStrategy = FieldStrategy.ALWAYS)
    private String auditUser;

    @TableField(value = "auditUserId", updateStrategy = FieldStrategy.ALWAYS)
    private String auditUserId;

    @TableField(value = "auditTime", updateStrategy = FieldStrategy.ALWAYS)
    @JSONField(format = "yyyy-MM-dd")
    private Date auditTime;

    @TableField(exist = false)
    private String storeName;

    @TableField(exist = false)
    private String companyName;

    @TableField(exist = false)
    private String storeNo;

    @TableField(exist = false)
    private String customerId;

    @TableField(exist = false)
    private String customerLegalName;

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