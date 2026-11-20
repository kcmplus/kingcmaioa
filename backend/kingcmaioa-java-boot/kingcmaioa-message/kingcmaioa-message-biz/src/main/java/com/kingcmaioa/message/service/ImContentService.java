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

import com.kingcmaioa.base.PageModel;
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.message.entity.ImContentEntity;
import com.kingcmaioa.message.model.ImUnreadNumModel;

import java.util.List;

/**
 * 聊天内容
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
public interface ImContentService extends SuperService<ImContentEntity> {
    
    /**
     * 获取消息列表
     *
     * @param sendUserId    发送者
     * @param receiveUserId 接收者
     */
    List<ImContentEntity> getMessageList(String sendUserId, String receiveUserId, PageModel pageModel);
    
    /**
     * 获取未读消息
     *
     * @param receiveUserId 接收者
     */
    List<ImUnreadNumModel> getUnreadList(String receiveUserId);
    
    /**
     * 获取未读消息
     *
     * @param receiveUserId 接收者
     */
    int getUnreadCount(String sendUserId, String receiveUserId);
    
    /**
     * 发送消息
     *
     * @param sendUserId    发送者
     * @param receiveUserId 接收者
     * @param message       消息内容
     * @param messageType   消息类型
     */
    String sendMessage(String sendUserId, String receiveUserId, String message, String messageType);
    
    /**
     * 已读消息
     *
     * @param sendUserId    发送者
     * @param receiveUserId 接收者
     * @return
     */
    List<ImContentEntity> readMessage(String sendUserId, String receiveUserId);
    
    /**
     * 删除聊天记录
     *
     */
    boolean deleteChatRecord(String sendUserId, String receiveUserId);
    
}
