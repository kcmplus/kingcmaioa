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
package com.kingcmaioa.permission.model.rolerelaiton;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 角色关联列表vo：用户单用
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.0.0
 * @copyright 高玥贸易有限公司
 * @date 2025/3/6 9:19:26
 */
@Data
@Schema(description = "角色关联列表vo：用户单用")
public class RoleRelationUserVo {
    
    @Schema(description = "用户id")
    private String id;
    
    @Schema(description = "账号")
    private String account;
    
    @Schema(description = "名称")
    private String realName;
    
    @Schema(description = "性别")
    private String gender;
    
    @Schema(description = "手机号")
    private String mobilePhone;
    
    @Schema(description = "岗位")
    private String position;
    
    @Schema(description = "类型")
    private Integer enabledMark;
}
