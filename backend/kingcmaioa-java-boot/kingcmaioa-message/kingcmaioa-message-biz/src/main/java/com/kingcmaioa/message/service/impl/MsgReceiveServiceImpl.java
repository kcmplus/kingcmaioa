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
package com.kingcmaioa.message.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.kingcmaioa.base.entity.BusinessCategoryEntity;
import com.kingcmaioa.base.entity.SuperBaseEntity;
import com.kingcmaioa.base.model.businesscategory.ReceiveListVo;
import com.kingcmaioa.base.model.businesscategory.ReceiveVo;
import com.kingcmaioa.base.service.BusinessCategoryService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.message.entity.MsgReceiveEntity;
import com.kingcmaioa.message.enums.MessageTypeEnum;
import com.kingcmaioa.message.mapper.MsgReceiveMapper;
import com.kingcmaioa.message.model.receive.ReceiveModel;
import com.kingcmaioa.message.service.MsgReceiveService;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author YinMai
 */
@Service
@RequiredArgsConstructor
public class MsgReceiveServiceImpl extends SuperServiceImpl<MsgReceiveMapper, MsgReceiveEntity>
        implements MsgReceiveService {
    
    public static final String ADMIN = "admin";
    
    private final BusinessCategoryService businessCategoryService;
    
    private final UserService userService;
    
    @NotNull
    private static List<ReceiveVo> getReceiveVos(List<BusinessCategoryEntity> usefulList,
            Map<String, BusinessCategoryEntity> idMap, List<ReceiveListVo> defaultReceiveList) {
        if (CollUtil.isEmpty(usefulList)) {
            return new ArrayList<>();
        }
        return usefulList.stream().map(t -> {
            ReceiveVo receiveVo = new ReceiveVo();
            receiveVo.setCategory(t.getId());
            receiveVo.setCategoryName(t.getFullName());
            receiveVo.setEnabledMark(t.getEnabledMark() == null ? 1 : t.getEnabledMark());
            BusinessCategoryEntity categoryEntity = idMap.get(t.getParentId());
            if (categoryEntity != null) {
                receiveVo.setSubCategoryName(categoryEntity.getFullName());
                receiveVo.setConfigJson(defaultReceiveList);
                BusinessCategoryEntity businessCategoryEntity = idMap.get(categoryEntity.getParentId());
                if (businessCategoryEntity != null) {
                    receiveVo.setSubCategoryName(businessCategoryEntity.getFullName());
                }
            }
            return receiveVo;
        }).collect(Collectors.toList());
    }
    
    private static void setCategory(List<ReceiveVo> receiveVos, Map<String, BusinessCategoryEntity> idMap) {
        for (ReceiveVo receiveVo : receiveVos) {
            receiveVo.setChannels(null);
            BusinessCategoryEntity info = idMap.get(receiveVo.getCategory());
            if (info != null) {
                BusinessCategoryEntity parentInfo = idMap.get(info.getParentId());
                
                if (parentInfo != null) {
                    BusinessCategoryEntity grandParentInfo = idMap.get(parentInfo.getParentId());
                    
                    if (grandParentInfo != null) {
                        receiveVo.setTopCategoryName(grandParentInfo.getFullName());
                    } else {
                        receiveVo.setTopCategoryName(parentInfo.getFullName());
                    }
                    receiveVo.setSubCategoryName(parentInfo.getFullName());
                }
                
            }
            
        }
    }
    
    private static List<ReceiveListVo> getDefaultReceiveList() {
        return Arrays.stream(MessageTypeEnum.values())
                .filter(t -> !MessageTypeEnum.WEB_HOOK_MESSAGE.equals(t))
                .map(t -> {
                    ReceiveListVo receiveListVo = new ReceiveListVo();
                    receiveListVo.setFullName(t.getMessage());
                    receiveListVo.setEnCode(t.getCode());
                    receiveListVo.setIsCheck(true);
                    receiveListVo.setIsLock("1".equals(t.getCode()));
                    return receiveListVo;
                })
                .collect(Collectors.toList());
    }
    
    @Override
    public List<ReceiveVo> getReceiveList(String topCategoryId, String subCategoryId, Integer type) {
        //先判断有没有默认数据  -type:0-全局配置，1-个人中心配置
        List<ReceiveVo> receiveVoList;
        
        //获取全部数据
        List<BusinessCategoryEntity> list = businessCategoryService.list()
                .stream()
                .filter(t -> t.getEnabledMark() == 1)
                .collect(Collectors.toList());
        
        Map<String, List<BusinessCategoryEntity>> parentIdMap = list.stream()
                .collect(Collectors.groupingBy(BusinessCategoryEntity::getParentId));
        Map<String, BusinessCategoryEntity> idMap = list.stream()
                .collect(Collectors.toMap(BusinessCategoryEntity::getId, t -> t));
        //三类集合
        List<BusinessCategoryEntity> usefulList = list.stream()
                .filter(t -> !parentIdMap.containsKey(t.getId()) && !"-1".equals(t.getParentId()))
                .collect(Collectors.toList());
        // 默认渠道列表
        List<ReceiveListVo> defaultReceiveList = getDefaultReceiveList();
        
        // 已保存的全局配置
        List<ReceiveVo> globalList = baseMapper.getListByType(0);
        if (CollUtil.isEmpty(globalList)) {
            globalList = getReceiveVos(usefulList, idMap, defaultReceiveList);
        } else {
            //新增的业务类别
            List<String> categoryList = globalList.stream().map(ReceiveVo::getCategory).collect(Collectors.toList());
            List<ReceiveVo> receiveVos = list.stream()
                    .filter(t -> (!"-1".equals(t.getParentId())) && (!categoryList.contains(t.getId()))
                            && (!parentIdMap.containsKey(t.getId())))
                    .map(m -> {
                        ReceiveVo receiveVo = new ReceiveVo();
                        receiveVo.setCategory(m.getId());
                        receiveVo.setCategoryName(m.getFullName());
                        receiveVo.setEnabledMark(1);
                        return receiveVo;
                        
                    })
                    .collect(Collectors.toList());
            globalList.addAll(receiveVos);
        }
        Map<String, ReceiveVo> categoryConfig = globalList.stream()
                .collect(Collectors.toMap(ReceiveVo::getCategory, t -> t));
        // 获取已保存个人数据
        if (type == 1) {
            receiveVoList = baseMapper.getListByCreateUser(UserProvider.getUser().getUserId());
            if (CollUtil.isNotEmpty(receiveVoList) && CollUtil.isNotEmpty(globalList)) {
                // 需移除的-被全局禁用的配置
                List<String> disableConfig = globalList.stream()
                        .filter(t -> !Objects.equals(t.getEnabledMark(), 1))
                        .map(ReceiveVo::getCategory)
                        .collect(Collectors.toList());
                receiveVoList = receiveVoList.stream()
                        .filter(t -> !disableConfig.contains(t.getCategory()))
                        .collect(Collectors.toList());
                // 需添加的- 新增的分类
                List<String> categoryList = receiveVoList.stream()
                        .map(ReceiveVo::getCategory)
                        .collect(Collectors.toList());
                receiveVoList.addAll(globalList.stream()
                        .filter(t -> !categoryList.contains(t.getCategory()) && Objects.equals(t.getEnabledMark(), 1))
                        .collect(Collectors.toList()));
            }
        } else {
            receiveVoList = globalList;
        }
        receiveVoList.sort(Comparator.comparing(ReceiveVo::getCategory));
        boolean topIsDefault = "-1".equals(topCategoryId);
        boolean subIsDefault = "-1".equals(subCategoryId);
        List<BusinessCategoryEntity> entities = new ArrayList<>();
        if (CollUtil.isEmpty(receiveVoList)) {
            List<ReceiveVo> receiveVos;
            if (topIsDefault && subIsDefault) {
                entities = usefulList;
            } else if (topIsDefault ^ subIsDefault) {
                List<BusinessCategoryEntity> businessCategoryEntities = parentIdMap.get(
                        subIsDefault ? topCategoryId : subCategoryId);
                if (CollUtil.isNotEmpty(businessCategoryEntities)) {
                    if (subIsDefault) {
                        for (BusinessCategoryEntity businessCategoryEntity : businessCategoryEntities) {
                            List<BusinessCategoryEntity> addList = parentIdMap.get(businessCategoryEntity.getId());
                            entities.addAll(CollUtil.isNotEmpty(addList) ? addList : new ArrayList<>());
                        }
                    } else {
                        entities.addAll(businessCategoryEntities);
                    }
                }
            } else {
                entities = parentIdMap.get(subCategoryId);
            }
            receiveVos = getReceiveVos(entities, idMap, defaultReceiveList);
            setCategory(receiveVos, idMap);
            
            return receiveVos;
        } else {
            if (!subIsDefault) {
                //取小类
                List<BusinessCategoryEntity> businessCategoryEntities = parentIdMap.get(subCategoryId);
                if (CollUtil.isNotEmpty(businessCategoryEntities)) {
                    List<String> collect = businessCategoryEntities.stream()
                            .map(SuperBaseEntity::getId)
                            .collect(Collectors.toList());
                    receiveVoList = receiveVoList.stream()
                            .filter(t -> collect.contains(t.getCategory()))
                            .collect(Collectors.toList());
                } else {
                    receiveVoList = new ArrayList<>();
                }
            } else if (!topIsDefault) {
                List<BusinessCategoryEntity> businessCategoryEntities = parentIdMap.get(topCategoryId);
                if (CollUtil.isNotEmpty(businessCategoryEntities)) {
                    List<BusinessCategoryEntity> categoryEntities = new ArrayList<>();
                    for (BusinessCategoryEntity businessCategoryEntity : businessCategoryEntities) {
                        List<BusinessCategoryEntity> addList = parentIdMap.get(businessCategoryEntity.getId());
                        categoryEntities.addAll(CollUtil.isNotEmpty(addList) ? addList : new ArrayList<>());
                    }
                    if (CollUtil.isNotEmpty(categoryEntities)) {
                        receiveVoList = receiveVoList.stream()
                                .filter(t -> categoryEntities.stream()
                                        .map(SuperBaseEntity::getId)
                                        .collect(Collectors.toList())
                                        .contains(t.getCategory()))
                                .collect(Collectors.toList());
                    } else {
                        receiveVoList = new ArrayList<>();
                    }
                } else {
                    receiveVoList = new ArrayList<>();
                }
            }
            for (ReceiveVo t : receiveVoList) {
                if (Objects.equals(type, 1)) {
                    List<ReceiveListVo> channelList = new ArrayList<>();
                    List<ReceiveListVo> confgList = null;
                    if (categoryConfig.containsKey(t.getCategory())) {
                        // 取全局配置
                        confgList = JsonUtil.getJsonToList(categoryConfig.get(t.getCategory()).getChannels(),
                                ReceiveListVo.class);
                    }
                    if (CollUtil.isEmpty(confgList)) {
                        // 全局配置都没有-直接强塞默认配置
                        confgList = defaultReceiveList;
                    }
                    
                    // 已经保存的个人配置
                    List<ReceiveListVo> hasSaveList = null;
                    if (StringUtils.isNotEmpty(t.getChannels())) {
                        hasSaveList = JsonUtil.getJsonToList(t.getChannels(), ReceiveListVo.class);
                    }
                    
                    for (ReceiveListVo receiveListVo : confgList) {
                        if (Boolean.TRUE.equals(receiveListVo.getIsCheck())) {
                            ReceiveListVo res = BeanUtil.copyProperties(receiveListVo, ReceiveListVo.class);
                            if (CollUtil.isNotEmpty(hasSaveList)) {
                                for (ReceiveListVo item : hasSaveList) {
                                    if (item.getEnCode().equals(receiveListVo.getEnCode())) {
                                        res.setIsCheck(item.getIsCheck());
                                    }
                                }
                            }
                            channelList.add(res);
                        }
                    }
                    t.setConfigJson(channelList);
                } else { // 全局
                    if (t.getChannels() == null) {
                        t.setConfigJson(defaultReceiveList);
                    } else {
                        t.setConfigJson(JsonUtil.getJsonToList(t.getChannels(), ReceiveListVo.class));
                    }
                }
            }
            setCategory(receiveVoList, idMap);
            return receiveVoList;
        }
    }
    
    @Override
    public void saveByIds(ReceiveModel model) {
        List<ReceiveVo> receiveList = model.getReceiveList();
        if (CollUtil.isEmpty(receiveList)) {
            return;
        }
        List<ReceiveVo> oldList;
        if (model.getType() == 0) {
            oldList = baseMapper.getListByType(0);
        } else {
            oldList = baseMapper.getListByCreateUser(UserProvider.getUser().getUserId());
        }
        //先删后增
        if (CollUtil.isNotEmpty(oldList)) {
            baseMapper.deleteByIds(oldList.stream().map(ReceiveVo::getId).collect(Collectors.toList()));
        }
        List<MsgReceiveEntity> list = receiveList.stream().map(t -> {
            MsgReceiveEntity msgReceiveEntity = new MsgReceiveEntity();
            msgReceiveEntity.setCategory(t.getCategory());
            msgReceiveEntity.setEnabledMark(t.getEnabledMark());
            msgReceiveEntity.setCreatorUserId(UserProvider.getUser().getUserId());
            msgReceiveEntity.setCreatorTime(new Date());
            msgReceiveEntity.setConfigJson(JsonUtil.getObjectToString(t.getConfigJson()));
            msgReceiveEntity.setType(model.getType());
            return msgReceiveEntity;
        }).collect(Collectors.toList());
        for (MsgReceiveEntity msgReceiveEntity : list) {
            baseMapper.insert(msgReceiveEntity);
            
        }
    }
}
