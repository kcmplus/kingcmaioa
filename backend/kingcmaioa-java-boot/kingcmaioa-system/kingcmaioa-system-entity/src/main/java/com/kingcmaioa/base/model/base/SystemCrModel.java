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
package com.kingcmaioa.base.model.base;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serializable;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/6/21 16:00
 */
@Data
public class SystemCrModel implements Serializable {
    
    @Schema(description = "名称")
    @NotBlank(message = "系统名称不能为空")
    private String fullName;
    
    @Schema(description = "编码")
    private String enCode;
    
    @Schema(description = "门户数组")
    private String portalId;
    
    @Schema(description = "APP门户数组")
    private String appPortalId;
    
    @Schema(description = "图标")
    @NotBlank(message = "系统图标不能为空")
    private String icon;
    
    @NotBlank(message = "排序码")
    private Long sortCode;
    
    @NotBlank(message = "有效标志")
    private Integer enabledMark;
    
    @NotBlank(message = "说明")
    private String description;
    
    @NotBlank(message = "扩展属性")
    private String propertyJson;
    
    @Schema(description = "偏好配置")
    private String preferenceJson;
    
    @Schema(description = "图标背景色")
    private String backgroundColor;
    
    @Schema(description = "标签类型")
    private String tagId;
    
}
