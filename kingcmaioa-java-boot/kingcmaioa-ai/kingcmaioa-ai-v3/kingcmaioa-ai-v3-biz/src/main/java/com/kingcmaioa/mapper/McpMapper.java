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
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.McpEntity;
import com.kingcmaioa.model.mcp.McpPage;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * mcp
 *
 */
@Mapper
public interface McpMapper extends SuperMapper<McpEntity> {
    
    default List<McpEntity> getList(List<String> idList) {
        if (CollUtil.isEmpty(idList)) {
            return new ArrayList<>();
        }
        QueryWrapper<McpEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(McpEntity::getId, idList);
        return this.selectList(queryWrapper);
    }
    
    default List<McpEntity> getList(McpPage page) {
        QueryWrapper<McpEntity> queryWrapper = new QueryWrapper<>();
        String keyword = page.getKeyword();
        if (StringUtils.isNotEmpty(keyword)) {
            queryWrapper.lambda().like(McpEntity::getFullName, keyword);
        }
        Integer state = page.getState();
        if (ObjectUtil.isNotEmpty(state)) {
            queryWrapper.lambda().eq(McpEntity::getState, state);
        }
        queryWrapper.lambda().orderByDesc(McpEntity::getCreatorTime);
        return this.selectList(queryWrapper);
    }
    
    default void create(McpEntity entity) {
        if (StringUtils.isEmpty(entity.getId())) {
            entity.setId(RandomUtil.uuId());
        }
        entity.setCreatorUserId(UserProvider.getLoginUserId());
        entity.setCreatorTime(new Date());
        this.insertOrUpdate(entity);
    }
    
    default void update(String id, McpEntity entity) {
        entity.setId(id);
        entity.setLastModifyTime(new Date());
        entity.setLastModifyUserId(UserProvider.getLoginUserId());
        this.updateById(entity);
    }
    
    default McpEntity getInfo(String id) {
        QueryWrapper<McpEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(McpEntity::getId, id);
        return this.selectOne(wrapper);
    }
    
}
