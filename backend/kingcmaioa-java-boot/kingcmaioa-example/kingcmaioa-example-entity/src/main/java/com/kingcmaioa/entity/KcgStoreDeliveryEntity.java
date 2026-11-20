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
 * men dian song huo dan mt_kcg_store_delivery
 */
@Data
@TableName("mt_kcg_store_delivery")
public class KcgStoreDeliveryEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "deliveryNo", updateStrategy = FieldStrategy.ALWAYS)
    private String deliveryNo;

    @TableField(value = "outId", updateStrategy = FieldStrategy.ALWAYS)
    private String outId;

    @TableField(value = "outNo", updateStrategy = FieldStrategy.ALWAYS)
    private String outNo;

    @TableField(value = "soId", updateStrategy = FieldStrategy.ALWAYS)
    private String soId;

    @TableField(value = "soNo", updateStrategy = FieldStrategy.ALWAYS)
    private String soNo;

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

    @TableField(value = "shipAddress", updateStrategy = FieldStrategy.ALWAYS)
    private String shipAddress;

    @TableField(value = "shipDate", updateStrategy = FieldStrategy.ALWAYS)
    private Date shipDate;

    @TableField(value = "status", updateStrategy = FieldStrategy.ALWAYS)
    private String status;

    @TableField(value = "boxCount", updateStrategy = FieldStrategy.ALWAYS)
    private Integer boxCount;

    @TableField(value = "totalQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal totalQty;

    @TableField(value = "signedQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal signedQty;

    @TableField(value = "signerName", updateStrategy = FieldStrategy.ALWAYS)
    private String signerName;

    @TableField(value = "signPhoto", updateStrategy = FieldStrategy.ALWAYS)
    private String signPhoto;

    @TableField(value = "signTime", updateStrategy = FieldStrategy.ALWAYS)
    private Date signTime;

    @TableField(value = "invoiceId", updateStrategy = FieldStrategy.ALWAYS)
    private String invoiceId;

    @TableField(value = "invoiceNo", updateStrategy = FieldStrategy.ALWAYS)
    private String invoiceNo;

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
    private List<KcgStoreDeliveryLineEntity> lines;

}