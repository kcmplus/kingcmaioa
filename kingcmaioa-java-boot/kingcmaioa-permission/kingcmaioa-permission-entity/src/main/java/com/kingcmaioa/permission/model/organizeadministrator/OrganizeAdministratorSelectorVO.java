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
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/12 15:31
 */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OrganizeAdministratorSelectorVO implements Serializable {
    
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
    
    private Integer thisLayerAdd;
    
    private Integer thisLayerEdit;
    
    private Integer thisLayerDelete;
    
    private Integer thisLayerSelect;
    
    private Integer subLayerAdd;
    
    private Integer subLayerEdit;
    
    private Integer subLayerDelete;
    
    private Integer subLayerSelect;
    
    private String organizeIdTree;
    
    @JsonIgnore
    private String category;
    
    private String id;
    
    private List<OrganizeAdministratorSelectorVO> children;
}
