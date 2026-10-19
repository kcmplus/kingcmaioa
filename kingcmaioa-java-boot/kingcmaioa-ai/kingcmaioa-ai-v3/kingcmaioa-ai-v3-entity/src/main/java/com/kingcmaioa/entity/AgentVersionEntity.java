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
 * 智能体
 *
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_ai_agent_version")
public class AgentVersionEntity extends SuperExtendEntity.SuperExtendDEEntity<String> {
    
    /**
     * 模型主键
     */
    @TableField("F_MODEL_ID")
    private String modelId;
    
    /**
     * 智能体
     */
    @TableField("F_AGENT_ID")
    private String agentId;
    
    /**
     * 版本
     */
    @TableField("F_VERSION")
    private String version;
    
    /**
     * 模型配置
     */
    @TableField("F_CONFIG_JSON")
    private String configJson;
    
    /**
     * 对话
     */
    @TableField("F_CHART_JSON")
    private String chartJson;
    
    /**
     * 知识
     */
    @TableField("F_KNOWLEDGE_JSON")
    private String knowledgeJson;
    
    /**
     * 技能
     */
    @TableField("F_SKILL_JSON")
    private String skillJson;
    
    /**
     * 提示词
     */
    @TableField("F_CALL_WORD")
    private String callWord;
    
    /**
     * 状态 0.设计 1.启用 2.历史
     */
    @TableField("F_STATUS")
    private Integer state;
    
}

