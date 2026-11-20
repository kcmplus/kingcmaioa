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
package com.kingcmaioa.permission.model.authorize;

import com.kingcmaioa.permission.entity.AuthorizeEntity;
import com.kingcmaioa.permission.entity.OrganizeEntity;
import com.kingcmaioa.permission.entity.PositionEntity;
import com.kingcmaioa.permission.entity.RoleRelationEntity;
import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@Builder
public class AuthorizeSaveParam {
    
    private String objectId;
    
    private String objectType;
    
    //全部组织
    private List<OrganizeEntity> allOrgList;
    
    //全部岗位
    private List<PositionEntity> allPosList;
    
    //全部权限
    private Map<String, List<AuthorizeEntity>> allAuthMap;
    
    //角色关系
    private List<RoleRelationEntity> roleRealationList;
    
    private List<String> systemSave;
    
    private List<String> moduleSave;
    
    private List<String> buttonSave;
    
    private List<String> columnSave;
    
    private List<String> resourceSave;
    
    private List<String> formSave;
    
    //移除角色相关权限时，需要跳过当前权限
    private String thisRole;
}
