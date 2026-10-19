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
package com.kingcmaioa.base.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.toolkit.SqlHelper;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.entity.DataInterfaceVariateEntity;
import com.kingcmaioa.base.entity.DataSetEntity;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 数据接口
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-03-23
 */
@Mapper
public interface DataInterfaceVariateMapper extends SuperMapper<DataInterfaceVariateEntity> {
    
    default List<DataInterfaceVariateEntity> getList(String id, Page page) {
        QueryWrapper<DataInterfaceVariateEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().orderByDesc(DataInterfaceVariateEntity::getCreatorTime);
        if (StringUtil.isNotEmpty(id)) {
            queryWrapper.lambda().eq(DataInterfaceVariateEntity::getInterfaceId, id);
        }
        if (page != null && StringUtil.isNotEmpty(page.getKeyword())) {
            queryWrapper.lambda().like(DataInterfaceVariateEntity::getFullName, page.getKeyword());
        }
        return this.selectList(queryWrapper);
    }
    
    default DataInterfaceVariateEntity getInfo(String id) {
        QueryWrapper<DataInterfaceVariateEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DataInterfaceVariateEntity::getId, id);
        return this.selectOne(queryWrapper);
    }
    
    default boolean isExistByFullName(DataInterfaceVariateEntity entity) {
        QueryWrapper<DataInterfaceVariateEntity> queryWrapper = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(entity.getId())) {
            queryWrapper.lambda().ne(DataInterfaceVariateEntity::getId, entity.getId());
        }
        queryWrapper.lambda().eq(DataInterfaceVariateEntity::getFullName, entity.getFullName());
        return this.selectCount(queryWrapper) > 0;
    }
    
    default boolean create(DataInterfaceVariateEntity entity) {
        entity.setId(RandomUtil.uuId());
        entity.setCreatorUserId(UserProvider.getLoginUserId());
        entity.setCreatorTime(DateUtil.getNowDate());
        return SqlHelper.retBool(this.insert(entity));
    }
    
    default List<DataInterfaceVariateEntity> getListByIds(List<String> ids) {
        if (ids.isEmpty()) {
            return new ArrayList<>();
        }
        QueryWrapper<DataInterfaceVariateEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(DataInterfaceVariateEntity::getId, ids);
        return this.selectList(queryWrapper);
    }
    
    default void update(Map<String, String> map, List<DataInterfaceVariateEntity> variateEntities) {
        if (map == null || map.isEmpty()) {
            return;
        }
        variateEntities.forEach(t -> t.setValue(map.get(t.getId())));
        for (DataInterfaceVariateEntity entity : variateEntities) {
            this.updateById(entity);
        }
        
    }
    
    default DataInterfaceVariateEntity getVariateByFullCode(String fullCode) {
        if (StringUtil.isEmpty(fullCode) && fullCode.contains(".")) {
            return null;
        }
        String[] split = fullCode.split("\\.");
        MPJLambdaWrapper<DataInterfaceVariateEntity> queryWrapper = JoinWrappers.lambda(
                DataInterfaceVariateEntity.class);
        queryWrapper.leftJoin(DataSetEntity.class, DataSetEntity::getId, DataInterfaceVariateEntity::getInterfaceId);
        
        queryWrapper.selectAll(DataInterfaceVariateEntity.class);
        queryWrapper.eq(DataSetEntity::getEnCode, split[0]);
        queryWrapper.eq(DataInterfaceVariateEntity::getFullName, split[1]);
        List<DataInterfaceVariateEntity> variateEntityList = this.selectJoinList(DataInterfaceVariateEntity.class,
                queryWrapper);
        return variateEntityList.isEmpty() ? null : variateEntityList.get(0);
    }
}
