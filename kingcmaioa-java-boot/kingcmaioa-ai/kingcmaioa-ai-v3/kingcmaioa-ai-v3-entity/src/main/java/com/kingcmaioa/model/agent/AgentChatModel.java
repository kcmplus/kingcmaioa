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
import java.util.Map;

@Data
public class AgentChatModel {
    
    /**
     * 开场文案
     */
    private String openScript;
    
    /**
     * 开场问题
     */
    private List<Map<String, Object>> openQuestion = new ArrayList<>();
    
    /**
     * 指令
     */
    private List<Map<String, Object>> instruct = new ArrayList<>();
    
    /**
     * 问题推荐 0.关闭 1 开启
     */
    private int isQuestion = 0;
    
    /**
     * 用户自定义
     */
    private int isPrompt = 0;
    
    /**
     * 用户提示词
     */
    private String callWord;
    
    /**
     * 背景图片
     */
    private String backgroundImg;
    
    /**
     * 是否联网
     */
    private Boolean enableSearch;
}
