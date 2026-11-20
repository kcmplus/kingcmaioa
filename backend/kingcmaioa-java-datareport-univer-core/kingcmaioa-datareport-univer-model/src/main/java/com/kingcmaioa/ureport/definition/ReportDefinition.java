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
package com.kingcmaioa.ureport.definition;

import com.kingcmaioa.ureport.build.Dataset;
import com.kingcmaioa.ureport.model.Cell;
import com.kingcmaioa.ureport.model.Column;
import com.kingcmaioa.ureport.model.Report;
import com.kingcmaioa.ureport.model.Row;
import com.kingcmaioa.ureport.utils.DataUtils;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Getter
@Setter
public class ReportDefinition {
    private String reportFullName;
    private CellDefinition rootCell;
    private List<CellDefinition> cells;
    private List<RowDefinition> rows;
    private List<ColumnDefinition> columns;
    private Map<String, Dataset> datasetMap;
    private Map<String,Integer> fillBlankRowsMap;

    public Report newReport() {
        Report report = new Report();
        report.setReportFullName(reportFullName);
        List<Row> reportRows = new ArrayList<>();
        List<Column> reportColumns = new ArrayList<>();
        report.setRows(reportRows);
        report.setColumns(reportColumns);
        Map<Integer, Row> rowMap = new HashMap<>();
        for (RowDefinition rowDef : rows) {
            Row newRow = rowDef.newRow(reportRows);
            report.insertRow(newRow, rowDef.getRowNumber());
            rowMap.put(rowDef.getRowNumber(), newRow);
        }
        Map<Integer, Column> columnMap = new HashMap<>();
        for (ColumnDefinition columnDef : columns) {
            Column newColumn = columnDef.newColumn(reportColumns);
            newColumn.setColumnKey(columnDef.getColumnNumber());
            report.insertColumn(newColumn, columnDef.getColumnNumber());
            columnMap.put(columnDef.getColumnNumber(), newColumn);
        }
        Map<CellDefinition, Cell> cellMap = new HashMap<>();
        for (CellDefinition cellDef : cells) {
            Cell cell = cellDef.newCell();
            cellMap.put(cellDef, cell);
            Row targetRow = rowMap.get(cellDef.getRowNumber());
            cell.setRow(targetRow);
            targetRow.getCells().add(cell);
            Column targetColumn = columnMap.get(cellDef.getColumnNumber());
            cell.setColumn(targetColumn);
            targetColumn.getCells().add(cell);

            if (cellDef.getLeftParentCell() == null && cellDef.getTopParentCell() == null) {
                report.setRootCell(cell);
            }
            report.addCell(cell);
        }
        for (CellDefinition cellDef : cells) {
            Cell targetCell = cellMap.get(cellDef);
            CellDefinition leftParentCellDef = cellDef.getLeftParentCell();
            if (leftParentCellDef != null) {
                targetCell.setLeftParentCell(cellMap.get(leftParentCellDef));
            } else {
                targetCell.setLeftParentCell(null);
            }
            CellDefinition topParentCellDef = cellDef.getTopParentCell();
            if (topParentCellDef != null) {
                targetCell.setTopParentCell(cellMap.get(topParentCellDef));
            } else {
                targetCell.setTopParentCell(null);
            }
            DataUtils.cellList(targetCell, true, true);
        }
//        for (CellDefinition cellDef : cells) {
//            Cell targetCell = cellMap.get(cellDef);
//
//            List<CellDefinition> rowChildrenCellDefinitions = cellDef.getRowChildrenCells();
//            for (CellDefinition childCellDef : rowChildrenCellDefinitions) {
//                Cell childCell = cellMap.get(childCellDef);
//                targetCell.addRowChild(childCell);
//            }
//            List<CellDefinition> columnChildrenCellDefinitions = cellDef.getColumnChildrenCells();
//            for (CellDefinition childCellDef : columnChildrenCellDefinitions) {
//                Cell childCell = cellMap.get(childCellDef);
//                targetCell.addColumnChild(childCell);
//            }
//        }
        return report;
    }

}
