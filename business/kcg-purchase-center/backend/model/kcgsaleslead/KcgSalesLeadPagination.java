package com.kingcmaioa.model.kcgsaleslead;

import com.kingcmaioa.base.Pagination;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 销售线索分页查询
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class KcgSalesLeadPagination extends Pagination {

    @Schema(description = "关键词（单号/品名/规格/备注）")
    private String keyword;
}
