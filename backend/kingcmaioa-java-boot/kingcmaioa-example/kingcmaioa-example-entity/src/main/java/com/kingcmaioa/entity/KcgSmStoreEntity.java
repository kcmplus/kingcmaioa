package com.kingcmaioa.entity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.Version;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
@TableName("mt_kcg_sm_store")
public class KcgSmStoreEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "storeNo", updateStrategy = FieldStrategy.ALWAYS)
    private String storeNo;

    @TableField(value = "companyId", updateStrategy = FieldStrategy.ALWAYS)
    private String companyId;

    @TableField(value = "customerId", updateStrategy = FieldStrategy.ALWAYS)
    private String customerId;

    @TableField(value = "storeName", updateStrategy = FieldStrategy.ALWAYS)
    private String storeName;

    @TableField(value = "storeType", updateStrategy = FieldStrategy.ALWAYS)
    private String storeType;

    @TableField(value = "country", updateStrategy = FieldStrategy.ALWAYS)
    private String country;

    @TableField(value = "state", updateStrategy = FieldStrategy.ALWAYS)
    private String state;

    @TableField(value = "city", updateStrategy = FieldStrategy.ALWAYS)
    private String city;

    @TableField(value = "address", updateStrategy = FieldStrategy.ALWAYS)
    private String address;

    @TableField(value = "storePhone", updateStrategy = FieldStrategy.ALWAYS)
    private String storePhone;

    @TableField(value = "bizStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String bizStatus;

    @TableField(value = "contactName", updateStrategy = FieldStrategy.ALWAYS)
    private String contactName;

    @TableField(value = "contactPhone", updateStrategy = FieldStrategy.ALWAYS)
    private String contactPhone;

    @TableField(value = "contactEmail", updateStrategy = FieldStrategy.ALWAYS)
    private String contactEmail;

    @TableField(value = "photoCount", updateStrategy = FieldStrategy.ALWAYS)
    private Integer photoCount;

    @TableField(value = "accountStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String accountStatus;

    @TableField(value = "creditStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String creditStatus;

    @TableField(value = "tradeMethod", updateStrategy = FieldStrategy.ALWAYS)
    private String tradeMethod;

    @TableField(value = "creditLimit", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal creditLimit;

    @TableField(value = "paymentTerm", updateStrategy = FieldStrategy.ALWAYS)
    private String paymentTerm;

    @TableField(value = "disabledMark", updateStrategy = FieldStrategy.ALWAYS)
    private Integer disabledMark;

    @TableField(value = "remark", updateStrategy = FieldStrategy.ALWAYS)
    private String remark;

    @TableField(exist = false)
    private List<KcgSmStorePhotoEntity> photos;

    @TableField(exist = false)
    private String companyName;

    @TableField(exist = false)
    private String accountNo;

    @TableField(exist = false)
    private String customerLegalName;

    @TableField(exist = false)
    private String customerApplyNo;

    /** 门头招牌图 URL */
    @TableField(exist = false)
    private String storefrontUrl;

    /** 门店订单数 */
    @TableField(exist = false)
    private Integer orderCount;

    /** 客户基础信息摘要（列表弹层用） */
    @TableField(exist = false)
    private String customerDbaName;

    @TableField(exist = false)
    private String customerEin;

    @TableField(exist = false)
    private String customerPhone;

    @TableField(exist = false)
    private String customerEmail;

    @TableField(exist = false)
    private String customerStatus;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_version")
    @Version
    private Integer version;

    @TableField("f_creator_time")
    private Date creatorTime;

    @TableField("f_creator_user_id")
    private String creatorUserId;

    @TableField("f_last_modify_time")
    private Date lastModifyTime;

    @TableField("f_last_modify_user_id")
    private String lastModifyUserId;
}