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
package com.kingcmaioa.base.model.button;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ButtonTreeListVO {
    
    @Schema(description = "排序码")
    private Long sortCode;
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "父级id")
    private String parentId;
    
    @Schema(description = "名称")
    private String fullName;
    
    @Schema(description = "图标")
    private String icon;
    
    @Schema(description = "编码")
    private String enCode;
    
    @Schema(description = "有效标志")
    private Integer enabledMark;
    
    @Schema(description = "是否有子集")
    private Boolean hasChildren;
    
    @Schema(description = "子集集合")
    private List<ButtonTreeListVO> children;
}
