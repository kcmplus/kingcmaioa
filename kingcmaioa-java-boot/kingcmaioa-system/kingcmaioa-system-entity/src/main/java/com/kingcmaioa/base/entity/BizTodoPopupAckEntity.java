package com.kingcmaioa.base.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 业务待办高危弹窗确认
 */
@Data
@TableName("biz_todo_popup_ack")
public class BizTodoPopupAckEntity {

    @TableId("f_id")
    private String id;

    @TableField("f_user_id")
    private String userId;

    @TableField("f_biz_date")
    private String bizDate;

    @TableField("f_creator_time")
    private Date creatorTime;

    @TableField("f_tenant_id")
    private String tenantId;
}
