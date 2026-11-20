/**
 *  Kingcmaioa License Agreement
 * Copyright (c) 2018-2099, http://www.kcm123.com. All rights reserved.
 * <p>
 * Use of this software is governed by the Kingcmaioa License Agreement
 * obtained after purchasing a license from Kingcmaioa.
 * <p>
 * 1. This software is for development use only under a valid license
 * from Kingcmaioa.
 * <p>
 * 2. Redistribution of this software's source code to any third party
 * without a commercial license is strictly prohibited.
 * <p>
 * 3. Licensees may copyright their own code but cannot use segments
 * from this software for such purposes. Copyright of this software
 * remains with Kingcmaioa.
 * <p>
 * Using this software signifies agreement to this License, and the software
 * must not be used for illegal purposes.
 * <p>
 * THIS KingcmaioaSofttware IS PROVIDED "AS IS", WITHOUT WARRANTY. The author is
 * not liable for any claims arising from Kingcmaioa or illegal development.
 * <p>
 * Author: 高玥贸易有限公司
 */
package com.kingcmaioa.model.projectgantt;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProjectGanttTsakCrForm {
    
    @NotBlank(message = "必填")
    @Schema(description = "父级Id")
    private String parentId;
    
    private String projectId;
    
    @NotNull(message = "必填")
    @Schema(description = "完成进度")
    private Integer schedule;
    
    @NotBlank(message = "必填")
    @Schema(description = "项目名称")
    private String fullName;
    
    @NotBlank(message = "必填")
    @Schema(description = "参与人员")
    private String managerIds;
    
    @NotNull(message = "必填")
    @Schema(description = "开始时间")
    private long startTime;
    
    @NotNull(message = "必填")
    @Schema(description = "结束时间")
    private long endTime;
    
    @NotNull(message = "必填")
    @Schema(description = "项目工期")
    private BigDecimal timeLimit;
    
    @Schema(description = "项目描述")
    private String description;
    
    @Schema(description = "标记颜色")
    private String signColor;
    
    @Schema(description = "标记")
    private String sign;
}
