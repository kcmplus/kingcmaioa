package com.kingcmaioa.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("mt_kcg_first_mile_line")
public class KcgFirstMileLineEntity {
    @TableId("f_id")
    private String id;
    private String shipId;
    private String productId;
    private String skuCode;
    private String productName;
    private String purchaseId;
    private String purchaseNo;
    private BigDecimal qty;
    private String fromWarehouseCode;
    private String tenantId;
    private Date creatorTime;
    private Long sortCode;
}
