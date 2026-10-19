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
import lombok.Data;

@Data
public class ColumnList {

    @Schema(description = "是否启用分栏")
    private boolean columnState;

    @Schema(description = "分栏类型 row-列分栏，col-行分栏")
    private String columnStyle;

    @Schema(description = "分栏类型 2-分成多少列，超出多少数量分栏")
    private String columnType;

    @Schema(description = "")
    private Integer maxCol;

    @Schema(description = "")
    private Integer rowCount;

    @Schema(description = "超过列号数量")
    private Integer maxRow;

    @Schema(description = "超过行号数量")
    private Integer colCount;

    @Schema(description = "分栏数据")
    private String columnData;

    @Schema(description = "复制列号")
    private String copyCol;

    @Schema(description = "复制行号")
    private String copyRow;

    @Schema(description = "是否填充空白格")
    private boolean fillEmptyRows;


    @Schema(description = "分栏数据行范围")
    private Integer rowMaxNum;

    private Integer rowMinNum;
    @Schema(description = "分栏数据列范围")
    private Integer colMaxNum;

    private Integer colMinNum;
}
