package com.kingcmaioa.base.model.bizTodo;

import com.kingcmaioa.base.Pagination;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Schema(description = "业务待办门户查询")
public class BizTodoPortalQuery extends Pagination {

    @Schema(description = "所属应用ID")
    private String systemId;

    @Schema(description = "紧急度 high/mid/low/all")
    private String level;

    @Schema(description = "关键词")
    private String keyword;
}
