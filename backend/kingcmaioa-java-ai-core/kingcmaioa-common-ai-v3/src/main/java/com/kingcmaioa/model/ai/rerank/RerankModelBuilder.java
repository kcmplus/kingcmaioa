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
package com.kingcmaioa.model.ai.rerank;

import com.alibaba.cloud.ai.dashscope.api.DashScopeApi;
import com.alibaba.cloud.ai.dashscope.rerank.DashScopeRerankModel;
import com.alibaba.cloud.ai.dashscope.rerank.DashScopeRerankOptions;
import com.alibaba.cloud.ai.model.RerankModel;
import com.kingcmaioa.constant.AiSuplierConst;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.ai.AiModel;
import com.kingcmaioa.model.ai.api.ApiBuilder;
import com.kingcmaioa.model.ai.agent.AgentBuilder;
import org.springframework.ai.document.Document;

import java.util.List;

public class RerankModelBuilder {
    
    public static <T extends RerankModel> T build(AiModel aiModel, List<Document> documents) {
        AgentBuilder.processSuplier(aiModel);
        switch (aiModel.getSuplierName()) {
            case AiSuplierConst.NAME_ALIYUN:
                DashScopeApi openAiApi = ApiBuilder.build(aiModel);
                DashScopeRerankOptions options = DashScopeRerankOptions.builder()
                        .model(aiModel.getModel())
                        .topN(aiModel.getTopK() != null ? Math.min(aiModel.getTopK(), documents.size())
                                : documents.size())
                        .returnDocuments(true)
                        .build();
                return (T) new DashScopeRerankModel(openAiApi, options);
            default:
                throw new DataException(MsgCode.SYS192.get());
            
        }
    }
    
}
