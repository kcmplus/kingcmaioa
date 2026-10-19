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
package com.kingcmaioa.permission.model.tenant;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 加入企业表单
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.0.0
 * @copyright 高玥贸易有限公司
 * @date 2025/9/22 15:55:55
 */
@Data
@Schema(description = "加入企业")
public class TenantJoinForm {
    
    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;
    
    @Schema(description = "企业名称")
    private String companyName;
    
    @Schema(description = "APP ID")
    @NotBlank(message = "APP ID不能为空")
    private String appId;
    
    @Schema(description = "应用名称")
    private String appName;
    
    @Schema(description = "您在该应用下的账号")
    @NotBlank(message = "您在该应用下的账号不能为空")
    private String account;
    
    @Schema(description = "您在该应用下的密码")
    @NotBlank(message = "您在该应用下的密码不能为空")
    private String password;
}
