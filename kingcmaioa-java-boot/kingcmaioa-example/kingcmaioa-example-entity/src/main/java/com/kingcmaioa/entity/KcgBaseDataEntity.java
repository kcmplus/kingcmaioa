package com.kingcmaioa.entity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * KCG 基础数据字典项 mt_kcg_base_data
 */
@Data
@TableName("mt_kcg_base_data")
public class KcgBaseDataEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField("typeId")
    private String typeId;

    @TableField("parentId")
    private String parentId;

    @TableField("fullName")
    private String fullName;

    @TableField("enCode")
    private String enCode;

    @TableField("bgColor")
    private String bgColor;

    @TableField("textColor")
    private String textColor;

    @TableField("sortCode")
    private Long sortCode;

    @TableField("enabledMark")
    private Integer enabledMark;

    @TableField("description")
    private String description;

    @TableField("f_tenant_id")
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
    private List<KcgBaseDataEntity> children;
}
