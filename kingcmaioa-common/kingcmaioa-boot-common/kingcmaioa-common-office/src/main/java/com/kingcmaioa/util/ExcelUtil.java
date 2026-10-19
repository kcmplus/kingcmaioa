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
package com.kingcmaioa.util;

import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import jakarta.servlet.http.HttpServletResponse;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.exception.ImportException;
import com.kingcmaioa.support.MyStandardMultipartFile;
import lombok.Cleanup;
import lombok.extern.slf4j.Slf4j;
import org.apache.catalina.core.ApplicationPart;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Comment;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.tomcat.util.http.fileupload.FileItem;
import org.apache.tomcat.util.http.fileupload.FileItemFactory;
import org.apache.tomcat.util.http.fileupload.disk.DiskFileItemFactory;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 10:51
 */
@Slf4j
public class ExcelUtil {
    
    private ExcelUtil() {
    }
    
    /**
     * Workbook 转 MultipartFile
     *
     * @param workbook excel文档
     * @param fileName 文件名
     * @return
     */
    public static MultipartFile workbookToCommonsMultipartFile(Workbook workbook, String fileName) {
        //Workbook转FileItem
        FileItemFactory factory = new DiskFileItemFactory(16, null);
        FileItem fileItem = factory.createItem("textField", "text/plain", true, fileName);
        try {
            OutputStream os = fileItem.getOutputStream();
            workbook.write(os);
            os.close();
            //FileItem转MultipartFile
            return new MyStandardMultipartFile(new ApplicationPart(fileItem, null), fileName);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    /**
     * 下载excel
     *
     * @param fileName excel名称
     * @param workbook
     */
    public static void dowloadExcel(Workbook workbook, String fileName) {
        try {
            HttpServletResponse response = ServletUtil.getResponse();
            response.setCharacterEncoding("UTF-8");
            response.setHeader("content-Type", "application/vnd.ms-excel");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, "UTF-8"));
            workbook.write(response.getOutputStream());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * excel转成实体
     *
     * @param filePath   路径
     * @param titleRows  行
     * @param headerRows 列
     * @param pojoClass  实体
     * @param <T>
     * @return
     */
    public static <T> List<T> importExcel(String filePath, Integer titleRows, Integer headerRows, Class<T> pojoClass) {
        if (StringUtils.isBlank(filePath)) {
            return Collections.emptyList();
        }
        ImportParams params = new ImportParams();
        params.setTitleRows(titleRows);
        params.setHeadRows(headerRows);
        List<T> list = null;
        try {
            list = ExcelImportUtil.importExcel(new File(com.kingcmaioa.util.XSSEscape.escapePath(filePath)), pojoClass, params);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
    /**
     * excel转成实体
     *
     * @param file       文件
     * @param titleRows  行
     * @param headerRows 列
     * @param pojoClass  实体
     * @param <T>
     * @return
     */
    public static <T> List<T> importExcel(File file, Integer titleRows, Integer headerRows, Class<T> pojoClass)
            throws ImportException {
        if (file == null) {
            return Collections.emptyList();
        }
        ImportParams params = new ImportParams();
        params.setTitleRows(titleRows);
        params.setHeadRows(headerRows);
        List<T> list = null;
        try {
            list = ExcelImportUtil.importExcel(file, pojoClass, params);
        } catch (Exception e) {
            throw new ImportException(e.getMessage());
        }
        return list;
    }
    
    /**
     * excel转成实体
     *
     * @param file       文件
     * @param titleRows  行
     * @param headerRows 列
     * @param pojoClass  实体
     * @param <T>
     * @return
     */
    public static <T> List<T> importExcel(MultipartFile file, Integer titleRows, Integer headerRows,
            Class<T> pojoClass) {
        ImportParams params = new ImportParams();
        params.setTitleRows(titleRows);
        params.setHeadRows(headerRows);
        List<T> list = null;
        try {
            list = ExcelImportUtil.importExcel(file.getInputStream(), pojoClass, params);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
    /**
     * excel转成实体
     *
     * @param inputStream 文件流
     * @param titleRows   行
     * @param headerRows  列
     * @param pojoClass   实体
     * @param <T>
     * @return
     */
    public static <T> List<T> importExcelByInputStream(InputStream inputStream, Integer titleRows, Integer headerRows,
            Class<T> pojoClass) throws Exception {
        if (inputStream == null) {
            return Collections.emptyList();
        }
        ImportParams params = new ImportParams();
        params.setTitleRows(titleRows);
        params.setHeadRows(headerRows);
        return ExcelImportUtil.importExcel(inputStream, pojoClass, params);
    }
    
    /**
     * excel转成Map
     *
     * @param inputStream 文件流
     * @param titleRows   行
     * @param headerRows  列
     * @return
     */
    public static List<Map<String, Object>> getMapByInputStream(InputStream inputStream, Integer titleRows,
            Integer headerRows) throws Exception {
        if (inputStream == null) {
            return Collections.emptyList();
        }
        ImportParams params = new ImportParams();
        params.setTitleRows(titleRows);
        params.setHeadRows(headerRows);
        return ExcelImportUtil.importExcel(inputStream, Map.class, params);
    }
    
    /**
     * 备用方案，读取不到时间暂用此方法 通过基础poi读取NUMERIC转换成时间格式
     *
     * @copyright 高玥贸易有限公司
     * @date 2023/2/3
     */
    public static void imoportExcelToMap(File file, Integer titleIndex, List<Map<String, Object>> excelDataList) {
        List<Map<String, Object>> mapList = new ArrayList<>();
        try {
            @Cleanup FileInputStream inputStream = new FileInputStream(file);
            @Cleanup Workbook workbook = WorkbookFactory.create(inputStream);
            Sheet sheet = workbook.getSheetAt(0);
            Row titleRow = sheet.getRow(titleIndex - 1);
            
            for (int i = titleIndex; i < sheet.getPhysicalNumberOfRows(); i++) {
                Row row = sheet.getRow(i);
                Map<String, Object> map = new HashMap<>();
                for (int j = 0; j < row.getPhysicalNumberOfCells(); j++) {
                    Cell cell = row.getCell(j);
                    Cell titleCell = titleRow.getCell(j);
                    if (org.apache.poi.ss.usermodel.DateUtil.isCellDateFormatted(cell)) {
                        try {
                            short format = cell.getCellStyle().getDataFormat();
                            if (cell.getDateCellValue() != null && format > 0) {
                                //表头数据
                                String titleName = titleCell.getStringCellValue();
                                if (StringUtil.isEmpty(titleName)) {
                                    titleName = sheet.getRow(titleIndex - 2).getCell(j).getStringCellValue();
                                }
                                //单元格内容
                                Date dateCellValue = cell.getDateCellValue();
                                String valueName = DateUtil.daFormat(dateCellValue);
                                map.put(titleName, valueName);
                            }
                        } catch (Exception e) {
                            log.debug("excel日期单元格解析异常跳过：{}", e.getMessage(), e);
                        }
                    }
                }
                mapList.add(map);
            }
            //基础poi读取到时间同步到easypoi读取到的数据中去
            if (!CollectionUtils.sizeIsEmpty(mapList)) {
                for (int n = 0; n < mapList.size(); n++) {
                    Map<String, Object> a = mapList.get(n);
                    Map<String, Object> b = excelDataList.get(n);
                    if (a != null) {
                        for (Map.Entry<String, Object> entry : a.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            if (b.containsKey(key)) {
                                b.put(key, value);
                            }
                        }
                    }
                }
            }
            inputStream.close();
        } catch (Exception e) {
            log.debug("excel日期单元格解析异常跳过：{}", e.getMessage(), e);
        }
    }
    
    public static InputStream solveOrginTitle(File file, Integer rowLen) throws IOException {
        return solveOrginTitle(file, 0, rowLen);
    }
    
    public static InputStream solveOrginTitle(File file, Integer titleIndex, Integer rowLen) throws IOException {
        @Cleanup Workbook workbook = WorkbookFactory.create(file);
        Sheet sheet = workbook.getSheetAt(0);
        
        for (int i = titleIndex; i < titleIndex + rowLen; i++) {
            Row headerRow = sheet.getRow(i);
            for (int j = 0; j < headerRow.getLastCellNum(); j++) {
                Cell cell = headerRow.getCell(j);
                if (cell != null) {
                    String name = cell.getStringCellValue();
                    Comment cellComment = cell.getCellComment();
                    //都没有标题就跳过
                    if (StringUtils.isEmpty(name) && cellComment == null) {
                        continue;
                    }
                    //有标题没批注，说明表头有问题
                    if (Objects.isNull(cellComment)) {
                        throw new DataException();
                    }
                    name = name + "(" + cellComment.getString().getString() + ")";
                    cell.setCellValue(name);
                }
            }
        }
        MultipartFile multipartFile = ExcelUtil.workbookToCommonsMultipartFile(workbook, file.getName());
        if (multipartFile == null) {
            return null;
        }
        return multipartFile.getInputStream();
    }
    
    /**
     * 判断字符串内有没有括号
     *
     * @param str
     * @return
     */
    public static boolean matcherFind(String str) {
        int indexL = str.lastIndexOf("(");
        int indexR = str.lastIndexOf(")");
        return indexL > -1 && indexL < indexR;
    }
    
    /**
     * 获取标题括号内得id
     *
     * @param cellValue
     * @return
     */
    public static String getIdFromCellValue(String cellValue) {
        String id = "";
        if (matcherFind(cellValue)) {
            id = cellValue.substring(cellValue.lastIndexOf("(") + 1, cellValue.lastIndexOf(")"));
        }
        return id;
    }
    
}
