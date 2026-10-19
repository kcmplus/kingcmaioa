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

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/6/6 14:50
 */
@Data
public class OrganizeAdministratorCrModel implements Serializable {
    
    @Schema(description = "主键")
    private String organizeId;
    
    @Schema(description = "名称")
    private String fullName;
    
    @Schema(description = "图标")
    private String icon;
    
    @Schema(description = "")
    private Boolean isLeaf;
    
    @Schema(description = "是否有下级菜单")
    private Boolean hasChildren;
    
    private String parentId;
    
    private Integer thisLayerAdd = 0;
    
    private Integer thisLayerEdit = 0;
    
    private Integer thisLayerDelete = 0;
    
    private Integer thisLayerSelect = 0;
    
    private Integer subLayerAdd = 0;
    
    private Integer subLayerEdit = 0;
    
    private Integer subLayerDelete = 0;
    
    private Integer subLayerSelect = 0;
    
    private String organizeIdTree;
    
    @JsonIgnore
    private String category;
    
    @Schema(description = "管理组")
    private String managerGroup;
    
    private List<OrganizeAdministratorCrModel> children;
}
