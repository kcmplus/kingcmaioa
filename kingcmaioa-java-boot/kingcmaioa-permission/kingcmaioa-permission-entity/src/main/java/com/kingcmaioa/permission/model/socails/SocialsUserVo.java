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
package com.kingcmaioa.permission.model.socails;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 第三方信息
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司
 * @date 2024/7/14 11:00:30
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "第三方信息")
public class SocialsUserVo {
    
    @Schema(description = "类型")
    private String enname;
    
    @Schema(description = "名称")
    private String name;
    
    @Schema(description = "描述")
    private String description;
    
    @Schema(description = "版本")
    private String since;
    
    @Schema(description = "logo")
    private String logo;
    
    @Schema(description = "官网api文档")
    private String apiDoc;
    
    @Schema(description = "是否首页展示")
    private boolean isLatest;
    
    @Schema(description = "图标")
    private String icon;
    
    @Schema(description = "绑定对象")
    private SocialsUserModel entity;
    
    @Schema(description = "获取登录地址")
    private String renderUrl;
}
