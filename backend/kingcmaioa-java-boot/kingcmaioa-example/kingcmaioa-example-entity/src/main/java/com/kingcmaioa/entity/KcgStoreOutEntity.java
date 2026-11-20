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
 * men dian xiao shou chu ku mt_kcg_store_out
 */
@Data
@TableName("mt_kcg_store_out")
public class KcgStoreOutEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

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

    @TableField(value = "status", updateStrategy = FieldStrategy.ALWAYS)
    private String status;

    @TableField(value = "totalQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal totalQty;

    @TableField(value = "skuCount", updateStrategy = FieldStrategy.ALWAYS)
    private Integer skuCount;

    @TableField(value = "boxCount", updateStrategy = FieldStrategy.ALWAYS)
    private Integer boxCount;

    @TableField(value = "shipDate", updateStrategy = FieldStrategy.ALWAYS)
    private Date shipDate;

    @TableField(value = "deliveryId", updateStrategy = FieldStrategy.ALWAYS)
    private String deliveryId;

    @TableField(value = "deliveryNo", updateStrategy = FieldStrategy.ALWAYS)
    private String deliveryNo;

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
    private List<KcgStoreOutLineEntity> lines;

}