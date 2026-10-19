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
package com.kingcmaioa.base.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 日程安排
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-09-26 上午9:18
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_schedule_log")
public class ScheduleLogEntity extends SuperExtendEntity.SuperExtendDEEntity<String> {
    
    /**
     * 分类
     */
    @TableField("F_CATEGORY")
    private String category;
    
    /**
     * 紧急程度
     */
    @TableField("F_URGENT")
    private Integer urgent;
    
    /**
     * 标题
     */
    @TableField("F_TITLE")
    private String title;
    
    /**
     * 内容
     */
    @TableField("F_CONTENT")
    private String content;
    
    /**
     * 全天
     */
    @TableField("F_ALL_DAY")
    private Integer allDay;
    
    /**
     * 开始时间
     */
    @TableField("F_START_DAY")
    private Date startDay;
    
    /**
     * 开始日期
     */
    @TableField("F_START_TIME")
    private String startTime;
    
    /**
     * 结束时间
     */
    @TableField("F_END_DAY")
    private Date endDay;
    
    /**
     * 结束日期
     */
    @TableField("F_END_TIME")
    private String endTime;
    
    /**
     * 时长
     */
    @TableField("F_DURATION")
    private Integer duration;
    
    /**
     * 颜色
     */
    @TableField("F_COLOR")
    private String color;
    
    /**
     * 提醒时长 -2不提醒 -1开始 其他是分钟
     */
    @TableField("F_REMINDER_TIME")
    private Integer reminderTime;
    
    /**
     * 提醒方式(1-默认 2-自定义)
     */
    @TableField("F_REMINDER_TYPE")
    private Integer reminderType;
    
    /**
     * 发送配置id
     */
    @TableField("F_SEND_CONFIG_ID")
    private String send;
    
    /**
     * 发送配置名称
     */
    @TableField("F_SEND_CONFIG_NAME")
    private String sendConfigName;
    
    /**
     * 重复提醒 1.不重复 2.每天重复 3.每周重复 4.每月重复 5.每年重复
     */
    @TableField("F_REPETITION")
    private Integer repetition;
    
    /**
     * 结束重复
     */
    @TableField("F_REPEAT_TIME")
    private Date repeatTime;
    
    /**
     * 推送时间
     */
    @TableField("F_PUSH_TIME")
    private Date pushTime;
    
    /**
     * 分组id
     */
    @TableField("F_GROUP_ID")
    private String groupId;
    
    /**
     * 参与用户
     */
    @TableField("F_USER_ID")
    private String userId;
    
    /**
     * 日程id
     */
    @TableField("F_SCHEDULE_ID")
    private String scheduleId;
    
    /**
     * 操作类型 1.新增 2.修改 3.删除 4.参与人删除
     */
    @TableField("F_OPERATION_TYPE")
    private String operationType;
}
