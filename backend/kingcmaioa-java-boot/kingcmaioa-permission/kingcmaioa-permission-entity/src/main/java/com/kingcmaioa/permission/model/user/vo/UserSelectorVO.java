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

import com.alibaba.fastjson2.annotation.JSONField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/12 15:31
 */
@Data
public class UserSelectorVO {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "父主键")
    private String parentId;
    
    @Schema(description = "名称")
    private String fullName;
    
    @Schema(description = "是否有子节点")
    private Boolean hasChildren;
    
    @Schema(description = "状态")
    private Integer enabledMark;
    
    @Schema(description = "子节点")
    private List<UserSelectorVO> children;
    
    @JSONField(name = "category")
    private String type;
    
    @Schema(description = "图标")
    private String icon;
    
    private Boolean isLeaf;
    
    private String headIcon;
    
    private String organize;
    
    private String gender;
    
    private Integer isAdministrator;
}
