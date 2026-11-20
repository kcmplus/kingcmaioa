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
@TableName("mt_kcg_sm_credit_ref")
public class KcgSmCreditRefEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "f_foreign_id", updateStrategy = FieldStrategy.ALWAYS)
    private String foreignId;

@TableField(value = "companyName", updateStrategy = FieldStrategy.ALWAYS)
    private String companyName;

    @TableField(value = "contactName", updateStrategy = FieldStrategy.ALWAYS)
    private String contactName;

    @TableField(value = "phone", updateStrategy = FieldStrategy.ALWAYS)
    private String phone;

    @TableField(value = "email", updateStrategy = FieldStrategy.ALWAYS)
    private String email;

    @TableField(value = "coopYears", updateStrategy = FieldStrategy.ALWAYS)
    private String coopYears;

@TableField(value = "f_sort_code", updateStrategy = FieldStrategy.ALWAYS)
    private Long sortCode;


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