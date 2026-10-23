package com.kingcmaioa.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("mt_kcg_overseas_inbound_line")
public class KcgOverseasInboundLineEntity {
    @TableId("f_id")
    private String id;
    private String inboundId;
    private String productId;
    private String skuCode;
    private String productName;
    private BigDecimal expectQty;
    private BigDecimal actualQty;
    private String batchNo;
    private BigDecimal unitGrossWeight;
    private BigDecimal chargeableWeight;
    private BigDecimal originUnitPriceCny;
    private BigDecimal originUnitPriceUsd;
    private BigDecimal weightRatio;
    private BigDecimal allocAmountUsd;
    private BigDecimal firstMileUnitUsd;
    private BigDecimal landedUnitUsd;
    private String acceptStatus;
    private String tenantId;
    private Date creatorTime;
    private Long sortCode;
}
