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
package com.kingcmaioa.ureport.expression.expr;


import com.kingcmaioa.ureport.build.Context;
import com.kingcmaioa.ureport.expression.data.ExpressionData;
import com.kingcmaioa.ureport.expression.data.ObjectExpressionData;
import com.kingcmaioa.ureport.model.Cell;

import java.util.ArrayList;
import java.util.List;

/**
 * @author
 * @since 4月5日
 */
public class CellPositionExpression extends CellExpression {

    public CellPositionExpression(String cellName) {
        super(cellName);
    }

    @Override
    public boolean supportPaging() {
        return false;
    }

    @Override
    protected ExpressionData compute(Cell cell, Cell currentCell, Context context) {
        //todo
        List<Cell> cellList = new ArrayList<>();
        Cell targetCell = leftCell(cell, cellName);
        if (targetCell == null) {
            targetCell = topCell(cell, cellName);
        }
        if (targetCell != null && targetCell.getRowChildrenCellsMap().get(cellName) != null) {
            cellList.addAll(targetCell.getRowChildrenCellsMap().get(cellName));
        } else {
            if (context.getReport().getCellsMap().get(cellName) != null) {
                cellList.addAll(context.getReport().getCellsMap().get(cellName));
            }
        }
        int index = -1;
        if (cellList.isEmpty()) {
            return new ObjectExpressionData(index);
        }
        int rowNumber = cell.getRow().getRowNumber();
        for (int i = 0; i < cellList.size(); i++) {
            Cell target = cellList.get(i);
            if (target.getRow() == cell.getRow()) {
                index = i;
                break;
            }
            int rowSpan = target.getRowSpan();
            if (rowSpan > 0) {
                int targetRowStart = target.getRow().getRowNumber();
                int targetRowEnd = targetRowStart + rowSpan - 1;
                if (targetRowStart <= rowNumber && targetRowEnd >= rowNumber) {
                    index = i;
                    break;
                }
            }
        }
        if (index > -1) {
            index++;
            return new ObjectExpressionData(index);
        }
        int colNumber = cell.getColumn().getColumnNumber();
        for (int i = 0; i < cellList.size(); i++) {
            Cell target = cellList.get(i);
            if (target.getColumn() == cell.getColumn()) {
                index = i;
                break;
            }
            int colSpan = target.getColSpan();
            if (colSpan > 0) {
                int targetColStart = target.getColumn().getColumnNumber();
                int targetColEnd = targetColStart + colSpan - 1;
                if (targetColStart <= colNumber && targetColEnd >= colNumber) {
                    index = i;
                    break;
                }
            }
        }
        index++;
        return new ObjectExpressionData(index);
    }

    private Cell leftCell(Cell cell, String cellName) {
        Cell leftParentCell = cell.getLeftParentCell();
        if (leftParentCell == null) {
            return null;
        }
        List<String> cellNameList = leftParentCell.getNewCellNames() != null ? leftParentCell.getNewCellNames() : new ArrayList<>();
        if (cellNameList.contains(cellName)) {
            return leftParentCell;
        }
        return leftCell(leftParentCell, cellName);
    }

    private Cell topCell(Cell cell, String cellName) {
        Cell topParentCell = cell.getTopParentCell();
        if (topParentCell == null) {
            return null;
        }
        List<String> cellNameList = topParentCell.getNewCellNames() != null ? topParentCell.getNewCellNames() : new ArrayList<>();
        if (cellNameList.contains(cellName)) {
            return topParentCell;
        }
        return topCell(topParentCell, cellName);
    }

}
