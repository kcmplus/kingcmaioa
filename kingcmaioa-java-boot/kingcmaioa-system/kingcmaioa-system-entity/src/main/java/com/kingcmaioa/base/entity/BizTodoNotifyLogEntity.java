package com.kingcmaioa.base.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 业务待办通知去重日志
 */
@Data
@TableName("biz_todo_notify_log")
public class BizTodoNotifyLogEntity {

    @TableId("f_id")
    private String id;

    @TableField("f_rule_id")
    private String ruleId;

    @TableField("f_data_id")
    private String dataId;

    @TableField("f_user_id")
    private String userId;

    @TableField("f_trigger_type")
    private String triggerType;

    @TableField("f_trigger_key")
    private String triggerKey;

    @TableField("f_biz_date")
    private String bizDate;

    @TableField("f_creator_time")
    private Date creatorTime;

    @TableField("f_tenant_id")
    private String tenantId;
}
