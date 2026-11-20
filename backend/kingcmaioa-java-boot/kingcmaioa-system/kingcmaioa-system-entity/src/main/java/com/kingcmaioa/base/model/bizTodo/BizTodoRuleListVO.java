package com.kingcmaioa.base.model.bizTodo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@Schema(description = "业务待办规则列表")
public class BizTodoRuleListVO {

    private String id;
    private String fullName;
    private String tag;
    private String formId;
    private String formName;
    private Integer enabledMark;
    private Long sortCode;
    private String dataScope;
    private String systemId;
    private String systemCode;
    private String systemName;
    private String scopeField;
    private String scopeFieldLabel;
    private Integer notifyMode;
    private String notifySendName;
    private Integer riskHigh;
    private Integer riskMid;
    private Integer riskLow;
    private Integer popupEnabled;
    private Date lastScanTime;
    private Integer lastScanCount;
    private Date creatorTime;
    private List<BizTodoDisplayField> displayFields;
}
