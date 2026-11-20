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

import java.util.Date;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/12 15:31
 */
@Data
public class UserListVO {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "账号")
    private String account;
    
    @Schema(description = "姓名")
    private String realName;
    
    @Schema(description = "姓名/账号")
    private String fullName;
    
    @Schema(description = "性别")
    private String gender;
    
    @Schema(description = "手机")
    private String mobilePhone;
    
    @Schema(description = "邮箱")
    private String email;
    
    @Schema(description = "部门")
    private String organize;
    
    @Schema(description = "说明")
    private String description;
    
    @Schema(description = "状态")
    private Integer enabledMark;
    
    @Schema(description = "添加时间", example = "1")
    private Long creatorTime;
    
    @Schema(description = "排序")
    private Long sortCode;
    
    @Schema(description = "锁定标志")
    private Integer lockMark;
    
    @Schema(description = "交接状态")
    private Integer handoverMark;
    
    private Integer isAdministrator;
    
    @Schema(description = "头像")
    private String headIcon;
    
    private Date unlockTime;
    
    @Schema(description = "所属岗位")
    private String position;
    
    @Schema(description = "责任人0-否，1-是")
    private Integer isDutyUser = 0;
    
    @Schema(description = "关联主键")
    private String maxRelationId;
}
