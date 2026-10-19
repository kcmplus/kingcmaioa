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
import com.kingcmaioa.ureport.model.Row;
import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Setter
@Getter
public class CellDownDuplicateUnit {
    private Cell mainCell;
    private int mainCellRowNumber;
    private Context context;
    private String groupId;
    private DownDuplicate downDuplicate;
    private DownDuplocatorWrapper downDuplocatorWrapper;

    public CellDownDuplicateUnit(Context context, DownDuplocatorWrapper downDuplocatorWrapper, Cell mainCell, int mainCellRowNumber, int rowSize) {
        this.context = context;
        this.downDuplocatorWrapper = downDuplocatorWrapper;
        this.mainCell = mainCell;
        this.mainCellRowNumber = mainCellRowNumber;
        this.downDuplicate = new DownDuplicate(mainCell, rowSize, context);
    }

    public void duplicate(Cell cell, int index) {
        Map<Cell, Cell> newCellMap = new HashMap<>();
        newCellMap.put(mainCell, cell);
        downDuplicate.setIndex(index);
        for (CellDownDuplicator childDuplicator : downDuplocatorWrapper.getMainCellChildren()) {
            Cell newCell = childDuplicator.duplicateChildrenCell(downDuplicate, cell, mainCell, false);
            newCell.setDataList(cell.getDataList());
            newCell.setLeftGroupId(groupId);
            newCellMap.put(childDuplicator.getCell(), newCell);
            processChildrenCells(newCell, childDuplicator.getCell(), newCellMap, downDuplicate, childDuplicator.isNonChild());
            childDuplicator.setNonChild(false);
        }
        for (CellDownDuplicator cellDownDuplicator : downDuplocatorWrapper.getCellDuplicators()) {
            cellDownDuplicator.duplicate(downDuplicate, cell);
        }
        Row newRow = downDuplicate.newRow(cell.getRow(), mainCellRowNumber);
        cell.setRow(newRow);
        newRow.getCells().add(cell);
        cell.getColumn().getCells().add(cell);
        context.addReportCell(cell);
        downDuplicate.reset();
        for (Cell newCell : newCellMap.values()) {
            Cell originTopCell = newCell.getTopParentCell();
            if (originTopCell != null && newCellMap.containsKey(originTopCell)) {
                newCell.setTopParentCell(newCellMap.get(originTopCell));
            }
        }
    }

    public void complete() {
        downDuplicate.complete();
    }

    private void processChildrenCells(Cell cell, Cell originalCell, Map<Cell, Cell> newCellMap, DownDuplicate downDuplicate, boolean parentNonChild) {
        List<CellDownDuplicator> childCellDownDuplicators = downDuplocatorWrapper.fetchChildrenDuplicator(originalCell);
        if (childCellDownDuplicators == null) {
            return;
        }
        for (CellDownDuplicator duplicator : childCellDownDuplicators) {
            Cell newCell = duplicator.duplicateChildrenCell(downDuplicate, cell, originalCell, parentNonChild);
            newCell.setLeftGroupId(groupId);
            newCellMap.put(duplicator.getCell(), newCell);
            processChildrenCells(newCell, duplicator.getCell(), newCellMap, downDuplicate, duplicator.isNonChild());
            duplicator.setNonChild(false);
        }
    }
}
