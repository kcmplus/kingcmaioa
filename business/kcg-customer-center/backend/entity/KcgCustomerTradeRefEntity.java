package com.kingcmaioa.entity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 客户贸易参考子表 mt_kcg_customer_trade_ref
 */
@Data
@TableName("mt_kcg_customer_trade_ref")
public class KcgCustomerTradeRefEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField("f_foreign_id")
    @JSONField(name = "foreignId")
    private String foreignId;

    @TableField(value = "companyName", updateStrategy = FieldStrategy.ALWAYS)
    private String companyName;

    @TableField(value = "contactName", updateStrategy = FieldStrategy.ALWAYS)
    private String contactName;

    @TableField(value = "phone", updateStrategy = FieldStrategy.ALWAYS)
    private String phone;

    @TableField(value = "email", updateStrategy = FieldStrategy.ALWAYS)
    private String email;

    @TableField(value = "coopYears", updateStrategy = FieldStrategy.ALWAYS)
    private String coopYears;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_sort_code")
    private Long sortCode;
}
