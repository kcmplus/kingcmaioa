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

import com.kingcmaioa.base.entity.ModuleButtonEntity;
import com.kingcmaioa.base.entity.ModuleColumnEntity;
import com.kingcmaioa.base.entity.ModuleDataAuthorizeSchemeEntity;
import com.kingcmaioa.base.entity.ModuleEntity;
import com.kingcmaioa.base.entity.ModuleFormEntity;
import com.kingcmaioa.base.entity.SystemEntity;
import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Builder
@Data
public class AuthorizeParam {
    
    /**
     * 可见系统列表
     */
    @Builder.Default
    List<SystemEntity> systemEntityList = new ArrayList<>();
    
    /**
     * 可见菜单列表
     */
    @Builder.Default
    List<ModuleEntity> menuEntityList = new ArrayList<>();
    
    /**
     * 可见按钮列表
     */
    @Builder.Default
    List<ModuleButtonEntity> buttonEntityList = new ArrayList<>();
    
    /**
     * 可见列表字段列表
     */
    @Builder.Default
    List<ModuleColumnEntity> columnEntityList = new ArrayList<>();
    
    /**
     * 可见数据权限列表
     */
    @Builder.Default
    List<ModuleDataAuthorizeSchemeEntity> resEntityList = new ArrayList<>();
    
    /**
     * 可见表单字段列表
     */
    @Builder.Default
    List<ModuleFormEntity> formEntityList = new ArrayList<>();
    
    /**
     * 权限id
     */
    String objectId;
    
    /**
     * 权限类型:position,organize,role
     */
    String objectType;
    
    /**
     * 分配的类型：module,button,column,resource,form
     */
    String itemType;
    
    /**
     * 选择中的菜单id
     */
    String moduleIds;
    
    /**
     * 应用编码
     */
    private String appCode;
}
