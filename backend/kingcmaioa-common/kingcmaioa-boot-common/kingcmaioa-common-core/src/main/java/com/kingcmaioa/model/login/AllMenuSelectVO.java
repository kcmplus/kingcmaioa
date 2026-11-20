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
package com.kingcmaioa.model.login;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
public class AllMenuSelectVO {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "名称")
    private String fullName;
    
    @Schema(description = "菜单编码")
    private String enCode;
    
    @Schema(description = "父主键")
    private String parentId;
    
    @Schema(description = "图标")
    private String icon;
    
    @Schema(description = "是否有下级菜单")
    private Boolean hasChildren;
    
    @Schema(description = "菜单地址")
    private String urlAddress;
    
    @Schema(description = "页面地址")
    private String pageAddress;
    
    @Schema(description = "链接目标")
    private String linkTarget;
    
    @Schema(description = "下级菜单列表")
    private List<AllMenuSelectVO> children;
    
    @Schema(description = "菜单分类【1-类别、2-页面】")
    private Integer type;
    
    private String propertyJson;
    
    private Long sortCode;
    
    private String systemId;
    
    private Boolean isData;
}
