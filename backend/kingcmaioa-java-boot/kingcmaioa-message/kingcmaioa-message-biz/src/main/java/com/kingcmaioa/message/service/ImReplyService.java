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
package com.kingcmaioa.message.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.message.entity.ImReplyEntity;
import com.kingcmaioa.message.model.ImReplyListModel;

import java.util.List;

/**
 * 聊天会话
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-05-29
 */
public interface ImReplyService extends SuperService<ImReplyEntity> {
    
    /**
     * 获取消息会话列表
     *
     */
    List<ImReplyEntity> getList();
    
    /**
     * 保存聊天会话
     *
     */
    boolean saveImReply(ImReplyEntity entity);
    
    /**
     * 获取聊天会话列表
     *
     */
    List<ImReplyListModel> getImReplyList();
    
    /**
     * 移除聊天会话列表
     *
     */
    boolean relocation(String sendUserId, String receiveUserId);
    
}
