package com.kingcmaioa.base.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 业务待办规则
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("biz_todo_rule")
public class BizTodoRuleEntity extends SuperExtendEntity.SuperExtendDEEntity<String> {

    @TableField("f_full_name")
    private String fullName;

    @TableField("f_tag")
    private String tag;

    @TableField("f_form_id")
    private String formId;

    @TableField("f_form_name")
    private String formName;

    @TableField("f_display_fields")
    private String displayFields;

    @TableField("f_condition_json")
    private String conditionJson;

    @TableField("f_expire_field")
    private String expireField;

    @TableField("f_data_scope")
    private String dataScope;

    @TableField("f_system_id")
    private String systemId;

    @TableField("f_system_code")
    private String systemCode;

    @TableField("f_system_name")
    private String systemName;

    @TableField("f_scope_field")
    private String scopeField;

    @TableField("f_scope_field_label")
    private String scopeFieldLabel;

    /** 1站内消息 2站外消息 */
    @TableField("f_notify_mode")
    private Integer notifyMode;

    @TableField("f_notify_send_id")
    private String notifySendId;

    @TableField("f_notify_send_name")
    private String notifySendName;

    @TableField("f_notify_timing_json")
    private String notifyTimingJson;

    @TableField("f_risk_high")
    private Integer riskHigh;

    @TableField("f_risk_mid")
    private Integer riskMid;

    @TableField("f_risk_low")
    private Integer riskLow;

    @TableField("f_popup_enabled")
    private Integer popupEnabled;

    @TableField("f_last_scan_time")
    private Date lastScanTime;

    @TableField("f_last_scan_count")
    private Integer lastScanCount;
}
