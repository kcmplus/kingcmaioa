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

import java.util.List;

/**
 * 用户
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-07-08
 */
@Data
@Schema(description = "常用模型")
public class AppUsersVO {
    
    @Schema(description = "用户id")
    private String userId;
    
    @Schema(description = "用户账号")
    private String userAccount;
    
    @Schema(description = "用户姓名")
    private String userName;
    
    @Schema(description = "用户头像")
    private String headIcon;
    
    @Schema(description = "组织主键")
    private String organizeId;
    
    @Schema(description = "组织名称")
    private String organizeName;
    
    @Schema(description = "角色主键")
    private String roleId;
    
    @Schema(description = "角色名称")
    private String roleName;
    
    @Schema(description = "性别")
    private String gender;
    
    @Schema(description = "岗位")
    private List<AppPositionVO> positionIds;
    
    @Schema(description = "生日")
    private Long birthday;
    
    @Schema(description = "手机")
    private String mobilePhone;
    
    @Schema(description = "邮箱")
    private String email;
    
    @Schema(description = "直属主管")
    private String manager;
    
}
