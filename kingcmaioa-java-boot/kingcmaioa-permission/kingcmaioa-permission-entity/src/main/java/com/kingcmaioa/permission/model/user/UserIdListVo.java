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
package com.kingcmaioa.permission.model.user;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.permission.model.user.vo.UserBaseVO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-05-29
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class UserIdListVo extends UserBaseVO {
    
    /**
     * 前端协议字段，以后将改回realName
     */
    @Schema(description = "名称")
    private String fullName;
    
    @Schema(description = "头像")
    private String headIcon;
    
    @Schema(description = "性别")
    private String gender;
    
    @Schema(description = "手机号")
    private String mobilePhone;
    
    @Schema(description = "组织")
    private String organize;
    
    @Schema(description = "图标")
    private String icon;
    
    @Schema(description = "类型")
    private String type;
    
    @Schema(description = "组织id树")
    private List<String> organizeIds;
    
    @JsonIgnore
    @Schema(description = "类型")
    private Integer enabledMark;
    
    private Integer isAdministrator;
}
