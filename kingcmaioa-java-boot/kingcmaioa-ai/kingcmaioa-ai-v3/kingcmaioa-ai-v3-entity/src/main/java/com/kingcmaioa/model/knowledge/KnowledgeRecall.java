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
package com.kingcmaioa.model.knowledge;

import com.kingcmaioa.enums.RecallEnum;
import lombok.Data;

@Data
public class KnowledgeRecall {
    
    /**
     * 问题
     */
    private String query;
    
    /**
     * 知识库主键
     */
    private String id;
    
    /**
     * 检索模式 0.混合 1.向量 2.全文
     */
    private Integer type = RecallEnum.ALL.getCode();
    
    /**
     * 向量权重
     */
    private Double weight = 0.43;
    
    /**
     * 返回数量
     */
    private Integer topK = 6;
    
    /**
     * 阈值
     */
    private Double threshold = 0.57;
    
    /**
     * 模型
     */
    private String modelId;
    
    /**
     * 向量搜索
     */
    private Boolean isVector = true;
}
