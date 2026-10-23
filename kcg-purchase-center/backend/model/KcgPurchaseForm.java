package com.kingcmaioa.model.kcgpurchase;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 采购单表单
 */
@Data
public class KcgPurchaseForm {

    private String id;
    private String poNo;
    private String poOrg;
    private String poType;
    private String poScene;
    private String sourceType;
    private String sourceNo;
    private String purchaseType;
    private String supplierId;
    private String supplierCode;
    private String supplierName;
    private String buyerName;
    private Date orderDate;
    private Date expectArriveDate;
    private String warehouse;
    private String overseasWarehouseId;
    private String currency;
    private String payMethod;
    private String contractNo;
    private String replenishPlanNo;
    private String npCode;
    private String remark;
    private String contractFiles;
    private Integer itemCount;
    private BigDecimal totalAmount;
    private BigDecimal totalQty;
    private String productSummary;
    private String customerStoreSummary;
    private String originPoId;
    private String originPoNo;
    private BigDecimal approveThreshold;
    private Integer needApprove;
    private String approveResult;
    private String approverName;
    private Date approveDate;
    private String approveRemark;
    private String poStatus;
    private String poProgress;
    private Date shipDate;
    private String carrier;
    private String trackingNo;
    private Date actualArriveDate;
    private String arriveUser;
    private String inboundNo;
    private Integer postedMark;
    private Date postDate;
    private String settleStatus;
    private String payableNo;
    private String firstLegStatus;
    private String shipStatus;
    private String receiveStatus;
    private String qcStatus;
    private BigDecimal goodsAmount;
    private BigDecimal supplierDiscount;
    private BigDecimal domesticPickupFee;
    private BigDecimal domesticShipFee;
    private BigDecimal firstLegFee;
    private BigDecimal insuranceFee;
    private BigDecimal otherFee;
    private BigDecimal paidAmount;
    private String payStatus;
    private String domesticTrackingNo;
    private String firstLegNo;
    private String shipMethod;
    private String pol;
    private String pod;
    private String bookingNo;
    private String blNo;
    private Date etd;
    private Date eta;
    private Date estInboundDate;
    private String pickupAddress;
    private String consolWarehouse;
    private String domesticWarehouseId;
    private String currentNode;
    private BigDecimal expectQty;
    private BigDecimal receivedQtyTotal;
    private BigDecimal diffQty;
    private String qcRemark;

    private List<KcgPurchaseItemModel> tableItem;
    private List<KcgPurchaseLogModel> tableLog;
    private List<KcgPurchaseStoreModel> tableStore;
    private List<KcgPurchasePayModel> tablePay;
    private List<KcgPurchaseAttachModel> tableAttach;
}
