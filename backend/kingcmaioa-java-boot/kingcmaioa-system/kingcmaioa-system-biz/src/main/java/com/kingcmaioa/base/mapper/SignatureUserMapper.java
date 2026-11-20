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

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.entity.SignatureUserEntity;
import com.kingcmaioa.util.RandomUtil;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 电子签章
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 * @date 2023/09/28
 */
@Mapper
public interface SignatureUserMapper extends SuperMapper<SignatureUserEntity> {
    
    default List<SignatureUserEntity> getList(List<String> signatureId, List<String> userId) {
        QueryWrapper<SignatureUserEntity> queryWrapper = new QueryWrapper<>();
        if (ObjectUtil.isNotEmpty(signatureId)) {
            queryWrapper.lambda().in(SignatureUserEntity::getSignatureId, signatureId);
        }
        if (ObjectUtil.isNotEmpty(userId)) {
            queryWrapper.lambda().in(SignatureUserEntity::getUserId, userId);
        }
        return this.selectList(queryWrapper);
    }
    
    default List<SignatureUserEntity> getList(String signatureId) {
        QueryWrapper<SignatureUserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SignatureUserEntity::getSignatureId, signatureId);
        return this.selectList(queryWrapper);
    }
    
    default List<SignatureUserEntity> getListByUserId(String userId) {
        QueryWrapper<SignatureUserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SignatureUserEntity::getUserId, userId);
        return this.selectList(queryWrapper);
    }
    
    default void create(SignatureUserEntity entity) {
        entity.setId(RandomUtil.uuId());
        this.insert(entity);
    }
    
    default void delete(String signatureId) {
        QueryWrapper<SignatureUserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SignatureUserEntity::getSignatureId, signatureId);
        this.deleteByIds(this.selectList(queryWrapper));
    }
}
