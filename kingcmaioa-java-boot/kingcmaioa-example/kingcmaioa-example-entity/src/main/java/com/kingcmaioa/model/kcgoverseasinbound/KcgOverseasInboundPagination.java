package com.kingcmaioa.model.kcgoverseasinbound;

import com.kingcmaioa.base.Pagination;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 国外仓入库单分页
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class KcgOverseasInboundPagination extends Pagination {

    /** 头程单号 / 入库单号 */
    private String keyword;

    /** pending_accept / pending_alloc / inbounded */
    private String status;

    private String warehouseCode;
}
