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
import lombok.Data;

@Data
public class ProjectGanttTaskInfoVO {
    
    @Schema(description = "开始时间")
    private long startTime;
    
    @Schema(description = "完成进度")
    private String schedule;
    
    @Schema(description = "项目工期")
    private String timeLimit;
    
    @Schema(description = "项目名称")
    private String fullName;
    
    @Schema(description = "父级id")
    private String parentId;
    
    @Schema(description = "主键id")
    private String id;
    
    @Schema(description = "结束时间")
    private long endTime;
    
    @Schema(description = "参与人员")
    private String managerIds;
    
    @Schema(description = "项目描述")
    private String description;
    
    @Schema(description = "项目主键")
    private String projectId;
    
    @Schema(description = "标记颜色")
    private String signColor;
    
    @Schema(description = "标记")
    private String sign;
}
