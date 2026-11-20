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

import com.kingcmaioa.util.treeutil.SumTree;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 数据权限
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/12 15:04
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class AuthorizeDataModel extends SumTree<AuthorizeDataModel> {
    
    private String id;
    
    private String fullName;
    
    private String icon;
    
    private Boolean showcheck;
    
    private Integer checkstate;
    
    private String title;
    
    private String moduleId;
    
    private String type;
    
    private Date creatorTime;
    
    private String category;
    
    private boolean disabled;
    
    private Long sortCode = 9999L;
    
    private String systemId;
}
