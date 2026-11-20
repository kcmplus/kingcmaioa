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
package com.kingcmaioa.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "子表条件组合模型")
public class GeneraterSwapModel {
    
    @Schema(description = "表单json")
    private String formDataStr;
    
    @Schema(description = "表列表")
    private String tableList;
    
    @Schema(description = "子表名称")
    private String childTable;
    
    @Schema(description = "菜单id")
    private String menuId;
    
    @Schema(description = "查询条件json")
    private String queryJson;
    
    @Schema(description = "高级查询条件json")
    private String superQueryJson;
    
    @Schema(description = "pc列表")
    private String columnData;
    
    @Schema(description = "app列表")
    private String appColumnData;
}
