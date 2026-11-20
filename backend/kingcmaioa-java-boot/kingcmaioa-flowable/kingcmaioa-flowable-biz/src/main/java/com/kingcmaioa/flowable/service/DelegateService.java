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
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.DelegateEntity;
import com.kingcmaioa.flowable.entity.DelegateInfoEntity;
import com.kingcmaioa.flowable.model.candidates.CandidateUserVo;
import com.kingcmaioa.flowable.model.delegate.DelegateCrForm;
import com.kingcmaioa.flowable.model.delegate.DelegateListVO;
import com.kingcmaioa.flowable.model.delegate.DelegatePagination;
import com.kingcmaioa.flowable.model.delegate.DelegateUpForm;

import java.util.List;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/5/13 16:55
 */
public interface DelegateService extends SuperService<DelegateEntity> {
    
    /**
     * 列表
     *
     * @param pagination 分页参数
     */
    List<DelegateListVO> getList(DelegatePagination pagination);
    
    /**
     * 列表
     */
    List<DelegateEntity> getList();
    
    /**
     * 详情
     *
     * @param id 委托主键
     */
    DelegateEntity getInfo(String id);
    
    /**
     * 创建
     *
     * @param fo 参数
     */
    void create(DelegateCrForm fo);
    
    /**
     * 更新
     *
     * @param entity 实体
     * @param fo     参数
     */
    boolean update(DelegateEntity entity, DelegateUpForm fo);
    
    /**
     * 委托结束
     *
     * @param id     主键
     * @param entity 实体
     */
    boolean updateStop(String id, DelegateEntity entity);
    
    /**
     * 删除
     *
     * @param entity 实体
     */
    void delete(DelegateEntity entity);
    
    /**
     * 获取被委托人/代理人
     *
     * @param userId 委托人
     * @param flowId 流程主键
     */
    List<String> getToUser(String userId, String flowId);
    
    /**
     * 根据 被委托人/代理人id 获取列表
     *
     * @param toUserId 被委托人/代理人id
     */
    List<DelegateEntity> getByToUserId(String toUserId);
    
    /**
     * 根据 被委托人/代理人id 获取列表
     *
     * @param toUserId 被委托人/代理人id
     * @param type     类型
     */
    List<DelegateEntity> getByToUserId(String toUserId, Integer type);
    
    /**
     * 获取委托人列表
     */
    ListVO<CandidateUserVo> getUserList(String templateId) throws WorkFlowException;
    
    /**
     * 根据条件查询相关委托信息
     *
     * @param fo 参数
     */
    List<DelegateEntity> selectSameParamAboutDelaget(DelegateCrForm fo);
    
    /**
     * 确认
     *
     * @param delegateInfo 委托信息
     */
    void notarize(DelegateInfoEntity delegateInfo);
}
