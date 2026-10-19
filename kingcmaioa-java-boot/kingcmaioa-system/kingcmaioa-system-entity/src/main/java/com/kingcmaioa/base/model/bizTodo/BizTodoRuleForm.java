package com.kingcmaioa.base.model.bizTodo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "业务待办规则表单")
public class BizTodoRuleForm {

    @Schema(description = "主键")
    private String id;

    @Schema(description = "规则名称")
    private String fullName;

    @Schema(description = "标签")
    private String tag;

    @Schema(description = "表单ID")
    private String formId;

    @Schema(description = "表单名称")
    private String formName;

    @Schema(description = "启用")
    private Integer enabledMark;

    @Schema(description = "排序")
    private Long sortCode;

    @Schema(description = "展示字段")
    private List<BizTodoDisplayField> displayFields;

    @Schema(description = "条件")
    private BizTodoConditionModel condition;

    @Schema(description = "到期日字段")
    private String expireField;

    @Schema(description = "数据范围 user/organize/all")
    private String dataScope;

    @Schema(description = "所属应用ID")
    private String systemId;

    @Schema(description = "所属应用编码")
    private String systemCode;

    @Schema(description = "所属应用名称")
    private String systemName;

    @Schema(description = "数据权限筛选字段vModel")
    private String scopeField;

    @Schema(description = "权限字段显示名")
    private String scopeFieldLabel;

    @Schema(description = "通知方式 1站内 2站外 3站内+站外")
    private Integer notifyMode;

    @Schema(description = "消息类型多选 1站内 2站外")
    private java.util.List<Integer> notifyModes;

    @Schema(description = "消息发送配置ID（站外必填）")
    private String notifySendId;

    @Schema(description = "消息发送配置名称")
    private String notifySendName;

    @Schema(description = "通知时机")
    private BizTodoNotifyTimingModel notifyTiming;

    @Schema(description = "高危天数")
    private Integer riskHigh;

    @Schema(description = "中风险天数")
    private Integer riskMid;

    @Schema(description = "低风险天数")
    private Integer riskLow;

    @Schema(description = "控制台弹窗")
    private Integer popupEnabled;

    @Schema(description = "说明")
    private String description;
}
