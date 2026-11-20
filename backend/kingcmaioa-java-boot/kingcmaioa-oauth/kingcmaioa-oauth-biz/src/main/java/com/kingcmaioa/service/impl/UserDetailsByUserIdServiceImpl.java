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
package com.kingcmaioa.service.impl;

import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.constant.DbSensitiveConstant;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.consts.AuthConsts;
import com.kingcmaioa.exception.LoginException;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.service.UserDetailService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 使用用户ID获取用户信息
 */
@Service(AuthConsts.USERDETAIL_USER_ID)
@RequiredArgsConstructor
public class UserDetailsByUserIdServiceImpl implements UserDetailService {
    
    private static final Integer ORDER = 1;
    
    private final UserService userApi;
    
    @Override
    public UserEntity loadUserEntity(UserInfo userInfo) throws LoginException {
        UserEntity userEntity = userApi.getInfo(userInfo.getUserId());
        if (userEntity == null || !DbSensitiveConstant.matchPrintSensitive()) {
            throw new LoginException(MsgCode.LOG101.get());
        }
        return userEntity;
    }
    
    @Override
    public int getOrder() {
        return ORDER;
    }
    
}
