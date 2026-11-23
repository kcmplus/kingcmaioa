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
 * 销售线索表单 mt_kcg_sales_lead
 */
@Data
@TableName("mt_kcg_sales_lead")
public class KcgSalesLeadEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "leadNo", updateStrategy = FieldStrategy.ALWAYS)
    private String leadNo;

    @TableField(value = "productName", updateStrategy = FieldStrategy.ALWAYS)
    private String productName;

    @TableField(value = "spec", updateStrategy = FieldStrategy.ALWAYS)
    private String spec;

    @TableField(value = "price", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal price;

    /** 照片 JSON（upload-img 数组） */
    @TableField(value = "photoFiles", updateStrategy = FieldStrategy.ALWAYS)
    private String photoFiles;

    @TableField(value = "remark", updateStrategy = FieldStrategy.ALWAYS)
    private String remark;

    /** 预留：是否已用于采购单 0否 1是 */
    @TableField(value = "usedInPo", updateStrategy = FieldStrategy.ALWAYS)
    private Integer usedInPo;

    @TableField(value = "f_creator_user_id", fill = FieldFill.INSERT)
    @JSONField(name = "creatorUserId")
    private String creatorUserId;

    @TableField(value = "f_creator_time", fill = FieldFill.INSERT)
    @JSONField(name = "creatorTime")
    private Date creatorTime;

    @TableField(value = "f_last_modify_user_id", fill = FieldFill.UPDATE)
    @JSONField(name = "lastModifyUserId")
    private String lastModifyUserId;

    @TableField(value = "f_last_modify_time", fill = FieldFill.UPDATE)
    @JSONField(name = "lastModifyTime")
    private Date lastModifyTime;

    @TableField("f_tenant_id")
    private String tenantId;
}
