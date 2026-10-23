package com.kingcmaioa.entity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 线索订单主表 mt_kcg_clue_order
 */
@Data
@TableName("mt_kcg_clue_order")
public class KcgClueOrderEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "orderNo", updateStrategy = FieldStrategy.ALWAYS)
    private String orderNo;

    @TableField(value = "creatorName", updateStrategy = FieldStrategy.ALWAYS)
    private String creatorName;

    @TableField(value = "purpose", updateStrategy = FieldStrategy.ALWAYS)
    private String purpose;

    @TableField(value = "expectArriveDate", updateStrategy = FieldStrategy.ALWAYS)
    private Date expectArriveDate;

    /** 希望发往的国内仓库名称 */
    @TableField(value = "domesticWarehouse", updateStrategy = FieldStrategy.ALWAYS)
    private String domesticWarehouse;

    /** 国内仓库档案 ID */
    @TableField(value = "domesticWarehouseId", updateStrategy = FieldStrategy.ALWAYS)
    private String domesticWarehouseId;

    @TableField(value = "researchNote", updateStrategy = FieldStrategy.ALWAYS)
    private String researchNote;

    @TableField(value = "researchSource", updateStrategy = FieldStrategy.ALWAYS)
    private String researchSource;

    @TableField(value = "listReason", updateStrategy = FieldStrategy.ALWAYS)
    private String listReason;

    @TableField(value = "targetPriceRef", updateStrategy = FieldStrategy.ALWAYS)
    private String targetPriceRef;

    @TableField(value = "attachFiles", updateStrategy = FieldStrategy.ALWAYS)
    private String attachFiles;

    @TableField(value = "auditStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String auditStatus;

    @TableField(value = "purchaseLink", updateStrategy = FieldStrategy.ALWAYS)
    private String purchaseLink;

    @TableField(value = "auditHistory", updateStrategy = FieldStrategy.ALWAYS)
    private String auditHistory;

    @TableField(value = "f_creator_time", fill = FieldFill.INSERT)
    @JSONField(name = "creatorTime")
    private Date creatorTime;

    @TableField("f_tenant_id")
    private String tenantId;
}
