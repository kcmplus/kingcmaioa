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
import com.kingcmaioa.base.entity.SystemTopEntity;
import com.kingcmaioa.util.StringUtil;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 应用置顶Mapper
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.1.0
 * @copyright 高玥贸易有限公司
 * @date 2025-09-05
 */
@Mapper
public interface SystemTopMapper extends SuperMapper<SystemTopEntity> {
    
    /**
     * 通过用户、身份、类型查询列表
     *
     */
    default List<SystemTopEntity> getList(String userId, String type, String standId) {
        QueryWrapper<SystemTopEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SystemTopEntity::getUserId, userId);
        queryWrapper.lambda().eq(SystemTopEntity::getType, type);
        if (StringUtil.isEmpty(standId)) {
            queryWrapper.lambda().isNull(SystemTopEntity::getStandId);
        } else {
            queryWrapper.lambda().eq(SystemTopEntity::getStandId, standId);
        }
        queryWrapper.lambda().orderByDesc(SystemTopEntity::getCreatorTime);
        return this.selectList(queryWrapper);
    }
}
