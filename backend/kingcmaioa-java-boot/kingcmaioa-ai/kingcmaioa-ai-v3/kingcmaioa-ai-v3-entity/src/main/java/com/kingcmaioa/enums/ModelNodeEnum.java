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
package com.kingcmaioa.enums;

import lombok.Getter;

@Getter
public enum ModelNodeEnum {
    /**
     * 对话
     */
    LLM("llm", "对话"),
    
    /**
     * 向量
     */
    EMBED("embed", "向量"),
    
    /**
     * 重排
     */
    RERANK("rerank", "重排"),
    
    /**
     * 视觉
     */
    VISION("vision", "视觉"),
    
    /**
     * 多模态
     */
    MULTI_MODEL("multiModel", "多模态"),
    
    /**
     * 角色
     */
    ROLE("role", "角色设定"),
    
    /**
     * 话题命名
     */
    TOPIC("topic", "话题命名"),
    
    /**
     * 内容
     */
    CONTENT("content", "内容摘要"),
    
    /**
     * 用户画像
     */
    PORTRAYAL("portrayal", "用户画像"),
    
    /**
     * 变量提取
     */
    VARIABLE("variable", "变量提取"),
    
    /**
     * 图⽚描述
     */
    DESCRIBE("describe", "图⽚描述");
    
    private final String code;
    
    private final String message;
    
    ModelNodeEnum(String code, String message) {
        this.code = code;
        this.message = message;
    }
}
