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
package com.kingcmaioa.message.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.message.entity.UserDeviceEntity;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 消息模板（新） 版本： V3.2.0 版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>） 作者： KINGCMAIOA开发平台组 日期： 2022-08-18
 */
@Mapper
public interface UserDeviceMapper extends SuperMapper<UserDeviceEntity> {
    
    default UserDeviceEntity getInfoByUserId(String userId) {
        QueryWrapper<UserDeviceEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserDeviceEntity::getUserId, userId);
        return this.selectOne(queryWrapper);
    }
    
    default List<String> getCidList(String userId) {
        List<String> cidList = new ArrayList<>();
        QueryWrapper<UserDeviceEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserDeviceEntity::getUserId, userId);
        if (this.selectList(queryWrapper) != null && !this.selectList(queryWrapper).isEmpty()) {
            cidList = this.selectList(queryWrapper)
                    .stream()
                    .map(UserDeviceEntity::getClientId)
                    .distinct()
                    .collect(Collectors.toList());
        }
        return cidList;
    }
    
    default UserDeviceEntity getInfoByClientId(String clientId) {
        QueryWrapper<UserDeviceEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserDeviceEntity::getClientId, clientId);
        return this.selectOne(queryWrapper);
    }
}
