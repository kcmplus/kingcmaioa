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
package com.kingcmaioa.base.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/3/16
 */
@Data
@Schema(description = "功能树形VO")
@NoArgsConstructor
public class VisualdevTreeVO {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "名称")
    private String fullName;
    
    @Schema(description = "页面地址")
    private String webAddress;
    
    @Schema(description = "页面地址")
    private String appAddress;
    
    @Schema(description = "是否有子集")
    private Boolean hasChildren;
    
    @Schema(description = "排序")
    private Long sortCode;
    
    @Schema(description = "表单类型")
    private Integer webType;
    
    @Schema(description = "子集对象")
    private List<VisualdevTreeVO> children;
    
    public VisualdevTreeVO(String id, String fullName) {
        this.id = id;
        this.fullName = fullName;
        this.hasChildren = true;
    }
}
