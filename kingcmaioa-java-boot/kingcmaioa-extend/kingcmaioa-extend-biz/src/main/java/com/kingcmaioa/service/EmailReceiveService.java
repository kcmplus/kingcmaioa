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
package com.kingcmaioa.service;

import com.kingcmaioa.base.PaginationTime;
import com.kingcmaioa.base.entity.EmailConfigEntity;
import com.kingcmaioa.base.entity.EmailReceiveEntity;
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.EmailSendEntity;
import com.kingcmaioa.exception.DataException;

import java.util.List;

/**
 * 邮件接收
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-09-26 上午9:18
 */
public interface EmailReceiveService extends SuperService<EmailReceiveEntity> {
    
    /**
     * 列表（收件箱）
     *
     * @param paginationTime 分页条件
     */
    List<EmailReceiveEntity> getReceiveList(PaginationTime paginationTime);
    
    /**
     * 列表（收件箱） 门户专用
     *
     */
    List<EmailReceiveEntity> getDashboardReceiveList();
    
    /**
     * 列表（星标件）
     *
     * @param paginationTime 分页条件
     */
    List<EmailReceiveEntity> getStarredList(PaginationTime paginationTime);
    
    /**
     * 列表（草稿箱）
     *
     * @param paginationTime 分页条件
     */
    List<EmailSendEntity> getDraftList(PaginationTime paginationTime);
    
    /**
     * 列表（已发送）
     *
     * @param paginationTime 分页条件
     */
    List<EmailSendEntity> getSentList(PaginationTime paginationTime);
    
    /**
     * 信息（配置）
     *
     */
    EmailConfigEntity getConfigInfo();
    
    /**
     * 信息（配置）
     *
     */
    EmailConfigEntity getConfigInfo(String userId);
    
    /**
     * 信息（收件/发件）
     *
     * @param id 主键值
     */
    Object getInfo(String id);
    
    /**
     * 删除邮件（发、收）
     *
     * @param id 主键值
     */
    boolean delete(String id);
    
    /**
     * 存草稿
     *
     * @param entity 实体对象
     */
    void saveDraft(EmailSendEntity entity);
    
    /**
     * 收邮件设置 已读/未读
     *
     */
    boolean receiveRead(String id, int isRead);
    
    /**
     * 收邮件 星标邮件/取消星标
     *
     */
    boolean receiveStarred(String id, int isStarred);
    
    /**
     * 保存邮箱配置
     *
     */
    void saveConfig(EmailConfigEntity configEntity) throws DataException;
    
    /**
     * 发邮件
     *
     * @param entity     实体对象
     * @param mailConfig 邮件配置
     */
    int saveSent(EmailSendEntity entity, EmailConfigEntity mailConfig);
    
    /**
     * 收邮件
     *
     * @param mailConfig 邮件配置
     */
    int receive(EmailConfigEntity mailConfig);
}
