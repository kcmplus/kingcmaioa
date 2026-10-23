package com.kingcmaioa.model.kcgstoresales;

import com.kingcmaioa.base.Pagination;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 门店销售分页（订单/出库/送货/退货）
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class KcgStoreSalesPagination extends Pagination {

    private String keyword;

    /** draft/pending_audit/pending_ship/shipped/completed/cancelled 等 */
    private String status;

    private String companyId;

    private String storeId;

    private String warehouseCode;

    /** 只看当前用户创建 */
    private Boolean onlyMine;

    /** 按负责销售人员筛选（f_creator_user_id） */
    private String ownerId;

    private String dateFrom;

    private String dateTo;
}
