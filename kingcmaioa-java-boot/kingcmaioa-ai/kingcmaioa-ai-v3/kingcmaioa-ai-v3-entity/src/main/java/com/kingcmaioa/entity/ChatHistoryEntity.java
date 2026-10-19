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

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 会话记录
 *
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_ai_agent_history")
public class ChatHistoryEntity extends SuperExtendEntity.SuperExtendDEEntity<String> {
    
    /**
     * 对话主键
     */
    @TableField("F_CHAT_ID")
    private String chatId;
    
    /**
     * 问题
     */
    @TableField("F_QUESTION_TEXT")
    private String questionText;
    
    /**
     * 会话
     */
    @TableField("F_CONTENT")
    private String content;
    
    /**
     * 知识库
     */
    @TableField("F_KNOWLEDGE_JSON")
    private String knowledgeJson;
    
    /**
     * mcp
     */
    @TableField("F_MCP_JSON")
    private String mcpJson;
    
    /**
     * 工具
     */
    @TableField("F_TOOL_JSON")
    private String toolJson;
    
    /**
     * skills
     */
    @TableField("F_SKILLS_JSON")
    private String skillsJson;
    
    /**
     * 类型 0.AI 1.用户
     */
    @TableField("F_TYPE")
    private Integer type;
    
}

