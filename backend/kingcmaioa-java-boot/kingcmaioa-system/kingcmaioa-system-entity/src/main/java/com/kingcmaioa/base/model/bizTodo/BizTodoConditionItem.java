package com.kingcmaioa.base.model.bizTodo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "业务待办条件行")
public class BizTodoConditionItem {

    @Schema(description = "字段 vModel")
    private String field;

    @Schema(description = "运算符 ==/<>/like/notLike/>/>=/</<=/null/notNull")
    private String symbol;

    @Schema(description = "值类型 1自定义")
    private Integer fieldValueType;

    @Schema(description = "比较值")
    private Object fieldValue;
}
