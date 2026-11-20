package com.kingcmaioa.model.kcgstoremgmt;

import com.kingcmaioa.base.Pagination;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class KcgSmOnboardPagination extends Pagination {

    private String keyword;
    private String status;
    private String storeId;
    private String companyId;
    /** 按客户筛选：匹配门店 customerId 关联的开户申请 */
    private String customerId;
}