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
package com.kingcmaioa.permission.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.permission.entity.UserExtraEntity;

public interface UserExtraService extends SuperService<UserExtraEntity> {
    
    /**
     * 用户扩展属性
     *
     * @param userId 用户id
     * @return 用户拓展属性
     */
    UserExtraEntity getUserExtraByUserId(String userId);
    
    /**
     * 根据密钥获取记录
     *
     * @param appSecret 用户密钥
     */
    UserExtraEntity getUserExtraByAppSecret(String appSecret);
    
    /**
     * 更新或新增用户额外信息
     */
    UserExtraEntity updateUserExtra(UserExtraEntity userExtraEntity);
    
    /**
     * 根据用户id删除用户额外信息
     *
     * @param userId 用户id
     * @return 返回删除结果
     */
    Boolean deleteUserExtraByUserId(String userId);
    
    /**
     * 获取用户秘钥
     *
     * @param userId 用户id
     */
    String getAppSecret(String userId);
    
    /**
     * 生成用户秘钥
     *
     * @param userId 用户id
     */
    String saveAppSecret(String userId);
    
}
