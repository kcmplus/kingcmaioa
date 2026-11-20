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
package com.kingcmaioa.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.base.entity.SuperBaseEntity;
import com.kingcmaioa.constant.TableFieldsNameConst;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 流程表单【请假申请】
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("wform_leaveapply")
public class LeaveApplyEntity extends SuperBaseEntity<String> {
    
    /**
     * 流程主键
     */
    @TableField("F_FLOWID")
    private String flowId;
    
    /**
     * 流程标题
     */
    @TableField("F_FLOWTITLE")
    private String flowTitle;
    
    /**
     * 紧急程度
     */
    @TableField("F_FLOWURGENT")
    private Integer flowUrgent;
    
    /**
     * 单据编码
     */
    @TableField("F_BILLNO")
    private String billNo;
    
    /**
     * 申请人员
     */
    @TableField("F_APPLYUSER")
    private String applyUser;
    
    /**
     * 申请日期
     */
    @TableField("F_APPLYDATE")
    private Date applyDate;
    
    /**
     * 申请部门
     */
    @TableField("F_APPLYDEPT")
    private String applyDept;
    
    /**
     * 申请职位
     */
    @TableField("F_APPLYPOST")
    private String applyPost;
    
    /**
     * 请假类别
     */
    @TableField("F_LEAVETYPE")
    private String leaveType;
    
    /**
     * 请假原因
     */
    @TableField("F_LEAVEREASON")
    private String leaveReason;
    
    /**
     * 请假时间
     */
    @TableField("F_LEAVESTARTTIME")
    private Date leaveStartTime;
    
    /**
     * 结束时间
     */
    @TableField("F_LEAVEENDTIME")
    private Date leaveEndTime;
    
    /**
     * 请假天数
     */
    @TableField("F_LEAVEDAYCOUNT")
    private String leaveDayCount;
    
    /**
     * 请假小时
     */
    @TableField("F_LEAVEHOUR")
    private String leaveHour;
    
    /**
     * 相关附件
     */
    @TableField("F_FILEJSON")
    private String fileJson;
    
    /**
     * 备注
     */
    @TableField("F_DESCRIPTION")
    private String description;
    
    /**
     * 租户id
     */
    @TableField(value = TableFieldsNameConst.F_TENANT_ID, fill = FieldFill.INSERT_UPDATE)
    private String tenantId;
    
}
