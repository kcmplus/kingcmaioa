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
 * men dian tui huo dan mt_kcg_store_return
 */
@Data
@TableName("mt_kcg_store_return")
public class KcgStoreReturnEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "rtnNo", updateStrategy = FieldStrategy.ALWAYS)
    private String rtnNo;

    @TableField(value = "soId", updateStrategy = FieldStrategy.ALWAYS)
    private String soId;

    @TableField(value = "soNo", updateStrategy = FieldStrategy.ALWAYS)
    private String soNo;

    @TableField(value = "deliveryId", updateStrategy = FieldStrategy.ALWAYS)
    private String deliveryId;

    @TableField(value = "deliveryNo", updateStrategy = FieldStrategy.ALWAYS)
    private String deliveryNo;

    @TableField(value = "invoiceId", updateStrategy = FieldStrategy.ALWAYS)
    private String invoiceId;

    @TableField(value = "invoiceNo", updateStrategy = FieldStrategy.ALWAYS)
    private String invoiceNo;

    @TableField(value = "companyId", updateStrategy = FieldStrategy.ALWAYS)
    private String companyId;

    @TableField(value = "companyName", updateStrategy = FieldStrategy.ALWAYS)
    private String companyName;

    @TableField(value = "storeId", updateStrategy = FieldStrategy.ALWAYS)
    private String storeId;

    @TableField(value = "storeName", updateStrategy = FieldStrategy.ALWAYS)
    private String storeName;

    @TableField(value = "warehouseCode", updateStrategy = FieldStrategy.ALWAYS)
    private String warehouseCode;

    @TableField(value = "warehouseName", updateStrategy = FieldStrategy.ALWAYS)
    private String warehouseName;

    @TableField(value = "reason", updateStrategy = FieldStrategy.ALWAYS)
    private String reason;

    @TableField(value = "status", updateStrategy = FieldStrategy.ALWAYS)
    private String status;

    @TableField(value = "totalQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal totalQty;

    @TableField(value = "totalAmount", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal totalAmount;

    @TableField(value = "creditMemoId", updateStrategy = FieldStrategy.ALWAYS)
    private String creditMemoId;

    @TableField(value = "creditMemoNo", updateStrategy = FieldStrategy.ALWAYS)
    private String creditMemoNo;

    @TableField(value = "photoUrls", updateStrategy = FieldStrategy.ALWAYS)
    private String photoUrls;

    @TableField(value = "inspectResult", updateStrategy = FieldStrategy.ALWAYS)
    private String inspectResult;

    @TableField(value = "inspectUser", updateStrategy = FieldStrategy.ALWAYS)
    private String inspectUser;

    @TableField(value = "inspectUserId", updateStrategy = FieldStrategy.ALWAYS)
    private String inspectUserId;

    @TableField(value = "inspectTime", updateStrategy = FieldStrategy.ALWAYS)
    private Date inspectTime;

    @TableField(value = "templateCode", updateStrategy = FieldStrategy.ALWAYS)
    private String templateCode;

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
    private List<KcgStoreReturnLineEntity> lines;

}