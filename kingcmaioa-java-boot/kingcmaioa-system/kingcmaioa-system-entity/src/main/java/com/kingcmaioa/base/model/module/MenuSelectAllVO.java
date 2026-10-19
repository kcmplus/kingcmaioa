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
package com.kingcmaioa.base.model.module;

import io.swagger.v3.oas.annotations.media.Schema;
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
public class MenuSelectAllVO {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "是否有下级菜单")
    private Boolean hasChildren;
    
    @Schema(description = "上级ID")
    private String parentId;
    
    @Schema(description = "状态")
    private Integer enabledMark;
    
    @Schema(description = "菜单名称")
    private String fullName;
    
    @Schema(description = " 图标")
    private String icon;
    
    @Schema(description = "链接地址")
    private String urlAddress;
    
    @Schema(description = "菜单类型", example = "1")
    private Integer type;
    
    @Schema(description = "下级菜单列表")
    private List<MenuSelectAllVO> children;
    
    private Long sortCode;
    
    @Schema(description = "配置")
    private String propertyJson;
    
    @Schema(description = "外链")
    private String linkTarget;
    
    @Schema(description = "编码")
    private String enCode;
    
    @Schema(description = "系统id")
    private String systemId;
    
    @Schema(description = "是否菜单")
    private Boolean hasModule;
    
    @Schema(description = "是否可选")
    private Boolean disabled;
}
