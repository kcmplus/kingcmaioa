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
package com.kingcmaioa.model.schedule;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ScheduleCrForm {
    
    @Schema(description = "开始时间")
    private long startTime;
    
    @NotNull(message = "必填")
    @Schema(description = "结束时间")
    private long endTime;
    
    @NotBlank(message = "必填")
    @Schema(description = "日程内容")
    private String content;
    
    @Schema(description = "提醒设置")
    private Integer early;
    
    @Schema(description = "APP提醒(1-提醒，0-不提醒)")
    private Integer appAlert;
    
    @Schema(description = "日程颜色")
    private String colour;
    
    @Schema(description = "颜色样式")
    private String colourCss;
    
    @Schema(description = "微信提醒(1-提醒，0-不提醒)")
    private Integer weChatAlert;
    
    @Schema(description = "邮件提醒(1-提醒，0-不提醒)")
    private Integer mailAlert;
    
    @Schema(description = "短信提醒(1-提醒，0-不提醒)")
    private Integer mobileAlert;
    
}
