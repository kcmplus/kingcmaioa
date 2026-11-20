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

import com.kingcmaioa.util.treeutil.SumTree;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户DTO
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（https://www.kcm123.com）
 * @date 2024-09-26 上午9:18
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class UserMenuModel extends SumTree<UserMenuModel> {
    
    private String id;
    
    private String fullName;
    
    private Integer isButtonAuthorize;
    
    private Integer isColumnAuthorize;
    
    private Integer isDataAuthorize;
    
    private Integer isFormAuthorize;
    
    private String enCode;
    
    private String parentId;
    
    private String icon;
    
    private String urlAddress;
    
    private String pageAddress;
    
    private String linkTarget;
    
    private Integer type;
    
    private Integer webType;
    
    private Boolean isData;
    
    private Integer enabledMark;
    
    private Long sortCode;
    
    private String category;
    
    private String description;
    
    private String propertyJson;
    
    private Integer hasPermission;
    
    private String systemId;
    
    private Boolean hasModule;
    
    private Long creatorTime;
    
    private Boolean disabled = false;
    
    /**
     * 是否隐藏：0-否，1-是隐藏
     */
    private Integer noShow;
}
