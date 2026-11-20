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
package com.kingcmaioa.excel.handle;

import cn.afterturn.easypoi.excel.entity.ExportParams;
import com.kingcmaioa.excel.ExcelHelper;
import com.kingcmaioa.excel.ExcelPostHandle;
import com.kingcmaioa.model.ExcelColumnAttr;
import com.kingcmaioa.util.ExcelUtil;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFCell;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * excel必填字段的字体颜色修改为红色
 */
public class ExcelRequireRedColor implements ExcelPostHandle {
    
    Map<String, ExcelColumnAttr> modelMap;
    
    Workbook workbook;
    
    @Override
    public void execute(ExcelHelper data, Map<String, Object> params) {
        ExportParams exportParams = data.getExportParams();
        workbook = data.getWorkbook();
        modelMap = data.getModelMap() != null ? data.getModelMap() : new HashMap<>();
        Sheet sheet = workbook.getSheet(exportParams.getSheetName());
        int rowLen = data.isComplexTable() ? 2 : 1;
        for (int i = 0; i < rowLen; i++) {
            Row headerRow = sheet.getRow(i);
            int lastCellNum = headerRow.getLastCellNum();
            for (int j = 0; j < lastCellNum; j++) {
                Cell cell = headerRow.getCell(j);
                judgeRequired(cell);
            }
        }
    }
    
    private void judgeRequired(Cell cell) {
        if (cell == null) {
            return;
        }
        String key = ((XSSFCell) cell).getRichStringCellValue().getString();
        if (StringUtils.isNotBlank(key)) {
            String id = ExcelUtil.getIdFromCellValue(key);
            ExcelColumnAttr model = modelMap.get(id);
            if (Objects.isNull(model)) {
                return;
            }
            if (model.isRequire()) {
                ((XSSFCell) cell).getRichStringCellValue().setString("*" + key);
                CellStyle originalCellStyle = cell.getCellStyle();
                Font font = workbook.createFont();
                font.setColor(model.getFontColor());
                font.setBold(true);
                CellStyle redCellStyle = workbook.createCellStyle();
                // 复制原有样式避免覆盖其他设置
                redCellStyle.cloneStyleFrom(originalCellStyle);
                redCellStyle.setFont(font);
                cell.setCellStyle(redCellStyle);
            }
        }
    }
}
