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
package com.kingcmaioa.ureport.model;

import com.kingcmaioa.univer.sheet.UniverSheetColumnData;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;


@Setter
@Getter
public class Column {
    /**
     * 是否冻结
     */
    private Boolean freeze = false;
    /**
     * 一个用来临时存放当前列号的属性，只在构建报表时创建新列时使用
     */
    private int tempColumnNumber;

    /**
     * 原数据列数
     */
    private int columnKey;

    private List<Column> columns;

    private List<Cell> cells = new ArrayList<>();


    private UniverSheetColumnData sheetColumnData;

    public Column(List<Column> columns) {
        this.columns = columns;
    }

    public Column newColumn() {
        Column col = new Column(columns);
        col.setFreeze(freeze);
        col.setSheetColumnData(sheetColumnData);
        return col;
    }

    public int getColumnNumber() {
        return this.columns.indexOf(this) + 1;
    }

}
