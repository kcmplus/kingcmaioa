package com.kingcmaioa.base.model.bizTodo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "业务待办条件（支持条件组且/或；兼容旧扁平字段）")
public class BizTodoConditionModel {

    @Schema(description = "组间逻辑 and/or")
    private String matchLogic;

    @Schema(description = "条件组列表")
    private List<BizTodoConditionGroup> conditionList;

    /** 旧版单条件字段（兼容读取） */
    @Schema(description = "旧-字段")
    private String field;

    @Schema(description = "旧-运算符 eq/ne/contains/gt/lt/gte/lte")
    private String op;

    @Schema(description = "旧-值")
    private String value;

    @Schema(description = "到期日字段（旧数据可能存在）")
    private String expireField;

    @Schema(description = "天数偏移")
    private Integer dayOffset;
}
