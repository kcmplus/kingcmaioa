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
package com.kingcmaioa.univer.sheet;

import lombok.Data;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/5/11 下午4:35
 */
@Data
public class UniverSheet implements Serializable {
    private String id;
    private String name;
    private String tabColor;
    private Integer hidden;
    private UniverSheetFreeze freeze;
    private Integer rowCount;
    private Integer columnCount;
    private Integer zoomRatio;
    private Integer scrollTop;
    private Integer scrollLeft;
    private Integer defaultColumnWidth = 88;
    private Integer defaultRowHeight = 24;
    private List<UniverSheetRange> mergeData;
    private Map<Integer, Map<Integer, UniverSheetCellData>> cellData;
    private Map<Integer, UniverSheetRowData> rowData;
    private Map<Integer, UniverSheetColumnData> columnData;
    private UniverSheetRowHeader rowHeader;
    private UniverSheetColumnHeader columnHeader;
    private Integer showGridlines;
    private List<String> selections;
    private Integer rightToLeft;
}
