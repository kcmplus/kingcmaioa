package com.kingcmaioa.model.kcgsupplier;

import com.kingcmaioa.base.Pagination;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 供应商关联商品分页/筛选
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class KcgSupplierProductPagination extends Pagination {

    private String keyword;

    /** 内部审核状态 */
    private String productAuditStatus;

    /** 供应商审核状态 */
    private String supplierAuditStatus;

    private String productStatus;

    /** 1=已入预合作池，0=未入池 */
    private Integer inPreCoop;
}
