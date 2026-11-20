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
package com.kingcmaioa.model.chat;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class ChatHistoryListVO {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "对话主键")
    private String chatId;
    
    @Schema(description = "问题")
    private String questionText;
    
    @Schema(description = "内容")
    private String content;
    
    @Schema(description = "知识库")
    private String knowledgeJson;
    
    @Schema(description = "mcp")
    private String mcpJson;
    
    @Schema(description = "工具")
    private String toolJson;
    
    @Schema(description = "skills")
    private String skillsJson;
    
    @Schema(description = "类型")
    private Integer type;
    
    @Schema(description = "创建时间")
    private Long creatorTime;
}
