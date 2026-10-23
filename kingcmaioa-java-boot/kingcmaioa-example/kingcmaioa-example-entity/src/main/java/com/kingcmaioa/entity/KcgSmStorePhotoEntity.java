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
@TableName("mt_kcg_sm_store_photo")
public class KcgSmStorePhotoEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "storeId", updateStrategy = FieldStrategy.ALWAYS)
    private String storeId;

    @TableField(value = "photoType", updateStrategy = FieldStrategy.ALWAYS)
    private String photoType;

    @TableField(value = "fileUrl", updateStrategy = FieldStrategy.ALWAYS)
    private String fileUrl;

    @TableField(value = "fileName", updateStrategy = FieldStrategy.ALWAYS)
    private String fileName;

    @TableField(value = "f_sort_code", updateStrategy = FieldStrategy.ALWAYS)
    private Long sortCode;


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