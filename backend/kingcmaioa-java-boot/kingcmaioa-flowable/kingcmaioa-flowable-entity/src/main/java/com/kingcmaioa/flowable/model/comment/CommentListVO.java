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
package com.kingcmaioa.flowable.model.comment;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 版本: V3.1.0 版权: 高玥贸易有限公司 作者： KINGCMAIOA开发平台组
 */
@Data
public class CommentListVO {
    
    @Schema(description = "附件")
    private String file;
    
    @Schema(description = "图片")
    private String image;
    
    @Schema(description = "流程id")
    private String taskId;
    
    @Schema(description = "文本")
    private String text;
    
    @Schema(description = "创建人")
    private String creatorUserId;
    
    @Schema(description = "创建人")
    private String creatorUser;
    
    @Schema(description = "头像")
    private String creatorUserHeadIcon;
    
    @Schema(description = "创建时间")
    private Long creatorTime;
    
    @Schema(description = "是否删除")
    private Integer isDel;
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "评论id")
    private String replyId;
    
    @Schema(description = "评论删除")
    private Integer deleteShow;
    
    @Schema(description = "评论内容")
    private String replyText;
    
    @Schema(description = "评论用户")
    private String replyUser;
    
}
