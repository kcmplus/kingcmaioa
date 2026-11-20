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
package com.kingcmaioa.permission.model.organize;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.permission.model.permission.PermissionVoBase;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/12 15:31
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class OrganizeInfoVO extends PermissionVoBase {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "名称")
    private String fullName;
    
    @Schema(description = "编码")
    private String enCode;
    
    @Schema(description = "分类")
    private String category;
    
    @Schema(description = "父级主键")
    private String parentId;
    
    @Schema(description = "父级名称")
    private String parentName;
    
    @Schema(description = "父级分类")
    private String parentCategory;
    
    @Schema(description = "状态")
    private Integer enabledMark;
    
    @Schema(description = "备注")
    private String description;
    
    @Schema(description = "扩展属性")
    private String propertyJson;
    
    @Schema(description = "排序")
    private Long sortCode;
    
    @Schema(description = "组织id树")
    private List<String> organizeIdTree;
}
