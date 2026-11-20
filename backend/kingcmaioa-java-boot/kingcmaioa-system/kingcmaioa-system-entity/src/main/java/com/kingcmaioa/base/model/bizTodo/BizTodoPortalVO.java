package com.kingcmaioa.base.model.bizTodo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Schema(description = "业务待办门户聚合")
public class BizTodoPortalVO {

    @Schema(description = "admin=查看全部 scoped=按规则权限")
    private String viewMode;

    private PortalSummaryVO summary = new PortalSummaryVO();
    private PortalChartsVO charts = new PortalChartsVO();
    private List<PortalAppGroupVO> groups = new ArrayList<>();

    @Data
    public static class PortalSummaryVO {
        private int total;
        private int high;
        private int mid;
        private int low;
        private int overdue;
        private int dueToday;
        private int appCount;
        private int ruleCount;
    }

    @Data
    public static class PortalChartsVO {
        private List<LevelCountVO> byLevel = new ArrayList<>();
        private List<AppCountVO> byApp = new ArrayList<>();
        private List<RuleCountVO> byRule = new ArrayList<>();
    }

    @Data
    public static class LevelCountVO {
        private String level;
        private String label;
        private int count;
    }

    @Data
    public static class AppCountVO {
        private String systemId;
        private String systemName;
        private String systemCode;
        private int total;
        private int high;
        private int mid;
        private int low;
    }

    @Data
    public static class RuleCountVO {
        private String ruleId;
        private String ruleName;
        private String tag;
        private int total;
    }

    @Data
    public static class PortalAppGroupVO {
        private String systemId;
        private String systemName;
        private String systemCode;
        private int total;
        private int high;
        private int mid;
        private int low;
        private List<BizTodoConsoleVO.BizTodoTabVO> tabs = new ArrayList<>();
    }
}
