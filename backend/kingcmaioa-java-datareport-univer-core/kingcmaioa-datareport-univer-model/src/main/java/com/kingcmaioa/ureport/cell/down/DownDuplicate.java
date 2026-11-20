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
package com.kingcmaioa.ureport.cell.down;

import com.kingcmaioa.ureport.build.Context;
import com.kingcmaioa.ureport.model.Cell;
import com.kingcmaioa.ureport.model.Report;
import com.kingcmaioa.ureport.model.Row;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Setter
@Getter
public class DownDuplicate {
    private int index;
    private Cell mainCell;
    private int rowSize;
    private Context context;
    private int minRowNumber = -1;
    private Map<Row, Row> rowMap = new HashMap<>();
    private List<Row> newRowList = new ArrayList<>();

    public DownDuplicate(Cell mainCell, int rowSize, Context context) {
        this.mainCell = mainCell;
        this.rowSize = rowSize;
        this.context = context;
    }

    public Row newRow(Row row, int currentRowNumber) {
        if (rowMap.containsKey(row)) {
            return rowMap.get(row);
        } else {
            int rowNumber = currentRowNumber;
            Row newRow = row.newRow();
            rowNumber = rowNumber + rowSize * (index - 1) + rowSize;
            if (minRowNumber == -1 || minRowNumber > rowNumber) {
                minRowNumber = rowNumber;
            }
            newRow.setTempRowNumber(rowNumber);
            newRowList.add(newRow);
            rowMap.put(row, newRow);
            return newRow;
        }
    }

    public void complete() {
        if (minRowNumber < 1) {
            return;
        }
        Report report = context.getReport();
        report.insertRows(minRowNumber, newRowList);
    }

    public void reset() {
        rowMap.clear();
    }
}
