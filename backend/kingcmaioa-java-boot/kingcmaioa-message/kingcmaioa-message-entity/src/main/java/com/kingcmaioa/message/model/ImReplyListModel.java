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
package com.kingcmaioa.message.model;

import lombok.Data;

import java.util.Date;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-05-31
 */
@Data
public class ImReplyListModel {
    
    /**
     * id
     */
    private String id;
    
    /**
     * 名称
     */
    private String realName;
    
    /**
     * 头像
     */
    private String headIcon;
    
    /**
     * 最新消息
     */
    private String latestMessage;
    
    /**
     * 最新时间
     */
    private Date latestDate;
    
    /**
     * 未读消息
     */
    private Integer unreadMessage;
    
    /**
     * 消息类型
     */
    private String messageType;
    
    /**
     * 账号
     */
    private String account;
    
    /**
     * UserId
     */
    private String userId;
    
    /**
     * sendDeleteMark
     */
    private String sendDeleteMark;
    
    /**
     * imreplySendDeleteMark
     */
    private String imreplySendDeleteMark;
    
    /**
     * deleteMark
     */
    private int deleteMark;
    
    private String deleteUserId;
    
    /**
     * 删除对话的人
     */
    private String imreplyDeleteUser;
}
