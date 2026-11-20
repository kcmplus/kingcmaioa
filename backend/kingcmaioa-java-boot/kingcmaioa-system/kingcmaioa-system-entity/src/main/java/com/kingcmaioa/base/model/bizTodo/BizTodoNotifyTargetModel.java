package com.kingcmaioa.base.model.bizTodo;

import com.fasterxml.jackson.annotation.JsonSetter;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Collection;
import java.util.stream.Collectors;

/**
 * 业务待办通知接收人配置（对齐流程审批人类型）。
 * assigneeType: 6指定成员 3发起者本人 1上级责任人 4表单变量 5流程环节 9数据接口 10逐级审批
 */
@Data
@Schema(description = "通知接收人")
public class BizTodoNotifyTargetModel {

    @Schema(description = "接收人类型，默认发起者本人(3)")
    private Integer assigneeType = 3;

    @Schema(description = "指定成员用户ID，逗号分隔")
    private String approvers;

    @Schema(description = "指定成员显示名")
    private String approversName;

    @Schema(description = "表单变量字段 vModel（用户组件）")
    private String formField;

    /** 前端人员选择器可能传数组，这里兼容为逗号串 */
    @JsonSetter("approvers")
    public void setApprovers(Object value) {
        this.approvers = toCsv(value);
    }

    @JsonSetter("approversName")
    public void setApproversName(Object value) {
        this.approversName = toCsv(value);
    }

    private static String toCsv(Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Collection) {
            return ((Collection<?>) value).stream()
                    .filter(o -> o != null && !String.valueOf(o).isEmpty())
                    .map(String::valueOf)
                    .collect(Collectors.joining(","));
        }
        if (value.getClass().isArray()) {
            Object[] arr = (Object[]) value;
            StringBuilder sb = new StringBuilder();
            for (Object o : arr) {
                if (o == null || String.valueOf(o).isEmpty()) {
                    continue;
                }
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(o);
            }
            return sb.toString();
        }
        return String.valueOf(value);
    }
}
