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
package com.kingcmaioa.message.util;

/**
 * 接收消息通道类型
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-07-10
 */
public class MessageChannelType {
    
    /**
     * 工作流
     */
    public static final String CHANNEL_WORKFLOW = "workFlow";
    
    /**
     * 连接上时推送未读消息
     */
    public static final String CHANNEL_INITMESSAGE = "initMessage";
    
    /**
     * 发送消息
     */
    public static final String CHANNEL_SENDMESSAGE = "sendMessage";
    
    /**
     * 在线推送提醒
     */
    public static final String CHANNEL_ONLINE = "Online";
    
    /**
     * 接受消息
     */
    public static final String CHANNEL_RECEIVEMESSAGE = "receiveMessage";
    
    /**
     * 关闭连接
     */
    public static final String CHANNEL_OFFLINE = "Offline";
    
    MessageChannelType() {
    }
    
}
