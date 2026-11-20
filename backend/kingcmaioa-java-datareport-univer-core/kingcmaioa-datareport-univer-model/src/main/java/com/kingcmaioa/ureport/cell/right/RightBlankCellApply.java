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

import com.kingcmaioa.ureport.build.BindData;
import com.kingcmaioa.ureport.build.Context;
import com.kingcmaioa.ureport.model.Cell;
import com.kingcmaioa.ureport.model.Column;
import com.kingcmaioa.ureport.model.Row;

import java.util.List;

/**
 * @author
 * @since 3月2日
 */
public class RightBlankCellApply {
    private int colSize;
    private Cell cell;
    private Context context;
    private RightDuplocatorWrapper rightDuplocatorWrapper;

    public RightBlankCellApply(int colSize, Cell cell, Context context, RightDuplocatorWrapper rightDuplocatorWrapper) {
        this.colSize = colSize;
        this.cell = cell;
        this.context = context;
        this.rightDuplocatorWrapper = rightDuplocatorWrapper;
    }

    public boolean useBlankCell(int index, BindData bindData) {
        if (context.getBlankCellsMap().size() == 0) {
            return false;
        }
        int nextColNumber = cell.getColumn().getColumnNumber() + colSize * (index - 1) + colSize;
        Column nextCol = context.getColumn(nextColNumber);
        Cell blankCell = null;
        if (nextCol != null) {
            blankCell = context.getBlankCell(cell.getRow(), nextCol);
        }
        if (blankCell == null) {
            return false;
        }
        context.removeBlankCell(blankCell);
        blankCell.setValue(cell.getValue());
        blankCell.setProcessed(true);
        blankCell.setData(bindData.getValue());
        blankCell.setBindData(bindData.getDataList());
        processChildrenCell(cell, blankCell, index);
        return true;
    }

    private void processChildrenCell(Cell originalCell, Cell topParentCell, int index) {
        List<CellRightDuplicator> children = rightDuplocatorWrapper.fetchChildrenDuplicator(originalCell);
        if (children == null) {
            return;
        }
        for (CellRightDuplicator child : children) {
            Cell childCell = child.getCell();
            int nextChildColNumber = childCell.getColumn().getColumnNumber() + colSize * (index - 1) + colSize;
            Column nextChildCol = context.getColumn(nextChildColNumber);
            Row row = childCell.getRow();
            Cell targetCell = context.getBlankCell(row, nextChildCol);
            if (targetCell == null) {
                continue;
            }
            context.removeBlankCell(targetCell);
            targetCell.setTopParentCell(topParentCell);
            targetCell.setValue(childCell.getValue());
            if (originalCell == targetCell.getLeftParentCell()) {
                targetCell.setLeftParentCell(topParentCell);
            }
            context.addUnprocessedCell(targetCell);
            processChildrenCell(childCell, targetCell, index);
        }
    }
}
