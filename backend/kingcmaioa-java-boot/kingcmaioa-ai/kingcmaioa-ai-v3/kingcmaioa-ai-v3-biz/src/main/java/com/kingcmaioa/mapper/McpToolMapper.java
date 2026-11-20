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
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.McpToolEntity;
import com.kingcmaioa.model.mcp.McpPage;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * MCP工具
 *
 */
@Mapper
public interface McpToolMapper extends SuperMapper<McpToolEntity> {
    
    default List<McpToolEntity> getList(McpPage page) {
        QueryWrapper<McpToolEntity> queryWrapper = new QueryWrapper<>();
        String keyword = page.getKeyword();
        if (StringUtils.isNotEmpty(keyword)) {
            queryWrapper.lambda().like(McpToolEntity::getFullName, keyword);
        }
        queryWrapper.lambda().orderByDesc(McpToolEntity::getCreatorTime);
        return this.selectList(queryWrapper);
    }
    
    default List<McpToolEntity> getMcpList(List<String> idList) {
        if (CollUtil.isNotEmpty(idList)) {
            QueryWrapper<McpToolEntity> wrapper = new QueryWrapper<>();
            wrapper.lambda().in(McpToolEntity::getMcpId, idList);
            return this.selectList(wrapper);
        }
        return new ArrayList<>();
    }
    
    default List<McpToolEntity> getIdList(List<String> idList) {
        if (CollUtil.isNotEmpty(idList)) {
            QueryWrapper<McpToolEntity> wrapper = new QueryWrapper<>();
            wrapper.lambda().in(McpToolEntity::getId, idList);
            return this.selectList(wrapper);
        }
        return new ArrayList<>();
    }
    
    default McpToolEntity getInfo(String id) {
        QueryWrapper<McpToolEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(McpToolEntity::getId, id);
        return this.selectOne(wrapper);
    }
    
    default void create(McpToolEntity entity) {
        UserInfo userInfo = UserProvider.getUser();
        if (StringUtils.isEmpty(entity.getId())) {
            entity.setId(RandomUtil.uuId());
        }
        entity.setCreatorUserId(userInfo.getUserId());
        entity.setCreatorTime(new Date());
        this.insertOrUpdate(entity);
    }
    
}
