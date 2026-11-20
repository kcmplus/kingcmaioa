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
package com.kingcmaioa.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * app常用数据
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-07-08
 */
@Data
@Schema(description = "常用模型")
public class AppDataListAllVO {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "是否有下级菜单")
    private Boolean hasChildren;
    
    @Schema(description = "菜单名称")
    private String fullName;
    
    @Schema(description = " 图标")
    private String icon;
    
    @Schema(description = "链接地址")
    private String urlAddress;
    
    @Schema(description = "父级id")
    private String parentId;
    
    @Schema(description = "菜单类型", example = "1")
    private Integer type;
    
    @Schema(description = "扩展字段")
    private String propertyJson;
    
    @Schema(description = "图标背景色")
    private String iconBackground;
    
    @Schema(description = "是否常用")
    private Boolean isData;
    
    @Schema(description = "排序")
    private Long sortCode;
    
    @Schema(description = "分类")
    private String category;
    
    @Schema(description = "下级菜单列表")
    private List<AppDataListAllVO> children;
}
