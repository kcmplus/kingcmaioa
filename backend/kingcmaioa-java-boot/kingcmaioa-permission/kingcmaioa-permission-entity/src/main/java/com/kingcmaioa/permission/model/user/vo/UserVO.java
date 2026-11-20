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
package com.kingcmaioa.permission.model.user.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class UserVO {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "账号")
    private String account;
    
    @Schema(description = "姓名")
    private String realName;
    
    @Schema(description = "姓名/账号")
    private String fullName;
    
    @Schema(description = "手机")
    private String mobilePhone;
    
    @Schema(description = "邮箱")
    private String email;
    
    @Schema(description = "部门")
    private String organize;
    
    @Schema(description = "头像")
    private String headIcon;
    
    @Schema(description = "所属岗位")
    private String position;
}
