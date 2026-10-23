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
 * 头程运输单 mt_kcg_first_mile
 */
@Data
@TableName("mt_kcg_first_mile")
public class KcgFirstMileEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "shipNo", updateStrategy = FieldStrategy.ALWAYS)
    private String shipNo;

    @TableField(value = "fromWarehouse", updateStrategy = FieldStrategy.ALWAYS)
    private String fromWarehouse;

    @TableField(value = "toWarehouse", updateStrategy = FieldStrategy.ALWAYS)
    private String toWarehouse;

    @TableField(value = "fromWarehouseCode", updateStrategy = FieldStrategy.ALWAYS)
    private String fromWarehouseCode;

    @TableField(value = "toWarehouseCode", updateStrategy = FieldStrategy.ALWAYS)
    private String toWarehouseCode;

    @TableField(value = "shipMethod", updateStrategy = FieldStrategy.ALWAYS)
    private String shipMethod;

    @TableField(value = "forwarder", updateStrategy = FieldStrategy.ALWAYS)
    private String forwarder;

    @TableField(value = "pol", updateStrategy = FieldStrategy.ALWAYS)
    private String pol;

    @TableField(value = "pod", updateStrategy = FieldStrategy.ALWAYS)
    private String pod;

    @TableField(value = "etd", updateStrategy = FieldStrategy.ALWAYS)
    private Date etd;

    @TableField(value = "eta", updateStrategy = FieldStrategy.ALWAYS)
    private Date eta;

    @TableField(value = "blNo", updateStrategy = FieldStrategy.ALWAYS)
    private String blNo;

    @TableField(value = "estFee", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal estFee;

    @TableField(value = "boxCount", updateStrategy = FieldStrategy.ALWAYS)
    private Integer boxCount;

    @TableField(value = "grossWeight", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal grossWeight;

    @TableField(value = "firstLegFee", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal firstLegFee;

    @TableField(value = "packingRemark", updateStrategy = FieldStrategy.ALWAYS)
    private String packingRemark;

    @TableField(value = "logisticsRemark", updateStrategy = FieldStrategy.ALWAYS)
    private String logisticsRemark;

    @TableField(value = "status", updateStrategy = FieldStrategy.ALWAYS)
    private String status;

    @TableField(value = "inboundStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String inboundStatus;

    @TableField(value = "poSummary", updateStrategy = FieldStrategy.ALWAYS)
    private String poSummary;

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
    private List<KcgFirstMileLineEntity> tableItem;

    @TableField(exist = false)
    private List<KcgFirstMileAttachEntity> tableAttach;
}
