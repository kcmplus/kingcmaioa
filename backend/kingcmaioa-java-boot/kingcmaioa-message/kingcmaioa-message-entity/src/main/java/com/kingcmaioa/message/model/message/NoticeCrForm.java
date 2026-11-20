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
package com.kingcmaioa.message.model.message;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.Date;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/12 15:31
 */
@Data
public class NoticeCrForm {
    
    @Schema(description = "内容")
    private String bodyText;
    
    @NotBlank(message = "必填")
    @Schema(description = "标题")
    private String title;
    
    @Schema(description = "接收人")
    private String toUserIds;
    
    @Schema(description = "附件")
    private String files;
    
    @Schema(description = "封面图片")
    private String coverImage;
    
    @Schema(description = "过期时间")
    private Long expirationTime;
    
    @Schema(description = "分类")
    private String category;
    
    @Schema(description = "提醒方式")
    private Integer remindCategory;
    
    @Schema(description = "发送配置")
    private String sendConfigId;
    
    @Schema(description = "摘要")
    private String excerpt;
    
    @Schema(description = "是否回执")
    private boolean isReply;
    
    @Schema(description = "回执类型 1-阅后回执 2-手动回执")
    private Integer replyType;
    
    @Schema(description = "定时发送时间")
    private Date sendTime;
    
}
