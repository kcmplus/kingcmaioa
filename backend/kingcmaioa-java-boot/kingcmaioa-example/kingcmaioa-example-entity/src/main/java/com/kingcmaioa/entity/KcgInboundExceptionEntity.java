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
 * 入库异常单 mt_kcg_inbound_exception
 */
@Data
@TableName("mt_kcg_inbound_exception")
public class KcgInboundExceptionEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "exceptionNo", updateStrategy = FieldStrategy.ALWAYS)
    private String exceptionNo;

    @TableField(value = "bizType", updateStrategy = FieldStrategy.ALWAYS)
    private String bizType;

    @TableField(value = "bizId", updateStrategy = FieldStrategy.ALWAYS)
    private String bizId;

    @TableField(value = "bizNo", updateStrategy = FieldStrategy.ALWAYS)
    private String bizNo;

    @TableField(value = "inboundId", updateStrategy = FieldStrategy.ALWAYS)
    private String inboundId;

    @TableField(value = "inboundNo", updateStrategy = FieldStrategy.ALWAYS)
    private String inboundNo;

    @TableField(value = "warehouseId", updateStrategy = FieldStrategy.ALWAYS)
    private String warehouseId;

    @TableField(value = "warehouseCode", updateStrategy = FieldStrategy.ALWAYS)
    private String warehouseCode;

    @TableField(value = "warehouseName", updateStrategy = FieldStrategy.ALWAYS)
    private String warehouseName;

    @TableField(value = "status", updateStrategy = FieldStrategy.ALWAYS)
    private String status;

    @TableField(value = "totalDamageQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal totalDamageQty;

    @TableField(value = "totalLostQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal totalLostQty;

    @TableField(value = "remark", updateStrategy = FieldStrategy.ALWAYS)
    private String remark;

    @TableField(value = "handleResult", updateStrategy = FieldStrategy.ALWAYS)
    private String handleResult;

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
    private List<KcgInboundExceptionLineEntity> lines;
}
