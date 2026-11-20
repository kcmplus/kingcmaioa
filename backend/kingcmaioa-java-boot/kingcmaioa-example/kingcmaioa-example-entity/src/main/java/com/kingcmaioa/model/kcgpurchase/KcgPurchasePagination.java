package com.kingcmaioa.model.kcgpurchase;

import com.kingcmaioa.base.Pagination;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 采购单分页查询
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class KcgPurchasePagination extends Pagination {

    private String keyword;
    private String poScene;
    private String sourceType;
    private String purchaseType;
    private String supplierId;
    private String supplierName;
    private String warehouse;
    private String poStatus;
    /** 多状态筛选，逗号分隔，如 toShip,shipping,firstLeg */
    private String poStatusIn;
    private String buyerName;
    private String customerStore;
    private String startDate;
    private String endDate;
}
