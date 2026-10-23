package com.kingcmaioa.entity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 客户门店子表 mt_kcg_customer_store
 */
@Data
@TableName("mt_kcg_customer_store")
public class KcgCustomerStoreEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField("f_foreign_id")
    @JSONField(name = "foreignId")
    private String foreignId;

    @TableField(value = "smStoreId", updateStrategy = FieldStrategy.ALWAYS)
    private String smStoreId;

    @TableField(value = "storeName", updateStrategy = FieldStrategy.ALWAYS)
    private String storeName;

    @TableField(value = "storeCode", updateStrategy = FieldStrategy.ALWAYS)
    private String storeCode;

    @TableField(value = "storePhone", updateStrategy = FieldStrategy.ALWAYS)
    private String storePhone;

    @TableField(value = "shipContact", updateStrategy = FieldStrategy.ALWAYS)
    private String shipContact;

    @TableField(value = "shipPhone", updateStrategy = FieldStrategy.ALWAYS)
    private String shipPhone;

    @TableField(value = "shipTime", updateStrategy = FieldStrategy.ALWAYS)
    private String shipTime;

    @TableField(value = "shipRemark", updateStrategy = FieldStrategy.ALWAYS)
    private String shipRemark;

    @TableField(value = "billToName", updateStrategy = FieldStrategy.ALWAYS)
    private String billToName;

    @TableField(value = "billToAddress", updateStrategy = FieldStrategy.ALWAYS)
    private String billToAddress;

    @TableField(value = "billToSameAsReg", updateStrategy = FieldStrategy.ALWAYS)
    private Integer billToSameAsReg;

    @TableField(value = "shipToName", updateStrategy = FieldStrategy.ALWAYS)
    private String shipToName;

    @TableField(value = "shipToAddress", updateStrategy = FieldStrategy.ALWAYS)
    private String shipToAddress;

    @TableField(value = "shipToSameAsShip", updateStrategy = FieldStrategy.ALWAYS)
    private Integer shipToSameAsShip;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_sort_code")
    private Long sortCode;

    @TableField(exist = false)
    private String storeNo;
}
