package com.kingcmaioa.entity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 商品条码子表 mt_kcg_product_barcode
 */
@Data
@TableName("mt_kcg_product_barcode")
public class KcgProductBarcodeEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField("f_foreign_id")
    @JSONField(name = "foreignId")
    private String foreignId;

    @TableField(value = "barcodeType", updateStrategy = FieldStrategy.ALWAYS)
    private String barcodeType;

    @TableField(value = "barcodeValue", updateStrategy = FieldStrategy.ALWAYS)
    private String barcodeValue;

    @TableField(value = "barcodeQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal barcodeQty;

    @TableField(value = "packageLevel", updateStrategy = FieldStrategy.ALWAYS)
    private String packageLevel;

    @TableField(value = "parentPackageUnit", updateStrategy = FieldStrategy.ALWAYS)
    private String parentPackageUnit;

    @TableField(value = "conversionQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal conversionQty;

    @TableField(value = "isPrimaryBarcode", updateStrategy = FieldStrategy.ALWAYS)
    private Integer isPrimaryBarcode;

    @TableField(value = "barcodeStatus", updateStrategy = FieldStrategy.ALWAYS)
    private Integer barcodeStatus;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;
}
