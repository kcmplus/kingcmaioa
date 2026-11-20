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
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EmailCheckForm {
    
    @NotBlank(message = "必填")
    @Schema(description = "POP3端口")
    private String pop3Port;
    
    @Schema(description = "ssl登录")
    private String emailSsl;
    
    @NotBlank(message = "必填")
    @Schema(description = "邮箱地址")
    private String account;
    
    @NotBlank(message = "必填")
    @Schema(description = "POP3服务")
    private String pop3Host;
    
    @NotBlank(message = "必填")
    @Schema(description = "邮箱密码")
    private String password;
    
    @NotBlank(message = "必填")
    @Schema(description = "SMTP服务")
    private String smtpHost;
    
    @NotBlank(message = "必填")
    @Schema(description = "SMTP端口")
    private String smtpPort;
    
    @NotBlank(message = "必填")
    @Schema(description = "显示名称")
    private String senderName;
    
}
