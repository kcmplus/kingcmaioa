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
 * 入库异常明细 mt_kcg_inbound_exception_line
 */
@Data
@TableName("mt_kcg_inbound_exception_line")
public class KcgInboundExceptionLineEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "exceptionId", updateStrategy = FieldStrategy.ALWAYS)
    private String exceptionId;

    @TableField(value = "productId", updateStrategy = FieldStrategy.ALWAYS)
    private String productId;

    @TableField(value = "skuCode", updateStrategy = FieldStrategy.ALWAYS)
    private String skuCode;

    @TableField(value = "productName", updateStrategy = FieldStrategy.ALWAYS)
    private String productName;

    @TableField(value = "expectQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal expectQty;

    @TableField(value = "intactQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal intactQty;

    @TableField(value = "damageQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal damageQty;

    @TableField(value = "lostQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal lostQty;

    @TableField(value = "responsibility", updateStrategy = FieldStrategy.ALWAYS)
    private String responsibility;

    @TableField(value = "reasonCode", updateStrategy = FieldStrategy.ALWAYS)
    private String reasonCode;

    @TableField(value = "reasonRemark", updateStrategy = FieldStrategy.ALWAYS)
    private String reasonRemark;

    @TableField(value = "evidenceUrls", updateStrategy = FieldStrategy.ALWAYS)
    private String evidenceUrls;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_creator_time")
    private Date creatorTime;

    @TableField("f_sort_code")
    private Long sortCode;
}
