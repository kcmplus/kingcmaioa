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
package com.kingcmaioa.flowable.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.flowable.entity.DelegateInfoEntity;
import com.kingcmaioa.flowable.model.delegate.DelegateListVO;
import com.kingcmaioa.flowable.model.delegate.DelegatePagination;

import java.util.List;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/9/2 13:40
 */
public interface DelegateInfoService extends SuperService<DelegateInfoEntity> {
    
    /**
     * 列表
     *
     * @param pagination 分页参数
     */
    List<DelegateListVO> getList(DelegatePagination pagination);
    
    /**
     * 列表
     *
     * @param delegateIds 委托主键集合
     */
    List<DelegateInfoEntity> getList(List<String> delegateIds);
    
    /**
     * 列表
     *
     * @param delegateId 委托主键
     */
    List<DelegateInfoEntity> getList(String delegateId);
    
    /**
     * 获取列表
     *
     * @param toUserId 被委托人/代理人id
     */
    List<DelegateInfoEntity> getByToUserId(String toUserId);
    
    /**
     * 获取列表
     *
     * @param toUserIds 被委托人/代理人id
     */
    List<DelegateInfoEntity> getByToUserIds(List<String> toUserIds);
    
    /**
     * 删除
     *
     * @param delegateId 委托主键
     */
    void delete(String delegateId);
}
