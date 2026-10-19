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
package com.kingcmaioa.permission.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.permission.entity.UserExtraEntity;
import com.kingcmaioa.permission.model.user.UserPropJsonModel;
import com.kingcmaioa.util.JsonUtil;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserExtraMapper extends SuperMapper<UserExtraEntity> {
    
    /**
     * 根据用户id获取用户额外数据
     *
     * @param userId 用户id
     * @return 返回用户额外数据
     */
    default UserExtraEntity getUserExtraByUserId(String userId) {
        LambdaQueryWrapper<UserExtraEntity> userExtraEntityLambdaQueryWrapper = new LambdaQueryWrapper<>();
        userExtraEntityLambdaQueryWrapper.eq(UserExtraEntity::getUserId, userId);
        return this.selectOne(userExtraEntityLambdaQueryWrapper);
    }
    
    default UserExtraEntity updateUserExtra(UserExtraEntity userExtraEntity) {
        this.insertOrUpdate(userExtraEntity);
        return this.selectById(userExtraEntity.getId());
    }
    
    default Boolean deleteUserExtraByUserId(String userId) {
        LambdaQueryWrapper<UserExtraEntity> userExtraEntityLambdaQueryWrapper = new LambdaQueryWrapper<>();
        userExtraEntityLambdaQueryWrapper.eq(UserExtraEntity::getUserId, userId);
        UserExtraEntity userExtraEntity = this.selectOne(userExtraEntityLambdaQueryWrapper);
        if (userExtraEntity.getId() != null) {
            int i = this.deleteById(userExtraEntity.getId());
            return i > 0;
        }
        return true;
    }
    
    /**
     * 根据用户秘钥获取用户额外数据
     */
    default UserExtraEntity getUserExtraByAppSecret(String appSecret) {
        LambdaQueryWrapper<UserExtraEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(UserExtraEntity::getPropertyJson, appSecret);
        List<UserExtraEntity> list = this.selectList(wrapper);
        for (UserExtraEntity entity : list) {
            UserPropJsonModel model = JsonUtil.getJsonToBean(entity.getPropertyJson(), UserPropJsonModel.class);
            if (appSecret.equals(model.getAppSecret())) {
                return entity;
            }
        }
        return null;
    }
}
