package com.kingcmaioa.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("mt_kcg_overseas_inbound")
public class KcgOverseasInboundEntity {
    @TableId("f_id")
    private String id;
    private String inboundNo;
    private String shipId;
    private String shipNo;
    private String warehouseCode;
    private String warehouseName;
    private Integer boxCount;
    private BigDecimal actualQtyTotal;
    private BigDecimal firstLegFeeUsd;
    private BigDecimal exchangeRate;
    private String allocStatus;
    private String status;
    private String remark;
    private String tenantId;
    private Date creatorTime;
    private String creatorUserId;
    private Date lastModifyTime;
    private String lastModifyUserId;
}
