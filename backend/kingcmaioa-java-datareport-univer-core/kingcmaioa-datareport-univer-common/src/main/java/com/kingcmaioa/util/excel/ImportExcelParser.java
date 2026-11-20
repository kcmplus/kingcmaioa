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
package com.kingcmaioa.util.excel;

import com.kingcmaioa.univer.resources.UniverResourceData;
import com.kingcmaioa.univer.style.UniverStyle;
import org.apache.poi.ss.usermodel.*;

import java.util.*;

public abstract class ImportExcelParser {
    /**样式**/
    public abstract UniverStyle getUniverStyle(CellStyle cellStyle, Workbook workbook);
    /**筛选**/
    public abstract Map<String, UniverResourceData> filter(Sheet sheet, String sheetId, String unitId);
    /**数据管理**/
    public abstract Map<String, List<UniverResourceData>> dataValidation(Sheet sheet, String sheetId, String unitId);
    /**条件**/
    public abstract Map<String, List<UniverResourceData>> format(Sheet sheet, String sheetId, String unitId);
    /**图片**/
    public abstract Map<String, UniverResourceData> drawing(Sheet sheet, String sheetId, String unitId);

}
