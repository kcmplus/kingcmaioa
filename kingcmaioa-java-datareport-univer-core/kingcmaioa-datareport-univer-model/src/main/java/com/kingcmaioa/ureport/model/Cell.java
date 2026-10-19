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

import com.kingcmaioa.univer.sheet.UniverSheetCellData;
import com.kingcmaioa.univer.zxing.UniverZxingModel;
import com.kingcmaioa.ureport.Range;
import com.kingcmaioa.ureport.build.BindData;
import com.kingcmaioa.ureport.build.Context;
import com.kingcmaioa.ureport.definition.BlankCellInfo;
import com.kingcmaioa.ureport.definition.Expand;
import com.kingcmaioa.ureport.definition.value.SimpleValue;
import com.kingcmaioa.ureport.definition.value.Value;
import com.kingcmaioa.univer.sheet.UniverSheetColumnData;
import com.kingcmaioa.univer.sheet.UniverSheetRowData;
import lombok.Getter;
import lombok.Setter;
import org.apache.poi.ss.util.CellReference;

import java.util.*;

@Getter
@Setter
public class Cell {
    private String name;

    private int rowNumber;
    private int columnNumber;

    private int rowSpan;
    private int colSpan;

    private Range duplicateRange;

    /**
     * 当前单元格计算后的实际值
     */
    private String type;
    private Object data;
    private String leftGroupId;
    private String topGroupId;

    private UniverZxingModel zxing;
    private CellReference reference;

    private StyleModel styleModel;

    private UniverSheetRowData sheetRowData;
    private UniverSheetColumnData sheetColumnData;

    private UniverSheetCellData cellData;

    private Value value;
    private Row row;
    private Column column;
    private Expand expand;
    private boolean processed;
    private boolean blankCell;
    private List<Map<String, Object>> bindData;
    private List<BindData> dataList;

    /**
     * 当前单元格左父格
     */
    private String leftType;
    private Cell leftParentCell;
    private List<Cell> leftParentList = new ArrayList<>();
    /**
     * 当前单元格上父格
     */
    private String topType;
    private Cell topParentCell;
    private List<Cell> topParentList = new ArrayList<>();

    /**
     * 当前单元格所在行所有子格
     */
    private Map<String, List<Cell>> rowChildrenCellsMap = new HashMap<>();
    /**
     * 当前单元格所在列所有子格
     */
    private Map<String, List<Cell>> columnChildrenCellsMap = new HashMap<>();


    private List<String> increaseSpanCellNames;
    private Map<String, BlankCellInfo> newBlankCellsMap;
    private List<String> newCellNames;


    public Cell newCell() {
        Cell cell = new Cell();
        cell.setColumn(column);
        cell.setRowNumber(rowNumber);
        cell.setColumnNumber(columnNumber);
        cell.setRow(row);
        cell.setLeftParentCell(leftParentCell);
        cell.setTopParentCell(topParentCell);
        cell.setValue(value);
        cell.setLeftGroupId(leftGroupId);
        cell.setTopGroupId(topGroupId);
        cell.setDataList(dataList);
        cell.setRowSpan(rowSpan);
        cell.setColSpan(colSpan);
        cell.setExpand(expand);
        cell.setName(name);
        cell.setDuplicateRange(duplicateRange);
        cell.setCellData(cellData);
        cell.setStyleModel(styleModel);
        cell.setNewBlankCellsMap(newBlankCellsMap);
        cell.setNewCellNames(newCellNames);
        cell.setIncreaseSpanCellNames(increaseSpanCellNames);
        cell.setLeftType(leftType);
        cell.setTopType(topType);
        cell.setType(type);
        cell.setZxing(zxing);
        return cell;
    }

    public void addRowChild(Cell child) {
        String name = child.getName();
        List<Cell> cells = rowChildrenCellsMap.get(name);
        if (cells == null) {
            cells = new ArrayList<>();
            rowChildrenCellsMap.put(name, cells);
        }
        if (!cells.contains(child)) {
            cells.add(child);
        }
        if (leftParentCell != null) {
            leftParentCell.addRowChild(child);
        }
    }

    public void addColumnChild(Cell child) {
        String name = child.getName();
        List<Cell> cells = columnChildrenCellsMap.get(name);
        if (cells == null) {
            cells = new ArrayList<>();
            columnChildrenCellsMap.put(name, cells);
        }
        if (!cells.contains(child)) {
            cells.add(child);
        }
        if (topParentCell != null) {
            topParentCell.addColumnChild(child);
        }
    }

    public Cell newColumnBlankCell(Context context, BlankCellInfo blankCellInfo, Cell mainCell) {
        Cell blankCell = newCell();
        blankCell.setBlankCell(true);
        blankCell.setValue(new SimpleValue(null));
        blankCell.setExpand(Expand.None);
        blankCell.setBindData(null);

        int offset = blankCellInfo.getOffset();
        int mainColNumber = mainCell.getColumn().getColumnNumber();
        if (offset == 0) {
            blankCell.setColumn(mainCell.getColumn());
        } else {
            int colNumber = mainColNumber + offset;
            Column col = context.getColumn(colNumber);
            blankCell.setColumn(col);
        }
        blankCell.setColSpan(blankCellInfo.getSpan());
        return blankCell;
    }

    public Cell newRowBlankCell(Context context, BlankCellInfo blankCellInfo, Cell mainCell) {
        Cell blankCell = newCell();
        blankCell.setBlankCell(true);
        blankCell.setValue(new SimpleValue(null));
        blankCell.setExpand(Expand.None);
        blankCell.setBindData(null);
        if (blankCellInfo != null) {
            int offset = blankCellInfo.getOffset();
            int mainRowNumber = mainCell.getRow().getRowNumber();
            if (offset == 0) {
                blankCell.setRow(mainCell.getRow());
            } else {
                int rowNumber = mainRowNumber + offset;
                Row row = context.getRow(rowNumber);
                blankCell.setRow(row);
            }
            blankCell.setRowSpan(blankCellInfo.getSpan());
        }
        return blankCell;
    }

}
