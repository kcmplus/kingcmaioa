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
package com.kingcmaioa.base.model.schedule;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 */
@Data
public class ScheduleNewListVO {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "工作类型")
    private String category;
    
    @Schema(description = "紧急程度")
    private String urgent;
    
    @Schema(description = "标题")
    private String title;
    
    @Schema(description = "内容")
    private String content;
    
    @Schema(description = "是否全天")
    private Integer allDay;
    
    @Schema(description = "开始时间")
    private Long startDay;
    
    @Schema(description = "开始时间")
    private String startTime;
    
    @Schema(description = "结束时间")
    private Long endDay;
    
    @Schema(description = "结束时间")
    private String endTime;
    
    @Schema(description = "时长")
    private Integer duration;
    
    @Schema(description = "颜色")
    private String color;
    
    @Schema(description = "提醒时间")
    private Integer reminderTime;
    
    @Schema(description = "提醒方式")
    private Integer reminderType;
    
    @Schema(description = "发送配置")
    private String send;
    
    @Schema(description = "发送名称")
    private String sendName;
    
    @Schema(description = "重复提醒")
    private Integer repetition;
    
    @Schema(description = "结束重复")
    private Long repeatTime;
    
    @Schema(description = "创建人")
    private String creatorUserId;
    
}
