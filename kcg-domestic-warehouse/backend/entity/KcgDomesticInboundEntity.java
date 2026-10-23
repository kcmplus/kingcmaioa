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
 * 国内仓入库单 mt_kcg_domestic_inbound
 */
@Data
@TableName("mt_kcg_domestic_inbound")
public class KcgDomesticInboundEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "inboundNo", updateStrategy = FieldStrategy.ALWAYS)
    private String inboundNo;

    @TableField(value = "purchaseId", updateStrategy = FieldStrategy.ALWAYS)
    private String purchaseId;

    @TableField(value = "purchaseNo", updateStrategy = FieldStrategy.ALWAYS)
    private String purchaseNo;

    @TableField(value = "warehouseCode", updateStrategy = FieldStrategy.ALWAYS)
    private String warehouseCode;

    @TableField(value = "warehouseName", updateStrategy = FieldStrategy.ALWAYS)
    private String warehouseName;

    @TableField(value = "boxCount", updateStrategy = FieldStrategy.ALWAYS)
    private Integer boxCount;

    @TableField(value = "actualQtyTotal", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal actualQtyTotal;

    /** 国内到仓运费/提货费等 CNY */
    @TableField(value = "freightFeeCny", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal freightFeeCny;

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
    private List<KcgDomesticInboundLineEntity> lines;
}
