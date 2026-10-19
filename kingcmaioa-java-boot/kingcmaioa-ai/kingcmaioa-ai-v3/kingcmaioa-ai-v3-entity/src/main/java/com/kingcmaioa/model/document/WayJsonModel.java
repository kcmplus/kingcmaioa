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
package com.kingcmaioa.model.document;

import com.google.common.collect.ImmutableList;
import com.kingcmaioa.enums.SymbolEnum;
import lombok.Data;

import java.util.List;

@Data
public class WayJsonModel {
    
    /**
     * 分段标识符
     */
    private List<String> symbol = ImmutableList.of(SymbolEnum.LINE.getValue(), SymbolEnum.ENTER.getValue());
    
    /**
     * 最大长度
     */
    private Integer maxSizeChars = 500;
    
    /**
     * 重叠长度
     */
    private Integer maxOverChars = 0;
    
    /**
     * 自动合并
     */
    private Integer merge = 0;
    
    /**
     * 模型
     */
    private String modelId;
    
    /**
     * 向量模型
     */
    private String embedModelId;
    
    /**
     * 阈值
     */
    private Double threshold = 50d;
    
    /**
     * 系统提示词
     */
    private String callWord;
    
    /**
     * 最大字符数
     */
    private Integer maxChars = 5000;
    
}
