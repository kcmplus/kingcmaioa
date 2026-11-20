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
 * 供应商合同子表 mt_kcg_supplier_contract
 */
@Data
@TableName("mt_kcg_supplier_contract")
public class KcgSupplierContractEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField("f_foreign_id")
    @JSONField(name = "foreignId")
    private String foreignId;

    @TableField(value = "contractNo", updateStrategy = FieldStrategy.ALWAYS)
    private String contractNo;

    @TableField(value = "contractName", updateStrategy = FieldStrategy.ALWAYS)
    private String contractName;

    @TableField(value = "contractStart", updateStrategy = FieldStrategy.ALWAYS)
    @JSONField(format = "yyyy-MM-dd")
    private Date contractStart;

    @TableField(value = "contractEnd", updateStrategy = FieldStrategy.ALWAYS)
    @JSONField(format = "yyyy-MM-dd")
    private Date contractEnd;

    @TableField(value = "contractAmount", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal contractAmount;

    @TableField(value = "contractSettle", updateStrategy = FieldStrategy.ALWAYS)
    private String contractSettle;

    @TableField(value = "contractFile", updateStrategy = FieldStrategy.ALWAYS)
    private String contractFile;

    @TableField(value = "contractStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String contractStatus;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;
}
