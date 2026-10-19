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
public class MessageNoticeVO {
    
    @Schema(description = "id")
    private String id;
    
    @Schema(description = "标题")
    private String title;
    
    @Schema(description = "创建人员")
    private String creatorUser;
    
    @Schema(description = "发布时间", example = "1")
    private Long lastModifyTime;
    
    @Schema(description = "状态(0-存草稿，1-已发布，2-已过期)", example = "1")
    private Integer enabledMark;
    
    @Schema(description = "创建时间")
    private Long creatorTime;
    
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
    
    @Schema(description = "修改用户")
    private String lastModifyUserId;
    
    @Schema(description = "类型")
    private Long expirationTime;
    
    @Schema(description = "摘要")
    private String excerpt;
    
    /**
     * 分类 1-公告 2-通知
     */
    @Schema(description = "分类")
    private String category;
}
