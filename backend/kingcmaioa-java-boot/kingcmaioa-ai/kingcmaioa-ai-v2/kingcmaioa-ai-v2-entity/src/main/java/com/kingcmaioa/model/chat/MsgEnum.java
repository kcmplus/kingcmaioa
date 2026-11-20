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

import lombok.Getter;

@Getter
public enum MsgEnum {
    
    /**
     * 思考
     */
    THINKING("thinking", "思考中"),
    
    /**
     * 文本
     */
    TEXT("text", "文本"),
    
    /**
     * 知识库
     */
    KNOWLEDGE("knowledge", "知识库"),
    
    /**
     * 工具
     */
    TOOL("tool", "工具"),
    /**
     * 工具结束
     */
    TOOL_END("toolEnd", "工具结束"),
    
    /**
     * 推荐
     */
    RECOMMEND("recommend", "推荐"),
    
    /**
     * 结束
     */
    END("end", "结束"),
    
    /**
     * 异常
     */
    ERROR("error", "异常");
    
    private final String type;
    
    private final String message;
    
    MsgEnum(String type, String message) {
        this.type = type;
        this.message = message;
    }
}
