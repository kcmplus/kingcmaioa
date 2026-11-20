package com.kingcmaioa.base.model.bizTodo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "业务待办条件组")
public class BizTodoConditionGroup {

    @Schema(description = "组内逻辑 and/or")
    private String logic;

    @Schema(description = "条件行")
    private List<BizTodoConditionItem> groups;
}
