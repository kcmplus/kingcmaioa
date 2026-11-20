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

import cn.hutool.core.collection.CollUtil;
import com.kingcmaioa.base.entity.DataInterfaceUserEntity;
import com.kingcmaioa.base.mapper.DataInterfaceUserMapper;
import com.kingcmaioa.base.model.interfaceoauth.InterfaceUserForm;
import com.kingcmaioa.base.service.DataInterfaceUserService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.permission.entity.UserExtraEntity;
import com.kingcmaioa.permission.service.UserExtraService;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.AuthUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.4.7
 * @copyright 高玥贸易有限公司
 * @date 2024/9/20 9:22
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class DataInterfaceUserServiceImpl extends SuperServiceImpl<DataInterfaceUserMapper, DataInterfaceUserEntity>
        implements DataInterfaceUserService {
    
    protected final UserService userApi;
    
    protected final UserExtraService userExtraApi;
    
    @Override
    public void saveUserList(InterfaceUserForm interfaceUserForm) {
        this.baseMapper.saveUserList(interfaceUserForm);
    }
    
    @Override
    public List<DataInterfaceUserEntity> select(String oauthId) {
        return this.baseMapper.select(oauthId);
    }
    
    @Override
    public String getInterfaceUserToken(String tenantId, String oauthId, String appSecret) {
        if (StringUtil.isEmpty(appSecret)) {
            throw new DataException(MsgCode.SYS125.get());
        }
        UserExtraEntity entity = userExtraApi.getUserExtraByAppSecret(appSecret);
        if (entity == null) {
            throw new DataException(MsgCode.SYS125.get());
        }
        List<DataInterfaceUserEntity> select = this.select(oauthId);
        // 为空不判断，不为空就要验证
        if (CollUtil.isNotEmpty(select) && !select.stream()
                .map(DataInterfaceUserEntity::getUserId)
                .collect(Collectors.toList())
                .contains(entity.getUserId())) {
            throw new DataException(MsgCode.FA021.get());
        }
        return AuthUtil.loginTempUser(entity.getUserId(), tenantId, true);
    }
}
