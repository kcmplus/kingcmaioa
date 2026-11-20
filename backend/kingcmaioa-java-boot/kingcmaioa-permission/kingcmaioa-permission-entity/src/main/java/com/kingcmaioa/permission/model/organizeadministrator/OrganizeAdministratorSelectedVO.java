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

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Data
public class OrganizeAdministratorSelectedVO implements Serializable {
    
    @Schema(description = "组织权限集合")
    private List<OrganizeAdministratorSelectorVO> orgAdminList = new ArrayList<>();
    
    @Schema(description = "应用权限集合")
    private List<SystemSelectorVO> systemPermissionList = new ArrayList<>();
    
    @Schema(description = "菜单权限集合")
    private List<ModuleSelectorVO> modulePermissionList = new ArrayList<>();
    
    @Schema(description = "有菜单权限集合")
    private List<String> moduleIds = new ArrayList<>();
    
    @Schema(description = "有应用权限集合")
    private List<String> systemIds = new ArrayList<>();
    
    @Schema(description = "管理组")
    private String managerGroup;
    
}
