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

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.DefaultModelEntity;
import com.kingcmaioa.util.UserProvider;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 默认模型
 *
 */
@Mapper
public interface DefaultModelMapper extends SuperMapper<DefaultModelEntity> {
    
    default List<DefaultModelEntity> getList(Page page) {
        QueryWrapper<DefaultModelEntity> queryWrapper = new QueryWrapper<>();
        String keyword = page.getKeyword();
        if (StringUtils.isNotEmpty(keyword)) {
            queryWrapper.lambda().like(DefaultModelEntity::getFullName, keyword);
        }
        return this.selectList(queryWrapper);
    }
    
    default List<DefaultModelEntity> getList() {
        Page page = new Page();
        return getList(page);
    }
    
    default List<DefaultModelEntity> getModelIdList(List<String> modelIdList) {
        if (modelIdList.isEmpty()) {
            return new ArrayList<>();
        }
        QueryWrapper<DefaultModelEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().select(DefaultModelEntity::getId);
        queryWrapper.lambda().in(DefaultModelEntity::getModelId, modelIdList);
        return this.selectList(queryWrapper);
    }
    
    default DefaultModelEntity getInfo(String id) {
        if (StringUtils.isEmpty(id)) {
            return null;
        }
        QueryWrapper<DefaultModelEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .and(t -> t.like(DefaultModelEntity::getId, id).or().like(DefaultModelEntity::getCode, id));
        return this.selectOne(queryWrapper);
    }
    
    default void update(String id, DefaultModelEntity entity) {
        UserInfo userInfo = UserProvider.getUser();
        UpdateWrapper<DefaultModelEntity> wrapper = new UpdateWrapper<>();
        wrapper.lambda().set(DefaultModelEntity::getModelId, entity.getModelId());
        wrapper.lambda().set(DefaultModelEntity::getSupplierId, entity.getSupplierId());
        wrapper.lambda().set(DefaultModelEntity::getConfigJson, entity.getConfigJson());
        wrapper.lambda().set(DefaultModelEntity::getLastModifyUserId, userInfo.getUserId());
        wrapper.lambda().set(DefaultModelEntity::getLastModifyTime, new Date());
        wrapper.lambda().eq(DefaultModelEntity::getId, id);
        this.update(wrapper);
    }
    
}
