package com.kingcmaioa.entity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 客户负责人子表 mt_kcg_customer_owner
 */
@Data
@TableName("mt_kcg_customer_owner")
public class KcgCustomerOwnerEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField("f_foreign_id")
    @JSONField(name = "foreignId")
    private String foreignId;

    @TableField(value = "ownerType", updateStrategy = FieldStrategy.ALWAYS)
    private String ownerType;

    @TableField(value = "name", updateStrategy = FieldStrategy.ALWAYS)
    private String name;

    @TableField(value = "title", updateStrategy = FieldStrategy.ALWAYS)
    private String title;

    @TableField(value = "phone", updateStrategy = FieldStrategy.ALWAYS)
    private String phone;

    @TableField(value = "email", updateStrategy = FieldStrategy.ALWAYS)
    private String email;

    @TableField(value = "address", updateStrategy = FieldStrategy.ALWAYS)
    private String address;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_sort_code")
    private Long sortCode;
}
