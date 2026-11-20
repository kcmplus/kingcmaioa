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
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "应用置顶表单")
public class SystemTopModel {
    
    @NotNull(message = "置顶数据id必填")
    @Schema(description = "置顶数据id")
    private String id;
    
    @NotNull(message = "置顶类型id必填：home-首页，appCenter-应用中心")
    @Schema(description = "类型：home-首页，appCenter-应用中心")
    private String type = "appCenter";
    
    @NotNull(message = "动作类型必填：0-取消置顶，1-置顶")
    @Schema(description = "动作类型：0-取消，1-置顶")
    private Integer actionType;
}
