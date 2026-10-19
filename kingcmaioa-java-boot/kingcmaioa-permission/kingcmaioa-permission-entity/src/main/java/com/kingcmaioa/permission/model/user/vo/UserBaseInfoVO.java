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
import com.kingcmaioa.message.model.websocket.UserOnLineModelVo;
import lombok.Data;

import java.util.List;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/12 15:31
 */
@Data
public class UserBaseInfoVO {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "账户")
    private String account;
    
    @Schema(description = "户名")
    private String realName;
    
    @Schema(description = "部门")
    private String organize;
    
    @Schema(description = "公司名称")
    private String company;
    
    @Schema(description = "岗位")
    private String position;
    
    @Schema(description = "主管")
    private String manager;
    
    @Schema(description = "角色")
    private String roleId;
    
    @Schema(description = "注册时间")
    private Long creatorTime;
    
    @Schema(description = "上次登录时间")
    private Long prevLogTime;
    
    @Schema(description = "自我介绍")
    private String signature;
    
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
    private String avatar;
    
    @Schema(description = "主题")
    private String theme;
    
    @Schema(description = "语言")
    private String language;
    
    @Schema(description = "职级")
    private String ranks;
    
    @Schema(description = "是否多租户")
    private Boolean isTenant = false;
    
    @Schema(description = "多租户信息")
    private Object currentTenantInfo;
    
    @Schema(description = "外观设置")
    private String preferenceJson;
    
    @Schema(description = "扩展属性")
    private String propertyJson;
    
    @Schema(description = "网页端登录列表")
    private List<UserOnLineModelVo> pcOnlineModelList;
    
    @Schema(description = "app端登录列表")
    private List<UserOnLineModelVo> appOnlineModelList;
    
}
