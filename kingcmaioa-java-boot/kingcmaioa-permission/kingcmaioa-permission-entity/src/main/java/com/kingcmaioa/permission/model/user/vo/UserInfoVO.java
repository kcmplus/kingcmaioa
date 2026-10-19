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

import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/12 15:31
 */
@Data
public class UserInfoVO {
    
    @Schema(description = "id")
    private String id;
    
    @Schema(description = "账户")
    private String account;
    
    @Schema(description = "户名")
    private String realName;
    
    @Schema(description = "部门id")
    private String organizeId;
    
    @Schema(description = "组织id树")
    private List<LinkedList<String>> organizeIdTree;
    
    @Schema(description = "主管id")
    private String managerId;
    
    @Schema(description = "岗位id")
    private String positionId;
    
    @Schema(description = "角色id")
    private String roleId;
    
    @Schema(description = "备注")
    private String description;
    
    @Schema(description = "性别")
    private String gender;
    
    @Schema(description = "民族")
    private String nation;
    
    @Schema(description = "籍贯")
    private String nativePlace;
    
    @Schema(description = "入职时间")
    private Long entryDate;
    
    @Schema(description = "证件类型")
    private String certificatesType;
    
    @Schema(description = "证件号码")
    private String certificatesNumber;
    
    @Schema(description = "学历")
    private String education;
    
    @Schema(description = "出生年月")
    private Long birthday;
    
    @Schema(description = "办公电话")
    private String telePhone;
    
    @Schema(description = "办公座机")
    private String landline;
    
    @Schema(description = "手机号码")
    private String mobilePhone;
    
    @Schema(description = "电子邮箱")
    private String email;
    
    @Schema(description = "紧急联系人")
    private String urgentContacts;
    
    @Schema(description = "紧急联系人电话")
    private String urgentTelePhone;
    
    @Schema(description = "通信地址")
    private String postalAddress;
    
    @Schema(description = "用户头像")
    private String headIcon;
    
    @Schema(description = "状态")
    private Integer enabledMark;
    
    @Schema(description = "排序")
    private Long sortCode;
    
    @Schema(description = "分组id")
    private String groupId;
    
    @Schema(description = "职级")
    private String ranks;
    
}
