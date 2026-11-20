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
package com.kingcmaioa.base.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kingcmaioa.base.entity.BusinessCategoryEntity;
import com.kingcmaioa.base.entity.SuperBaseEntity;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import com.kingcmaioa.base.mapper.BusinessCategoryMapper;
import com.kingcmaioa.base.model.businesscategory.BusinessCategoryTreeModel;
import com.kingcmaioa.base.model.businesscategory.BusinessCategoryVo;
import com.kingcmaioa.base.model.businesscategory.BusinessSelectorVo;
import com.kingcmaioa.base.model.businesscategory.PaginationCategory;
import com.kingcmaioa.base.service.BusinessCategoryService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class BusinessCategoryServiceImpl extends SuperServiceImpl<BusinessCategoryMapper, BusinessCategoryEntity>
        implements BusinessCategoryService {
    
    @Override
    public void create(BusinessCategoryEntity entity) {
        baseMapper.insert(entity);
    }
    
    @Override
    public boolean check(String fullName, String parentId, String id, boolean type) {
        LambdaQueryWrapper<BusinessCategoryEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BusinessCategoryEntity::getParentId, parentId);
        wrapper.eq(BusinessCategoryEntity::getFullName, fullName);
        if (type) {
            wrapper.ne(SuperBaseEntity::getId, id);
        }
        return this.count(wrapper) > 0;
    }
    
    @Override
    public void deleteById(String id) {
        LambdaQueryWrapper<BusinessCategoryEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BusinessCategoryEntity::getParentId, id);
        List<BusinessCategoryEntity> businessCategoryEntities = baseMapper.selectList(wrapper);
        if (CollUtil.isNotEmpty(businessCategoryEntities)) {
            List<String> collect = businessCategoryEntities.stream()
                    .map(BusinessCategoryEntity::getId)
                    .collect(Collectors.toList());
            collect.add(id);
            baseMapper.deleteByIds(collect);
        } else {
            this.baseMapper.deleteById(id);
        }
        
    }
    
    @Override
    public BusinessCategoryVo getInfo(String id) {
        LambdaQueryWrapper<BusinessCategoryEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SuperBaseEntity::getId, id);
        BusinessCategoryEntity tagEntity = baseMapper.selectOne(wrapper);
        return JsonUtil.getJsonToBean(tagEntity, BusinessCategoryVo.class);
    }
    
    @Override
    public List<BusinessCategoryTreeModel> getListModel(PaginationCategory paginationCategory) {
        List<BusinessCategoryEntity> allList = list();
        List<BusinessCategoryTreeModel> collect = allList.stream()
                .map(t -> JsonUtil.getJsonToBean(t, BusinessCategoryTreeModel.class))
                .collect(Collectors.toList());
        Map<String, BusinessCategoryTreeModel> treeModelMap = collect.stream()
                .collect(Collectors.toMap(BusinessCategoryTreeModel::getId, t -> t));
        
        boolean hasKeyword = StringUtils.isEmpty(paginationCategory.getKeyword());
        boolean hasEnabledMark = paginationCategory.getEnabledMark() == null;
        boolean isNotFilter = hasKeyword && hasEnabledMark;
        
        if (isNotFilter) {
            collect = collect.stream().peek(t -> {
                if (!"-1".equals(t.getParentId())) {
                    BusinessCategoryTreeModel parentModel = treeModelMap.get(t.getParentId());
                    List<BusinessCategoryTreeModel> children = parentModel.getChildren();
                    if (CollUtil.isEmpty(children)) {
                        children = new ArrayList<>();
                    }
                    children.add(t);
                    children = children.stream()
                            .sorted(Comparator.comparing(BusinessCategoryTreeModel::getSortCode,
                                            Comparator.nullsLast(Comparator.naturalOrder()))
                                    .thenComparing(Comparator.comparing(BusinessCategoryTreeModel::getCreatorTime,
                                            Comparator.nullsLast(Comparator.naturalOrder())).reversed()))
                            .collect(Collectors.toList());
                    parentModel.setChildren(children);
                    parentModel.setHasChildren(true);
                }
            }).filter(t -> "-1".equals(t.getParentId())).distinct().collect(Collectors.toList());
            return collect;
            
        } else {
            List<BusinessCategoryEntity> filterList = baseMapper.getFilterList(paginationCategory);
            //路径全id
            List<String> idList = new ArrayList<>();
            for (BusinessCategoryEntity entity : filterList) {
                BusinessCategoryTreeModel jsonToBean = JsonUtil.getJsonToBean(entity, BusinessCategoryTreeModel.class);
                getParentIds(idList, jsonToBean, treeModelMap);
            }
            //最终需要的数据
            List<BusinessCategoryTreeModel> filterModel = allList.stream()
                    .filter(t -> idList.contains(t.getId()))
                    .map(t -> JsonUtil.getJsonToBean(t, BusinessCategoryTreeModel.class))
                    .collect(Collectors.toList());
            Map<String, BusinessCategoryTreeModel> filterTreeModel = filterModel.stream()
                    .collect(Collectors.toMap(BusinessCategoryTreeModel::getId, t -> t));
            
            filterModel = filterModel.stream().peek(t -> {
                if (!"-1".equals(t.getParentId())) {
                    BusinessCategoryTreeModel parentModel = filterTreeModel.get(t.getParentId());
                    List<BusinessCategoryTreeModel> children = parentModel.getChildren();
                    if (CollUtil.isEmpty(children)) {
                        children = new ArrayList<>();
                    }
                    children.add(t);
                    children = children.stream()
                            .sorted(Comparator.comparing(BusinessCategoryTreeModel::getSortCode,
                                            Comparator.nullsLast(Comparator.naturalOrder()))
                                    .thenComparing(Comparator.comparing(BusinessCategoryTreeModel::getCreatorTime,
                                            Comparator.nullsLast(Comparator.naturalOrder())).reversed()))
                            .collect(Collectors.toList());
                    parentModel.setChildren(children);
                    parentModel.setHasChildren(true);
                }
            }).filter(t -> "-1".equals(t.getParentId())).distinct().collect(Collectors.toList());
            return filterModel;
        }
        
    }
    
    private void getParentIds(List<String> idList, BusinessCategoryTreeModel jsonToBean,
            Map<String, BusinessCategoryTreeModel> treeModelMap) {
        String parentId = jsonToBean.getParentId();
        if (!idList.contains(jsonToBean.getId())) {
            idList.add(jsonToBean.getId());
        }
        
        if ("-1".equals(parentId)) {
            return;
        }
        BusinessCategoryTreeModel parentModel = treeModelMap.get(parentId);
        getParentIds(idList, parentModel, treeModelMap);
        
    }
    
    @Override
    public List<BusinessSelectorVo> getSelectorModel(String type) {
        List<BusinessSelectorVo> result = new ArrayList<>();
        LambdaQueryWrapper<BusinessCategoryEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SuperExtendEntity.SuperExtendDEEntity::getEnabledMark, 1);
        switch (type) {
            case "1":
                wrapper.eq(BusinessCategoryEntity::getParentId, "-1");
                List<BusinessCategoryEntity> businessCategoryEntities = baseMapper.selectList(wrapper);
                result = businessCategoryEntities.stream()
                        .map(t -> JsonUtil.getJsonToBean(t, BusinessSelectorVo.class))
                        .collect(Collectors.toList());
                break;
            case "2":
                List<BusinessSelectorVo> list = list().stream()
                        .filter(t -> t.getEnabledMark() == 1)
                        .map(t -> JsonUtil.getJsonToBean(t, BusinessSelectorVo.class))
                        .collect(Collectors.toList());
                List<BusinessSelectorVo> collect = list.stream()
                        .filter(t -> "-1".equals(t.getParentId()))
                        .collect(Collectors.toList());
                for (BusinessSelectorVo businessSelectorVo : collect) {
                    List<BusinessSelectorVo> children = list.stream()
                            .filter(t -> businessSelectorVo.getId().equals(t.getParentId()))
                            .collect(Collectors.toList());
                    if (CollUtil.isNotEmpty(children)) {
                        businessSelectorVo.setChildren(children);
                        businessSelectorVo.setHasChildren(true);
                    }
                }
                result = collect;
                
                break;
            case "3":
                List<BusinessSelectorVo> allList = list().stream()
                        .filter(t -> t.getEnabledMark() == 1)
                        .map(t -> JsonUtil.getJsonToBean(t, BusinessSelectorVo.class))
                        .collect(Collectors.toList());
                
                Map<String, BusinessSelectorVo> allCollect = allList.stream()
                        .collect(Collectors.toMap(BusinessSelectorVo::getId, t -> t));
                result = allList.stream().peek(t -> {
                    if (!"-1".equals(t.getParentId()) && allCollect.containsKey(t.getParentId())) {
                        BusinessSelectorVo parentModel = allCollect.get(t.getParentId());
                        List<BusinessSelectorVo> children = parentModel.getChildren();
                        if (CollUtil.isEmpty(children)) {
                            children = new ArrayList<>();
                        }
                        children.add(t);
                        parentModel.setChildren(children);
                        parentModel.setHasChildren(true);
                    }
                    
                }).filter(t -> "-1".equals(t.getParentId())).distinct().collect(Collectors.toList());
                break;
            default:
                break;
        }
        return result;
    }
    
    @Override
    public List<BusinessCategoryEntity> getListByParentIds(List<String> ids) {
        LambdaQueryWrapper<BusinessCategoryEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(BusinessCategoryEntity::getParentId, ids);
        wrapper.eq(SuperExtendEntity.SuperExtendDEEntity::getEnabledMark, 1);
        return baseMapper.selectList(wrapper);
    }
    
    @Override
    public List<BusinessCategoryEntity> getListByIds(List<String> ids) {
        LambdaQueryWrapper<BusinessCategoryEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(BusinessCategoryEntity::getId, ids);
        return baseMapper.selectList(wrapper);
    }
    
    @Override
    public List<BusinessCategoryEntity> getCategoryByEncode(String encode) {
        LambdaQueryWrapper<BusinessCategoryEntity> wrapper = new LambdaQueryWrapper<>();
        if (StringUtil.isNotEmpty(encode) && encode.contains(",")) {
            String[] split = encode.split(",");
            wrapper.in(BusinessCategoryEntity::getEnCode, split);
        } else {
            wrapper.eq(BusinessCategoryEntity::getEnCode, encode);
        }
        
        return baseMapper.selectList(wrapper);
    }
    
    @Override
    public boolean checkEncode(String enCode, String id, boolean b) {
        LambdaQueryWrapper<BusinessCategoryEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BusinessCategoryEntity::getEnCode, enCode);
        if (b) {
            wrapper.ne(BusinessCategoryEntity::getId, id);
        }
        return baseMapper.selectCount(wrapper) > 0;
    }
    
    @Override
    public BusinessCategoryEntity getInfoByEnCode(String enCode) {
        LambdaQueryWrapper<BusinessCategoryEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BusinessCategoryEntity::getEnCode, enCode);
        return baseMapper.selectOne(wrapper);
    }
    
    @Override
    public List<BusinessCategoryEntity> getListByEncodeList(@NotNull List<String> collect) {
        
        LambdaQueryWrapper<BusinessCategoryEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(BusinessCategoryEntity::getEnCode, collect);
        return baseMapper.selectList(wrapper);
    }
    
    @Override
    public List<BusinessCategoryEntity> getChildList(String subCategoryId) {
        LambdaQueryWrapper<BusinessCategoryEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BusinessCategoryEntity::getParentId, subCategoryId);
        List<BusinessCategoryEntity> businessCategoryEntities = baseMapper.selectList(wrapper);
        List<BusinessCategoryEntity> categoryEntityList = new ArrayList<>();
        if (CollUtil.isNotEmpty(businessCategoryEntities)) {
            LambdaQueryWrapper<BusinessCategoryEntity> sonWrapper = new LambdaQueryWrapper<>();
            sonWrapper.in(BusinessCategoryEntity::getParentId,
                    businessCategoryEntities.stream().map(BusinessCategoryEntity::getId).collect(Collectors.toList()));
            categoryEntityList = baseMapper.selectList(sonWrapper);
        }
        businessCategoryEntities.addAll(categoryEntityList);
        return businessCategoryEntities;
    }
    
}
