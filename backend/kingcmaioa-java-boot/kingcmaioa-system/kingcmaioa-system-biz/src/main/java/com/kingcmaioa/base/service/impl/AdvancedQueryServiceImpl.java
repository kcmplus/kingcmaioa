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
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.AdvancedQueryEntity;
import com.kingcmaioa.base.mapper.AdvancedQueryMapper;
import com.kingcmaioa.base.service.AdvancedQueryService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.util.RandomUtil;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 *
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/5/30
 */
@Service
public class AdvancedQueryServiceImpl extends SuperServiceImpl<AdvancedQueryMapper, AdvancedQueryEntity>
        implements AdvancedQueryService {
    
    @Override
    public void create(AdvancedQueryEntity advancedQueryEntity) {
        String mainId = Optional.ofNullable(advancedQueryEntity.getId()).orElse(RandomUtil.uuId());
        advancedQueryEntity.setId(mainId);
        this.save(advancedQueryEntity);
    }
    
    @Override
    public AdvancedQueryEntity getInfo(String id, String userId) {
        QueryWrapper<AdvancedQueryEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AdvancedQueryEntity::getId, id).eq(AdvancedQueryEntity::getCreatorUserId, userId);
        return this.getOne(queryWrapper);
    }
    
    @Override
    public List<AdvancedQueryEntity> getList(String moduleId, UserInfo userInfo) {
        QueryWrapper<AdvancedQueryEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(AdvancedQueryEntity::getModuleId, moduleId)
                .eq(AdvancedQueryEntity::getCreatorUserId, userInfo.getUserId());
        return this.list(queryWrapper);
    }
    
}
