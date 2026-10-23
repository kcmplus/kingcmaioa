package com.kingcmaioa.model.kcgfinance;

import com.kingcmaioa.base.Pagination;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 财务对账分页
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class KcgFinancePagination extends Pagination {

    private String keyword;

    /** 发票收款状态 / CM状态 / 结算状态 */
    private String status;

    private String companyId;

    private String storeId;

    private String billPeriod;

    private String sourceType;
}
