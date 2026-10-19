package com.kingcmaioa.base.model.bizTodo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Data
@Schema(description = "控制台业务待办聚合")
public class BizTodoConsoleVO {

    @Schema(description = "合计")
    private int total;

    @Schema(description = "高危")
    private int high;

    @Schema(description = "中")
    private int mid;

    @Schema(description = "低")
    private int low;

    @Schema(description = "按规则分组")
    private List<BizTodoTabVO> tabs = new ArrayList<>();

    @Schema(description = "高危弹窗列表")
    private List<BizTodoItemVO> popupItems = new ArrayList<>();

    @Schema(description = "当日是否已确认弹窗")
    private Boolean popupAcked = false;

    @Data
    public static class BizTodoTabVO {
        private String ruleId;
        private String tag;
        private String fullName;
        private String formId;
        private String systemId;
        private String systemCode;
        private String systemName;
        private int total;
        private int high;
        private int mid;
        private int low;
        private List<BizTodoDisplayField> columns = new ArrayList<>();
        private List<BizTodoItemVO> items = new ArrayList<>();
    }

    @Data
    public static class BizTodoItemVO {
        private String ruleId;
        private String tag;
        private String formId;
        private String dataId;
        private String level;
        private String systemId;
        private String systemCode;
        private String systemName;
        private int remainDays;
        @Schema(description = "逾期天数，未逾期为0")
        private int overdueDays;
        private String expireDate;
        private Map<String, Object> row;
    }
}
