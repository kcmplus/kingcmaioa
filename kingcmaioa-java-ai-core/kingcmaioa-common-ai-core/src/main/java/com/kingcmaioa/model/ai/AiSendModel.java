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

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class AiSendModel {
    
    private String model;
    
    /**
     * 设置seed参数会使文本生成过程更具有确定性，通常用于使模型每次运行的结果一致。 在每次模型调用时传入相同的seed值（由您指定），并保持其他参数不变，模型将很可能返回相同的结果。
     */
    private Integer seed = 1234;
    
    /**
     * 允许模型生成的最大Token数。
     */
    private Integer maxTokens = 1500;
    
    /**
     * 核采样的概率阈值，用于控制模型生成文本的多样性。 top_p越高，生成的文本更多样。反之，生成的文本更确定。 由于temperature与top_p均可以控制生成文本的多样性，因此建议您只设置其中一个值。
     */
    private Double topP = 0.8;
    
    /**
     * 采样温度，用于控制模型生成文本的多样性。 temperature越高，生成的文本更多样，反之，生成的文本更确定。 由于temperature与top_p均可以控制生成文本的多样性，因此建议您只设置其中一个值。
     */
    private Double temperature = 0.85;
    
    /**
     * 内容
     */
    private List<Message> messages = new ArrayList<>();
    
}
