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
 * 采购节点日志 mt_kcg_purchase_log
 */
@Data
@TableName("mt_kcg_purchase_log")
public class KcgPurchaseLogEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField("f_foreign_id")
    @JSONField(name = "foreignId")
    private String foreignId;

    @TableField(value = "logType", updateStrategy = FieldStrategy.ALWAYS)
    private String logType;

    @TableField(value = "logDate", updateStrategy = FieldStrategy.ALWAYS)
    private Date logDate;

    @TableField(value = "logUser", updateStrategy = FieldStrategy.ALWAYS)
    private String logUser;

    @TableField(value = "logRemark", updateStrategy = FieldStrategy.ALWAYS)
    private String logRemark;

    @TableField(value = "logAttachNote", updateStrategy = FieldStrategy.ALWAYS)
    private String logAttachNote;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;
}
