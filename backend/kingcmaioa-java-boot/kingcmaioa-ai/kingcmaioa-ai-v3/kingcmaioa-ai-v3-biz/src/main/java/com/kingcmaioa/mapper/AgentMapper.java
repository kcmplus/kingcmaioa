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
package com.kingcmaioa.mapper;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.AgentEntity;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 智能体
 *
 */
@Mapper
public interface AgentMapper extends SuperMapper<AgentEntity> {
    
    default List<AgentEntity> getList(Page page) {
        QueryWrapper<AgentEntity> queryWrapper = new QueryWrapper<>();
        String keyword = page.getKeyword();
        if (StringUtils.isNotEmpty(keyword)) {
            queryWrapper.lambda().like(AgentEntity::getFullName, keyword);
        }
        queryWrapper.lambda().orderByAsc(AgentEntity::getType).orderByDesc(AgentEntity::getCreatorTime);
        return this.selectList(queryWrapper);
    }
    
    default List<AgentEntity> getList(List<String> idList) {
        if (CollUtil.isEmpty(idList)) {
            return new ArrayList<>();
        }
        QueryWrapper<AgentEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(AgentEntity::getId, idList);
        return this.selectList(queryWrapper);
    }
    
    default List<AgentEntity> selector() {
        QueryWrapper<AgentEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AgentEntity::getState, 1);
        queryWrapper.lambda().orderByAsc(AgentEntity::getType).orderByDesc(AgentEntity::getCreatorTime);
        return this.selectList(queryWrapper);
    }
    
    default AgentEntity getInfo(String id) {
        QueryWrapper<AgentEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AgentEntity::getId, StringUtils.isEmpty(id) ? "" : id);
        AgentEntity entity = this.selectOne(queryWrapper);
        if (entity == null) {
            throw new DataException(MsgCode.FA001.get());
        }
        return entity;
    }
    
    default void create(AgentEntity entity) {
        UserInfo userInfo = UserProvider.getUser();
        if (StringUtils.isEmpty(entity.getId())) {
            entity.setId(RandomUtil.uuId());
        }
        entity.setType(1);
        entity.setCreatorUserId(userInfo.getUserId());
        entity.setCreatorTime(new Date());
        entity.setState(0);
        this.insert(entity);
    }
    
    default void update(String id, AgentEntity entity) {
        UserInfo userInfo = UserProvider.getUser();
        entity.setId(id);
        entity.setLastModifyUserId(userInfo.getUserId());
        entity.setLastModifyTime(new Date());
        this.updateById(entity);
    }
    
}
