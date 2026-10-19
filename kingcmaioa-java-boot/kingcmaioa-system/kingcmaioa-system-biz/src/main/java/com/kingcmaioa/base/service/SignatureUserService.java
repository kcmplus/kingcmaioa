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

import com.kingcmaioa.base.entity.SignatureUserEntity;

import java.util.List;

/**
 * 电子签章
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 * @date 2023/09/28
 */
public interface SignatureUserService extends SuperService<SignatureUserEntity> {
    
    /**
     * 列表
     *
     */
    List<SignatureUserEntity> getList(List<String> signatureId, List<String> userId);
    
    /**
     * 列表
     *
     */
    List<SignatureUserEntity> getList(String signatureId);
    
    /**
     * 通过userId获取列表
     *
     */
    List<SignatureUserEntity> getListByUserId(String userId);
    
    /**
     * 创建
     *
     * @param entity 实体对象
     */
    void create(SignatureUserEntity entity);
    
    /**
     * 删除
     *
     */
    void delete(String signatureId);
}
