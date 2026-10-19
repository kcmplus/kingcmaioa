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
package com.kingcmaioa.message.model.message;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class OrganizeListVO {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "父主键")
    private String parentId;
    
    @Schema(description = "名称")
    private String fullName;
    
    @Schema(description = "编码")
    private String enCode;
    
    @Schema(description = "备注")
    private String description;
    
    @Schema(description = "状态")
    private int enabledMark;
    
    private Long creatorTime;
    
    @Schema(description = "是否有下级菜单")
    private boolean hasChildren = true;
    
    @Schema(description = "下级菜单列表")
    private List<OrganizeListVO> children = new ArrayList<>();
    
    @Schema(description = "排序")
    private Long sortCode;
}
