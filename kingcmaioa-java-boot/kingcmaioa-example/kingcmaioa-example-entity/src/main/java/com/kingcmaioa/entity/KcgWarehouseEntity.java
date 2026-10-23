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
 * 仓库档案 mt_kcg_warehouse
 */
@Data
@TableName("mt_kcg_warehouse")
public class KcgWarehouseEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "whCode", updateStrategy = FieldStrategy.ALWAYS)
    private String whCode;

    @TableField(value = "whName", updateStrategy = FieldStrategy.ALWAYS)
    private String whName;

    /** domestic / overseas */
    @TableField(value = "regionType", updateStrategy = FieldStrategy.ALWAYS)
    private String regionType;

    @TableField(value = "country", updateStrategy = FieldStrategy.ALWAYS)
    private String country;

    @TableField(value = "city", updateStrategy = FieldStrategy.ALWAYS)
    private String city;

    @TableField(value = "storageCond", updateStrategy = FieldStrategy.ALWAYS)
    private String storageCond;

    @TableField(value = "address", updateStrategy = FieldStrategy.ALWAYS)
    private String address;

    @TableField(value = "managerName", updateStrategy = FieldStrategy.ALWAYS)
    private String managerName;

    @TableField(value = "contactPhone", updateStrategy = FieldStrategy.ALWAYS)
    private String contactPhone;

    @TableField(value = "enabledMark", updateStrategy = FieldStrategy.ALWAYS)
    private Integer enabledMark;

    @TableField(value = "sortCode", updateStrategy = FieldStrategy.ALWAYS)
    private Long sortCode;

    @TableField(value = "remark", updateStrategy = FieldStrategy.ALWAYS)
    private String remark;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_flow_id")
    private String flowId;

    @TableField("f_flow_task_id")
    private String flowTaskId;

    @TableField("f_flow_state")
    private Integer flowState;

    @TableField(value = "f_creator_time", fill = FieldFill.INSERT)
    private Date creatorTime;

    @TableField(value = "f_creator_user_id", fill = FieldFill.INSERT)
    private String creatorUserId;

    @TableField(value = "f_last_modify_time", fill = FieldFill.UPDATE)
    private Date lastModifyTime;

    @TableField(value = "f_last_modify_user_id", fill = FieldFill.UPDATE)
    private String lastModifyUserId;
}
