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

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.SuperBaseEntity;
import com.kingcmaioa.base.entity.SuperEntity;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import com.kingcmaioa.base.entity.TagEntity;
import com.kingcmaioa.base.mapper.TagMapper;
import com.kingcmaioa.base.model.tag.PaginationTag;
import com.kingcmaioa.base.model.tag.TagInfoVo;
import com.kingcmaioa.base.model.tag.TagListModel;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.base.service.TagService;
import com.kingcmaioa.base.util.CodeNumUtil;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.JsonUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.StringJoiner;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TagServiceImpl extends SuperServiceImpl<TagMapper, TagEntity> implements TagService {
    
    @Override
    public boolean checkFullName(String fullName, String id, String parentId) {
        LambdaQueryWrapper<TagEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TagEntity::getFullName, fullName);
        wrapper.eq(TagEntity::getParentId, parentId);
        if (StringUtils.isNotBlank(id)) {
            wrapper.ne(SuperBaseEntity::getId, id);
        }
        return this.count(wrapper) > 0;
    }
    
    @Override
    public List<TagEntity> getAllList() {
        LambdaQueryWrapper<TagEntity> wrapper = new LambdaQueryWrapper<>();
        return list(wrapper);
    }
    
    @Override
    public List<TagListModel> getListModel(PaginationTag paginationTag) {
        List<TagEntity> allList = this.getAllList();
        List<TagEntity> filterList;
        filterList = this.getList(paginationTag);
        if (CollUtil.isEmpty(allList)) {
            return new ArrayList<>();
        }
        
        List<TagEntity> topList = allList.stream()
                .filter(t -> "-1".equals(t.getParentId()))
                .collect(Collectors.toList());
        List<TagListModel> tagListModels = new ArrayList<>();
        boolean hasKeyword = StringUtils.isEmpty(paginationTag.getKeyword());
        boolean hasEnabledMark = paginationTag.getEnabledMark() == null;
        boolean isNotFilter = hasKeyword && hasEnabledMark;
        if (isNotFilter) {
            topList.sort(Comparator.comparing(SuperEntity::getCreatorTime));
            for (TagEntity tagEntity : topList) {
                TagListModel jsonToBean = JsonUtil.getJsonToBean(tagEntity, TagListModel.class);
                
                jsonToBean = getTagListModelByRecursive(jsonToBean, allList, filterList);
                tagListModels.add(jsonToBean);
            }
            
        } else {
            filterList.sort(Comparator.comparing(SuperEntity::getCreatorTime));
            Map<String, List<TagListModel>> collect = allList.stream()
                    .map(t -> JsonUtil.getJsonToBean(t, TagListModel.class))
                    .collect(Collectors.groupingBy(TagListModel::getId));
            tagListModels.addAll(getFilterList(collect, filterList));
        }
        return tagListModels;
    }
    
    private List<TagListModel> getFilterList(Map<String, List<TagListModel>> collect, List<TagEntity> filterList) {
        List<TagListModel> list = new ArrayList<>();
        if (CollUtil.isEmpty(filterList)) {
            return new ArrayList<>();
        }
        for (TagEntity tagEntity : filterList) {
            TagListModel jsonToBean = JsonUtil.getJsonToBean(tagEntity, TagListModel.class);
            getParentId(collect, jsonToBean, list);
        }
        
        Map<String, TagListModel> nodeMap = list.stream().collect(Collectors.toMap(TagListModel::getId, node -> node));
        
        return list.stream()
                .peek(t -> {
                    if (!"-1".equals(t.getParentId())) {
                        TagListModel tagListModel = nodeMap.get(t.getParentId());
                        if (BeanUtil.isNotEmpty(tagListModel)) {
                            List<TagListModel> children = tagListModel.getChildren();
                            if (CollUtil.isEmpty(children)) {
                                children = new ArrayList<>();
                            }
                            children.add(t);
                            children.sort(Comparator.comparing(TagListModel::getCreatorTime));
                            tagListModel.setChildren(children);
                        }
                    }
                })
                .filter(t -> "-1".equals(t.getParentId()))
                .distinct()
                .sorted(Comparator.comparing(TagListModel::getCreatorTime))
                .collect(Collectors.toList());
    }
    
    private void getParentId(Map<String, List<TagListModel>> collect, TagListModel listModel, List<TagListModel> list) {
        
        String id = listModel.getId();
        TagListModel tagListModel = collect.get(id).get(0);
        if (!list.contains(tagListModel)) {
            list.add(tagListModel);
        }
        if ("-1".equals(tagListModel.getParentId())) {
            return;
        }
        TagListModel model = collect.get(tagListModel.getParentId()).get(0);
        getParentId(collect, model, list);
        
    }
    
    @Override
    public void deleteById(String id) {
        LambdaQueryWrapper<TagEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TagEntity::getParentId, id);
        List<TagEntity> list = baseMapper.selectList(wrapper);
        if (CollUtil.isNotEmpty(list)) {
            List<String> collect = list.stream().map(TagEntity::getId).collect(Collectors.toList());
            collect.add(id);
            baseMapper.deleteByIds(collect);
        } else {
            this.baseMapper.deleteById(id);
            
        }
    }
    
    @Override
    public TagInfoVo getInfo(String id) {
        LambdaQueryWrapper<TagEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SuperBaseEntity::getId, id);
        TagEntity tagEntity = baseMapper.selectOne(wrapper);
        return JsonUtil.getJsonToBean(tagEntity, TagInfoVo.class);
    }
    
    @Override
    public List<TagEntity> getSelectorList(String enCode) {
        LambdaQueryWrapper<TagEntity> wrapper = new LambdaQueryWrapper<>();
        if ("-1".equals(enCode)) {
            wrapper.eq(TagEntity::getParentId, "-1");
            return this.baseMapper.selectList(wrapper);
        }
        wrapper.ne(SuperExtendEntity.SuperExtendDEEntity::getEnabledMark, 0);
        wrapper.eq(TagEntity::getEnCode, enCode);
        TagEntity tagEntity = this.baseMapper.selectOne(wrapper);
        if (BeanUtil.isNotEmpty(tagEntity)) {
            LambdaQueryWrapper<TagEntity> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(TagEntity::getParentId, tagEntity.getId());
            queryWrapper.ne(SuperExtendEntity.SuperExtendDEEntity::getEnabledMark, 0);
            return this.baseMapper.selectList(queryWrapper);
        }
        return new ArrayList<>();
        
    }
    
    @Override
    public List<TagEntity> getList(PaginationTag paginationTag) {
        LambdaQueryWrapper<TagEntity> wrapper = new LambdaQueryWrapper<>();
        if (null != paginationTag.getEnabledMark()) {
            wrapper.eq(TagEntity::getEnabledMark, paginationTag.getEnabledMark());
        }
        if (StringUtils.isNotEmpty(paginationTag.getKeyword())) {
            wrapper.and(w -> w.like(TagEntity::getFullName, paginationTag.getKeyword())
                    .or()
                    .like(TagEntity::getEnCode, paginationTag.getKeyword()));
        }
        
        return this.baseMapper.selectList(wrapper);
    }
    
    @Override
    public boolean create(TagEntity entity) {
        if (StringUtils.isEmpty(entity.getEnCode())) {
            this.setAutoEnCode(entity);
        }
        return this.save(entity);
    }
    
    @Override
    public void setAutoEnCode(TagEntity entity) {
        String format = "yyyyMMdd";
        Date date = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat(format);
        String time = sdf.format(date);
        String prefix = "BQ" + time;
        List<TagEntity> list = baseMapper.getInfoLikeEnCode(prefix, entity.getId());
        List<String> collect = list.stream().map(TagEntity::getEnCode).collect(Collectors.toList());
        if (CollUtil.isEmpty(collect) || !collect.contains(prefix + "001")) {
            entity.setEnCode(prefix + "001");
        } else {
            String newNum = CodeNumUtil.getNewNum(collect.stream()
                    .filter(s -> s.length() == prefix.length() + 3 && s.matches(".*\\d{3}$"))
                    .map(t -> t.substring(prefix.length()))
                    .collect(Collectors.toList()), 3);
            entity.setEnCode(prefix + newNum);
        }
    }
    
    @Override
    public ActionResult<Object> importData(List<TagEntity> tagEntityList, Integer type) throws DataException {
        //找最高级
        List<TagEntity> collect = tagEntityList.stream()
                .filter(t -> "-1".equals(t.getParentId()))
                .collect(Collectors.toList());
        
        if (collect.size() != 1) {
            return ActionResult.fail("数据格式异常");
        }
        StringJoiner stringJoiner = new StringJoiner("、");
        String fullName = collect.get(0).getFullName();
        String enCode = collect.get(0).getEnCode();
        if (this.checkFullName(fullName, null, "-1")) {
            stringJoiner.add("名称");
        }
        
        if (this.checkEnCode(enCode, null)) {
            stringJoiner.add("编码");
        }
        tagEntityList = getNewIds(tagEntityList);
        if (stringJoiner.length() > 0) {
            if (Objects.equals(type, 1)) {
                for (int i = 0; i < tagEntityList.size(); i++) {
                    TagEntity tagEntity = tagEntityList.get(i);
                    if ("-1".equals(tagEntity.getParentId()) && stringJoiner.toString().contains("名称")) {
                        tagEntity.setFullName(
                                tagEntity.getFullName() + ".副本" + UUID.randomUUID().toString().substring(0, 5));
                    }
                    if (stringJoiner.toString().contains("编码")) {
                        tagEntity.setEnCode(tagEntity.getEnCode() + UUID.randomUUID().toString().substring(0, 5));
                    }
                    tagEntity.setType("1");
                    long now = System.currentTimeMillis();
                    tagEntity.setCreatorTime(new Date(now + i * 1000L));
                    tagEntity.setLastModifyTime(null);
                    baseMapper.insert(tagEntity);
                }
                return ActionResult.success("导入成功");
            } else {
                return ActionResult.fail(stringJoiner + "重复;");
            }
        }
        for (int i = 0; i < tagEntityList.size(); i++) {
            TagEntity tagEntity = tagEntityList.get(i);
            long now = System.currentTimeMillis();
            tagEntity.setCreatorTime(new Date(now + i * 1000L));
            tagEntity.setLastModifyTime(null);
            baseMapper.insert(tagEntity);
        }
        
        return ActionResult.success("导入成功");
    }
    
    private List<TagEntity> getNewIds(List<TagEntity> tagEntities) {
        Map<String, String> map = new HashMap<>();
        for (TagEntity tagEntity : tagEntities) {
            map.put(tagEntity.getId(), UUID.randomUUID().toString());
        }
        Set<String> set = map.keySet();
        for (TagEntity tagEntity : tagEntities) {
            if (set.contains(tagEntity.getId())) {
                tagEntity.setId(map.get(tagEntity.getId()));
            }
            if (set.contains(tagEntity.getParentId())) {
                tagEntity.setParentId(map.get(tagEntity.getParentId()));
            }
        }
        return tagEntities;
    }
    
    @Override
    public List<TagEntity> getListById(String id) {
        LambdaQueryWrapper<TagEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.and(t -> t.eq(TagEntity::getId, id).or().eq(TagEntity::getParentId, id));
        return baseMapper.selectList(wrapper);
    }
    
    @Override
    public List<TagInfoVo> getInfoListByIds(List<String> ids) {
        LambdaQueryWrapper<TagEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(TagEntity::getId, ids);
        wrapper.eq(SuperExtendEntity.SuperExtendDEEntity::getEnabledMark, 1);
        List<TagEntity> tagEntities = baseMapper.selectList(wrapper);
        if (CollUtil.isEmpty(tagEntities)) {
            return new ArrayList<>();
        }
        return tagEntities.stream().map(t -> JsonUtil.getJsonToBean(t, TagInfoVo.class)).collect(Collectors.toList());
    }
    
    @Override
    public List<TagListModel> getModelList() {
        LambdaQueryWrapper<TagEntity> wrapper = new LambdaQueryWrapper<>();
        
        wrapper.ne(SuperExtendEntity.SuperExtendDEEntity::getEnabledMark, 0);
        List<TagEntity> list = baseMapper.selectList(wrapper);
        Map<String, List<TagEntity>> collect = list.stream().collect(Collectors.groupingBy(TagEntity::getParentId));
        List<TagListModel> tagListModels = new ArrayList<>();
        for (TagEntity tagEntity : list) {
            TagListModel jsonToBean = JsonUtil.getJsonToBean(tagEntity, TagListModel.class);
            List<TagEntity> tagEntityList = collect.get(jsonToBean.getId());
            if (CollUtil.isNotEmpty(tagEntityList)) {
                jsonToBean.setHasChildren(true);
                List<TagListModel> jsonToList = JsonUtil.getJsonToList(tagEntityList, TagListModel.class);
                jsonToBean.setChildren(jsonToList);
                tagListModels.add(jsonToBean);
            }
            
        }
        return tagListModels;
        
    }
    
    @Override
    public TagEntity getInfoByEnCode(String tag) {
        LambdaQueryWrapper<TagEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TagEntity::getEnCode, tag);
        return baseMapper.selectOne(wrapper);
    }
    
    @Override
    public boolean checkEnCode(String enCode, String id) {
        LambdaQueryWrapper<TagEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TagEntity::getEnCode, enCode);
        if (StringUtils.isNotEmpty(id)) {
            wrapper.ne(TagEntity::getId, id);
        }
        return baseMapper.selectCount(wrapper) > 0;
    }
    
    @Override
    public void update(TagEntity entity) {
        if (StringUtils.isEmpty(entity.getEnCode())) {
            setAutoEnCode(entity);
        }
        this.baseMapper.updateById(entity);
    }
    
    public TagListModel getTagListModelByRecursive(TagListModel tagListModel, List<TagEntity> allList,
            List<TagEntity> filterList) {
        
        String id = tagListModel.getId();
        List<TagEntity> collect = allList.stream().filter(t -> t.getParentId().equals(id)).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(collect)) {
            List<TagListModel> tagListModels = new ArrayList<>();
            collect.sort(Comparator.comparing(TagEntity::getCreatorTime));
            for (TagEntity tagEntity : collect) {
                TagListModel jsonToBean = JsonUtil.getJsonToBean(tagEntity, TagListModel.class);
                jsonToBean = getTagListModelByRecursive(jsonToBean, allList, filterList);
                boolean b = true;
                //判断符合筛选
                if (CollUtil.isNotEmpty(filterList)) {
                    TagListModel finalJsonToBean = jsonToBean;
                    b = filterList.stream().anyMatch(t -> t.getId().equals(finalJsonToBean.getId()));
                }
                if (b) {
                    tagListModels.add(jsonToBean);
                }
            }
            tagListModel.setHasChildren(true);
            tagListModel.setChildren(tagListModels);
        } else {
            tagListModel.setChildren(new ArrayList<>());
            tagListModel.setHasChildren(false);
            
        }
        return tagListModel;
        
    }
}
