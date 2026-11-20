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
 * @date 2024/3/12 15:31
 */
@Data
@Schema(description = "常用模型")
public class AppUserInfoVO {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "户名")
    private String realName;
    
    @Schema(description = "部门名称")
    private String organizeName;
    
    @Schema(description = "账号")
    private String account;
    
    @Schema(description = "岗位名称")
    private String positionName;
    
    @Schema(description = "办公电话")
    private String telePhone;
    
    @Schema(description = "办公座机")
    private String landline;
    
    @Schema(description = "手机号码")
    private String mobilePhone;
    
    @Schema(description = "用户头像")
    private String headIcon;
    
    @Schema(description = "邮箱")
    private String email;
}
