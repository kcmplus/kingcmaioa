package com.kingcmaioa.model.kcgstoremgmt;

import com.kingcmaioa.base.Pagination;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class KcgSmStorePagination extends Pagination {

    private String keyword;
    private String accountStatus;
    private String creditStatus;
    private String companyId;
    private String customerId;
}