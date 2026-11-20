package com.kingcmaioa.entity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 供应商资质子表 mt_kcg_supplier_cert
 */
@Data
@TableName("mt_kcg_supplier_cert")
public class KcgSupplierCertEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField("f_foreign_id")
    @JSONField(name = "foreignId")
    private String foreignId;

    @TableField(value = "certType", updateStrategy = FieldStrategy.ALWAYS)
    private String certType;

    @TableField(value = "certNo", updateStrategy = FieldStrategy.ALWAYS)
    private String certNo;

    @TableField(value = "certStart", updateStrategy = FieldStrategy.ALWAYS)
    @JSONField(format = "yyyy-MM-dd")
    private Date certStart;

    @TableField(value = "certEnd", updateStrategy = FieldStrategy.ALWAYS)
    @JSONField(format = "yyyy-MM-dd")
    private Date certEnd;

    @TableField(value = "certFile", updateStrategy = FieldStrategy.ALWAYS)
    private String certFile;

    @TableField(value = "certWarnDays", updateStrategy = FieldStrategy.ALWAYS)
    private Integer certWarnDays;

    @TableField(value = "certRemark", updateStrategy = FieldStrategy.ALWAYS)
    private String certRemark;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;
}
