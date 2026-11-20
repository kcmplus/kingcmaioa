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
package com.kingcmaioa.base.model.module;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class ModuleCrForm {
    
    @Schema(description = "父主键")
    private String parentId;
    
    @Schema(description = "名称")
    private String fullName;
    
    @Schema(description = "是否按钮权限")
    private Integer isButtonAuthorize;
    
    @Schema(description = "是否列表权限")
    private Integer isColumnAuthorize;
    
    @Schema(description = "是否数据权限")
    private Integer isDataAuthorize;
    
    @Schema(description = "是否表单权限")
    private Integer isFormAuthorize;
    
    @Schema(description = "编码")
    private String enCode;
    
    @Schema(description = "图标")
    private String icon;
    
    @Schema(description = "分类")
    private Integer type;
    
    @Schema(description = "URL地址")
    private String urlAddress;
    
    @Schema(description = "页面地址")
    private String pageAddress;
    
    @Schema(description = "外链")
    private String linkTarget;
    
    @Schema(description = "分类")
    private String category;
    
    @Schema(description = "说明")
    private String description;
    
    @Schema(description = "有效标志")
    private Integer enabledMark;
    
    @Schema(description = "排序码")
    private long sortCode;
    
    @Schema(description = "扩展json")
    private String propertyJson;
    
    @Schema(description = "系统id")
    private String systemId;
    
    @Schema(description = "关联功能id")
    private String moduleId;
    
    @Schema(description = "是否隐藏：1-是")
    private Integer noShow;
}
