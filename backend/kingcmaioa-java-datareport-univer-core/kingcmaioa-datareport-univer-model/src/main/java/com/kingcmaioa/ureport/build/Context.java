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
package com.kingcmaioa.ureport.build;

import com.kingcmaioa.ureport.definition.value.SimpleValue;
import com.kingcmaioa.ureport.definition.value.Value;
import com.kingcmaioa.ureport.expression.util.ElCompute;
import com.kingcmaioa.ureport.model.Cell;
import com.kingcmaioa.ureport.model.Column;
import com.kingcmaioa.ureport.model.Report;
import com.kingcmaioa.ureport.model.Row;
import lombok.Getter;
import lombok.Setter;

import java.util.*;


@Getter
@Setter
public class Context {
    private Report report;
    private Cell rootCell;
    private ReportBuilder reportBuilder;
    private Map<String, Dataset> datasetMap;
    private Map<String, Object> variableMap = new HashMap<>();
    private Map<Integer, List<Row>> currentPageRowsMap = new HashMap<>();
    private Map<Row, Map<Column, Cell>> blankCellsMap = new HashMap<>();
    private Map<String, List<Cell>> unprocessedCellsMap = new HashMap<>();
    private Map<String, Map<Row, Integer>> fillBlankRowsMap = new HashMap<>();

    public Context(ReportBuilder reportBuilder, Report report, Map<String, Dataset> datasetMap) {
        this.reportBuilder = reportBuilder;
        this.report = report;
        report.setContext(this);
        this.datasetMap = datasetMap;
        Map<String, List<Cell>> cellsMap = report.getCellsMap();
        for (String key : cellsMap.keySet()) {
            if (key.equals(report.getRootCell().getName())) {
                continue;
            }
            List<Cell> list = new ArrayList<>();
            list.addAll(cellsMap.get(key));
            unprocessedCellsMap.put(key, list);
        }
        this.rootCell = new Cell();
        this.rootCell.setName("ROOT");
    }

    public List<Cell> nextUnprocessedCells() {
        if (unprocessedCellsMap.size() == 0) {
            return null;
        }
        List<Cell> targetCellsList = null;
        String targetCellName = null;
        Set<String> keySet = unprocessedCellsMap.keySet();
        for (String cellName : keySet) {
            List<Cell> cells = unprocessedCellsMap.get(cellName);
            Cell cell = cells.get(0);
            Value value = cell.getValue();
            Cell leftParent = cell.getLeftParentCell();
            Cell topParent = cell.getTopParentCell();
            if ((leftParent == null || leftParent.isProcessed()) && (topParent == null || topParent.isProcessed())) {
                targetCellsList = cells;
                targetCellName = cellName;
                break;
            }
            if (value instanceof SimpleValue) {
                targetCellsList = cells;
                targetCellName = cellName;
                break;
            }
        }
        unprocessedCellsMap.remove(targetCellName);
        return targetCellsList;
    }

    public List<BindData> buildCellData(Cell cell) {
        return DataCompute.buildCellData(cell, this);
    }

    public void addReportCell(Cell newCell) {
        boolean lazyAdd = report.addCell(newCell);
    }

    public void addCell(Cell newCell) {
        addReportCell(newCell);
        addUnprocessedCell(newCell);
    }

    public void addUnprocessedCell(Cell cell) {
        String cellName = cell.getName();
        List<Cell> cells = null;
        if (unprocessedCellsMap.containsKey(cellName)) {
            cells = unprocessedCellsMap.get(cellName);
        } else {
            cells = new ArrayList<>();
            unprocessedCellsMap.put(cellName, cells);
        }

        int lastIdx = report.findSameLeftCell(cells, cell, 0);
        if (lastIdx > -1 && lastIdx < cells.size() - 1) {
            cells.add(lastIdx + 1, cell);
        } else {
            cells.add(cell);
        }
    }

    public List<Map<String, Object>> getDatasetData(String name) {
        List<Map<String, Object>> list = new ArrayList<>();
        if (datasetMap.containsKey(name)) {
            list.addAll(datasetMap.get(name).getData());
        }
        return list;
    }

    public Row getRow(int rowNumber) {
        return report.getRow(rowNumber);
    }

    public Column getColumn(int columnNumber) {
        return report.getColumn(columnNumber);
    }

    public void addBlankCell(Cell cell) {
        cell.setBlankCell(true);
        Row row = cell.getRow();
        Column column = cell.getColumn();
        Map<Column, Cell> cellMap = blankCellsMap.get(row);
        if (cellMap == null) {
            cellMap = new HashMap<>();
            blankCellsMap.put(row, cellMap);
        }
        cellMap.put(column, cell);
        addReportCell(cell);
    }

    public Cell getBlankCell(Row row, Column column) {
        Map<Column, Cell> colCellMap = blankCellsMap.get(row);
        if (colCellMap == null) {
            return null;
        }
        Cell targetCell = colCellMap.get(column);
        return targetCell;
    }

    public void removeBlankCell(Cell blankCell) {
        Row row = blankCell.getRow();
        Column col = blankCell.getColumn();
        Map<Column, Cell> colCellMap = blankCellsMap.get(row);
        colCellMap.remove(col);
    }

    public void putVariable(String key, Object value) {
        variableMap.put(key, value);
    }

    public Object evalExpr(String expression) {
        return new ElCompute().doCompute(expression);
    }

    public boolean isCellPocessed(String cellName) {
        return !unprocessedCellsMap.containsKey(cellName);
    }

    public void addFillBlankRow(String cellName, Row row, int value) {
        Map<Row, Integer> rowMap = new HashMap<>();
        rowMap.put(row, value);
        fillBlankRowsMap.put(cellName, rowMap);
    }

    public Object getVariable(String key) {
        return variableMap.get(key);
    }

}
