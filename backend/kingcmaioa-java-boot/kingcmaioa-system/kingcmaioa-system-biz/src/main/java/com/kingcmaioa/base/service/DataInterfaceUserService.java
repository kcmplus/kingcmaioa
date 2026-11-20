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
package com.kingcmaioa.base.service;

import com.kingcmaioa.base.entity.DataInterfaceUserEntity;
import com.kingcmaioa.base.model.interfaceoauth.InterfaceUserForm;

import java.util.List;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.4.7
 * @copyright 高玥贸易有限公司
 * @date 2024/9/20 9:22
 */
public interface DataInterfaceUserService extends SuperService<DataInterfaceUserEntity> {
    
    /**
     * 授权用户
     *
     */
    void saveUserList(InterfaceUserForm interfaceUserForm);
    
    /**
     * 根据认证接口id查询授权用户列表
     *
     */
    List<DataInterfaceUserEntity> select(String oauthId);
    
    /**
     * 通过用户密钥获取用户token
     *
     */
    String getInterfaceUserToken(String tenantId, String oauthId, String userKey);
    
}
