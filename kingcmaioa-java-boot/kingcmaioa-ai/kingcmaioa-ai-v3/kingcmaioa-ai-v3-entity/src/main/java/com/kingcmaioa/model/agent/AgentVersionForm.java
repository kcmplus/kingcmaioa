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
package com.kingcmaioa.model.agent;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class AgentVersionForm {
    
    /**
     * 信息主键
     */
    @Schema(description = "信息主键")
    private String id;
    
    /**
     * 版本主键
     */
    @Schema(description = "版本主键")
    private String agentId;
    
    /**
     * 模型主键
     */
    @Schema(description = "模型主键")
    private String modelId;
    
    /**
     * 模型配置
     */
    @Schema(description = "模型配置")
    private String configJson;
    
    /**
     * 对话
     */
    @Schema(description = "对话")
    private String chartJson;
    
    /**
     * 知识
     */
    @Schema(description = "知识")
    private String knowledgeJson;
    
    /**
     * 技能
     */
    @Schema(description = "技能")
    private String skillJson;
    
    /**
     * 提示词
     */
    @Schema(description = "提示词")
    private String callWord;
    
    /**
     * 类型 0.保存  1.发布
     */
    @Schema(description = "类型")
    private Integer type;
    
    /**
     * 状态
     */
    @Schema(description = "状态")
    private Integer state;
    
}
