package com.kingcmaioa.model.kcgportal;

import lombok.Data;

/**
 * Read-only filter and pagination parameters for the KCG sales flow dashboard.
 */
@Data
public class KcgSalesFlowQuery {
    private Long start;
    private Long end;
    private String keyword;
    private String salesId;
    private String storeId;
    private String invoiceStatus;
    private String paymentStatus;
    private Integer currentPage;
    private Integer pageSize;
}
