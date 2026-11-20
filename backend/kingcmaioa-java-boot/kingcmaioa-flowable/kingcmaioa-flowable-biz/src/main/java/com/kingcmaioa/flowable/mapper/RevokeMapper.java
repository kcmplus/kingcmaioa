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
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.flowable.entity.RevokeEntity;
import com.kingcmaioa.util.UserProvider;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/8/24 13:39
 */
@Mapper
public interface RevokeMapper extends SuperMapper<RevokeEntity> {
    
    default RevokeEntity getRevokeTask(String revokeTaskId) {
        QueryWrapper<RevokeEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RevokeEntity::getRevokeTaskId, revokeTaskId);
        return this.selectOne(queryWrapper);
    }
    
    default Boolean checkExist(String taskId) {
        QueryWrapper<RevokeEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RevokeEntity::getTaskId, taskId).isNull(RevokeEntity::getDeleteMark);
        return this.selectCount(queryWrapper) == 0;
    }
    
    default void deleteRevoke(String revokeTaskId) {
        RevokeEntity revokeEntity = this.getRevokeTask(revokeTaskId);
        if (null != revokeEntity) {
            revokeEntity.setDeleteMark(-1);
            revokeEntity.setDeleteTime(new Date());
            revokeEntity.setDeleteUserId(UserProvider.getLoginUserId());
            this.updateById(revokeEntity);
        }
    }
    
    default List<String> getByTaskId(List<String> ids) {
        if (CollUtil.isEmpty(ids)) {
            return new ArrayList<>();
        }
        QueryWrapper<RevokeEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().in(RevokeEntity::getTaskId, ids);
        List<RevokeEntity> list = this.selectList(wrapper);
        return list.stream().map(RevokeEntity::getRevokeTaskId).collect(Collectors.toList());
    }
}
