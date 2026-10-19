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
package com.kingcmaioa.model;

import com.kingcmaioa.consts.LoginTicketStatus;
import lombok.Data;
import lombok.NonNull;
import lombok.experimental.Accessors;

/**
 * 轮询登录模型
 */
@Data
@Accessors(chain = true)
public class LoginTicketModel {
    
    /**
     * 状态
     *
     * @see LoginTicketStatus
     */
    @NonNull
    private int status = LoginTicketStatus.UN_LOGIN.getStatus();
    
    /**
     * 额外的值, 登录Token、第三方登录的ID
     */
    private String value;
    
    /**
     * 前端主题
     */
    private String theme;
    
    /**
     * 票据有效期, 时间戳
     */
    private Long ticketTimeout;
    
}
