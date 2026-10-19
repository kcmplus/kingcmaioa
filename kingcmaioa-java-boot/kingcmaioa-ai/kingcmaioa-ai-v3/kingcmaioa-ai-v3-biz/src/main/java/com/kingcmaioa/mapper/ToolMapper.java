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
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.ToolEntity;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.List;

/**
 * 工具
 *
 */
@Mapper
public interface ToolMapper extends SuperMapper<ToolEntity> {
    
    default List<ToolEntity> getList(Page page) {
        QueryWrapper<ToolEntity> queryWrapper = new QueryWrapper<>();
        String keyword = page.getKeyword();
        if (StringUtils.isNotEmpty(keyword)) {
            queryWrapper.lambda().like(ToolEntity::getFullName, keyword);
        }
        queryWrapper.lambda().orderByDesc(ToolEntity::getCreatorTime);
        return this.selectList(queryWrapper);
    }
    
    default List<ToolEntity> getIdList(List<String> idList) {
        if (CollUtil.isNotEmpty(idList)) {
            QueryWrapper<ToolEntity> wrapper = new QueryWrapper<>();
            wrapper.lambda().in(ToolEntity::getId, idList);
            return this.selectList(wrapper);
        }
        return new ArrayList<>();
    }
    
    default ToolEntity getInfo(String id) {
        QueryWrapper<ToolEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(ToolEntity::getId, id);
        return this.selectOne(wrapper);
    }
    
}
