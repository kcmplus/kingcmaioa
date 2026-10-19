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

import cn.hutool.core.util.ObjectUtil;
import com.google.common.collect.ImmutableList;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.constant.DocumentConst;
import com.kingcmaioa.constant.FileTypeConstant;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.AIDocumentEntity;
import com.kingcmaioa.entity.FileParameter;
import com.kingcmaioa.entity.KnowledgeEntity;
import com.kingcmaioa.entity.ModelEntity;
import com.kingcmaioa.entity.SupplierEntity;
import com.kingcmaioa.enums.SymbolEnum;
import com.kingcmaioa.enums.TypeEnum;
import com.kingcmaioa.enums.WayEnum;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.jsoup.HtmlContent;
import com.kingcmaioa.jsoup.HtmlUtil;
import com.kingcmaioa.mapper.AIDocumentMapper;
import com.kingcmaioa.mapper.KnowledgeMapper;
import com.kingcmaioa.mapper.ModelMapper;
import com.kingcmaioa.mapper.SupplierMapper;
import com.kingcmaioa.model.ai.AiModel;
import com.kingcmaioa.model.ai.SegmentModel;
import com.kingcmaioa.model.ai.vector.EmbeddingModelBuilder;
import com.kingcmaioa.model.ai.vector.MetadataModel;
import com.kingcmaioa.model.document.AIDocumentInfoVO;
import com.kingcmaioa.model.document.TextModel;
import com.kingcmaioa.model.document.WayJsonModel;
import com.kingcmaioa.model.knowledge.KnowledgePage;
import com.kingcmaioa.service.AIDocumentService;
import com.kingcmaioa.util.AiLimitUtil;
import com.kingcmaioa.util.FilePathUtil;
import com.kingcmaioa.util.FileReaderUtil;
import com.kingcmaioa.util.FileUploadUtils;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.SearchUtil;
import com.kingcmaioa.util.SendAiMessage;
import com.kingcmaioa.util.SplitterUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.VectorStoreUtil;
import com.kingcmaioa.util.XSSEscape;
import lombok.Cleanup;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.dromara.x.file.storage.core.FileInfo;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * 知识文档
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AIDocumentServiceImpl extends SuperServiceImpl<AIDocumentMapper, AIDocumentEntity>
        implements AIDocumentService {
    
    private final KnowledgeMapper knowledgeMapper;
    
    private final ModelMapper modelMapper;
    
    private final SupplierMapper supplierMapper;
    
    @Override
    public List<AIDocumentEntity> getList(KnowledgePage page) {
        if (StringUtils.isNotEmpty(page.getKnowledgeId())) {
            page.setKnowledgeIdList(ImmutableList.of(page.getKnowledgeId()));
        }
        return this.baseMapper.getList(page);
    }
    
    @Override
    public void create(AIDocumentEntity entity) {
        this.baseMapper.create(entity);
    }
    
    @Override
    public AIDocumentInfoVO getInfo(String id) {
        AIDocumentEntity entity = this.baseMapper.getInfo(id);
        AIDocumentInfoVO vo = JsonUtil.getJsonToBean(entity, AIDocumentInfoVO.class);
        if (vo != null) {
            if (StringUtils.isNotEmpty(entity.getFilePath())) {
                try {
                    FileParameter fileParameter = new FileParameter(FileTypeConstant.AIFILE, entity.getFilePath());
                    File file = FileUploadUtils.downloadFileToLocal(fileParameter);
                    vo.setText(FileReaderUtil.readFile(file));
                } catch (Exception e) {
                    log.error("知识库文档文件读取失败：{}", e.getMessage());
                }
            }
            try {
                KnowledgeEntity knowledge = knowledgeMapper.getInfo(entity.getKnowledgeId());
                if (knowledge == null) {
                    throw new DataException(MsgCode.FA001.get());
                }
                ModelEntity modelEntity = modelMapper.getEnabledMarkInfo(knowledge.getModelId());
                SupplierEntity supplier = supplierMapper.getEnabledMarkInfo(modelEntity.getSupplierId());
                AiModel aiModel = new AiModel();
                aiModel.setModel(modelEntity.getModels());
                aiModel.setCredential(supplier.getCredential());
                aiModel.setBaseUrl(supplier.getUrl());
                aiModel.setTopK(100000);
                aiModel.setVectorTableName(modelEntity.getVectorTableName());
                List<Document> documentList = VectorStoreUtil.searchList("", aiModel,
                        SearchUtil.expression(DocumentConst.DOCUMENT_ID, id));
                
                Map<Integer, String> sourtMap = new TreeMap<>();
                for (Document document : documentList) {
                    MetadataModel metadata = JsonUtil.getJsonToBean(document.getMetadata(), MetadataModel.class);
                    sourtMap.put(metadata.getSort(), document.getText());
                }
                List<TextModel> textList = new ArrayList<>();
                for (Map.Entry<Integer, String> objcet : sourtMap.entrySet()) {
                    TextModel textModel = new TextModel();
                    textModel.setContent(objcet.getValue());
                    textList.add(textModel);
                }
                vo.setList(textList);
            } catch (Exception e) {
                log.error("知识库文档分段读取失败：{}", e.getMessage());
            }
        }
        return vo;
    }
    
    @Override
    public void update(String id, AIDocumentEntity entity) {
        this.baseMapper.update(id, entity);
    }
    
    @Override
    public List<TextModel> section(AIDocumentInfoVO form) {
        AIDocumentEntity aiDocument = this.getById(form.getId());
        if (aiDocument == null) {
            throw new DataException(MsgCode.FA001.get());
        }
        KnowledgeEntity knowledge = knowledgeMapper.getInfo(aiDocument.getKnowledgeId());
        if (knowledge == null) {
            throw new DataException(MsgCode.FA001.get());
        }
        WayJsonModel model = JsonUtil.getJsonToBean(form.getWayJson(), WayJsonModel.class);
        List<TextModel> textList = new ArrayList<>();
        String text = form.getText();
        int maxSizeChars = model.getMaxSizeChars() != null ? model.getMaxSizeChars() : 500;
        int maxOverChars = model.getMaxOverChars() != null ? model.getMaxOverChars() : 0;
        int maxChars = model.getMaxChars() != null ? model.getMaxChars() : 5000;
        List<Integer> typeList = ImmutableList.of(TypeEnum.COMMON.getCode(), TypeEnum.ON_LINE.getCode());
        if (typeList.contains(aiDocument.getType()) && StringUtils.isNotEmpty(text)) {
            if (Objects.equals(WayEnum.REGEX.getCode(), form.getWay())) {
                List<String> symbol = model.getSymbol();
                String regex = SymbolEnum.regex(symbol);
                List<SegmentModel> list = SplitterUtil.regex(regex, text, Objects.equals(1, model.getMerge()),
                        maxSizeChars, maxOverChars);
                for (SegmentModel segmentModel : list) {
                    if (StringUtils.isNotEmpty(segmentModel.getText()) && StringUtils.isNotEmpty(
                            segmentModel.getText().trim())) {
                        TextModel textModel = new TextModel();
                        textModel.setContent(segmentModel.getText());
                        textList.add(textModel);
                    }
                }
            } else if (Objects.equals(WayEnum.SENTENCE.getCode(), form.getWay())) {
                if (!AiLimitUtil.tryAcquire(UserProvider.getLoginId())) {
                    throw new DataException(MsgCode.SYS182.get());
                }
                ModelEntity modelEntity = modelMapper.getEnabledMarkInfo(model.getEmbedModelId());
                SupplierEntity supplier = supplierMapper.getEnabledMarkInfo(modelEntity.getSupplierId());
                AiModel aiModel = new AiModel();
                aiModel.setBaseUrl(supplier.getUrl());
                aiModel.setCredential(supplier.getCredential());
                aiModel.setModel(modelEntity.getModels());
                aiModel.setVectorTableName(modelEntity.getVectorTableName());
                EmbeddingModel embed = EmbeddingModelBuilder.build(aiModel);
                List<SegmentModel> list = SplitterUtil.sentence(text, embed, maxSizeChars, maxOverChars,
                        model.getThreshold());
                for (SegmentModel segmentModel : list) {
                    if (StringUtils.isNotEmpty(segmentModel.getText()) && StringUtils.isNotEmpty(
                            segmentModel.getText().trim())) {
                        TextModel textModel = new TextModel();
                        textModel.setContent(segmentModel.getText());
                        textList.add(textModel);
                    }
                }
            } else {
                if (!AiLimitUtil.tryAcquire(UserProvider.getLoginId())) {
                    throw new DataException(MsgCode.SYS182.get());
                }
                ModelEntity modelEntity = modelMapper.getEnabledMarkInfo(model.getModelId());
                SupplierEntity supplier = supplierMapper.getEnabledMarkInfo(modelEntity.getSupplierId());
                AiModel section = new AiModel();
                section.setModel(modelEntity.getModels());
                section.setCredential(supplier.getCredential());
                section.setBaseUrl(supplier.getUrl());
                List<String> sentence = SplitterUtil.token(text, maxChars);
                List<String> contentList = new ArrayList<>(sentence);
                List<String> sectionList = SendAiMessage.getSection(model.getCallWord(), contentList, section);
                for (String content : sectionList) {
                    if (StringUtils.isNotEmpty(content) && StringUtils.isNotEmpty(content.trim())) {
                        TextModel textModel = new TextModel();
                        textModel.setContent(content.trim());
                        textList.add(textModel);
                    }
                }
            }
        }
        return textList;
    }
    
    @Override
    public void study(AIDocumentInfoVO form) {
        AIDocumentEntity aiDocument = this.getById(form.getId());
        if (aiDocument == null) {
            throw new DataException(MsgCode.FA001.get());
        }
        KnowledgeEntity knowledge = knowledgeMapper.getInfo(aiDocument.getKnowledgeId());
        if (knowledge == null) {
            throw new DataException(MsgCode.FA001.get());
        }
        ModelEntity modelEntity = modelMapper.getEnabledMarkInfo(knowledge.getModelId());
        SupplierEntity supplier = supplierMapper.getEnabledMarkInfo(modelEntity.getSupplierId());
        AiModel aiModel = new AiModel();
        aiModel.setModel(modelEntity.getModels());
        aiModel.setCredential(supplier.getCredential());
        aiModel.setBaseUrl(supplier.getUrl());
        aiModel.setTopK(100000);
        aiModel.setVectorTableName(modelEntity.getVectorTableName());
        List<Document> documents = VectorStoreUtil.searchList("", aiModel,
                SearchUtil.expression(DocumentConst.DOCUMENT_ID, aiDocument.getId()));
        List<TextModel> dataList = form.getList() != null ? form.getList() : new ArrayList<>();
        
        UserInfo user = UserProvider.getUser();
        List<Document> list = new ArrayList<>();
        for (int i = 0; i < dataList.size(); i++) {
            TextModel textModel = dataList.get(i);
            MetadataModel metadata = new MetadataModel();
            metadata.setDocumentId(aiDocument.getId());
            metadata.setKnowledgeId(knowledge.getId());
            metadata.setSort(i);
            if (StringUtils.isNotEmpty(user.getTenantId())) {
                metadata.setTenantId(user.getTenantId());
            }
            Document document = new Document(textModel.getContent(), JsonUtil.entityToMap(metadata));
            list.add(document);
        }
        VectorStoreUtil.addDocument(aiModel, list);
        
        Set<String> idList = documents.stream().map(Document::getId).collect(Collectors.toSet());
        VectorStoreUtil.delete(idList, aiModel);
        
        AIDocumentEntity entity = JsonUtil.getJsonToBean(form, AIDocumentEntity.class);
        entity.setState(1);
        entity.setNum(dataList.size());
        this.update(form.getId(), entity);
    }
    
    @Override
    public void delete(String id) {
        AIDocumentEntity entity = this.baseMapper.getInfo(id);
        if (entity != null) {
            if (Objects.equals(1, entity.getState())) {
                KnowledgeEntity knowledge = knowledgeMapper.getInfo(entity.getKnowledgeId());
                if (knowledge == null) {
                    throw new DataException(MsgCode.FA001.get());
                }
                ModelEntity modelEntity = modelMapper.getEnabledMarkInfo(knowledge.getModelId());
                SupplierEntity supplier = supplierMapper.getEnabledMarkInfo(modelEntity.getSupplierId());
                AiModel aiModel = new AiModel();
                aiModel.setModel(modelEntity.getModels());
                aiModel.setCredential(supplier.getCredential());
                aiModel.setBaseUrl(supplier.getUrl());
                aiModel.setTopK(100000);
                aiModel.setVectorTableName(modelEntity.getVectorTableName());
                List<Document> documents = VectorStoreUtil.searchList("", aiModel,
                        SearchUtil.expression(DocumentConst.DOCUMENT_ID, id));
                Set<String> idList = documents.stream().map(Document::getId).collect(Collectors.toSet());
                VectorStoreUtil.delete(idList, aiModel);
            }
            this.baseMapper.deleteById(entity);
        }
    }
    
    @Override
    public String getText(String id) {
        AIDocumentEntity document = this.getById(id);
        if (document == null) {
            throw new DataException(MsgCode.FA001.get());
        }
        String text = "";
        try {
            HtmlContent htmlContent = HtmlUtil.html(document.getUrl());
            String html = htmlContent.getHtml();
            boolean isTitle = ObjectUtil.isNotEmpty(html);
            if (isTitle) {
                String fileName = RandomUtil.uuId() + ".html";
                String path = XSSEscape.escapePath(
                        FileUploadUtils.getLocalBasePath() + FilePathUtil.getFilePath(FileTypeConstant.AIFILE)
                                + fileName);
                
                @Cleanup FileOutputStream fos = new FileOutputStream(path);
                fos.write(htmlContent.getHtml().getBytes());
                File file = new File(path);
                FileInfo fileInfo = FileUploadUtils.uploadFile(new FileParameter(FileTypeConstant.AIFILE, fileName),
                        file);
                document.setFilePath(fileInfo.getFilename());
                document.setFileSize(file.length() + "");
                this.update(id, document);
                text = FileReaderUtil.readFile(file);
            }
        } catch (Exception e) {
            log.error("知识库文档读取失败：{}", e.getMessage());
        }
        return text;
    }
}
