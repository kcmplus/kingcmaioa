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
import lombok.Data;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/15 9:18
 */
@Data
public class DelegateListVO {
    
    @Schema(description = "主键id")
    private String id;
    
    @Schema(description = "委托类型0-发起委托，1-审批委托")
    private String type;
    
    @Schema(description = "委托人id")
    private String userId;
    
    @Schema(description = "委托人")
    private String userName;
    
    @Schema(description = "被委托人id")
    private String toUserId;
    
    @Schema(description = "被委托人")
    private String toUserName;
    
    @Schema(description = "描述")
    private String description;
    
    @Schema(description = "开始日期")
    private Long startTime;
    
    @Schema(description = "结束日期")
    private Long endTime;
    
    @Schema(description = "委托流程id")
    private String flowId;
    
    @Schema(description = "委托流程名称")
    private String flowName;
    
    @Schema(description = "有效标志")
    private Integer enabledMark;
    
    /**
     * 生效状态，0.未生效 1.生效中 2.已失效
     */
    private Integer status;
    
    /**
     * 确认状态，0.待确认 1.已接受 2.已拒绝
     */
    private Integer confirmStatus;
    
    /**
     * 是否可编辑
     */
    private Boolean isEdit = true;
}
