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
 * 国内仓库存流水 mt_kcg_domestic_stock_log
 */
@Data
@TableName("mt_kcg_domestic_stock_log")
public class KcgDomesticStockLogEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "stockId", updateStrategy = FieldStrategy.ALWAYS)
    private String stockId;

    @TableField(value = "warehouseCode", updateStrategy = FieldStrategy.ALWAYS)
    private String warehouseCode;

    @TableField(value = "productId", updateStrategy = FieldStrategy.ALWAYS)
    private String productId;

    @TableField(value = "changeType", updateStrategy = FieldStrategy.ALWAYS)
    private String changeType;

    @TableField(value = "changeQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal changeQty;

    @TableField(value = "beforeQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal beforeQty;

    @TableField(value = "afterQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal afterQty;

    @TableField(value = "bizId", updateStrategy = FieldStrategy.ALWAYS)
    private String bizId;

    @TableField(value = "bizNo", updateStrategy = FieldStrategy.ALWAYS)
    private String bizNo;

    @TableField(value = "remark", updateStrategy = FieldStrategy.ALWAYS)
    private String remark;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_creator_time")
    private Date creatorTime;

    @TableField("f_creator_user_id")
    private String creatorUserId;
}
