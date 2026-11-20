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
package com.kingcmaioa.flowable.model.delegate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/15 9:18
 */
@Data
public class DelegateCrForm {
    
    @Schema(description = "委托人名称")
    private String userName;
    
    @Schema(description = "委托人id")
    private String userId;
    
    /**
     * 委托人id集合
     */
    private List<String> userIdList = new ArrayList<>();
    
    @Schema(description = "被委托人")
    @NotBlank(message = "必填")
    private String toUserName;
    
    @Schema(description = "被委托人id")
    private List<String> toUserId = new ArrayList<>();
    
    @Schema(description = "委托类型（0-发起委托，1-审批委托）")
    @NotBlank(message = "必填")
    private String type;
    
    @Schema(description = "描述")
    private String description;
    
    @Schema(description = "开始日期")
    @NotNull(message = "必填")
    private Long startTime;
    
    @Schema(description = "结束日期")
    @NotNull(message = "必填")
    private Long endTime;
    
    @Schema(description = "委托流程id")
    private String flowId;
    
    @Schema(description = "委托流程名称")
    @NotBlank(message = "必填")
    private String flowName;
}
