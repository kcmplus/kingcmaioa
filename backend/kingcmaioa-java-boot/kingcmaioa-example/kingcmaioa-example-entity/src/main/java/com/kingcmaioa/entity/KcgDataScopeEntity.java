package com.kingcmaioa.entity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 门店订单数据权限配置 mt_kcg_data_scope
 */
@Data
@TableName("mt_kcg_data_scope")
public class KcgDataScopeEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    /** 权限组主键 base_permission_group.f_id */
    @TableField("f_group_id")
    @JSONField(name = "groupId")
    private String groupId;

    /** 数据范围：self 仅本人 / subordinate 本人及下属 / all 全部 */
    @TableField("f_scope_type")
    @JSONField(name = "scopeType")
    private String scopeType;

    @TableField("f_tenant_id")
    @JSONField(name = "tenantId")
    private String tenantId;

    @TableField("f_creator_time")
    @JSONField(name = "creatorTime")
    private Date creatorTime;

    @TableField("f_creator_user_id")
    @JSONField(name = "creatorUserId")
    private String creatorUserId;

    @TableField("f_last_modify_time")
    @JSONField(name = "lastModifyTime")
    private Date lastModifyTime;

    @TableField("f_last_modify_user_id")
    @JSONField(name = "lastModifyUserId")
    private String lastModifyUserId;
}
