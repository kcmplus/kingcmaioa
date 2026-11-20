package com.kingcmaioa.model.kcgfirstmile;

import com.kingcmaioa.base.Pagination;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class KcgFirstMilePagination extends Pagination {
    private String keyword;
    private String status;
    private String toWarehouseCode;
}
