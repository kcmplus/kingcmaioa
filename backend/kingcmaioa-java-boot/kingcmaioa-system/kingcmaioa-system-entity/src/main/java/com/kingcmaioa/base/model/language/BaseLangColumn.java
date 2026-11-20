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
package com.kingcmaioa.base.model.language;

import com.kingcmaioa.model.ExcelColumnAttr;
import lombok.Getter;
import org.apache.poi.ss.usermodel.IndexedColors;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 多语言导入模型
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.0.0
 * @copyright 高玥贸易有限公司
 * @date 2024/6/25 15:31:23
 */
public class BaseLangColumn {
    
    private final Map<String, String> columnMap = new LinkedHashMap<>();
    
    /**
     * -- GETTER -- 表格名称
     *
     */
    @Getter
    private final String excelName = "翻译管理";
    
    public BaseLangColumn(Map<String, String> keyMap) {
        columnMap.put("enCode", "翻译标记");
        columnMap.put("type", "翻译分类");
        columnMap.putAll(keyMap);
    }
    
    /**
     * 根据类型获取excel表头字段
     *
     */
    public Map<String, String> getColumnByType() {
        return columnMap;
    }
    
    /**
     * 获取字段列表
     *
     */
    public List<ExcelColumnAttr> getFieldsModel(boolean isError) {
        List<ExcelColumnAttr> models = new ArrayList<>();
        //异常原因
        if (isError) {
            ExcelColumnAttr attr = ExcelColumnAttr.builder().key("errorsInfo").name("异常原因").build();
            models.add(attr);
        }
        List<String> requireFields = Arrays.asList("enCode", "type");
        for (Map.Entry<String, String> entry : columnMap.entrySet()) {
            String key = entry.getKey();
            ExcelColumnAttr attr = ExcelColumnAttr.builder().key(key).name(columnMap.get(key)).build();
            if (requireFields.contains(key)) {
                attr.setRequire(true);
                attr.setFontColor(IndexedColors.RED.getIndex());
            }
            models.add(attr);
        }
        return models;
    }
    
    /**
     * 获取默认值
     */
    public List<Map<String, Object>> getDefaultList() {
        List<Map<String, Object>> list = new ArrayList<>();
        Map<String, Object> map = new HashMap<>();
        
        list.add(map);
        return list;
    }
}
