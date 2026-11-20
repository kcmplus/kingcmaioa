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
package com.kingcmaioa.permission.service.impl;

import cn.hutool.core.util.RandomUtil;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.permission.entity.UserExtraEntity;
import com.kingcmaioa.permission.mapper.UserExtraMapper;
import com.kingcmaioa.permission.model.user.UserPropJsonModel;
import com.kingcmaioa.permission.service.UserExtraService;
import com.kingcmaioa.util.DesUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TenantHolder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserExtraServiceImpl extends SuperServiceImpl<UserExtraMapper, UserExtraEntity>
        implements UserExtraService {
    
    @Override
    public UserExtraEntity getUserExtraByUserId(String userId) {
        return this.baseMapper.getUserExtraByUserId(userId);
    }
    
    @Override
    public UserExtraEntity getUserExtraByAppSecret(String appSecret) {
        return this.baseMapper.getUserExtraByAppSecret(appSecret);
    }
    
    @Override
    public UserExtraEntity updateUserExtra(UserExtraEntity userExtraEntity) {
        return this.baseMapper.updateUserExtra(userExtraEntity);
    }
    
    @Override
    public Boolean deleteUserExtraByUserId(String userId) {
        return this.baseMapper.deleteUserExtraByUserId(userId);
    }
    
    @Override
    public String getAppSecret(String userId) {
        UserExtraEntity userExtra = this.baseMapper.getUserExtraByUserId(userId);
        if (userExtra != null && StringUtil.isNotEmpty(userExtra.getPropertyJson())) {
            UserPropJsonModel model = JsonUtil.getJsonToBean(userExtra.getPropertyJson(), UserPropJsonModel.class);
            return model.getAppSecret();
        }
        return "";
    }
    
    @Override
    public String saveAppSecret(String userId) {
        String appSecret = String.format("%s:%s:%s", Optional.ofNullable(TenantHolder.getDatasourceId()).orElse(""),
                userId, RandomUtil.randomNumbers(6));
        appSecret = DesUtil.aesOrDecode(appSecret, true, true);
        UserExtraEntity userExtra = this.baseMapper.getUserExtraByUserId(userId);
        UserPropJsonModel model = new UserPropJsonModel();
        if (userExtra != null) {
            if (StringUtil.isNotEmpty(userExtra.getPropertyJson())) {
                model = JsonUtil.getJsonToBean(userExtra.getPropertyJson(), UserPropJsonModel.class);
            }
        } else {
            userExtra = new UserExtraEntity();
            userExtra.setUserId(userId);
        }
        model.setAppSecret(appSecret);
        userExtra.setPropertyJson(JsonUtil.getObjectToString(model));
        this.baseMapper.updateUserExtra(userExtra);
        return appSecret;
    }
    
}
