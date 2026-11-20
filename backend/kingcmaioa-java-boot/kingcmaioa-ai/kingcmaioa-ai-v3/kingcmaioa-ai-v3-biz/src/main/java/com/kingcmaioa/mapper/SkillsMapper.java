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
import com.kingcmaioa.entity.SkillsEntity;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.List;

/**
 * SKILLS
 *
 */
@Mapper
public interface SkillsMapper extends SuperMapper<SkillsEntity> {
    
    default List<SkillsEntity> getList(Page page) {
        QueryWrapper<SkillsEntity> queryWrapper = new QueryWrapper<>();
        String keyword = page.getKeyword();
        if (StringUtils.isNotEmpty(keyword)) {
            queryWrapper.lambda().like(SkillsEntity::getFullName, keyword);
        }
        queryWrapper.lambda().orderByDesc(SkillsEntity::getCreatorTime);
        return this.selectList(queryWrapper);
    }
    
    default List<SkillsEntity> getIdList(List<String> idList) {
        if (CollUtil.isNotEmpty(idList)) {
            QueryWrapper<SkillsEntity> wrapper = new QueryWrapper<>();
            wrapper.lambda().in(SkillsEntity::getId, idList);
            return this.selectList(wrapper);
        }
        return new ArrayList<>();
    }
    
    default SkillsEntity getInfo(String id) {
        QueryWrapper<SkillsEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(SkillsEntity::getId, id);
        return this.selectOne(wrapper);
    }
    
}
