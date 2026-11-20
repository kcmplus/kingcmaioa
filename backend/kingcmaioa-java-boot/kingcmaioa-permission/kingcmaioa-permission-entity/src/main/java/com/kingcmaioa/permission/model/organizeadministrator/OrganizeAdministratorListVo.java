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
package com.kingcmaioa.permission.model.organizeadministrator;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * 组织关系表模型
 *
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/5/30 9:23
 */
@Data
public class OrganizeAdministratorListVo implements Serializable {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "账号")
    private String account;
    
    @Schema(description = "真实姓名")
    private String realName;
    
    @Schema(description = "性别")
    private String gender;
    
    @Schema(description = "手机号")
    private String mobilePhone;
    
    @Schema(description = "组织id")
    private String organizeId;
    
    @Schema(description = "创建时间")
    private Long creatorTime;
    
    @Schema(description = "管理组")
    private String managerGroup;
    
}
