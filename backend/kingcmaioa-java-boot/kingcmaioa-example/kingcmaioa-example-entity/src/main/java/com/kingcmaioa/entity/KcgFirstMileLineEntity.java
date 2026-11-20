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
 * 头程运输单明细 mt_kcg_first_mile_line
 */
@Data
@TableName("mt_kcg_first_mile_line")
public class KcgFirstMileLineEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "shipId", updateStrategy = FieldStrategy.ALWAYS)
    private String shipId;

    @TableField(value = "productId", updateStrategy = FieldStrategy.ALWAYS)
    private String productId;

    @TableField(value = "skuCode", updateStrategy = FieldStrategy.ALWAYS)
    private String skuCode;

    @TableField(value = "productName", updateStrategy = FieldStrategy.ALWAYS)
    private String productName;

    /** 空串表示单独选商品（不用 null，保证唯一键） */
    @TableField(value = "purchaseId", updateStrategy = FieldStrategy.ALWAYS)
    private String purchaseId;

    @TableField(value = "purchaseNo", updateStrategy = FieldStrategy.ALWAYS)
    private String purchaseNo;

    @TableField(value = "qty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal qty;

    @TableField(value = "fromWarehouseCode", updateStrategy = FieldStrategy.ALWAYS)
    private String fromWarehouseCode;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_creator_time")
    private Date creatorTime;

    @TableField("f_sort_code")
    private Long sortCode;
}
