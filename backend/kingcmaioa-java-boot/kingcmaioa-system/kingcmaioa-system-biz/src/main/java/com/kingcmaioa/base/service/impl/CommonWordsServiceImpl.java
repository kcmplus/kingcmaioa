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

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.entity.CommonWordsEntity;
import com.kingcmaioa.base.entity.SystemEntity;
import com.kingcmaioa.base.mapper.CommonWordsMapper;
import com.kingcmaioa.base.mapper.SystemMapper;
import com.kingcmaioa.base.model.commonword.ComWordsPagination;
import com.kingcmaioa.base.service.CommonWordsService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 审批常用语 ServiceImpl
 *
 * @author KINGCMAIOA开发平台组
 * @version v3.4.6 @copyright 高玥贸易有限公司
 * @date 2023-01-06
 */
@Service
@RequiredArgsConstructor
public class CommonWordsServiceImpl extends SuperServiceImpl<CommonWordsMapper, CommonWordsEntity>
        implements CommonWordsService {
    
    private final SystemMapper systemMapper;
    
    @Override
    public List<CommonWordsEntity> getSysList(ComWordsPagination comWordsPagination, Boolean currentSysFlag) {
        QueryWrapper<SystemEntity> sysQuery = new QueryWrapper<>();
        // 匹配
        QueryWrapper<CommonWordsEntity> query = new QueryWrapper<>();
        if (Objects.nonNull(comWordsPagination.getCommonWordsType())) {
            query.lambda().eq(CommonWordsEntity::getCommonWordsType, comWordsPagination.getCommonWordsType());
            if (Objects.equals(comWordsPagination.getCommonWordsType(), 1)) {
                query.lambda().eq(CommonWordsEntity::getCreatorUserId, UserProvider.getUser().getUserId());
            }
        }
        
        if (StringUtil.isNotEmpty(comWordsPagination.getKeyword())) {
            sysQuery.lambda().like(SystemEntity::getFullName, comWordsPagination.getKeyword());
            List<String> ids = systemMapper.selectList(sysQuery)
                    .stream()
                    .map(SystemEntity::getId)
                    .collect(Collectors.toList());
            query.lambda().and(t -> {
                // 应用名称
                for (String id : ids) {
                    t.like(CommonWordsEntity::getSystemIds, id).or();
                }
                t.like(CommonWordsEntity::getCommonWordsText, comWordsPagination.getKeyword()); // 常用语
            });
        }
        if (comWordsPagination.getEnabledMark() != null) {
            query.lambda().eq(CommonWordsEntity::getEnabledMark, comWordsPagination.getEnabledMark());
        }
        // 排序
        if (Objects.equals(comWordsPagination.getCommonWordsType(), 1)) {
            query.lambda().orderByDesc(CommonWordsEntity::getUsesNum);
        }
        query.lambda().orderByAsc(CommonWordsEntity::getSortCode).orderByDesc(CommonWordsEntity::getCreatorTime);
        Page<CommonWordsEntity> page = this.page(comWordsPagination.getPage(), query);
        comWordsPagination.setTotal(page.getTotal());
        return page.getRecords();
    }
    
    @Override
    public List<CommonWordsEntity> getListModel(String type) {
        return this.baseMapper.getListModel(type);
    }
    
    @Override
    public Boolean existSystem(String systemId) {
        return this.baseMapper.existSystem(systemId);
    }
    
    @Override
    public Boolean existCommonWord(String id, String commonWordsText, Integer commonWordsType) {
        return this.baseMapper.existCommonWord(id, commonWordsText, commonWordsType);
    }
    
    @Override
    public void addCommonWordsNum(String commonWordsText) {
        this.baseMapper.addCommonWordsNum(commonWordsText);
    }
    
}
