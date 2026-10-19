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
package com.kingcmaioa.permission.model.user.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/4/14 15:49
 */
@Data
public class UserByRoleVO implements Serializable {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "有效标志")
    private Integer enabledMark;
    
    @Schema(description = "名称")
    private String fullName;
    
    @Schema(description = "类型")
    private String type;
    
    @Schema(description = "头像")
    private String headIcon;
    
    @Schema(description = "是否含有子类对象集合")
    private Boolean hasChildren;
    
    @Schema(description = "是否含有子类对象集合反值")
    private Boolean isLeaf;
    
    @Schema(description = "图标")
    private String icon;
    
    @Schema(description = "父节点ID")
    private String parentId;
    
    @Schema(description = "数量")
    private Long num;
    
    @Schema(description = "组织")
    private String organize;
    
    @Schema(description = "性别")
    private String gender;
    
    @Schema(description = "子类对象集合")
    private List<UserByRoleVO> children;
}
