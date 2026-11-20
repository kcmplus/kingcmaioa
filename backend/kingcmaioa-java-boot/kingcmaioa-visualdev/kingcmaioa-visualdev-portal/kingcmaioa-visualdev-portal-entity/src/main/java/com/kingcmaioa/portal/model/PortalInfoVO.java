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
package com.kingcmaioa.portal.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 *
 *
 * @author 管理员/admin
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-10-21 14:23:30
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PortalInfoVO extends PortalCrForm {
    
    @Schema(description = "pc发布标识")
    Integer pcIsRelease;
    
    @Schema(description = "app发布标识")
    Integer appIsRelease;
    
    private String id;
    
    @Schema(description = "pc是否发布门户")
    private Integer pcPortalIsRelease;
    
    @Schema(description = "app是否发布门户")
    private Integer appPortalIsRelease;
    
    @Schema(description = "pc已发布菜单名称")
    private String pcReleaseName;
    
    @Schema(description = "app已发布菜单名称")
    private String appReleaseName;
    
    @Schema(description = "pc已发布门户名称")
    private String pcPortalReleaseName;
    
    @Schema(description = "app已发布门户名称")
    private String appPortalReleaseName;
    
    @Schema(description = "发布时勾选平台类型")
    private String platformRelease;
}
