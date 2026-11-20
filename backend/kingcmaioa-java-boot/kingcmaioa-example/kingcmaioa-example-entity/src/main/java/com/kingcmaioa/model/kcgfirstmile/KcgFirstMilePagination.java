package com.kingcmaioa.model.kcgfirstmile;

import com.kingcmaioa.base.Pagination;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 头程运输单分页查询
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class KcgFirstMilePagination extends Pagination {

    /** 关键字：头程单号 / 采购单 */
    private String keyword;

    /** 状态：pending_pack/pending_ship/in_transit/arrived(含inbounded)/cancelled；tab=arrived 时含 arrived+inbounded */
    private String status;

    /** 目的仓编码 */
    private String toWarehouseCode;

    /** 发货仓编码 */
    private String fromWarehouseCode;

    /** 运输方式 */
    private String shipMethod;
}
