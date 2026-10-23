package com.kingcmaioa.model.kcgoverseasstock;

import com.kingcmaioa.base.Pagination;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 国外仓库存分页查询
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class KcgOverseasStockPagination extends Pagination {

    private String warehouseCode;
    private String keyword;
    private String category1;
    private String brand;
    /** in / low / out */
    private String stockStatus;
    /** 门店进货同步：0未同步 1已同步 */
    private Integer storeSyncStatus;
}
