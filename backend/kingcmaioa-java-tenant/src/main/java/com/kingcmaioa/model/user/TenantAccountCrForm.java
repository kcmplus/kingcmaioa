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
package com.kingcmaioa.model.user;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotNull;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 9:47
 */
@Data
public class TenantAccountCrForm {

    @NotNull(message = "账号不能为空")
    @Schema(description ="账号")
    private String account;
    @NotNull(message = "姓名不能为空")
    @Schema(description ="姓名")
    private String realName;
    @NotNull(message = "性别不能为空")
    @Schema(description ="性别")
    private Integer gender;
    @Schema(description ="有效标志")
    private Integer enabledMark;
    @Schema(description ="描述")
    private String description;
    @NotNull(message = "手机号码不能为空")
    @Schema(description ="联系电话")
    private String mobilePhone;
    @NotNull(message = "密码不能为空")
    @Schema(description ="密码")
    private String password;
    @Schema(description ="排序")
    private Long sortCode;
}
