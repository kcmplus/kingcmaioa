package com.kingcmaioa.base.model.bizTodo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Schema(description = "通知时机")
public class BizTodoNotifyTimingModel {

    @Schema(description = "提前天数，如 30,15,7,3,1,0")
    private List<Integer> daysBefore = new ArrayList<>();

    @Schema(description = "每日发送时刻 HH:mm")
    private String sendTime = "09:00";

    @Schema(description = "进入高危区间时推送")
    private Boolean enterHighPush = true;

    @Schema(description = "是否启用定时通知")
    private Boolean notifyEnabled = true;

    @Schema(description = "消息类型多选：1站内 2站外，如 [1,2]")
    private java.util.List<Integer> notifyModes;

    @Schema(description = "发送给谁")
    private BizTodoNotifyTargetModel target;

    /**
     * 站外发送配置参数映射，结构同流程 noticeConfig.templateJson：
     * [{ msgTemplateName, templateId, paramJson:[{ field, fieldName, relationField, msgTemplateId }] }]
     */
    @Schema(description = "站外消息参数映射（同流程）")
    private Object templateJson;
}
