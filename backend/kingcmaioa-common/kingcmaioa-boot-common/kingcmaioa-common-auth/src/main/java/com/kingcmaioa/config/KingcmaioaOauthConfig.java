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
package com.kingcmaioa.config;

import lombok.Data;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 */
@Data
public class KingcmaioaOauthConfig {
    
    public static final String PREFIX = "oauth";
    
    /**
     * 开启单点登录, 需额外代码支持
     */
    private Boolean ssoEnabled = false;
    
    /**
     * 开启单点登录, (kingcmaioa单点)
     */
    private Boolean kingcmaioaSso = false;
    
    /**
     * 后端登录完整路径路径
     */
    private String loginPath;
    
    /**
     * 默认发起的登录协议
     */
    private String defaultSSO = "cas";
    
    /**
     * 轮询Ticket有效期, 秒
     */
    private long ticketTimeout = 60;
    
}
