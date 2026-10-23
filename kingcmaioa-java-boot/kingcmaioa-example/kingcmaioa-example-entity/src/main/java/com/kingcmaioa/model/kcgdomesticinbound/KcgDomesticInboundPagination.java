package com.kingcmaioa.model.kcgdomesticinbound;

import com.kingcmaioa.base.Pagination;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 国内仓入库单分页
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class KcgDomesticInboundPagination extends Pagination {

    /** 采购单号 / 入库单号 */
    private String keyword;

    /** pending_accept / pending_alloc / inbounded */
    private String status;

    private String warehouseCode;
}
