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

import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.constant.DocumentConst;
import com.kingcmaioa.constant.KeyConst;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.AIDocumentEntity;
import com.kingcmaioa.entity.KnowledgeEntity;
import com.kingcmaioa.entity.ModelEntity;
import com.kingcmaioa.entity.SupplierEntity;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.mapper.AIDocumentMapper;
import com.kingcmaioa.mapper.KnowledgeMapper;
import com.kingcmaioa.mapper.ModelMapper;
import com.kingcmaioa.mapper.SupplierMapper;
import com.kingcmaioa.model.ai.AiModel;
import com.kingcmaioa.model.ai.rerank.RerankVO;
import com.kingcmaioa.model.ai.vector.MetadataModel;
import com.kingcmaioa.model.knowledge.KnowledgeRecall;
import com.kingcmaioa.model.knowledge.RecallListVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.filter.Filter;
import org.springframework.ai.vectorstore.filter.FilterExpressionBuilder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
public class SearchUtil {
    
    private final ModelMapper modelMapper;
    
    private final SupplierMapper supplierMapper;
    
    private final KnowledgeMapper knowledgeMapper;
    
    private final AIDocumentMapper aiDocumentMapper;
    
    public static Filter.Expression expression(String key, String value) {
        UserInfo user = UserProvider.getUser();
        String tenantId = StringUtils.isNotEmpty(user.getTenantId()) ? user.getTenantId() : "0";
        return new FilterExpressionBuilder().and(new FilterExpressionBuilder().eq(key, value),
                new FilterExpressionBuilder().eq(KeyConst.TENANT_ID, tenantId)).build();
    }
    
    /**
     * 混合检索方法
     *
     */
    public List<RecallListVO> searchAll(KnowledgeRecall recall) {
        double vectorWeight = Math.min(recall.getWeight(), 1);
        int topK = recall.getTopK();
        
        AiModel vectorAiModel = vector(recall);
        Set<RecallListVO> vectorRecalList = new HashSet<>();
        vectorSearch(recall, vectorAiModel, vectorRecalList);
        
        recall.setIsVector(false);
        AiModel searchAiModel = vector(recall);
        Set<RecallListVO> searchRecalList = new HashSet<>();
        fullSearch(recall, searchAiModel, searchRecalList);
        
        //向量的数量
        int vectorSize = (int) Math.ceil(topK * vectorWeight);
        List<RecallListVO> list = new ArrayList<>(new ArrayList<>(vectorRecalList.stream()
                .sorted(Comparator.comparingDouble(RecallListVO::getScore).reversed())
                .limit(vectorSize)
                .collect(Collectors.toList())));
        
        List<String> idList = list.stream().map(RecallListVO::getId).collect(Collectors.toList());
        
        //全文数量
        int searchSize = Math.max(topK - vectorSize, 0);
        list.addAll(new ArrayList<>(searchRecalList.stream()
                .filter(e -> !idList.contains(e.getId()))
                .sorted(Comparator.comparingDouble(RecallListVO::getScore).reversed())
                .limit(searchSize)
                .collect(Collectors.toList())));
        
        List<RecallListVO> recalList = list.stream()
                .sorted(Comparator.comparingDouble(RecallListVO::getScore).reversed())
                .collect(Collectors.toList());
        return recalList(recalList);
    }
    
    /**
     * 向量、全文检索
     */
    public List<RecallListVO> search(KnowledgeRecall recall) {
        KnowledgeEntity knowledge = knowledgeMapper.getInfo(recall.getId());
        if (knowledge == null) {
            throw new DataException(MsgCode.FA001.get());
        }
        int topK = recall.getTopK();
        boolean isVector = recall.getIsVector();
        AiModel aiModel = vector(recall);
        Set<RecallListVO> recallList = new HashSet<>();
        if (isVector) {
            vectorSearch(recall, aiModel, recallList);
        } else {
            fullSearch(recall, aiModel, recallList);
        }
        
        List<RecallListVO> recalList = recallList.stream()
                .sorted(Comparator.comparingDouble(RecallListVO::getScore).reversed())
                .limit(topK)
                .collect(Collectors.toList());
        
        return recalList(recalList);
    }
    
    private void vectorSearch(KnowledgeRecall recall, AiModel aiModel, Set<RecallListVO> recallList) {
        String query = recall.getQuery();
        List<Document> documentList = VectorStoreUtil.searchList(query, aiModel,
                expression(DocumentConst.KNOWLEDGE_ID, recall.getId()));
        if (StringUtils.isNotEmpty(recall.getModelId())) {
            List<RerankVO> rerankList;
            try {
                rerankList = new ArrayList<>(RerankUtil.rerank(query, rerank(recall), documentList));
            } catch (Exception e) {
                log.error("重排异常:{}", e.getMessage());
                throw new DataException(MsgCode.SYS185.get());
            }
            for (RerankVO rerank : rerankList) {
                Document document = documentList.stream()
                        .filter(e -> Objects.equals(e.getId(), rerank.getId()))
                        .findFirst()
                        .orElse(null);
                if (document != null) {
                    String id = document.getId();
                    MetadataModel metadata = JsonUtil.getJsonToBean(document.getMetadata(), MetadataModel.class);
                    RecallListVO vo = new RecallListVO();
                    vo.setId(id);
                    vo.setText(document.getText());
                    vo.setDocumentId(metadata.getDocumentId());
                    vo.setKnowledgeId(metadata.getKnowledgeId());
                    vo.setScore(rerank.getScore());
                    recallList.add(vo);
                }
            }
        } else {
            for (Document document : documentList) {
                MetadataModel metadata = JsonUtil.getJsonToBean(document.getMetadata(), MetadataModel.class);
                RecallListVO vo = new RecallListVO();
                vo.setId(document.getId());
                vo.setText(document.getText());
                vo.setScore(document.getScore());
                vo.setDocumentId(metadata.getDocumentId());
                vo.setKnowledgeId(metadata.getKnowledgeId());
                recallList.add(vo);
            }
        }
    }
    
    private AiModel vector(KnowledgeRecall recall) {
        int topK = Boolean.TRUE.equals(recall.getIsVector()) ? recall.getTopK() * 2 : 100000;
        KnowledgeEntity knowledge = knowledgeMapper.getInfo(recall.getId());
        if (knowledge == null) {
            throw new DataException(MsgCode.FA001.get());
        }
        ModelEntity model = modelMapper.getEnabledMarkInfo(knowledge.getModelId());
        SupplierEntity supplier = supplierMapper.getEnabledMarkInfo(model.getSupplierId());
        AiModel aiModel = new AiModel();
        aiModel.setModel(model.getModels());
        aiModel.setCredential(supplier.getCredential());
        aiModel.setBaseUrl(supplier.getUrl());
        aiModel.setTopK(topK);
        aiModel.setThreshold(recall.getThreshold());
        aiModel.setVectorTableName(model.getVectorTableName());
        return aiModel;
    }
    
    private AiModel rerank(KnowledgeRecall recall) {
        ModelEntity model = modelMapper.getEnabledMarkInfo(recall.getModelId());
        SupplierEntity supplier = supplierMapper.getEnabledMarkInfo(model.getSupplierId());
        AiModel aiModel = new AiModel();
        aiModel.setModel(model.getModels());
        aiModel.setCredential(supplier.getCredential());
        aiModel.setBaseUrl(supplier.getUrl());
        return aiModel;
    }
    
    private List<RecallListVO> recalList(List<RecallListVO> recalList) {
        Set<String> documentIdList = recalList.stream().map(RecallListVO::getDocumentId).collect(Collectors.toSet());
        List<AIDocumentEntity> documentList = aiDocumentMapper.getIdList(new ArrayList<>(documentIdList));
        Set<String> knowledgeIdList = recalList.stream().map(RecallListVO::getKnowledgeId).collect(Collectors.toSet());
        List<KnowledgeEntity> knowledgeList = knowledgeMapper.getList(new ArrayList<>(knowledgeIdList));
        for (RecallListVO vo : recalList) {
            documentList.stream()
                    .filter(e -> Objects.equals(vo.getDocumentId(), e.getId()))
                    .findFirst()
                    .ifPresent(e -> vo.setDocumentName(e.getFullName()));
            
            knowledgeList.stream()
                    .filter(e -> Objects.equals(vo.getKnowledgeId(), e.getId()))
                    .findFirst()
                    .ifPresent(e -> vo.setKnowledgeName(e.getFullName()));
        }
        return recalList;
    }
    
    private void fullSearch(KnowledgeRecall recall, AiModel aiModel, Set<RecallListVO> recallList) {
        aiModel.setThreshold(null);
        String query = recall.getQuery();
        List<Document> documents = VectorStoreUtil.searchList("", aiModel,
                expression(DocumentConst.KNOWLEDGE_ID, recall.getId()));
        List<Document> documentList = new ArrayList<>();
        for (Document document : documents) {
            String text = document.getText();
            if (StringUtils.isNotEmpty(text) && text.contains(query)) {
                documentList.add(document);
            }
        }
        if (StringUtils.isNotEmpty(recall.getModelId())) {
            List<RerankVO> rerankList;
            try {
                rerankList = new ArrayList<>(RerankUtil.rerank(query, rerank(recall), documentList));
            } catch (Exception e) {
                log.error("重排异常:{}", e.getMessage());
                throw new DataException(MsgCode.SYS185.get());
            }
            for (RerankVO rerank : rerankList) {
                Document document = documentList.stream()
                        .filter(e -> Objects.equals(e.getId(), rerank.getId()))
                        .findFirst()
                        .orElse(null);
                if (document != null) {
                    String id = document.getId();
                    MetadataModel metadata = JsonUtil.getJsonToBean(document.getMetadata(), MetadataModel.class);
                    RecallListVO vo = new RecallListVO();
                    vo.setId(id);
                    vo.setText(document.getText());
                    vo.setDocumentId(metadata.getDocumentId());
                    vo.setKnowledgeId(metadata.getKnowledgeId());
                    vo.setScore(rerank.getScore());
                    recallList.add(vo);
                }
            }
        } else {
            for (Document document : documentList) {
                MetadataModel metadata = JsonUtil.getJsonToBean(document.getMetadata(), MetadataModel.class);
                RecallListVO vo = new RecallListVO();
                vo.setId(document.getId());
                vo.setText(document.getText());
                vo.setScore(0.5);
                vo.setDocumentId(metadata.getDocumentId());
                vo.setKnowledgeId(metadata.getKnowledgeId());
                recallList.add(vo);
            }
        }
    }
}
