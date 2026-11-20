package com.kingcmaioa.model.kcgsupplier;

import com.kingcmaioa.base.Pagination;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 供应商中心分页查询
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class KcgSupplierPagination extends Pagination {

    @Schema(description = "关键词（名称/编码/信用代码/联系人）")
    private String keyword;

    @Schema(description = "供应商名称")
    private String supplierName;

    @Schema(description = "供应商类型")
    private String supplierType;

    @Schema(description = "供应商状态")
    private String supplierStatus;

    @Schema(description = "主营类目")
    private String mainCategory;

    @Schema(description = "供应商区域：国内/海外")
    private String supplierRegion;

    @Schema(description = "国家（匹配 countryCity 前缀）")
    private String country;

    @Schema(description = "资质状态")
    private String qualification;

    @Schema(description = "内部负责人（用户id）")
    private String owner;

    @Schema(description = "菜单ID（资源管理数据权限方案绑定用，前端传 route.meta.modelId）")
    private String menuId;
}
