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
import com.kingcmaioa.util.treeutil.SumTree;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

@EqualsAndHashCode(callSuper = true)
@Data
public class ModuleSelectorModel extends SumTree<ModuleSelectorModel> implements Serializable {
    
    private String id;
    
    private String fullName;
    
    private String enCode;
    
    private String parentId;
    
    private String icon;
    
    private Integer type;
    
    private Long sortCode;
    
    private String category;
    
    private String propertyJson;
    
    private String systemId;
    
    private Boolean hasModule;
    
    @Schema(description = "是否有权限")
    private Integer isPermission;
    
    private boolean disabled;
    
    private long creatorTime;
}
