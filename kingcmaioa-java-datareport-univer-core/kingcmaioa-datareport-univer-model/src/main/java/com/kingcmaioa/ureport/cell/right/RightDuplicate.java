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
package com.kingcmaioa.ureport.cell.right;

import com.kingcmaioa.ureport.build.Context;
import com.kingcmaioa.ureport.model.Cell;
import com.kingcmaioa.ureport.model.Column;
import com.kingcmaioa.ureport.model.Report;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author
 * @since 2016年11月10日
 */
@Setter
@Getter
public class RightDuplicate {
    private int index;
    private int columnSize;
    private Context context;
    private Cell mainCell;
    private int minColNumber = -1;
    private Map<Column, Column> colMap = new HashMap<>();
    private List<Column> newColList = new ArrayList<>();

    public RightDuplicate(Cell mainCell, int columnSize, Context context) {
        this.mainCell = mainCell;
        this.columnSize = columnSize;
        this.context = context;
    }

    public Column newColumn(Column col, int colNumber) {
        if (colMap.containsKey(col)) {
            return colMap.get(col);
        } else {
            Column newCol = col.newColumn();
            colNumber = colNumber + columnSize * (index - 1) + columnSize;
            if (minColNumber == -1 || minColNumber > colNumber) {
                minColNumber = colNumber;
            }
            newCol.setTempColumnNumber(colNumber);
            newCol.setColumnKey(col.getColumnKey());
            newColList.add(newCol);
            colMap.put(col, newCol);
            return newCol;
        }
    }


    public void complete() {
        if (minColNumber < 1) {
            return;
        }
        Report report = context.getReport();
        report.insertColumns(minColNumber, newColList);
    }

    public void reset() {
        colMap.clear();
    }
}
