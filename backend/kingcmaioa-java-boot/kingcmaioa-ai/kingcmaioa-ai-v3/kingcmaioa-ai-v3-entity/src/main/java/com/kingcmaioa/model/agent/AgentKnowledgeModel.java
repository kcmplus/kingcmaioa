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

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class AgentKnowledgeModel {
    
    /**
     * 知识库
     */
    private List<String> knowledgeList = new ArrayList<>();
    
    /**
     * 调用方式 0.强制 1按需
     */
    private int recall = 0;
    
    /**
     * 数量
     */
    private Integer topK = 5;
    
    /**
     * 判断规则
     */
    private String ruleContent;
    
    /**
     * 阈值
     */
    private Double threshold = 0.4;
    
    /**
     * 回复类型 0.默认 1.自定义
     */
    private int type = 0;
    
    /**
     * 自定义内容
     */
    private String content;
    
    /**
     * 默认内容
     */
    private String defaultContent = "抱歉，您的问题超出了我的知识范围，并且无法在当前阶段回答";
}
