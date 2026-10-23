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
 * 采购附件 mt_kcg_purchase_attach
 */
@Data
@TableName("mt_kcg_purchase_attach")
public class KcgPurchaseAttachEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField("f_foreign_id")
    @JSONField(name = "foreignId")
    private String foreignId;

    @TableField(value = "fileName", updateStrategy = FieldStrategy.ALWAYS)
    private String fileName;

    @TableField(value = "fileType", updateStrategy = FieldStrategy.ALWAYS)
    private String fileType;

    @TableField(value = "fileUrl", updateStrategy = FieldStrategy.ALWAYS)
    private String fileUrl;

    @TableField(value = "uploader", updateStrategy = FieldStrategy.ALWAYS)
    private String uploader;

    @TableField(value = "uploadTime", updateStrategy = FieldStrategy.ALWAYS)
    private Date uploadTime;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_sort_code")
    private Long sortCode;
}
