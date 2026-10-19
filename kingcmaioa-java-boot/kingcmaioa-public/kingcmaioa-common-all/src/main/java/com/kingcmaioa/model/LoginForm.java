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

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 8:49
 */
@Data
public class LoginForm {
    
    @Schema(description = "账号")
    private String account;
    
    @Schema(description = "密码")
    private String password;
    
    /**
     * 登录类型
     */
    @Schema(description = "登录类型")
    private String grantType;
    
    /**
     * 验证码标识
     */
    @Schema(description = "验证码标识")
    private String timestamp;
    
    /**
     * 来源类型
     */
    private String origin;
    
    /**
     * 验证码
     */
    @Schema(description = "验证码")
    private String code;
    
    public LoginForm() {
    }
    
    public LoginForm(String account, String password) {
        this.account = account;
        this.password = password;
    }
}
