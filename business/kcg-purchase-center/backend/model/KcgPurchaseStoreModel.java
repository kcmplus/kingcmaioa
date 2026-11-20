package com.kingcmaioa.model.kcgpurchase;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class KcgPurchaseStoreModel {
    private String id;
    private String customerId;
    private String customerName;
    private String storeId;
    private String storeName;
    private String storeRegion;
    private String demandType;
    private String relatedSoNo;
    private BigDecimal demandQty;
    private Date requireDate;
    private String allocWarehouse;
    private String lineRemark;
}
