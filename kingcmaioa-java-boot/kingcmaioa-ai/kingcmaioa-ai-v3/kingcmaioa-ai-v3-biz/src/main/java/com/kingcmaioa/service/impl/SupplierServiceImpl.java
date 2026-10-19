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

import com.google.common.collect.ImmutableList;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.constant.ModelTagConst;
import com.kingcmaioa.constant.VectorConst;
import com.kingcmaioa.entity.AgentVersionEntity;
import com.kingcmaioa.entity.DefaultModelEntity;
import com.kingcmaioa.entity.KnowledgeEntity;
import com.kingcmaioa.entity.ModelEntity;
import com.kingcmaioa.entity.SupplierEntity;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.mapper.AgentVersionMapper;
import com.kingcmaioa.mapper.DefaultModelMapper;
import com.kingcmaioa.mapper.KnowledgeMapper;
import com.kingcmaioa.mapper.ModelMapper;
import com.kingcmaioa.mapper.SupplierMapper;
import com.kingcmaioa.model.ai.AiModel;
import com.kingcmaioa.model.ai.vector.EmbeddingModelBuilder;
import com.kingcmaioa.model.supplier.ModelForm;
import com.kingcmaioa.model.supplier.SupplierForm;
import com.kingcmaioa.model.supplier.SupplierPagination;
import com.kingcmaioa.service.SupplierService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 供应商
 *
 */
@Service
@RequiredArgsConstructor
public class SupplierServiceImpl extends SuperServiceImpl<SupplierMapper, SupplierEntity> implements SupplierService {
    
    private final ModelMapper modelMapper;
    
    private final KnowledgeMapper knowledgeMapper;
    
    private final AgentVersionMapper agentVersionMapper;
    
    private final DefaultModelMapper defaultModelMapper;
    
    @Override
    public List<SupplierEntity> getList(SupplierPagination pagination) {
        return this.baseMapper.getList(pagination);
    }
    
    @Override
    public List<SupplierEntity> selector(SupplierPagination page) {
        return this.baseMapper.selector(page);
    }
    
    @Override
    public SupplierEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public SupplierEntity getEnabledMarkInfo(String id) {
        return this.baseMapper.getEnabledMarkInfo(id);
    }
    
    @Override
    public boolean isExistByFullName(String fullName, String id) {
        return this.baseMapper.isExistByFullName(fullName, id);
    }
    
    @Override
    public boolean isExistByEnCode(String enCode, String id) {
        return this.baseMapper.isExistByEnCode(enCode, id);
    }
    
    @Override
    public void create(SupplierForm form) {
        SupplierEntity entity = JsonUtil.getJsonToBean(form, SupplierEntity.class);
        entity.setId(RandomUtil.uuId());
        this.baseMapper.create(entity);
        List<ModelForm> modelList =
                form.getModelList() != null ? JsonUtil.getJsonToList(form.getModelList(), ModelForm.class)
                        : new ArrayList<>();
        List<ModelEntity> list = new ArrayList<>();
        Long parses = RandomUtil.parses();
        Set<String> nameList = new HashSet<>();
        Set<String> modelIdList = new HashSet<>();
        for (ModelForm modelForm : modelList) {
            ModelEntity model = new ModelEntity();
            model.setId(RandomUtil.uuId());
            model.setSupplierId(entity.getId());
            model.setFullName(modelForm.getFullName());
            model.setModels(modelForm.getModel());
            model.setEnabledMark(modelForm.getEnabledMark());
            model.setType(String.join(",", modelForm.getType()));
            model.setSortCode(parses++);
            if (modelForm.getType().contains(ModelTagConst.EMBED)) {
                try {
                    AiModel aiModel = new AiModel();
                    aiModel.setBaseUrl(form.getUrl());
                    aiModel.setCredential(form.getCredential());
                    aiModel.setModel(modelForm.getModel());
                    int dimensions = EmbeddingModelBuilder.build(aiModel).dimensions();
                    model.setVectorTableName(VectorConst.VECTOR_TABLE_NAME + dimensions);
                } catch (Exception e) {
                    model.setVectorTableName(null);
                }
            }
            nameList.add(modelForm.getFullName());
            modelIdList.add(modelForm.getModel());
            list.add(model);
        }
        
        if (nameList.size() != modelList.size()) {
            throw new DataException("模型名称重复");
        }
        if (modelIdList.size() != modelList.size()) {
            throw new DataException("模型Id重复");
        }
        
        modelMapper.create(list);
    }
    
    @Override
    public void update(String id, SupplierForm form) {
        SupplierEntity entity = JsonUtil.getJsonToBean(form, SupplierEntity.class);
        this.baseMapper.update(id, entity);
        List<String> modelListAll = modelMapper.getList(ImmutableList.of(id))
                .stream()
                .map(ModelEntity::getId)
                .collect(Collectors.toList());
        
        List<ModelEntity> add = new ArrayList<>();
        List<ModelEntity> update = new ArrayList<>();
        List<ModelForm> modelList =
                form.getModelList() != null ? JsonUtil.getJsonToList(form.getModelList(), ModelForm.class)
                        : new ArrayList<>();
        Long parses = RandomUtil.parses();
        Set<String> nameList = new HashSet<>();
        Set<String> modelIdList = new HashSet<>();
        for (int i = 0; i < modelList.size(); i++) {
            ModelForm modelForm = modelList.get(i);
            String modelId = modelForm.getId();
            ModelEntity model = new ModelEntity();
            model.setId(modelId);
            model.setSupplierId(id);
            model.setFullName(modelForm.getFullName());
            model.setModels(modelForm.getModel());
            model.setEnabledMark(modelForm.getEnabledMark());
            model.setType(String.join(",", modelForm.getType()));
            model.setSortCode(parses++);
            if (modelListAll.contains(modelId)) {
                update.add(model);
            } else {
                model.setId(RandomUtil.uuId());
                add.add(model);
            }
            if (modelForm.getType().contains(ModelTagConst.EMBED)) {
                try {
                    AiModel aiModel = new AiModel();
                    aiModel.setBaseUrl(form.getUrl());
                    aiModel.setCredential(form.getCredential());
                    aiModel.setModel(modelForm.getModel());
                    int dimensions = EmbeddingModelBuilder.build(aiModel).dimensions();
                    model.setVectorTableName(VectorConst.VECTOR_TABLE_NAME + dimensions);
                } catch (Exception e) {
                    model.setVectorTableName(null);
                }
            }
            nameList.add(modelForm.getFullName());
            modelIdList.add(modelForm.getModel());
            modelListAll.remove(modelId);
        }
        
        if (nameList.size() != modelList.size()) {
            throw new DataException("模型名称重复");
        }
        if (modelIdList.size() != modelList.size()) {
            throw new DataException("模型Id重复");
        }
        
        modelIdList(modelListAll);
        modelMapper.create(add);
        modelMapper.update(update);
        modelMapper.delete(modelListAll);
    }
    
    @Override
    public void delete(String id) {
        List<ModelEntity> list = modelMapper.getList(ImmutableList.of(id));
        List<String> modelListAll = list.stream().map(ModelEntity::getModels).collect(Collectors.toList());
        modelIdList(modelListAll);
        this.baseMapper.delete(id);
        modelMapper.delete(id);
    }
    
    private void modelIdList(List<String> modelListAll) {
        //todo 验证版本关系
        List<DefaultModelEntity> modelIdList = defaultModelMapper.getModelIdList(modelListAll);
        if (!modelIdList.isEmpty()) {
            //            throw new DataException("默认模型有使用");
        }
        
        List<KnowledgeEntity> modelIdList1 = knowledgeMapper.getModelIdList(modelListAll);
        if (!modelIdList1.isEmpty()) {
            //            throw new DataException("知识库有使用");
        }
        
        List<KnowledgeEntity> wayModelIdList = knowledgeMapper.getWayModelIdList(modelListAll);
        if (!wayModelIdList.isEmpty()) {
            //            throw new DataException("知识库有使用");
        }
        
        List<AgentVersionEntity> modelIdList2 = agentVersionMapper.getModelIdList(modelListAll);
        if (!modelIdList2.isEmpty()) {
            //            throw new DataException("智能体有使用");
        }
    }
}
