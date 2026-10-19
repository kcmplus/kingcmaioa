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
package com.kingcmaioa.service.impl;

import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.constant.DocumentConst;
import com.kingcmaioa.entity.AIDocumentEntity;
import com.kingcmaioa.entity.AgentEntity;
import com.kingcmaioa.entity.AgentVersionEntity;
import com.kingcmaioa.entity.KnowledgeEntity;
import com.kingcmaioa.entity.ModelEntity;
import com.kingcmaioa.entity.SupplierEntity;
import com.kingcmaioa.enums.RecallEnum;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.mapper.AIDocumentMapper;
import com.kingcmaioa.mapper.AgentMapper;
import com.kingcmaioa.mapper.AgentVersionMapper;
import com.kingcmaioa.mapper.KnowledgeMapper;
import com.kingcmaioa.mapper.ModelMapper;
import com.kingcmaioa.mapper.SupplierMapper;
import com.kingcmaioa.model.ai.AiModel;
import com.kingcmaioa.model.document.WayJsonModel;
import com.kingcmaioa.model.knowledge.KnowledgeListVO;
import com.kingcmaioa.model.knowledge.KnowledgePage;
import com.kingcmaioa.model.knowledge.KnowledgeRecall;
import com.kingcmaioa.model.knowledge.KnowledgeSelectorVO;
import com.kingcmaioa.model.knowledge.RecallListVO;
import com.kingcmaioa.service.KnowledgeService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.SearchUtil;
import com.kingcmaioa.util.VectorStoreUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.ai.document.Document;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 知识库信息
 *
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class KnowledgeServiceImpl extends SuperServiceImpl<KnowledgeMapper, KnowledgeEntity>
        implements KnowledgeService {
    
    private final SearchUtil searchUtil;
    
    private final ModelMapper modelMapper;
    
    private final AgentMapper agentMapper;
    
    private final SupplierMapper supplierMapper;
    
    private final AgentVersionMapper versionMapper;
    
    private final AIDocumentMapper aiDocumentMapper;
    
    @Override
    public List<KnowledgeEntity> getList(Page page) {
        return this.baseMapper.getList(page);
    }
    
    @Override
    public List<KnowledgeEntity> getList(List<String> idList) {
        return this.baseMapper.getList(idList);
    }
    
    @Override
    public KnowledgeEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public void create(KnowledgeEntity entity) {
        WayJsonModel wayJsonModel = new WayJsonModel();
        if (StringUtils.isNotEmpty(entity.getModelId())) {
            ModelEntity info = modelMapper.getInfo(entity.getModelId());
            if (info != null) {
                entity.setSupplierId(info.getSupplierId());
            }
            wayJsonModel.setEmbedModelId(entity.getModelId());
        }
        entity.setWayJson(JsonUtil.getObjectToString(wayJsonModel));
        this.baseMapper.create(entity);
    }
    
    @Override
    public void update(String id, KnowledgeEntity entity) {
        entity.setSupplierId(null);
        if (StringUtils.isNotEmpty(entity.getModelId())) {
            ModelEntity info = modelMapper.getInfo(entity.getModelId());
            if (info != null) {
                entity.setSupplierId(info.getSupplierId());
            }
        }
        this.baseMapper.update(id, entity);
    }
    
    @Override
    public boolean isExistByFullName(String fullName, String id) {
        return this.baseMapper.isExistByFullName(fullName, id);
    }
    
    @Override
    public void delete(String id) {
        List<AgentVersionEntity> list = versionMapper.getKnowledgeIdList(id);
        if (!list.isEmpty()) {
            throw new DataException("已被智能体关联，不能删除");
        }
        KnowledgeEntity entity = getInfo(id);
        if (entity != null) {
            ModelEntity modelEntity = modelMapper.getEnabledMarkInfo(entity.getModelId());
            SupplierEntity supplier = supplierMapper.getEnabledMarkInfo(modelEntity.getSupplierId());
            try {
                AiModel aiModel = new AiModel();
                aiModel.setModel(modelEntity.getModels());
                aiModel.setCredential(supplier.getCredential());
                aiModel.setBaseUrl(supplier.getUrl());
                aiModel.setTopK(100000);
                aiModel.setVectorTableName(modelEntity.getVectorTableName());
                List<Document> documents = VectorStoreUtil.searchList("", aiModel,
                        SearchUtil.expression(DocumentConst.KNOWLEDGE_ID, id));
                Set<String> idList = documents.stream().map(Document::getId).collect(Collectors.toSet());
                VectorStoreUtil.delete(idList, aiModel);
            } catch (Exception e) {
                log.error("删除向量数据库报错：{}", e.getMessage());
            }
            
            this.baseMapper.delete(id);
            aiDocumentMapper.delete(id);
        }
    }
    
    @Override
    public List<KnowledgeSelectorVO> selector(Page page) {
        List<KnowledgeEntity> list = getList(page);
        List<String> idList = list.stream().map(KnowledgeEntity::getId).collect(Collectors.toList());
        
        if (idList.isEmpty()) {
            return new ArrayList<>();
        }
        KnowledgePage knowledgePage = new KnowledgePage();
        knowledgePage.setKeyword(page.getKeyword());
        knowledgePage.setKnowledgeIdList(idList);
        knowledgePage.setState(1);
        List<AIDocumentEntity> documentList = aiDocumentMapper.getList(knowledgePage);
        
        List<KnowledgeSelectorVO> listVO = new ArrayList<>();
        for (KnowledgeEntity entity : list) {
            KnowledgeSelectorVO selectorVO = new KnowledgeSelectorVO();
            selectorVO.setId(entity.getId());
            selectorVO.setFullName(entity.getFullName());
            List<String> document = documentList.stream()
                    .filter(e -> Objects.equals(e.getKnowledgeId(), entity.getId()))
                    .map(AIDocumentEntity::getFullName)
                    .collect(Collectors.toList());
            if (document.isEmpty()) {
                continue;
            }
            selectorVO.setDocumentName(String.join(",", document));
            listVO.add(selectorVO);
        }
        return listVO;
    }
    
    @Override
    public List<KnowledgeListVO> list(String id) {
        MPJLambdaWrapper<AgentEntity> wrapper = JoinWrappers.lambda(AgentEntity.class);
        wrapper.selectAll(AgentEntity.class);
        wrapper.leftJoin(AgentVersionEntity.class, AgentVersionEntity::getId, AgentEntity::getVersionId);
        wrapper.like(AgentVersionEntity::getKnowledgeJson, id);
        return agentMapper.selectJoinList(KnowledgeListVO.class, wrapper);
    }
    
    @Override
    public List<RecallListVO> recall(KnowledgeRecall recall) {
        boolean isAll = Objects.equals(RecallEnum.ALL.getCode(), recall.getType());
        boolean isVector = Objects.equals(RecallEnum.VECTOR.getCode(), recall.getType());
        List<RecallListVO> list = new ArrayList<>();
        if (isAll) {
            list.addAll(searchUtil.searchAll(recall));
        } else {
            recall.setIsVector(isVector);
            list.addAll(searchUtil.search(recall));
        }
        return list;
    }
    
}
