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
package com.kingcmaioa.util;

import com.alibaba.cloud.ai.dashscope.rerank.DashScopeRerankModel;
import com.alibaba.cloud.ai.document.DocumentWithScore;
import com.alibaba.cloud.ai.model.RerankRequest;
import com.alibaba.cloud.ai.model.RerankResponse;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.ai.AiModel;
import com.kingcmaioa.model.ai.rerank.RerankModelBuilder;
import com.kingcmaioa.model.ai.rerank.RerankVO;
import org.springframework.ai.document.Document;

import java.util.ArrayList;
import java.util.List;

public class RerankUtil {
    
    public static List<RerankVO> rerank(String query, AiModel aiModel, List<Document> list) {
        if (list.isEmpty()) {
            return new ArrayList<>();
        }
        DashScopeRerankModel rerank = RerankModelBuilder.build(aiModel, list);
        try {
            RerankRequest request = new RerankRequest(query, list);
            RerankResponse call = rerank.call(request);
            List<RerankVO> resultList = new ArrayList<>();
            for (DocumentWithScore document : call.getResults()) {
                Document output = document.getOutput();
                Double score = document.getScore();
                RerankVO rerankVO = new RerankVO();
                rerankVO.setId(output.getId());
                rerankVO.setText(output.getText());
                rerankVO.setScore(score);
                resultList.add(rerankVO);
            }
            return resultList;
        } catch (Exception e) {
            throw new DataException(MsgCode.SYS187.get());
        }
    }
    
}
