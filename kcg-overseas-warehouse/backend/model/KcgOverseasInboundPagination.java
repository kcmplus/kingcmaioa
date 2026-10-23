package com.kingcmaioa.model.kcgoverseasinbound;

import com.kingcmaioa.base.Pagination;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class KcgOverseasInboundPagination extends Pagination {
    private String keyword;
    private String status;
    private String warehouseCode;
}
