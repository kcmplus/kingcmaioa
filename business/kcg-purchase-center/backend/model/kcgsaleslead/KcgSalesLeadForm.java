package com.kingcmaioa.model.kcgsaleslead;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 销售线索新建/编辑表单
 */
@Data
public class KcgSalesLeadForm {

    @Schema(description = "主键（编辑时）")
    private String id;

    @Schema(description = "商品名称")
    private String productName;

    @Schema(description = "规格")
    private String spec;

    @Schema(description = "价格")
    private BigDecimal price;

    @Schema(description = "照片 JSON 或数组序列化字符串")
    private String photoFiles;

    @Schema(description = "备注说明")
    private String remark;
}
