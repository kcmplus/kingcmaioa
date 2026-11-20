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
package com.kingcmaioa.model.ai;

import com.kingcmaioa.base.Page;
import lombok.Data;

@Data
public class AiModel extends Page {
    
    /**
     * 名称
     */
    private String fullName;
    
    /**
     * 平台名称
     */
    private String suplierName;
    
    /**
     * 模型
     */
    private String model;
    
    /**
     * 路径
     */
    private String baseUrl;
    
    /**
     * 凭证
     */
    private String credential;
    
    /**
     * TOKEN
     */
    private Integer maxToken;
    
    /**
     * 温度
     */
    private Double temperature;
    
    /**
     * 多样性
     */
    private Double topP;
    
    /**
     * 上下文数量
     */
    private Integer number;
    
    /**
     * 系统提示词
     */
    private String callWord;
    
    /**
     * 返回数量
     */
    private Integer topK;
    
    /**
     * 阈值
     */
    private Double threshold;
    
    /**
     * 向量表名
     */
    private String vectorTableName;
    
    /**
     * 多态模型
     */
    private Boolean multiModel = false;
    
    /**
     * 是否联网
     */
    private Boolean enableSearch = false;

}
