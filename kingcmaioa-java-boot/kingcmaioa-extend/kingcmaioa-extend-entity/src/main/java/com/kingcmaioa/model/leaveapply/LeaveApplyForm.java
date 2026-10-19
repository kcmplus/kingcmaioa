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
package com.kingcmaioa.model.leaveapply;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 请假申请
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/15 8:46
 */
@Data
public class LeaveApplyForm {
    
    @Schema(description = "相关附件")
    private String fileJson;
    
    @Schema(description = "紧急程度")
    private Integer flowUrgent;
    
    @Schema(description = "请假天数")
    private String leaveDayCount;
    
    @Schema(description = "请假小时")
    private String leaveHour;
    
    @Schema(description = "请假时间")
    private Long leaveStartTime;
    
    @Schema(description = "申请职位")
    private String applyPost;
    
    @Schema(description = "申请人员")
    private String applyUser;
    
    @Schema(description = "流程标题")
    private String flowTitle;
    
    @Schema(description = "申请部门")
    private String applyDept;
    
    @Schema(description = "请假类别")
    private String leaveType;
    
    @Schema(description = "请假原因")
    private String leaveReason;
    
    @Schema(description = "申请日期")
    private Long applyDate;
    
    @Schema(description = "流程主键")
    private String flowId;
    
    @Schema(description = "流程单据")
    private String billNo;
    
    @Schema(description = "结束时间")
    private Long leaveEndTime;
    
    @Schema(description = "提交/保存 0-1")
    private String status;
    
}
