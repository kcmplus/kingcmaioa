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
package com.kingcmaioa.flowable.mapper;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.TemplateJsonEntity;
import com.kingcmaioa.flowable.enums.TemplateJsonStatueEnum;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Mapper
public interface TemplateJsonMapper extends SuperMapper<TemplateJsonEntity> {
    
    default List<TemplateJsonEntity> getListByTemplateIds(List<String> id) {
        List<TemplateJsonEntity> list = new ArrayList<>();
        if (!id.isEmpty()) {
            QueryWrapper<TemplateJsonEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().in(TemplateJsonEntity::getTemplateId, id);
            list.addAll(this.selectList(queryWrapper));
        }
        return list;
    }
    
    default List<TemplateJsonEntity> getList(String templateId) {
        QueryWrapper<TemplateJsonEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TemplateJsonEntity::getTemplateId, templateId);
        List<TemplateJsonEntity> list = this.selectList(queryWrapper);
        
        List<TemplateJsonEntity> resList = new ArrayList<>();
        if (CollUtil.isNotEmpty(list)) {
            // 启用中
            List<TemplateJsonEntity> enableList = list.stream()
                    .filter(e -> ObjectUtil.equals(e.getState(), TemplateJsonStatueEnum.START.getCode()))
                    .sorted(Comparator.comparing(TemplateJsonEntity::getCreatorTime).reversed())
                    .collect(Collectors.toList());
            // 已归档
            List<TemplateJsonEntity> historicList = list.stream()
                    .filter(e -> ObjectUtil.equals(e.getState(), TemplateJsonStatueEnum.HISTORY.getCode()))
                    .sorted(Comparator.comparing(TemplateJsonEntity::getCreatorTime).reversed())
                    .collect(Collectors.toList());
            // 设计中
            List<TemplateJsonEntity> designList = list.stream()
                    .filter(e -> ObjectUtil.equals(e.getState(), TemplateJsonStatueEnum.DESIGN.getCode()))
                    .sorted(Comparator.comparing(TemplateJsonEntity::getCreatorTime).reversed())
                    .collect(Collectors.toList());
            
            resList.addAll(enableList);
            resList.addAll(historicList);
            resList.addAll(designList);
        }
        
        return resList;
    }
    
    default List<TemplateJsonEntity> getListOfEnable() {
        QueryWrapper<TemplateJsonEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TemplateJsonEntity::getState, TemplateJsonStatueEnum.START.getCode());
        return this.selectList(queryWrapper);
    }
    
    default TemplateJsonEntity getInfo(String id) throws WorkFlowException {
        QueryWrapper<TemplateJsonEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TemplateJsonEntity::getId, id);
        TemplateJsonEntity jsonEntity = this.selectOne(queryWrapper);
        if (jsonEntity == null) {
            throw new WorkFlowException(MsgCode.FA001.get());
        }
        return jsonEntity;
    }
    
    default boolean update(String id, TemplateJsonEntity entity) {
        entity.setId(id);
        return this.updateById(entity) > 0;
    }
    
    default void delete(List<String> idList) {
        if (!idList.isEmpty()) {
            this.deleteByIds(idList);
        }
    }
    
}
