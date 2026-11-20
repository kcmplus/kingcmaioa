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
import lombok.Data;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/12 15:31
 */
@Data
public class NoticeInfoVO {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "标题")
    private String title;
    
    @Schema(description = "内容")
    private String bodyText;
    
    @Schema(description = "创建用户")
    private String creatorUser;
    
    @Schema(description = "修改时间")
    private Long lastModifyTime;
    
    @Schema(description = "接收人id集合")
    private String toUserIds;
    
    @Schema(description = "文件")
    private String files;
    
    private Boolean isReply;
    
    private Integer replyType;
    
    /**
     * 发布人员
     */
    @Schema(description = "发布人员")
    private String releaseUser;
    
    /**
     * 发布时间
     */
    @Schema(description = "发布时间")
    private Long releaseTime;
    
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
    
    /**
     * 流程类型(1:审批 2:委托)
     */
    private Integer flowType;
    
    private Integer replyStatus;
}
