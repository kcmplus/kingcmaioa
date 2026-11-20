package com.kingcmaioa.model.kcgwarehouse;

import com.kingcmaioa.base.Pagination;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 仓库档案分页
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class KcgWarehousePagination extends Pagination {
    private String keyword;
    private String regionType;
    private String country;
    private Integer enabledMark;
}
