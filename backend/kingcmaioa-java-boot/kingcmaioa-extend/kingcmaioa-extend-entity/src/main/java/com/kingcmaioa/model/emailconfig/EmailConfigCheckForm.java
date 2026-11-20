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
package com.kingcmaioa.model.emailconfig;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 邮箱账户密码验证
 */
@Data
public class EmailConfigCheckForm {
    
    @Schema(description = "邮箱密码")
    private String password;
    
    @Schema(description = "显示名称")
    private String senderName;
    
    @Schema(description = "SMTP服务")
    private String smtpHost;
    
    @Schema(description = "POP3端口")
    private Integer pop3Port;
    
    @Schema(description = "主键id")
    private String id;
    
    @Schema(description = "SMTP端口")
    private Integer smtpPort;
    
    @Schema(description = "ssl登录")
    private Integer emailSsl;
    
    @Schema(description = "邮箱地址")
    private String account;
    
    @Schema(description = "POP3服务")
    private String pop3Host;
}
