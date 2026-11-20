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
package com.kingcmaioa.model.ai.vector;

import com.alibaba.cloud.ai.dashscope.api.DashScopeApi;
import com.alibaba.cloud.ai.dashscope.embedding.text.DashScopeEmbeddingModel;
import com.alibaba.cloud.ai.dashscope.embedding.text.DashScopeEmbeddingOptions;
import com.kingcmaioa.constant.AiSuplierConst;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.ai.AiModel;
import com.kingcmaioa.model.ai.agent.AgentBuilder;
import com.kingcmaioa.model.ai.api.ApiBuilder;
import org.springframework.ai.document.MetadataMode;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.openai.OpenAiEmbeddingModel;
import org.springframework.ai.openai.OpenAiEmbeddingOptions;
import org.springframework.ai.openai.api.OpenAiApi;
import org.springframework.ai.zhipuai.ZhiPuAiEmbeddingModel;
import org.springframework.ai.zhipuai.ZhiPuAiEmbeddingOptions;
import org.springframework.ai.zhipuai.api.ZhiPuAiApi;
import org.springframework.retry.policy.NeverRetryPolicy;
import org.springframework.retry.support.RetryTemplate;

public class EmbeddingModelBuilder {
    
    private static final RetryTemplate RETRY_TEMPLATE = RetryTemplate.builder()
            .customPolicy(new NeverRetryPolicy())
            .build();
    
    public static <T extends EmbeddingModel> T build(AiModel aiModel) {
        AgentBuilder.processSuplier(aiModel);
        switch (aiModel.getSuplierName()) {
            case AiSuplierConst.NAME_ALIYUN:
                DashScopeApi dashScopeApi = ApiBuilder.build(aiModel);
                DashScopeEmbeddingOptions dashScopeEmbeddingOptions = DashScopeEmbeddingOptions.builder()
                        .model(aiModel.getModel())
                        .build();
                return (T) new DashScopeEmbeddingModel(dashScopeApi, MetadataMode.EMBED, dashScopeEmbeddingOptions, RETRY_TEMPLATE);
            case AiSuplierConst.NAME_ZHIPU:
                ZhiPuAiApi zhiPuAiApi = ApiBuilder.build(aiModel);
                ZhiPuAiEmbeddingOptions zhiPuAiEmbeddingOptions = ZhiPuAiEmbeddingOptions.builder()
                        .model(aiModel.getModel())
                        .build();
                return (T) new ZhiPuAiEmbeddingModel(zhiPuAiApi, MetadataMode.EMBED, zhiPuAiEmbeddingOptions, RETRY_TEMPLATE);
            case AiSuplierConst.NAME_DEEPSEEK:
            case AiSuplierConst.NAME_TENCENT:
            case AiSuplierConst.NAME_VOLCES:
                throw new DataException(MsgCode.SYS193.get());
            default:
                OpenAiApi openAiApi = ApiBuilder.build(aiModel);
                OpenAiEmbeddingOptions openAiEmbeddingOptions = OpenAiEmbeddingOptions.builder()
                        .model(aiModel.getModel())
                        .build();
                return (T) new OpenAiEmbeddingModel(openAiApi, MetadataMode.EMBED, openAiEmbeddingOptions, RETRY_TEMPLATE);
        }
    }
    
}
