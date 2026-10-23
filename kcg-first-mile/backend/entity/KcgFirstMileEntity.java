package com.kingcmaioa.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("mt_kcg_first_mile")
public class KcgFirstMileEntity {
    @TableId("f_id")
    private String id;
    private String shipNo;
    private String fromWarehouse;
    private String toWarehouse;
    private String fromWarehouseCode;
    private String toWarehouseCode;
    private String shipMethod;
    private String forwarder;
    private String pol;
    private String pod;
    private Date etd;
    private Date eta;
    private String blNo;
    private BigDecimal estFee;
    private Integer boxCount;
    private BigDecimal grossWeight;
    private BigDecimal firstLegFee;
    private String packingRemark;
    private String logisticsRemark;
    private String status;
    private String inboundStatus;
    private String poSummary;
    private String tenantId;
    private Date creatorTime;
    private String creatorUserId;
    private Date lastModifyTime;
    private String lastModifyUserId;
}
