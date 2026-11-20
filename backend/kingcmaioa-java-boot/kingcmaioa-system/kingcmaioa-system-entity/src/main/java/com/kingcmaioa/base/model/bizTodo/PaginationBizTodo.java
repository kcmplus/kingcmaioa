package com.kingcmaioa.base.model.bizTodo;

import com.kingcmaioa.base.Pagination;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Schema(description = "业务待办规则分页")
public class PaginationBizTodo extends Pagination {

    @Schema(description = "启用状态")
    private Integer enabledMark;

    @Schema(description = "所属应用ID")
    private String systemId;
}
