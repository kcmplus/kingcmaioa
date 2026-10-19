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
public class DownBlankCellApply {
    private int rowSize;
    private Cell cell;
    private Context context;
    private DownDuplocatorWrapper downDuplocatorWrapper;

    public DownBlankCellApply(int rowSize, Cell cell, Context context, DownDuplocatorWrapper downDuplocatorWrapper) {
        this.rowSize = rowSize;
        this.cell = cell;
        this.context = context;
        this.downDuplocatorWrapper = downDuplocatorWrapper;
    }

    public boolean useBlankCell(int index, BindData bindData) {
        if (context.getBlankCellsMap().size() == 0) {
            return false;
        }
        int nextRowNumber = cell.getRow().getRowNumber() + rowSize * (index - 1) + rowSize;
        Row nextRow = context.getRow(nextRowNumber);
        Cell blankCell = null;
        if (nextRow != null) {
            blankCell = context.getBlankCell(nextRow, cell.getColumn());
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

    private void processChildrenCell(Cell originalCell, Cell leftParentCell, int index) {
        List<CellDownDuplicator> children = downDuplocatorWrapper.fetchChildrenDuplicator(originalCell);
        if (children == null) {
            return;
        }
        for (CellDownDuplicator child : children) {
            Cell childCell = child.getCell();
            Cell targetCell = getChildBlankCell(childCell, index);
            if (targetCell == null) {
                continue;
            }
            context.removeBlankCell(targetCell);
            targetCell.setLeftParentCell(leftParentCell);
            targetCell.setValue(childCell.getValue());
            if (targetCell.getTopParentCell() == originalCell) {
                targetCell.setTopParentCell(leftParentCell);
            }
            context.addUnprocessedCell(targetCell);
            processChildrenCell(childCell, targetCell, index);
        }
    }

    private Cell getChildBlankCell(Cell childCell, int index) {
        int nextChildRowNumber = childCell.getRow().getRowNumber() + rowSize * (index - 1) + rowSize;
        Row nextChildRow = context.getRow(nextChildRowNumber);
        Column col = childCell.getColumn();
        Cell targetCell = context.getBlankCell(nextChildRow, col);
        return targetCell;
    }
}
