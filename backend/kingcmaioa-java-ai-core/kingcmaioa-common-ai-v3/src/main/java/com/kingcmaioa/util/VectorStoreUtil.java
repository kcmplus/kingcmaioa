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

import cn.hutool.core.collection.CollUtil;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.constant.VectorConst;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.ai.AiModel;
import com.kingcmaioa.model.ai.vector.EmbeddingModelBuilder;
import com.kingcmaioa.vector.VectorStoreCreator;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.filter.Filter;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class VectorStoreUtil {
    
    private static VectorStoreCreator vectorStoreCreator;
    
    private static Map<String, VectorStore> vectorStoreCache = new ConcurrentHashMap<>();
    
    private VectorStoreUtil() {
    }
    
    public static void init(VectorStoreCreator vectorStoreCreator) {
        VectorStoreUtil.vectorStoreCreator = vectorStoreCreator;
    }
    
    public static VectorStore getVectorStore(AiModel aiModel) {
        if (VectorStoreUtil.vectorStoreCreator == null) {
            throw new DataException(MsgCode.SYS188.get());
        }
        // 不同的AI模型需要使用不同的实例
        String cacheKey = aiModel.getBaseUrl() + aiModel.getModel() + aiModel.getCredential();
        return vectorStoreCache.computeIfAbsent(cacheKey, key -> {
            String vectorTableName = aiModel.getVectorTableName();
            if (StringUtil.isEmpty(vectorTableName)) {
                try {
                    EmbeddingModel embeddingModel = EmbeddingModelBuilder.build(aiModel);
                    vectorTableName = VectorConst.VECTOR_TABLE_NAME + embeddingModel.dimensions();
                } catch (Exception e) {
                    throw new DataException(MsgCode.SYS190.get());
                }
            }
            if (!vectorTableName.startsWith(VectorConst.VECTOR_TABLE_NAME)) {
                throw new DataException(MsgCode.SYS189.get());
            }
            int dimensions;
            try {
                dimensions = Integer.parseInt(vectorTableName.substring(vectorTableName.lastIndexOf("_") + 1));
            } catch (Exception e) {
                throw new DataException(MsgCode.SYS189.get());
            }
            EmbeddingModel embeddingModel = EmbeddingModelBuilder.build(aiModel);
            return vectorStoreCreator.createVectorStore(embeddingModel, dimensions);
        });
        
    }
    
    public static void addDocument(AiModel aiModel, List<Document> documentList) {
        try {
            VectorStore vectorStore = getVectorStore(aiModel);
            for (Document document : documentList) {
                List<Document> list = new ArrayList<>();
                list.add(document);
                vectorStore.add(list);
            }
        } catch (Exception e) {
            throw new DataException(MsgCode.SYS187.get());
        }
    }
    
    public static List<Document> searchList(String query, AiModel aiModel, Filter.Expression expression) {
        try {
            VectorStore vectorStore = getVectorStore(aiModel);
            SearchRequest searchRequest = searchRequest(query, aiModel, expression);
            return vectorStore.similaritySearch(searchRequest);
        } catch (Exception e) {
            throw new DataException(MsgCode.SYS187.get());
        }
    }
    
    public static void delete(Set<String> idList, AiModel aiModel) {
        if (CollUtil.isEmpty(idList)) {
            return;
        }
        try {
            VectorStore vectorStore = getVectorStore(aiModel);
            vectorStore.delete(new ArrayList<>(idList));
        } catch (Exception e) {
            throw new DataException(MsgCode.SYS187.get());
        }
    }
    
    private static SearchRequest searchRequest(String query, AiModel aiModel, Filter.Expression expression) {
        return SearchRequest.builder()
                .query(query)
                .topK(aiModel.getTopK() != null ? aiModel.getTopK() : 5)
                .similarityThreshold(aiModel.getThreshold() != null ? aiModel.getThreshold() : 0)
                .filterExpression(expression)
                .build();
    }
    
}
