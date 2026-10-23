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
 * 采购关联门店需求 mt_kcg_purchase_store
 */
@Data
@TableName("mt_kcg_purchase_store")
public class KcgPurchaseStoreEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField("f_foreign_id")
    @JSONField(name = "foreignId")
    private String foreignId;

    @TableField(value = "customerId", updateStrategy = FieldStrategy.ALWAYS)
    private String customerId;

    @TableField(value = "customerName", updateStrategy = FieldStrategy.ALWAYS)
    private String customerName;

    @TableField(value = "storeId", updateStrategy = FieldStrategy.ALWAYS)
    private String storeId;

    @TableField(value = "storeName", updateStrategy = FieldStrategy.ALWAYS)
    private String storeName;

    @TableField(value = "storeRegion", updateStrategy = FieldStrategy.ALWAYS)
    private String storeRegion;

    @TableField(value = "demandType", updateStrategy = FieldStrategy.ALWAYS)
    private String demandType;

    @TableField(value = "relatedSoNo", updateStrategy = FieldStrategy.ALWAYS)
    private String relatedSoNo;

    @TableField(value = "demandQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal demandQty;

    @TableField(value = "requireDate", updateStrategy = FieldStrategy.ALWAYS)
    private Date requireDate;

    @TableField(value = "allocWarehouse", updateStrategy = FieldStrategy.ALWAYS)
    private String allocWarehouse;

    @TableField(value = "lineRemark", updateStrategy = FieldStrategy.ALWAYS)
    private String lineRemark;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_sort_code")
    private Long sortCode;
}
