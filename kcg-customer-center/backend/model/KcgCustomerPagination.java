package com.kingcmaioa.model.kcgcustomer;

import com.kingcmaioa.base.Pagination;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 客户与门店分页查询
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class KcgCustomerPagination extends Pagination {

    @Schema(description = "关键词（申请号/法律名/DBA/EIN/销售）")
    private String keyword;

    @Schema(description = "客户来源")
    private String customerSource;

    @Schema(description = "所属区域")
    private String bizRegion;

    @Schema(description = "客户状态")
    private String customerStatus;

    @Schema(description = "负责销售")
    private String salesOwner;

    @Schema(description = "所属客户公司ID")
    private String smCompanyId;
}
