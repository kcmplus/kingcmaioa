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
package com.kingcmaioa.base.model.home;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@Schema(description = "首页模型")
@NoArgsConstructor
@AllArgsConstructor
public class HomeModel {
    
    @Schema(description = "模块编码")
    private String code;
    
    @Schema(description = "是否启用：0-禁用，1-启用")
    @Builder.Default
    private Integer enable = 0;
    
    @Schema(description = "数据")
    private Object data;
    
    //最近和收藏功能属性
    @Schema(description = "流程数据是否展示")
    @Builder.Default
    private Boolean flowEnabled = false;
    
    @Schema(description = "流程数据")
    private List<Object> flowList;
    
    @Schema(description = "应用数据")
    private List<Object> appList;
    
    public HomeModel(String code, Integer enable, Object data) {
        this.code = code;
        this.enable = enable;
        this.data = data;
    }
}
