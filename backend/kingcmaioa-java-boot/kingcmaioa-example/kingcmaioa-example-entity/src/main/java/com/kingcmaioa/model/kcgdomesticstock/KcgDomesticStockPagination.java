package com.kingcmaioa.model.kcgdomesticstock;

import com.kingcmaioa.base.Pagination;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 国内仓库存分页查询
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class KcgDomesticStockPagination extends Pagination {

    private String warehouseCode;
    private String keyword;
    /** 采购单号筛选 */
    private String poNo;
    private String category1;
    private String brand;
    /** in / low / out */
    private String stockStatus;
}
