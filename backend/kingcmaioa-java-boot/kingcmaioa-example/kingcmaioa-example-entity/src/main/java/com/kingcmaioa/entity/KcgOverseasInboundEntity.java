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
import java.util.List;

/**
 * 国外仓入库单 mt_kcg_overseas_inbound
 */
@Data
@TableName("mt_kcg_overseas_inbound")
public class KcgOverseasInboundEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "inboundNo", updateStrategy = FieldStrategy.ALWAYS)
    private String inboundNo;

    @TableField(value = "shipId", updateStrategy = FieldStrategy.ALWAYS)
    private String shipId;

    @TableField(value = "shipNo", updateStrategy = FieldStrategy.ALWAYS)
    private String shipNo;

    @TableField(value = "warehouseCode", updateStrategy = FieldStrategy.ALWAYS)
    private String warehouseCode;

    @TableField(value = "warehouseName", updateStrategy = FieldStrategy.ALWAYS)
    private String warehouseName;

    @TableField(value = "boxCount", updateStrategy = FieldStrategy.ALWAYS)
    private Integer boxCount;

    @TableField(value = "actualQtyTotal", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal actualQtyTotal;

    @TableField(value = "firstLegFeeUsd", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal firstLegFeeUsd;

    @TableField(value = "exchangeRate", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal exchangeRate;

    @TableField(value = "allocStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String allocStatus;

    @TableField(value = "status", updateStrategy = FieldStrategy.ALWAYS)
    private String status;

    @TableField(value = "remark", updateStrategy = FieldStrategy.ALWAYS)
    private String remark;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_creator_time")
    private Date creatorTime;

    @TableField("f_creator_user_id")
    private String creatorUserId;

    @TableField("f_last_modify_time")
    private Date lastModifyTime;

    @TableField("f_last_modify_user_id")
    private String lastModifyUserId;

    @TableField(exist = false)
    private List<KcgOverseasInboundLineEntity> lines;
}
