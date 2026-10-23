package com.kingcmaioa.entity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 采购单主表 mt_kcg_purchase
 */
@Data
@TableName("mt_kcg_purchase")
public class KcgPurchaseEntity {

    @TableId("f_id")
    @JSONField(name = "id")
    private String id;

    @TableField(value = "poNo", updateStrategy = FieldStrategy.ALWAYS)
    private String poNo;

    @TableField(value = "poOrg", updateStrategy = FieldStrategy.ALWAYS)
    private String poOrg;

    @TableField(value = "poType", updateStrategy = FieldStrategy.ALWAYS)
    private String poType;

    @TableField(value = "poScene", updateStrategy = FieldStrategy.ALWAYS)
    private String poScene;

    @TableField(value = "sourceType", updateStrategy = FieldStrategy.ALWAYS)
    private String sourceType;

    @TableField(value = "sourceNo", updateStrategy = FieldStrategy.ALWAYS)
    private String sourceNo;

    @TableField(value = "purchaseType", updateStrategy = FieldStrategy.ALWAYS)
    private String purchaseType;

    @TableField(value = "supplierId", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierId;

    @TableField(value = "supplierCode", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierCode;

    @TableField(value = "supplierName", updateStrategy = FieldStrategy.ALWAYS)
    private String supplierName;

    @TableField(value = "buyerName", updateStrategy = FieldStrategy.ALWAYS)
    private String buyerName;

    @TableField(value = "orderDate", updateStrategy = FieldStrategy.ALWAYS)
    private Date orderDate;

    @TableField(value = "expectArriveDate", updateStrategy = FieldStrategy.ALWAYS)
    private Date expectArriveDate;

    @TableField(value = "warehouse", updateStrategy = FieldStrategy.ALWAYS)
    private String warehouse;

    /** 国外仓库档案 ID */
    @TableField(value = "overseasWarehouseId", updateStrategy = FieldStrategy.ALWAYS)
    private String overseasWarehouseId;

    @TableField(value = "currency", updateStrategy = FieldStrategy.ALWAYS)
    private String currency;

    @TableField(value = "payMethod", updateStrategy = FieldStrategy.ALWAYS)
    private String payMethod;

    @TableField(value = "contractNo", updateStrategy = FieldStrategy.ALWAYS)
    private String contractNo;

    @TableField(value = "replenishPlanNo", updateStrategy = FieldStrategy.ALWAYS)
    private String replenishPlanNo;

    @TableField(value = "npCode", updateStrategy = FieldStrategy.ALWAYS)
    private String npCode;

    @TableField(value = "remark", updateStrategy = FieldStrategy.ALWAYS)
    private String remark;

    @TableField(value = "contractFiles", updateStrategy = FieldStrategy.ALWAYS)
    private String contractFiles;

    @TableField(value = "itemCount", updateStrategy = FieldStrategy.ALWAYS)
    private Integer itemCount;

    @TableField(value = "totalAmount", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal totalAmount;

    @TableField(value = "totalQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal totalQty;

    @TableField(value = "productSummary", updateStrategy = FieldStrategy.ALWAYS)
    private String productSummary;

    @TableField(value = "customerStoreSummary", updateStrategy = FieldStrategy.ALWAYS)
    private String customerStoreSummary;

    @TableField(value = "originPoId", updateStrategy = FieldStrategy.ALWAYS)
    private String originPoId;

    @TableField(value = "originPoNo", updateStrategy = FieldStrategy.ALWAYS)
    private String originPoNo;

    @TableField(value = "approveThreshold", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal approveThreshold;

    @TableField(value = "needApprove", updateStrategy = FieldStrategy.ALWAYS)
    private Integer needApprove;

    @TableField(value = "approveResult", updateStrategy = FieldStrategy.ALWAYS)
    private String approveResult;

    @TableField(value = "approverName", updateStrategy = FieldStrategy.ALWAYS)
    private String approverName;

    @TableField(value = "approveDate", updateStrategy = FieldStrategy.ALWAYS)
    private Date approveDate;

    @TableField(value = "approveRemark", updateStrategy = FieldStrategy.ALWAYS)
    private String approveRemark;

    @TableField(value = "poStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String poStatus;

    @TableField(value = "poProgress", updateStrategy = FieldStrategy.ALWAYS)
    private String poProgress;

    @TableField(value = "shipDate", updateStrategy = FieldStrategy.ALWAYS)
    private Date shipDate;

    @TableField(value = "carrier", updateStrategy = FieldStrategy.ALWAYS)
    private String carrier;

    @TableField(value = "trackingNo", updateStrategy = FieldStrategy.ALWAYS)
    private String trackingNo;

    @TableField(value = "actualArriveDate", updateStrategy = FieldStrategy.ALWAYS)
    private Date actualArriveDate;

    @TableField(value = "arriveUser", updateStrategy = FieldStrategy.ALWAYS)
    private String arriveUser;

    @TableField(value = "inboundNo", updateStrategy = FieldStrategy.ALWAYS)
    private String inboundNo;

    @TableField(value = "postedMark", updateStrategy = FieldStrategy.ALWAYS)
    private Integer postedMark;

    @TableField(value = "postDate", updateStrategy = FieldStrategy.ALWAYS)
    private Date postDate;

    @TableField(value = "settleStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String settleStatus;

    @TableField(value = "payableNo", updateStrategy = FieldStrategy.ALWAYS)
    private String payableNo;

    @TableField(value = "firstLegStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String firstLegStatus;

    @TableField(value = "shipStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String shipStatus;

    @TableField(value = "receiveStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String receiveStatus;

    @TableField(value = "qcStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String qcStatus;

    @TableField(value = "goodsAmount", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal goodsAmount;

    @TableField(value = "supplierDiscount", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal supplierDiscount;

    @TableField(value = "domesticPickupFee", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal domesticPickupFee;

    @TableField(value = "domesticShipFee", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal domesticShipFee;

    @TableField(value = "firstLegFee", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal firstLegFee;

    @TableField(value = "insuranceFee", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal insuranceFee;

    @TableField(value = "otherFee", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal otherFee;

    @TableField(value = "paidAmount", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal paidAmount;

    @TableField(value = "payStatus", updateStrategy = FieldStrategy.ALWAYS)
    private String payStatus;

    @TableField(value = "domesticTrackingNo", updateStrategy = FieldStrategy.ALWAYS)
    private String domesticTrackingNo;

    @TableField(value = "firstLegNo", updateStrategy = FieldStrategy.ALWAYS)
    private String firstLegNo;

    @TableField(value = "shipMethod", updateStrategy = FieldStrategy.ALWAYS)
    private String shipMethod;

    @TableField(value = "pol", updateStrategy = FieldStrategy.ALWAYS)
    private String pol;

    @TableField(value = "pod", updateStrategy = FieldStrategy.ALWAYS)
    private String pod;

    @TableField(value = "bookingNo", updateStrategy = FieldStrategy.ALWAYS)
    private String bookingNo;

    @TableField(value = "blNo", updateStrategy = FieldStrategy.ALWAYS)
    private String blNo;

    @TableField(value = "etd", updateStrategy = FieldStrategy.ALWAYS)
    private Date etd;

    @TableField(value = "eta", updateStrategy = FieldStrategy.ALWAYS)
    private Date eta;

    @TableField(value = "estInboundDate", updateStrategy = FieldStrategy.ALWAYS)
    private Date estInboundDate;

    @TableField(value = "pickupAddress", updateStrategy = FieldStrategy.ALWAYS)
    private String pickupAddress;

    @TableField(value = "consolWarehouse", updateStrategy = FieldStrategy.ALWAYS)
    private String consolWarehouse;

    /** 国内仓库档案 ID */
    @TableField(value = "domesticWarehouseId", updateStrategy = FieldStrategy.ALWAYS)
    private String domesticWarehouseId;

    @TableField(value = "currentNode", updateStrategy = FieldStrategy.ALWAYS)
    private String currentNode;

    @TableField(value = "expectQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal expectQty;

    @TableField(value = "receivedQtyTotal", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal receivedQtyTotal;

    @TableField(value = "diffQty", updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal diffQty;

    @TableField(value = "qcRemark", updateStrategy = FieldStrategy.ALWAYS)
    private String qcRemark;

    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    @TableField("f_flow_id")
    private String flowId;

    @TableField("f_flow_task_id")
    private String flowTaskId;

    @TableField("f_flow_state")
    private Integer flowState;

    @TableField(value = "f_creator_time", fill = FieldFill.INSERT)
    private Date creatorTime;

    @TableField(value = "f_creator_user_id", fill = FieldFill.INSERT)
    private String creatorUserId;

    @TableField(value = "f_last_modify_time", fill = FieldFill.UPDATE)
    private Date lastModifyTime;

    @TableField(value = "f_last_modify_user_id", fill = FieldFill.UPDATE)
    private String lastModifyUserId;

    @TableField(exist = false)
    private List<KcgPurchaseItemEntity> tableItem;

    @TableField(exist = false)
    private List<KcgPurchaseLogEntity> tableLog;

    @TableField(exist = false)
    private List<KcgPurchaseStoreEntity> tableStore;

    @TableField(exist = false)
    private List<KcgPurchasePayEntity> tablePay;

    @TableField(exist = false)
    private List<KcgPurchaseAttachEntity> tableAttach;

    /** 详情展示：来自供应商主档，不落库 */
    @TableField(exist = false)
    private String supplierStatus;

    @TableField(exist = false)
    private String supplierContactName;

    @TableField(exist = false)
    private String supplierContactPhone;

    @TableField(exist = false)
    private String supplierSettleType;
}
