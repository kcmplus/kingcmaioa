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
package com.kingcmaioa.model.email;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class EmailCofigInfoVO {
    
    @Schema(description = "账户")
    private String account;
    
    @Schema(description = "密码")
    private String password;
    
    @Schema(description = "POP3服务")
    private String pop3Host;
    
    @Schema(description = "POP3端口")
    private Integer pop3Port;
    
    @Schema(description = "发件人名称")
    private String senderName;
    
    @Schema(description = "SMTP服务")
    private String smtpHost;
    
    @Schema(description = "SMTP端口")
    private Integer smtpPort;
    
    @Schema(description = "创建时间")
    private long creatorTime;
    
    @Schema(description = "是否开户SSL登录(1-是,0否)")
    private Integer emailSsl;
}
