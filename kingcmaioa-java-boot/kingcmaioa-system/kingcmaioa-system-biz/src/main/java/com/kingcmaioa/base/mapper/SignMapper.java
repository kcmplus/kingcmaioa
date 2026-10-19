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
import com.baomidou.mybatisplus.extension.toolkit.SqlHelper;
import com.kingcmaioa.permission.entity.SignEntity;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 个人签名
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 * @date 2023/09/28
 */
@Mapper
public interface SignMapper extends SuperMapper<SignEntity> {
    
    default List<SignEntity> getList() {
        QueryWrapper<SignEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(SignEntity::getCreatorUserId, UserProvider.getUser().getUserId())
                .orderByDesc(SignEntity::getCreatorTime);
        return this.selectList(queryWrapper);
    }
    
    default boolean create(SignEntity entity) {
        QueryWrapper<SignEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(SignEntity::getIsDefault, 1)
                .eq(SignEntity::getCreatorUserId, UserProvider.getUser().getUserId());
        SignEntity signEntity = this.selectOne(queryWrapper);
        if (entity.getIsDefault() == 0) {
            if (signEntity == null) {
                entity.setIsDefault(1);
            }
        } else {
            if (signEntity != null) {
                signEntity.setIsDefault(0);
                this.updateById(signEntity);
            }
        }
        entity.setId(RandomUtil.uuId());
        entity.setCreatorUserId(UserProvider.getUser().getUserId());
        return this.insertOrUpdate(entity);
    }
    
    default boolean updateDefault(String id) {
        QueryWrapper<SignEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(SignEntity::getIsDefault, 1)
                .eq(SignEntity::getCreatorUserId, UserProvider.getUser().getUserId());
        SignEntity signEntity = this.selectOne(queryWrapper);
        if (signEntity != null) {
            signEntity.setIsDefault(0);
            this.updateById(signEntity);
        }
        SignEntity entity = this.selectById(id);
        if (entity != null) {
            entity.setIsDefault(1);
            return SqlHelper.retBool(this.updateById(entity));
        }
        return false;
    }
    
    default SignEntity getDefaultByUserId(String id) {
        QueryWrapper<SignEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SignEntity::getIsDefault, 1).eq(SignEntity::getCreatorUserId, id);
        return this.selectOne(queryWrapper);
    }
    
}
