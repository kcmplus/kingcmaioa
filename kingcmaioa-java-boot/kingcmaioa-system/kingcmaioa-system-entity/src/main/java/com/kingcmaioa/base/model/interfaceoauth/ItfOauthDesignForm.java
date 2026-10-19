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
package com.kingcmaioa.base.model.interfaceoauth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.Date;

/**
 * openApi 设计表单
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司
 * @date 2024/6/8 9:57
 */
@Data
public class ItfOauthDesignForm {
    
    @Schema(description = "应用id")
    @NotBlank(message = "appId不能为空")
    private String appId;
    
    @Schema(description = "应用名称")
    @NotBlank(message = "应用名称不能为空")
    private String appName;
    
    @Schema(description = "应用秘钥")
    @NotBlank(message = "appSecret不能为空")
    private String appSecret;
    
    @Schema(description = "验证签名")
    private Integer verifySignature;
    
    @Schema(description = "使用期限")
    private Date usefulLife;
    
    @Schema(description = "白名单")
    private String whiteList;
    
    @Schema(description = "黑名单")
    private String blackList;
    
    @Schema(description = "排序")
    private Long sortCode;
    
    @Schema(description = "状态")
    private Integer enabledMark;
    
    @Schema(description = "说明")
    private String description;
    
}
