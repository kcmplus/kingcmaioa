package com.kingcmaioa.base.model.bizTodo;

import com.alibaba.fastjson2.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "展示字段")
public class BizTodoDisplayField {

    @Schema(description = "字段vModel")
    @JsonProperty("vModel")
    @JSONField(name = "vModel")
    private String vModel;

    @Schema(description = "字段名")
    private String label;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "控件类型，如 userSelect/select/radio")
    private String kingcmaioaKey;

    @Schema(description = "下拉等选项（含颜色），供门户列表富展示")
    private Object options;

    @Schema(description = "选项字段映射 props")
    private Object props;

    @Schema(description = "进度条最小值")
    private Integer min;

    @Schema(description = "进度条最大值")
    private Integer max;

    @Schema(description = "进度条步长")
    private Integer step;

    @Schema(description = "进度条填充色")
    private String activeColor;

    @Schema(description = "进度条轨道色")
    private String trackColor;

    @Schema(description = "进度条文字色")
    private String textColor;

    @Schema(description = "是否显示百分比")
    private Boolean showPercent;

    @Schema(description = "进度条高度")
    private Integer barHeight;
}
