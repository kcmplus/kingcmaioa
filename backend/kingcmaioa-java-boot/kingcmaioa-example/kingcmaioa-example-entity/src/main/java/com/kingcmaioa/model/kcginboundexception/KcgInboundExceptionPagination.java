package com.kingcmaioa.model.kcginboundexception;

import com.kingcmaioa.base.Pagination;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 入库异常单分页
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class KcgInboundExceptionPagination extends Pagination {

    /** 异常单号 / 业务单号 */
    private String keyword;

    /** open / processing / closed / cancelled */
    private String status;

    /** purchase / first_mile */
    private String bizType;

    private String warehouseCode;

    /** supplier / carrier / warehouse / unknown（明细维度筛选时用） */
    private String responsibility;
}
