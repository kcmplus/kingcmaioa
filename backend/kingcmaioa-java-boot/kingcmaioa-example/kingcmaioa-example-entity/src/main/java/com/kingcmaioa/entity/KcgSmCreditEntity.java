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
@TableName("mt_kcg_sm_credit")
public class KcgSmCreditEntity {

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

    @TableField(value = "applyLimit", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal applyLimit;

    @TableField(value = "applyTerm", updateStrategy = FieldStrategy.ALWAYS)
    private String applyTerm;

    @TableField(value = "estMonthly", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal estMonthly;

    @TableField(value = "reason", updateStrategy = FieldStrategy.ALWAYS)
    private String reason;

    @TableField(value = "attCreditForm", updateStrategy = FieldStrategy.ALWAYS)
    private String attCreditForm;

    @TableField(value = "bankInfo", updateStrategy = FieldStrategy.ALWAYS)
    private String bankInfo;

    @TableField(value = "signedAuth", updateStrategy = FieldStrategy.ALWAYS)
    private Integer signedAuth;

    @TableField(value = "applicant", updateStrategy = FieldStrategy.ALWAYS)
    private String applicant;

    @TableField(value = "applicantId", updateStrategy = FieldStrategy.ALWAYS)
    private String applicantId;

    @TableField(value = "applyTime", updateStrategy = FieldStrategy.ALWAYS)
    @JSONField(format = "yyyy-MM-dd")
    private Date applyTime;

    @TableField(value = "approvedLimit", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal approvedLimit;

    @TableField(value = "approvedTerm", updateStrategy = FieldStrategy.ALWAYS)
    private String approvedTerm;

    @TableField(value = "effectiveDate", updateStrategy = FieldStrategy.ALWAYS)
    @JSONField(format = "yyyy-MM-dd")
    private Date effectiveDate;

    @TableField(value = "expireDate", updateStrategy = FieldStrategy.ALWAYS)
    @JSONField(format = "yyyy-MM-dd")
    private Date expireDate;

    @TableField(value = "overLimitHandle", updateStrategy = FieldStrategy.ALWAYS)
    private String overLimitHandle;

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
    private List<KcgSmCreditRefEntity> tradeRefs;

    @TableField(exist = false)
    private String storeName;

    @TableField(exist = false)
    private String companyName;

    @TableField(exist = false)
    private String accountStatus;

    @TableField(exist = false)
    private String tradeMethod;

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